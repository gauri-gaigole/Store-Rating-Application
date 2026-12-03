import React,{useEffect,useState} from 'react';
import {api} from '../services/api';
export default function OwnerDashboard(){const [data,setData]=useState({stores:[],ratings:[]});const [msg,setMsg]=useState('');
 useEffect(()=>{api.ownerDashboard().then(setData).catch(e=>setMsg(e.message));},[]);
 return <main><h1>Store owner dashboard</h1><p>{msg}</p><section className="card"><h2>My stores</h2>{data.stores.map(s=><p key={s.id}>{s.name} — average rating: {s.average_rating}</p>)}</section>
 <section className="card"><h2>Ratings received</h2><div className="scroll"><table><thead><tr><th>Store</th><th>User</th><th>Email</th><th>Rating</th></tr></thead><tbody>{data.ratings.map((r,i)=><tr key={i}><td>{r.store_name}</td><td>{r.user_name}</td><td>{r.email}</td><td>{r.rating}</td></tr>)}</tbody></table></div></section></main>;}
