import React, { useEffect, useState } from 'react';
import api from '../api/axiosConfig';
import Layout from '../components/Layout';
import CreateTaskModal from '../components/CreateTaskModal';
import TaskDetailModal from '../components/TaskDetailModal'; // YENİ IMPORT
import { FaPlus, FaPlay, FaCheckCircle, FaTrash, FaEdit, FaCalendarAlt, FaEye } from 'react-icons/fa'; // FaEye Eklendi

const Dashboard = () => {
    const [tasks, setTasks] = useState([]);
    const [loading, setLoading] = useState(true);
    
    // Modal Durumları
    const [isCreateModalOpen, setIsCreateModalOpen] = useState(false);
    const [isDetailModalOpen, setIsDetailModalOpen] = useState(false); // Detay modalı için state
    
    // Seçili Görevler
    const [editingTask, setEditingTask] = useState(null);
    const [selectedTask, setSelectedTask] = useState(null); // Detayına bakılan görev

    const fetchTasks = async () => {
        setLoading(true);
        try {
            const response = await api.get('/tasks/my-tasks');
            setTasks(response.data);
        } catch (err) {
            console.error("Hata:", err);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchTasks();
    }, []);

    const formatDate = (dateString) => {
        if (!dateString) return 'Belirtilmedi';
        const date = new Date(dateString);
        return new Intl.DateTimeFormat('tr-TR', {
            day: 'numeric',
            month: 'short',
            year: 'numeric',
            hour: '2-digit',
            minute: '2-digit'
        }).format(date);
    };

    // İstatistikler
    const totalTasks = tasks.length;
    const pendingTasks = tasks.filter(t => t.status === 'TODO').length;
    const inProgressTasks = tasks.filter(t => t.status === 'IN_PROGRESS').length;
    const completedTasks = tasks.filter(t => t.status === 'DONE').length;

    const handleTaskAction = async (taskId, action) => {
        try {
            await api.post(`/tasks/${taskId}/${action}`);
            fetchTasks(); 
        } catch (error) {
            console.error("İşlem başarısız:", error);
            alert("Durum değiştirilemedi!");
        }
    };

    const handleDelete = async (taskId) => {
        if (window.confirm("Bu görevi silmek istediğinize emin misiniz?")) {
            try {
                await api.delete(`/tasks/${taskId}`);
                setTasks(tasks.filter(task => task.id !== taskId));
            } catch (error) {
                console.error("Silme hatası:", error);
                alert("Görev silinemedi!");
            }
        }
    };

    // Düzenleme Modalı Aç
    const handleEdit = (task) => {
        setEditingTask(task);
        setIsCreateModalOpen(true);
    };

    // Detay Modalı Aç (YENİ)
    const handleViewDetail = (task) => {
        setSelectedTask(task);
        setIsDetailModalOpen(true);
    };

    const handleCreateModalClose = () => {
        setIsCreateModalOpen(false);
        setEditingTask(null);
    };

    return (
        <Layout>
            {/* İstatistikler */}
            <div className="grid grid-cols-1 md:grid-cols-4 gap-6 mb-8">
                <div className="bg-white p-6 rounded-lg shadow-sm border-l-4 border-teal-500">
                    <h3 className="text-gray-600 text-sm font-medium uppercase">Toplam Görev</h3>
                    <p className="text-3xl font-bold text-gray-800 mt-2">{totalTasks}</p>
                </div>
                <div className="bg-white p-6 rounded-lg shadow-sm border-l-4 border-orange-500">
                    <h3 className="text-gray-600 text-sm font-medium uppercase">Bekleyen</h3>
                    <p className="text-3xl font-bold text-gray-800 mt-2">{pendingTasks}</p>
                </div>
                <div className="bg-white p-6 rounded-lg shadow-sm border-l-4 border-blue-500">
                    <h3 className="text-gray-600 text-sm font-medium uppercase">Devam Eden</h3>
                    <p className="text-3xl font-bold text-gray-800 mt-2">{inProgressTasks}</p>
                </div>
                <div className="bg-white p-6 rounded-lg shadow-sm border-l-4 border-green-500">
                    <h3 className="text-gray-600 text-sm font-medium uppercase">Tamamlanan</h3>
                    <p className="text-3xl font-bold text-gray-800 mt-2">{completedTasks}</p>
                </div>
            </div>

            {/* Liste */}
            <div className="bg-white rounded-lg shadow-sm overflow-hidden">
                <div className="px-6 py-4 border-b border-gray-100 flex justify-between items-center">
                    <h2 className="font-bold text-gray-800">Görevlerim</h2>
                    <button
                        onClick={() => setIsCreateModalOpen(true)}
                        className="flex items-center gap-2 bg-teal-600 text-white px-4 py-2 rounded-lg text-sm hover:bg-teal-700 transition-colors"
                    >
                        <FaPlus /> Yeni Görev
                    </button>
                </div>

                <div className="p-6 grid grid-cols-1 md:grid-cols-3 gap-4">
                    {loading ? (
                        <p>Yükleniyor...</p>
                    ) : tasks.length === 0 ? (
                        <p className="text-gray-500">Henüz görev yok.</p>
                    ) : (
                        tasks.map((task) => (
                            <div key={task.id} className={`bg-white border rounded-lg p-4 hover:shadow-md transition-shadow relative flex flex-col ${task.status === 'DONE' ? 'opacity-75 bg-gray-50' : ''}`}>
                                
                                {/* Üst Bilgiler */}
                                <div className="flex justify-between items-start mb-2">
                                    <span className={`text-xs font-bold px-2 py-1 rounded ${
                                        task.priority === 'HIGH' ? 'bg-red-100 text-red-600' : 
                                        task.priority === 'MEDIUM' ? 'bg-yellow-100 text-yellow-600' : 
                                        'bg-green-100 text-green-600'}`}>
                                        {task.priority === 'HIGH' ? 'Yüksek' : task.priority === 'MEDIUM' ? 'Orta' : 'Düşük'}
                                    </span>
                                    <span className={`text-[10px] font-bold px-2 py-0.5 rounded border ${
                                        task.status === 'IN_PROGRESS' ? 'border-blue-500 text-blue-600' : 
                                        task.status === 'DONE' ? 'border-green-500 text-green-600' : 
                                        'border-gray-300 text-gray-500'}`}>
                                        {task.status === 'IN_PROGRESS' ? 'SÜRÜYOR' : task.status === 'DONE' ? 'BİTTİ' : 'YAPILACAK'}
                                    </span>
                                </div>

                                <h3 className="font-bold text-gray-800 mb-1">{task.title}</h3>
                                <p className="text-sm text-gray-500 mb-4 line-clamp-2">{task.description}</p>
                                
                                <div className="mt-auto mb-10 flex items-center gap-2 text-xs text-gray-500">
                                    <FaCalendarAlt />
                                    <span>Son Tarih: <strong>{formatDate(task.dueDate)}</strong></span>
                                </div>

                                {/* Alt Butonlar */}
                                <div className="absolute bottom-4 right-4 flex gap-2 items-center">
                                    
                                    {/* DETAY (GÖZ) BUTONU */}
                                    <button onClick={() => handleViewDetail(task)} className="text-gray-400 hover:text-teal-600 p-1 transition" title="Detaylar ve Yorumlar">
                                        <FaEye size={14} />
                                    </button>

                                    <button onClick={() => handleEdit(task)} className="text-gray-400 hover:text-blue-600 p-1 transition" title="Düzenle">
                                        <FaEdit size={14} />
                                    </button>
                                    <button onClick={() => handleDelete(task.id)} className="text-gray-400 hover:text-red-600 p-1 transition" title="Sil">
                                        <FaTrash size={14} />
                                    </button>

                                    {task.status !== 'DONE' && (
                                        <>
                                            {task.status !== 'IN_PROGRESS' && (
                                                <button onClick={() => handleTaskAction(task.id, 'start')} className="flex items-center gap-1 bg-blue-600 text-white px-3 py-1.5 rounded text-xs hover:bg-blue-700 transition ml-2">
                                                    <FaPlay size={10} /> Başla
                                                </button>
                                            )}
                                            {task.status === 'IN_PROGRESS' && (
                                                <button onClick={() => handleTaskAction(task.id, 'stop')} className="flex items-center gap-1 bg-green-600 text-white px-3 py-1.5 rounded text-xs hover:bg-green-700 transition ml-2">
                                                    <FaCheckCircle size={12} /> Bitir
                                                </button>
                                            )}
                                        </>
                                    )}
                                </div>
                            </div>
                        ))
                    )}
                </div>
            </div>

            {/* Görev Oluşturma/Düzenleme Modalı */}
            <CreateTaskModal
                isOpen={isCreateModalOpen}
                onClose={handleCreateModalClose}
                onSuccess={fetchTasks}
                taskToEdit={editingTask}
            />

            {/* Görev Detay Modalı (YENİ) */}
            <TaskDetailModal
                isOpen={isDetailModalOpen}
                onClose={() => setIsDetailModalOpen(false)}
                task={selectedTask}
            />

        </Layout>
    );
};

export default Dashboard;