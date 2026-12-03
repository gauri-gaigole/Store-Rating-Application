import React from 'react';
export default function Navbar({user,onLogout}){return <nav><b>Store Rating</b><span>{user.email} · {user.role}</span><button onClick={onLogout}>Logout</button></nav>;}
