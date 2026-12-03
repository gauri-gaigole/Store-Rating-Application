const BASE='http://localhost:8080/api';
async function call(path,options={}) {
 const response=await fetch(BASE+path,{credentials:'include',headers:{'Content-Type':'application/json'},...options});
 const data=await response.json().catch(()=>({}));
 if(!response.ok)throw new Error(data.error||'Request failed');
 return data;
}
export const api={
 login:data=>call('/auth/login',{method:'POST',body:JSON.stringify(data)}),
 register:data=>call('/auth/register',{method:'POST',body:JSON.stringify(data)}),
 me:()=>call('/auth/me'),
 logout:()=>call('/auth/logout',{method:'POST'}),
 stores:q=>call('/stores?search='+encodeURIComponent(q||'')),
 rate:(id,rating)=>call(`/stores/${id}/rating`,{method:'POST',body:JSON.stringify({rating:Number(rating)})}),
 adminDashboard:()=>call('/admin/dashboard'),
 adminUsers:q=>call('/admin/users?search='+encodeURIComponent(q||'')),
 addUser:data=>call('/admin/users',{method:'POST',body:JSON.stringify(data)}),
 addStore:data=>call('/admin/stores',{method:'POST',body:JSON.stringify(data)}),
 ownerDashboard:()=>call('/owner/dashboard')
};
