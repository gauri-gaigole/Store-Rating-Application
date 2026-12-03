import React,{useEffect,useState} from 'react';
import {api} from './services/api';
import Login from './pages/Login';
import Register from './pages/Register';
import UserDashboard from './pages/UserDashboard';
import AdminDashboard from './pages/AdminDashboard';
import OwnerDashboard from './pages/OwnerDashboard';
import Navbar from './components/Navbar';
export default function App(){const [user,setUser]=useState(null);const [register,setRegister]=useState(false);const [message,setMessage]=useState('');
 useEffect(()=>{api.me().catch(()=>{});},[]);
 const login=async data=>{try{setUser(await api.login(data));setMessage('');}catch(e){setMessage(e.message);}};
 const logout=async()=>{await api.logout();setUser(null);};
 const signup=async data=>{try{await api.register(data);setRegister(false);setMessage('Registration complete. Please login.');}catch(e){setMessage(e.message);}};
 return <>{user?<><Navbar user={user} onLogout={logout}/>{user.role==='ADMIN'?<AdminDashboard/>:user.role==='OWNER'?<OwnerDashboard/>:<UserDashboard/>}</>:register?<Register onRegister={signup} onBack={()=>setRegister(false)}/>:<Login onLogin={login} onRegister={()=>setRegister(true)}/>}<p className="message">{message}</p></>;}
