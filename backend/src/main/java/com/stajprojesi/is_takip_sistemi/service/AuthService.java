package com.stajprojesi.is_takip_sistemi.service;

import com.stajprojesi.is_takip_sistemi.dto.RegisterRequest;
import com.stajprojesi.is_takip_sistemi.entity.Employee;
import com.stajprojesi.is_takip_sistemi.enums.Role;
import com.stajprojesi.is_takip_sistemi.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.stajprojesi.is_takip_sistemi.dto.LoginRequest;
import com.stajprojesi.is_takip_sistemi.dto.LoginResponse;
import java.util.Optional;

@Service
@RequiredArgsConstructor // Repository'i otomatik enjekte eder (Autowired yerine geçer)
public class AuthService {

	private final EmployeeRepository employeeRepository;

	public Employee register(RegisterRequest request) {

		if (employeeRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Bu email adresi zaten kullanılıyor!");
		}

		Employee newEmployee = new Employee();
		newEmployee.setFirstName(request.getFirstName());
		newEmployee.setLastName(request.getLastName());
		newEmployee.setEmail(request.getEmail());

		newEmployee.setPasswordHash(request.getPassword());

		newEmployee.setRole(Role.EMPLOYEE);
		newEmployee.setIsActive(true);

		// Veritabanına kayıt
		return employeeRepository.save(newEmployee);
	}

	private final JwtService jwtService;

	public LoginResponse login(LoginRequest request) {
		// 1. Kullanıcıyı bul
		Optional<Employee> optionalEmployee = employeeRepository.findByEmail(request.getEmail());

		if (optionalEmployee.isEmpty()) {
			throw new RuntimeException("Kullanıcı bulunamadı!");
		}

		Employee employee = optionalEmployee.get();

		// 2. Şifreyi kontrol et
		if (!employee.getPasswordHash().equals(request.getPassword())) {
			throw new RuntimeException("Şifre hatalı!");
		}

		// 3. Token üret
		String token = jwtService.generateToken(employee.getEmail());

		return new LoginResponse(token, "Giriş Başarılı");
	}
}