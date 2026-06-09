import axios from 'axios';

export const HTTPClient = axios.create({
    baseURL: 'http://localhost:8080',
    withCredentials: true
});