import React,{useState} from 'react';
export default function Register({onRegister,onBack}){const [form,setForm]=useState({name:'',email:'',address:'',password:''});
 const change=e=>setForm({...form,[e.target.name]:e.target.value});
 return <section className="auth card"><h1>Register</h1>{['name','email','address','password'].map(k=><label key={k}>{k}<input name={k} type={k==='password'?'password':k==='email'?'email':'text'} value={form[k]} onChange={change}/></label>)}
 <small>Name 20–60 characters. Password 8–16 characters, uppercase and special character required.</small>
 <button onClick={()=>onRegister(form)}>Create account</button><button className="secondary" onClick={onBack}>Back</button></section>;}
