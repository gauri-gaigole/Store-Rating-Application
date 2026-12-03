import React from 'react';
export default function StoreList({stores,onRate}){return <div className="grid">{stores.map(s=><article className="card" key={s.id}>
 <h3>{s.name}</h3><p>{s.address}</p><p>Overall rating: <b>{s.average_rating}</b></p><p>Your rating: <b>{s.my_rating??'Not rated'}</b></p>
 <select id={'rate-'+s.id} defaultValue={s.my_rating||5}>{[1,2,3,4,5].map(n=><option key={n}>{n}</option>)}</select>
 <button onClick={()=>onRate(s.id,document.getElementById('rate-'+s.id).value)}>Submit / Update rating</button>
 </article>)}</div>;}
