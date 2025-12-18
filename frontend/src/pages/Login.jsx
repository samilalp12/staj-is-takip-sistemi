import React, { useState } from 'react';
import api from '../api/axiosConfig';
import { useNavigate } from 'react-router-dom';

const Login = () => {
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [error, setError] = useState('');
    const navigate = useNavigate();

    const handleLogin = async (e) => {
        e.preventDefault();
        try {
            // Backend'e istek at
            const response = await api.post('/auth/login', { email, password });
            
            // Gelen token'ı kaydet
            localStorage.setItem('token', response.data.token);
            
            // Dashboard'a yönlendir
            navigate('/dashboard');
        } catch (err) {
            setError('Giriş başarısız! Email veya şifre hatalı.');
            console.error(err);
        }
    };

    return (
        <div style={styles.container}>
            <div style={styles.card}>
                <h2>Giriş Yap</h2>
                {error && <p style={{ color: 'red' }}>{error}</p>}
                <form onSubmit={handleLogin}>
                    <div style={styles.inputGroup}>
                        <label>Email:</label>
                        <input 
                            type="email" 
                            value={email} 
                            onChange={(e) => setEmail(e.target.value)} 
                            style={styles.input}
                            required
                        />
                    </div>
                    <div style={styles.inputGroup}>
                        <label>Şifre:</label>
                        <input 
                            type="password" 
                            value={password} 
                            onChange={(e) => setPassword(e.target.value)} 
                            style={styles.input}
                            required
                        />
                    </div>
                    <button type="submit" style={styles.button}>Giriş Yap</button>
                </form>
            </div>
        </div>
    );
};

// Basit CSS stilleri (App.css boş olduğu için buraya yazdık)
const styles = {
    container: { display: 'flex', justifyContent: 'center', alignItems: 'center', height: '100vh', backgroundColor: '#f0f2f5' },
    card: { padding: '30px', borderRadius: '10px', backgroundColor: 'white', boxShadow: '0 4px 8px rgba(0,0,0,0.1)', width: '300px' },
    inputGroup: { marginBottom: '15px' },
    input: { width: '100%', padding: '10px', borderRadius: '5px', border: '1px solid #ccc', boxSizing: 'border-box' },
    button: { width: '100%', padding: '10px', backgroundColor: '#007bff', color: 'white', border: 'none', borderRadius: '5px', cursor: 'pointer' }
};

export default Login;