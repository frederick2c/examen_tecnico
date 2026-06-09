import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom';
import Login from './pages/Login';
import Operaciones from './pages/Operaciones';

const App = () => {
  return (
    <BrowserRouter>
      <Routes>
        <Route path='/' element={<Navigate to="/login" replace />} />
        <Route path='/login' element={<Login />} />
        <Route path='/operaciones' element={<Operaciones />} />
      </Routes>
    </BrowserRouter>
  )
};

export default App
