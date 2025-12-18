import React, { useEffect, useState } from 'react';
import api from '../api/axiosConfig';
import { FaPaperPlane, FaUserCircle, FaClock } from 'react-icons/fa';

const TaskDetailModal = ({ isOpen, onClose, task }) => {
    const [comments, setComments] = useState([]);
    const [newComment, setNewComment] = useState("");
    const [loading, setLoading] = useState(false);

    // Modal açıldığında veya görev değiştiğinde yorumları çek
    useEffect(() => {
        if (isOpen && task) {
            fetchComments();
        }
    }, [isOpen, task]);

    const fetchComments = async () => {
        try {
            const response = await api.get(`/comments/task/${task.id}`);
            setComments(response.data);
        } catch (error) {
            console.error("Yorumlar çekilemedi:", error);
        }
    };

    const handleSendComment = async (e) => {
        e.preventDefault();
        if (!newComment.trim()) return;

        setLoading(true);
        try {
            // Backend'e gönder
            await api.post('/comments', {
                taskId: task.id,
                content: newComment
            });
            // Yorum kutusunu temizle ve listeyi yenile
            setNewComment("");
            fetchComments();
        } catch (error) {
            console.error("Yorum atılamadı:", error);
            alert("Yorum gönderilemedi.");
        } finally {
            setLoading(false);
        }
    };

    // Tarih formatlayıcı
    const formatDate = (dateString) => {
        if (!dateString) return '';
        const date = new Date(dateString);
        return new Intl.DateTimeFormat('tr-TR', {
            day: 'numeric',
            month: 'short',
            hour: '2-digit',
            minute: '2-digit'
        }).format(date);
    };

    if (!isOpen || !task) return null;

    return (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex justify-center items-center z-50">
            <div className="bg-white rounded-lg shadow-xl w-[600px] max-w-full mx-4 h-[80vh] flex flex-col">
                
                {/* --- HEADER --- */}
                <div className="px-6 py-4 border-b flex justify-between items-center bg-gray-50 rounded-t-lg">
                    <div>
                        <span className={`text-xs font-bold px-2 py-1 rounded ${
                            task.priority === 'HIGH' ? 'bg-red-100 text-red-600' :
                            task.priority === 'MEDIUM' ? 'bg-yellow-100 text-yellow-600' :
                            'bg-green-100 text-green-600'
                        }`}>
                            {task.priority === 'HIGH' ? 'Yüksek' : task.priority === 'MEDIUM' ? 'Orta' : 'Düşük'}
                        </span>
                        <h2 className="text-xl font-bold text-gray-800 mt-1">{task.title}</h2>
                    </div>
                    <button onClick={onClose} className="text-gray-400 hover:text-gray-600 text-2xl font-bold">
                        &times;
                    </button>
                </div>

                {/* --- BODY (Scrollable) --- */}
                <div className="flex-1 overflow-y-auto p-6">
                    {/* Açıklama */}
                    <div className="mb-6">
                        <h3 className="text-sm font-bold text-gray-500 uppercase mb-2">Açıklama</h3>
                        <p className="text-gray-700 bg-gray-50 p-3 rounded border text-sm leading-relaxed">
                            {task.description}
                        </p>
                    </div>

                    {/* Yorumlar Listesi */}
                    <div>
                        <h3 className="text-sm font-bold text-gray-500 uppercase mb-4 flex items-center gap-2">
                            Yorumlar <span className="bg-gray-200 text-gray-600 px-2 py-0.5 rounded-full text-xs">{comments.length}</span>
                        </h3>

                        {comments.length === 0 ? (
                            <p className="text-gray-400 text-sm text-center italic py-4">Henüz yorum yapılmamış.</p>
                        ) : (
                            <div className="space-y-4">
                                {comments.map((comment) => (
                                    <div key={comment.id} className="flex gap-3">
                                        <div className="mt-1 text-gray-400">
                                            <FaUserCircle size={24} />
                                        </div>
                                        <div className="bg-blue-50 p-3 rounded-lg rounded-tl-none flex-1">
                                            <div className="flex justify-between items-center mb-1">
                                                <span className="font-bold text-xs text-blue-800">
                                                    {comment.employee ? (comment.employee.firstName + " " + comment.employee.lastName) : "Kullanıcı"}
                                                </span>
                                                <span className="text-[10px] text-gray-500 flex items-center gap-1">
                                                    <FaClock size={10} /> {formatDate(comment.createdAt || comment.created_at)}
                                                </span>
                                            </div>
                                            <p className="text-sm text-gray-700">{comment.content}</p>
                                        </div>
                                    </div>
                                ))}
                            </div>
                        )}
                    </div>
                </div>

                {/* --- FOOTER (Yorum Yazma) --- */}
                <div className="p-4 border-t bg-gray-50 rounded-b-lg">
                    <form onSubmit={handleSendComment} className="flex gap-2">
                        <input
                            type="text"
                            value={newComment}
                            onChange={(e) => setNewComment(e.target.value)}
                            placeholder="Bir yorum yaz..."
                            className="flex-1 px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-blue-500 text-sm"
                        />
                        <button 
                            type="submit" 
                            disabled={loading || !newComment.trim()}
                            className="bg-blue-600 text-white px-4 py-2 rounded-lg hover:bg-blue-700 disabled:opacity-50 transition flex items-center gap-2"
                        >
                            <FaPaperPlane /> 
                        </button>
                    </form>
                </div>
            </div>
        </div>
    );
};

export default TaskDetailModal;