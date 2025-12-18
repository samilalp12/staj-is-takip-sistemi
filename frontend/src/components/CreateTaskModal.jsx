import React, { useState, useEffect } from 'react';
import api from '../api/axiosConfig';

const CreateTaskModal = ({ isOpen, onClose, onSuccess, taskToEdit }) => {
    // Form verileri
    const [formData, setFormData] = useState({
        title: '',
        description: '',
        priority: 'MEDIUM',
        projectId: 1,
        dueDate: '',
        assigneeId: '' // YENİ: Atanacak Kişi ID'si
    });

    const [employees, setEmployees] = useState([]); // Çalışan listesi
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    // 1. Modal açılınca çalışanları çek
    useEffect(() => {
        const fetchEmployees = async () => {
            try {
                const response = await api.get('/employees');
                setEmployees(response.data);
            } catch (err) {
                console.error("Çalışanlar yüklenemedi:", err);
            }
        };

        if (isOpen) {
            fetchEmployees();
        }
    }, [isOpen]);

    // 2. Düzenleme modunda verileri doldur
    useEffect(() => {
        if (taskToEdit) {
            let formattedDate = '';
            if (taskToEdit.dueDate) {
                formattedDate = taskToEdit.dueDate.substring(0, 16);
            }

            setFormData({
                title: taskToEdit.title,
                description: taskToEdit.description,
                priority: taskToEdit.priority,
                projectId: taskToEdit.project ? taskToEdit.project.id : 1,
                dueDate: formattedDate,
                assigneeId: taskToEdit.assignee ? taskToEdit.assignee.id : '' // Mevcut atanan kişi
            });
        } else {
            // Yeni kayıtsa sıfırla
            setFormData({
                title: '',
                description: '',
                priority: 'MEDIUM',
                projectId: 1,
                dueDate: '',
                assigneeId: ''
            });
        }
        setError(null);
    }, [taskToEdit, isOpen]);

    if (!isOpen) return null;

    const handleChange = (e) => {
        setFormData({
            ...formData,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError(null);

        try {
            if (taskToEdit) {
                await api.put(`/tasks/${taskToEdit.id}`, formData);
            } else {
                await api.post('/tasks', formData);
            }
            
            onSuccess();
            onClose();
        } catch (err) {
            console.error("Hata:", err);
            setError("İşlem başarısız oldu.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex justify-center items-center z-50">
            <div className="bg-white p-6 rounded-lg shadow-lg w-96 max-w-full mx-4">
                <div className="flex justify-between items-center mb-4">
                    <h2 className="text-xl font-bold text-gray-800">
                        {taskToEdit ? 'Görevi Düzenle' : 'Yeni Görev Oluştur'}
                    </h2>
                    <button onClick={onClose} className="text-gray-500 hover:text-gray-700 font-bold text-xl">&times;</button>
                </div>

                {error && <div className="bg-red-100 text-red-700 px-4 py-2 rounded mb-4 text-sm">{error}</div>}

                <form onSubmit={handleSubmit}>
                    <div className="mb-4">
                        <label className="block text-gray-700 text-sm font-bold mb-2">Başlık</label>
                        <input type="text" name="title" value={formData.title} onChange={handleChange} className="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:border-teal-500" required />
                    </div>

                    <div className="mb-4">
                        <label className="block text-gray-700 text-sm font-bold mb-2">Açıklama</label>
                        <textarea name="description" value={formData.description} onChange={handleChange} className="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:border-teal-500" rows="3"></textarea>
                    </div>

                    {/* 🔥 YENİ KISIM: PERSONEL SEÇİMİ */}
                    <div className="mb-4">
                        <label className="block text-gray-700 text-sm font-bold mb-2">Kime Atanacak?</label>
                        <select
                            name="assigneeId"
                            value={formData.assigneeId}
                            onChange={handleChange}
                            className="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:border-teal-500 bg-white"
                        >
                            <option value="">Kendime Ata</option>
                            {employees.map(emp => (
                                <option key={emp.id} value={emp.id}>
                                    {emp.firstName} {emp.lastName} ({emp.role})
                                </option>
                            ))}
                        </select>
                    </div>

                    <div className="grid grid-cols-2 gap-4 mb-6">
                        <div>
                            <label className="block text-gray-700 text-sm font-bold mb-2">Öncelik</label>
                            <select name="priority" value={formData.priority} onChange={handleChange} className="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:border-teal-500 bg-white">
                                <option value="LOW">Düşük</option>
                                <option value="MEDIUM">Orta</option>
                                <option value="HIGH">Yüksek</option>
                            </select>
                        </div>
                        
                        <div>
                            <label className="block text-gray-700 text-sm font-bold mb-2">Son Tarih</label>
                            <input type="datetime-local" name="dueDate" value={formData.dueDate} onChange={handleChange} className="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:border-teal-500 text-sm" />
                        </div>
                    </div>

                    <div className="flex justify-end gap-2">
                        <button type="button" onClick={onClose} className="bg-gray-300 text-gray-700 px-4 py-2 rounded hover:bg-gray-400 transition" disabled={loading}>İptal</button>
                        <button type="submit" className="bg-teal-600 text-white px-4 py-2 rounded hover:bg-teal-700 transition" disabled={loading}>{loading ? 'Kaydediliyor...' : (taskToEdit ? 'Güncelle' : 'Oluştur')}</button>
                    </div>
                </form>
            </div>
        </div>
    );
};

export default CreateTaskModal;