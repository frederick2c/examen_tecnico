import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { HTTPClient } from '../utils/axiosClient';

const Login = () => {
    const [usuario, setUsuario] = useState(''),
        [password, setPassword] = useState(''),
        [error, setError] = useState('');
    const navigate = useNavigate();
    const estilos = {
        fondo: {
            display: 'flex',
            justifyContent: 'center',
            alignItems: 'center',
            height: '100vh',
            background: '#f0f2f5'
        },
        tarjeta: {
            background: '#fff',
            padding: '2rem',
            borderRadius: '8px',
            boxShadow: '0 2px 12px rgba(0,0,0,0.12)',
            width: '360px'
        },
        titulo: {
            textAlign: 'center',
            marginBottom: '1.5rem',
            color: '#222'
        },
        formulario: {
            display: 'flex',
            flexDirection: 'column',
            gap: '0.75rem'
        },
        etiqueta: {
            fontWeight: '600',
            fontSize: '0.875rem',
            color: '#555'
        },
        campo: {
            padding: '0.6rem 0.75rem',
            border: '1px solid #d9d9d9',
            borderRadius: '4px',
            fontSize: '1rem',
            outline: 'none'
        },
        boton: {
            marginTop: '0.5rem',
            padding: '0.75rem',
            background: '#1677ff',
            color: '#fff',
            border: 'none',
            borderRadius: '4px',
            fontSize: '1rem',
            cursor: 'pointer'
        },
        error: {
            color: '#ff4d4f',
            fontSize: '0.85rem',
            margin: 0
        }
    }
    /**
     * @param {SubmitEvent} event 
     */
    const handleSubmit = async (event) => {
        event.preventDefault();
        setError('');
        try {
            await HTTPClient.post('/auth/login', {
                usuario,
                password
            });
            navigate('/operaciones');
        } catch {
            setError('Usuario o contrase\u00F1a incorrectos');
        }
    };

    return (
        <div style={estilos.fondo}>
            <div style={estilos.tarjeta}>
                <h2 style={estilos.titulo}>Iniciar Sesión</h2>
                <form onSubmit={handleSubmit} style={estilos.formulario}>
                    <label style={estilos.etiqueta}>Usuario</label>
                    <input
                        style={estilos.campo}
                        type="text"
                        value={usuario}
                        onChange={e => setUsuario(e.target.value)}
                        placeholder="admin"
                        required
                    />
                    <label style={estilos.etiqueta}>Contraseña</label>
                    <input
                        style={estilos.campo}
                        type="password"
                        value={password}
                        onChange={e => setPassword(e.target.value)}
                        placeholder="••••••••"
                        required
                    />
                    {error && <p style={estilos.error}>{error}</p>}
                    <button style={estilos.boton} type="submit">Entrar</button>
                </form>
            </div>
        </div>
    );
};

export default Login;