import CryptoJS from "crypto-js";

const CLAVE = CryptoJS.enc.Utf8.parse('Clave2026SecretaAES256Bits32Char'),
    IV = CryptoJS.enc.Utf8.parse('IVectorAES123456');

const cifrarAES = (texto = '') => {
    return CryptoJS.AES.encrypt(texto, CLAVE, {
        iv: IV,
        mode: CryptoJS.mode.CBC,
        padding: CryptoJS.pad.Pkcs7
    });
};

export { cifrarAES };