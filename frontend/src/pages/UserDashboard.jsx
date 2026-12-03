import React,{useEffect,useState} from 'react';
import {api} from '../services/api';
import StoreList from '../components/StoreList';
export default function UserDashboard(){const [stores,setStores]=useState([]);const [search,setSearch]=useState('');const [msg,setMsg]=useState('');
 const load=()=>api.stores(search).then(setStores).catch(e=>setMsg(e.message));
 useEffect(()=>{load();},[search]);
 const rate=async(id,value)=>{try{await api.rate(id,value);setMsg('Rating saved');load();}catch(e){setMsg(e.message);}};
 return <main><h1>Stores</h1><input placeholder="Search by name or address" value={search} onChange={e=>setSearch(e.target.value)}/><p>{msg}</p><StoreList stores={stores} onRate={rate}/></main>;}
