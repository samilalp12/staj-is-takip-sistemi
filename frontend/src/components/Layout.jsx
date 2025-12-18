import React from 'react';
import Sidebar from './Sidebar';

const Layout = ({ children }) => {
    return (
        <div className="flex min-h-screen bg-gray-100">
            {/* Sol Taraf: Sidebar */}
            <Sidebar />

            {/* Sağ Taraf: İçerik Alanı */}
            <div className="flex-1 ml-64 flex flex-col">
                
                {/* Üst Navbar */}
                <header className="h-16 bg-white shadow-sm flex items-center justify-between px-8 sticky top-0 z-10">
                    <div>
                        <h2 className="text-xl font-semibold text-gray-700">Panelim / <span className="text-sm font-normal text-gray-500">Ana Sayfa</span></h2>
                    </div>
                    <div className="flex items-center gap-4">
                        <div className="text-right">
                            <p className="text-sm font-bold text-gray-700">Şamil Alp</p>
                            <p className="text-xs text-gray-500">App Developer</p>
                        </div>
                        <div className="h-10 w-10 bg-teal-500 rounded-full flex items-center justify-center text-white font-bold">
                            SA
                        </div>
                    </div>
                </header>

                {/* Değişen Sayfa İçeriği */}
                <main className="p-8">
                    {children}
                </main>
            </div>
        </div>
    );
};

export default Layout;