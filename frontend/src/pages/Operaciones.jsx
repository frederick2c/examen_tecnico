import { useState } from 'react';
import { cifrarAES } from '../utils/crypto';
import { HTTPClient } from '../utils/axiosClient';

const camposVacios = {
    operacion: '',
    importe: '',
    cliente: '',
    secreto: ''
};

const Operaciones = () => {
    const [form, setForm] = useState(camposVacios),
        [notificacion, setNotificacion] = useState(null),
        [cargando, setCargando] = useState(false);

    /**
     * @param {Event} event 
     */
    const handleChange = (event) => {
        const { name, value } = event.target;
        setForm(prev => ({ ...prev, [name]: value }));
    };

    /**
     * @param {SubmitEvent} event 
     */
    const handleSubmit = async (event) => {
        event.preventDefault();
        setCargando(true);
        setNotificacion(null);
        try {
            const payload = {
                operacion: form.operacion,
                importe: form.importe,
                cliente: form.cliente,
                secreto: cifrarAES(form.secreto).toString()
            }
            let data = null;
            if (payload.operacion.toLowerCase() !== 'cancelada') {
                data = await HTTPClient.post('/api/cliente/transacciones', payload);   
            } else {
                const cancelPayload = {
                    id: notificacion?.datos?.data?.id,
                    referencia: notificacion?.datos?.data?.referencia,
                    operacion: form.operacion
                };
                data = await HTTPClient.patch('/api/cliente/transacciones', cancelPayload);   
            }
            setNotificacion({ tipo: 'exito', datos: data });
            setForm(camposVacios);
        } catch (error) {
            console.log(error);
            const datos = error.response?.data ?? { error: 'Error al procesar la transacción' };
            setNotificacion({ tipo: 'error', datos });
        } finally {
            setCargando(false);
        }
    };

    const estilos = {
        fondo: {
            display: 'flex',
            justifyContent: 'center',
            padding: '2rem',
            background: '#f0f2f5',
            minHeight: '100vh'
        },
        tarjeta: {
            background: '#fff',
            padding: '2rem',
            borderRadius: '8px',
            boxShadow: '0 2px 12px rgba(0,0,0,0.12)',
            width: '420px',
            alignSelf: 'flex-start'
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
        grupo: {
            display: 'flex',
            flexDirection: 'column',
            gap: '0.25rem'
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
            fontSize: '1rem'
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
        notificacion: {
            marginTop: '1.5rem',
            padding: '1rem',
            border: '2px solid',
            borderRadius: '6px',
            background: '#fafafa'
        },
        pre: {
            margin: '0.5rem 0 0',
            fontSize: '0.85rem',
            whiteSpace: 'pre-wrap',
            wordBreak: 'break-all'
        }
    }

    return (
        <div style={estilos.fondo}>
            <div style={estilos.tarjeta}>
                <h2 style={estilos.titulo}>Registrar Operación</h2>
                <form onSubmit={handleSubmit} style={estilos.formulario}>
                    {[
                        { name: 'operacion', placeholder: 'venta', label: 'Operación' },
                        { name: 'importe', placeholder: '100.00', label: 'Importe' },
                        { name: 'cliente', placeholder: 'Angel', label: 'Cliente' },
                        { name: 'secreto', placeholder: 'Texto a cifrar...', label: 'Secreto' },
                    ].map(({ name, placeholder, label }) => (
                        <div key={name} style={estilos.grupo}>
                            <label style={estilos.etiqueta}>{label}</label>
                            <input
                                style={estilos.campo}
                                name={name}
                                value={form[name]}
                                onChange={handleChange}
                                placeholder={placeholder}
                                required
                            />
                        </div>
                    ))}
                    <button
                        style={{ ...estilos.boton, opacity: cargando ? 0.7 : 1 }}
                        type="submit"
                        disabled={cargando}
                    >
                        {cargando ? 'Enviando...' : 'Registrar'}
                    </button>
                </form>

                {notificacion && (
                    <div style={{
                        ...estilos.notificacion,
                        borderColor: notificacion.tipo === 'exito' ? '#52c41a' : '#ff4d4f'
                    }}>
                        <strong>{notificacion.tipo === 'exito' ? 'Transacción registrada' : 'Error'}</strong>
                        <pre style={estilos.pre}>{JSON.stringify(notificacion.datos, null, 2)}</pre>
                    </div>
                )}
            </div>
        </div>
    )
}

export default Operaciones;