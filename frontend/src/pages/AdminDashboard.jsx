import React,{useEffect,useState} from 'react';
import {api} from '../services/api';
export default function AdminDashboard(){const [stats,setStats]=useState({users:0,stores:0,ratings:0});const [users,setUsers]=useState([]);const [search,setSearch]=useState('');const [msg,setMsg]=useState('');
 const [u,setU]=useState({name:'',email:'',address:'',password:'',role:'USER'});const [st,setSt]=useState({name:'',email:'',address:'',ownerId:''});
 const load=async()=>{setStats(await api.adminDashboard());setUsers(await api.adminUsers(search));};
 useEffect(()=>{load().catch(e=>setMsg(e.message));},[search]);
 const update=(setter,form,e)=>setter({...form,[e.target.name]:e.target.value});
 const addUser=async e=>{e.preventDefault();try{await api.addUser(u);setMsg('User added');await load();}catch(x){setMsg(x.message);}};
 const addStore=async e=>{e.preventDefault();try{await api.addStore({...st,ownerId:st.ownerId?Number(st.ownerId):null});setMsg('Store added');await load();}catch(x){setMsg(x.message);}};
 return <main><h1>Administrator dashboard</h1><div className="stats">{Object.entries(stats).map(([k,v])=><div className="card" key={k}>{k}: <b>{v}</b></div>)}</div><p>{msg}</p>
 <section className="card"><h2>Add user</h2><form onSubmit={addUser}>{['name','email','address','password'].map(k=><input key={k} name={k} placeholder={k} type={k==='password'?'password':'text'} value={u[k]} onChange={e=>update(setU,u,e)}/>)}<select value={u.role} onChange={e=>setU({...u,role:e.target.value})}><option>USER</option><option>ADMIN</option><option>OWNER</option></select><button>Add user</button></form></section>
 <section className="card"><h2>Add store</h2><form onSubmit={addStore}>{['name','email','address','ownerId'].map(k=><input key={k} name={k} placeholder={k} value={st[k]} onChange={e=>update(setSt,st,e)}/>)}<button>Add store</button></form></section>
 <section className="card"><h2>Users</h2><input placeholder="Search users" value={search} onChange={e=>setSearch(e.target.value)}/><div className="scroll"><table><thead><tr><th>Name</th><th>Email</th><th>Address</th><th>Role</th></tr></thead><tbody>{users.map(x=><tr key={x.id}><td>{x.name}</td><td>{x.email}</td><td>{x.address}</td><td>{x.role}</td></tr>)}</tbody></table></div></section></main>;}
