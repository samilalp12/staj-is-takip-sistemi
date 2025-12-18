import axios from 'axios';

// Backend'imizin ana adresi
const api = axios.create({
    baseURL: 'http://localhost:8080',
});

// Her isteğe otomatik Token ekleyen "Interceptor" (Araya giren ajan)
api.interceptors.request.use(
    (config) => {
        const token = localStorage.getItem('token'); // Tarayıcı hafızasından token'ı al
        if (token) {
            config.headers.Authorization = `Bearer ${token}`; // İsteğin başlığına ekle
        }
        return config;
    },
    (error) => {
        return Promise.reject(error);
    }
);

// Yanıt (Response) geldiğinde araya gir
api.interceptors.response.use(
    (response) => response, // Başarılıysa elleme, geçsin
    (error) => {
        // Eğer hata kodu 401 (Yetkisiz) veya 403 (Yasaklı) ise
        if (error.response && (error.response.status === 401 || error.response.status === 403)) {
            console.warn("Oturum süresi doldu, çıkış yapılıyor...");
            localStorage.removeItem('token'); // Token'ı sil
            window.location.href = '/login';  // Login sayfasına fırlat
        }
        return Promise.reject(error);
    }
);

export default api;