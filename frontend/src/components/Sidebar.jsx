import React from 'react';
import { FaHome, FaTasks, FaUsers, FaCog, FaSignOutAlt, FaUserTie } from 'react-icons/fa';
import { useNavigate, Link } from 'react-router-dom'; // 'Link' import edildi

const Sidebar = () => {
    const navigate = useNavigate();

    const handleLogout = () => {
        localStorage.removeItem('token');
        navigate('/login');
    };

    return (
        <div className="h-screen w-64 bg-[#1e293b] text-white flex flex-col fixed left-0 top-0">
            {/* Logo Alanı */}
            <div className="h-16 flex items-center justify-center border-b border-gray-700 bg-[#0f172a]">
                <h1 className="text-2xl font-bold text-teal-400 tracking-wider">WorkPanel</h1>
            </div>

            {/* Menü Linkleri */}
            <div className="flex-1 py-6">
                <ul className="space-y-1">

                    {/* 1. ANA SAYFA (Dashboard) */}
                    <Link to="/dashboard">
                        <li className="px-6 py-3 hover:bg-gray-700 cursor-pointer flex items-center gap-3 transition-colors border-l-4 border-transparent hover:border-teal-400">
                            <FaHome size={20} /> <span className="font-medium">Ana Sayfa</span>
                        </li>
                    </Link>

                    {/* 2. 🔥 YENİ EKLENEN: TÜM İŞLER (Admin Paneli) */}
                    <Link to="/all-tasks">
                        <li className="px-6 py-3 hover:bg-gray-700 cursor-pointer flex items-center gap-3 transition-colors border-l-4 border-transparent hover:border-purple-400">
                            <FaUserTie size={20} className="text-purple-400" /> <span className="font-medium">Tüm İşler</span>
                        </li>
                    </Link>

                    {/* Diğerleri (Şimdilik boş kalabilir veya dashboard'a yönlendirebilirsin) */}
                    <li className="px-6 py-3 hover:bg-gray-700 cursor-pointer flex items-center gap-3 transition-colors border-l-4 border-transparent hover:border-teal-400">
                        <FaTasks size={20} /> <span className="font-medium">Görevler</span>
                    </li>
                    <li className="px-6 py-3 hover:bg-gray-700 cursor-pointer flex items-center gap-3 transition-colors border-l-4 border-transparent hover:border-teal-400">
                        <FaUsers size={20} /> <span className="font-medium">Personel</span>
                    </li>

                    {/*Yeni ayarlar butonu */}
                    <Link to="/profile">
                        <li className="px-6 py-3 hover:bg-gray-700 cursor-pointer flex items-center gap-3 transition-colors border-l-4 border-transparent hover:border-teal-400">
                            <FaCog size={20} /> <span className="font-medium">Ayarlar (Profil)</span>
                        </li>
                    </Link>
                </ul>
            </div>

            {/* Çıkış Yap Butonu */}
            <div className="p-4 border-t border-gray-700 bg-[#0f172a]">
                <button
                    onClick={handleLogout}
                    className="flex items-center justify-center gap-2 w-full bg-red-600 hover:bg-red-700 text-white py-2 rounded transition-colors"
                >
                    <FaSignOutAlt /> Çıkış Yap
                </button>
            </div>
        </div>
    );
};

export default Sidebar;