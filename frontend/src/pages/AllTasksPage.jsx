import React, { useEffect, useState } from 'react';
import api from '../api/axiosConfig';
import Layout from '../components/Layout';
import { FaUserTie, FaSyncAlt } from 'react-icons/fa';

const AllTasksPage = () => {
    const [tasks, setTasks] = useState([]);
    const [loading, setLoading] = useState(true);

    const fetchAllTasks = async () => {
        setLoading(true);
        try {
            // DİKKAT: Burası '/tasks/my-tasks' değil, düz '/tasks' (Tümünü getirir)
            const response = await api.get('/tasks');
            setTasks(response.data);
        } catch (err) {
            console.error("Görevler çekilemedi:", err);
            alert("Yetkiniz yok veya sunucu hatası!");
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchAllTasks();
    }, []);

    return (
        <Layout>
            <div className="flex justify-between items-center mb-6">
                <h1 className="text-2xl font-bold text-gray-800 flex items-center gap-2">
                    <FaUserTie className="text-purple-600" /> 
                    Tüm Şirket Görevleri (Admin)
                </h1>
                <button onClick={fetchAllTasks} className="bg-gray-200 p-2 rounded-full hover:bg-gray-300 transition">
                    <FaSyncAlt />
                </button>
            </div>

            {/* Görev Listesi */}
            <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
                {loading ? (
                    <p>Yükleniyor...</p>
                ) : tasks.length === 0 ? (
                    <p>Sistemde hiç görev yok.</p>
                ) : (
                    tasks.map((task) => (
                        <div key={task.id} className="bg-white border border-gray-200 rounded-lg p-4 shadow-sm relative">
                            {/* Üst Kısım: Kimin Görevi? */}
                            <div className="flex items-center gap-2 mb-3 bg-purple-50 p-2 rounded text-purple-800 text-xs font-bold">
                                <FaUserTie />
                                <span>
                                    {task.assignee ? 
                                        `${task.assignee.firstName} ${task.assignee.lastName}` : 
                                        "Atanmamış"}
                                </span>
                            </div>

                            <div className="flex justify-between items-start mb-2">
                                <span className={`text-xs font-bold px-2 py-1 rounded ${
                                    task.priority === 'HIGH' ? 'bg-red-100 text-red-600' :
                                    task.priority === 'MEDIUM' ? 'bg-yellow-100 text-yellow-600' :
                                    'bg-green-100 text-green-600'
                                }`}>
                                    {task.priority}
                                </span>
                                <span className="text-[10px] border px-2 py-0.5 rounded text-gray-500">
                                    {task.status}
                                </span>
                            </div>

                            <h3 className="font-bold text-gray-800 mb-1">{task.title}</h3>
                            <p className="text-sm text-gray-500 line-clamp-2">{task.description}</p>
                            
                            <div className="mt-4 text-xs text-gray-400 text-right">
                                Proje: {task.project ? task.project.name : 'Genel'}
                            </div>
                        </div>
                    ))
                )}
            </div>
        </Layout>
    );
};

export default AllTasksPage;