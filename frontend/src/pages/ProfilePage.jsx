import React, { useEffect, useState } from 'react';
import api from '../api/axiosConfig';
import Layout from '../components/Layout';
import { FaUserCircle, FaEnvelope, FaIdBadge, FaBriefcase } from 'react-icons/fa';

const ProfilePage = () => {
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const fetchProfile = async () => {
            try {
                const response = await api.get('/employees/me');
                setUser(response.data);
            } catch (error) {
                console.error("Profil yüklenemedi:", error);
            } finally {
                setLoading(false);
            }
        };
        fetchProfile();
    }, []);

    if (loading) return <Layout><p className="p-8">Yükleniyor...</p></Layout>;

    return (
        <Layout>
            <div className="max-w-2xl mx-auto bg-white rounded-xl shadow-lg overflow-hidden mt-10">
                {/* Üst Renkli Alan */}
                <div className="h-32 bg-gradient-to-r from-teal-500 to-blue-600"></div>

                {/* Profil Resmi ve Başlık */}
                <div className="px-8 pb-8">
                    <div className="relative flex justify-between items-end -mt-12 mb-6">
                        <div className="bg-white p-2 rounded-full shadow-md">
                            <div className="h-24 w-24 bg-gray-200 rounded-full flex items-center justify-center text-gray-400 text-5xl">
                                <FaUserCircle />
                            </div>
                        </div>
                        <div className="mb-2">
                            <span className="bg-blue-100 text-blue-800 text-xs font-bold px-3 py-1 rounded-full uppercase tracking-wide">
                                {user?.role || 'Personel'}
                            </span>
                        </div>
                    </div>

                    <h1 className="text-3xl font-bold text-gray-800">{user?.firstName} {user?.lastName}</h1>
                    <p className="text-gray-500 font-medium">Yazılım Ekibi</p>

                    {/* Detaylar */}
                    <div className="mt-8 grid grid-cols-1 md:grid-cols-2 gap-6">
                        <div className="flex items-center gap-4 p-4 bg-gray-50 rounded-lg border border-gray-100">
                            <div className="bg-white p-3 rounded-full text-teal-500 shadow-sm">
                                <FaEnvelope />
                            </div>
                            <div>
                                <p className="text-xs text-gray-400 uppercase font-bold">E-Posta</p>
                                <p className="text-gray-700 font-medium">{user?.email}</p>
                            </div>
                        </div>

                        <div className="flex items-center gap-4 p-4 bg-gray-50 rounded-lg border border-gray-100">
                            <div className="bg-white p-3 rounded-full text-purple-500 shadow-sm">
                                <FaBriefcase />
                            </div>
                            <div>
                                <p className="text-xs text-gray-400 uppercase font-bold">Departman</p>
                                <p className="text-gray-700 font-medium">IT / Yazılım</p>
                            </div>
                        </div>

                        <div className="flex items-center gap-4 p-4 bg-gray-50 rounded-lg border border-gray-100">
                            <div className="bg-white p-3 rounded-full text-orange-500 shadow-sm">
                                <FaIdBadge />
                            </div>
                            <div>
                                <p className="text-xs text-gray-400 uppercase font-bold">Kullanıcı ID</p>
                                <p className="text-gray-700 font-medium">#{user?.id}</p>
                            </div>
                        </div>
                    </div>
                    
                    {/* Alt Bilgi */}
                    <div className="mt-8 pt-6 border-t border-gray-100 text-center text-gray-400 text-sm">
                        Hesap oluşturulma tarihi: {new Date(user?.createdAt || Date.now()).toLocaleDateString('tr-TR')}
                    </div>
                </div>
            </div>
        </Layout>
    );
};

export default ProfilePage;