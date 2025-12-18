package com.stajprojesi.is_takip_sistemi.service;

import com.stajprojesi.is_takip_sistemi.dto.TaskRequest;
import com.stajprojesi.is_takip_sistemi.dto.TaskUpdateRequest;
import com.stajprojesi.is_takip_sistemi.entity.Employee;
import com.stajprojesi.is_takip_sistemi.entity.Project;
import com.stajprojesi.is_takip_sistemi.entity.Task;
import com.stajprojesi.is_takip_sistemi.entity.TimeLog; // TimeLog entity eklendi
import com.stajprojesi.is_takip_sistemi.enums.TaskStatus;
import com.stajprojesi.is_takip_sistemi.repository.EmployeeRepository;
import com.stajprojesi.is_takip_sistemi.repository.ProjectRepository;
import com.stajprojesi.is_takip_sistemi.repository.TaskRepository;
import com.stajprojesi.is_takip_sistemi.repository.TimeLogRepository; // Repo eklendi
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final EmployeeRepository employeeRepository;
    private final TimeLogRepository timeLogRepository; // 🔥 YENİ: Zaman kaydı için şart

    // --- GÖREV OLUŞTURMA ---
    public Task createTask(TaskRequest request, String reporterEmail) {
        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() -> new RuntimeException("Proje bulunamadı!"));

        Employee reporter = employeeRepository.findByEmail(reporterEmail)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı!"));

        Employee assignee;
        if (request.getAssigneeId() != null) {
            assignee = employeeRepository.findById(request.getAssigneeId())
                    .orElseThrow(() -> new RuntimeException("Atanan kişi bulunamadı!"));
        } else {
            assignee = reporter;
        }

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus() != null ? request.getStatus() : TaskStatus.TODO);
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());
        task.setProject(project);
        task.setReporter(reporter);
        task.setAssignee(assignee);

        return taskRepository.save(task);
    }

    // --- LİSTELEME ---
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public List<Task> getTasksByProjectId(Long projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    public List<Task> getTasksAssignedToUser(String email) {
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));
        return taskRepository.findByAssigneeId(employee.getId());
    }

    // --- GÜNCELLEME ---
    public Task updateTask(Long taskId, TaskUpdateRequest request) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Görev bulunamadı!"));

        if (request.getTitle() != null) task.setTitle(request.getTitle());
        if (request.getDescription() != null) task.setDescription(request.getDescription());
        if (request.getStatus() != null) task.setStatus(request.getStatus());
        if (request.getPriority() != null) task.setPriority(request.getPriority());
        if (request.getDueDate() != null) task.setDueDate(request.getDueDate());

        if (request.getAssigneeId() != null) {
            Employee assignee = employeeRepository.findById(request.getAssigneeId())
                    .orElseThrow(() -> new RuntimeException("Atanacak kullanıcı bulunamadı!"));
            task.setAssignee(assignee);
        }

        return taskRepository.save(task);
    }

    // --- SİLME ---
    public void deleteTask(Long taskId) {
        if (!taskRepository.existsById(taskId)) {
            throw new RuntimeException("Silinecek görev bulunamadı!");
        }
        taskRepository.deleteById(taskId);
    }

    // --- 🔥 BAŞLAT / DURDUR MANTIĞI (GÜNCELLENDİ) ---

    public Task startTask(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Görev bulunamadı!"));

        // Eğer zaten çalışıyorsa işlem yapma
        if (task.getStatus() == TaskStatus.IN_PROGRESS) {
            return task;
        }

        // 1. Statüyü güncelle
        task.setStatus(TaskStatus.IN_PROGRESS);
        taskRepository.save(task);

        // 2. TimeLog kaydı oluştur
        TimeLog timeLog = new TimeLog();
        timeLog.setTask(task);
        timeLog.setEmployee(task.getAssignee()); // Atanan kişi çalışıyor sayılır
        timeLog.setStartTime(LocalDateTime.now());
        
        timeLogRepository.save(timeLog); // Kaydet

        return task;
    }

    public Task stopTask(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Görev bulunamadı"));

        // 1. Statüyü güncelle
        task.setStatus(TaskStatus.DONE);
        taskRepository.save(task);

        // 2. Aktif (bitiş saati olmayan) zaman kaydını bul
        TimeLog activeLog = timeLogRepository.findByTaskIdAndEndTimeIsNull(taskId)
                .orElseThrow(() -> new RuntimeException("Aktif bir sayaç bulunamadı!"));

        // 3. Bitiş saatini ve süreyi kaydet
        activeLog.setEndTime(LocalDateTime.now());

        long minutes = java.time.temporal.ChronoUnit.MINUTES.between(activeLog.getStartTime(), activeLog.getEndTime());
        activeLog.setDurationMinutes(minutes);

        timeLogRepository.save(activeLog); // Kaydet

        return task;
    }
}