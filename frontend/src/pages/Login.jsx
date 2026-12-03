import React,{useState} from 'react';
export default function Login({onLogin,onRegister}){const [email,setEmail]=useState('');const [password,setPassword]=useState('');
 return <section className="auth card"><h1>Login</h1><label>Email<input type="email" value={email} onChange={e=>setEmail(e.target.value)}/></label>
 <label>Password<input type="password" value={password} onChange={e=>setPassword(e.target.value)}/></label>
 <button onClick={()=>onLogin({email,password})}>Login</button><p>New user? <button className="link" onClick={onRegister}>Register</button></p>
 <small>Admin: admin@example.com / Admin@123</small></section>;}
