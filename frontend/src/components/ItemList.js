import React, {useEffect, useState} from 'react';
import api from '../api';


export default function ItemList(){
const [items, setItems] = useState([]);


const load = async ()=>{
const res = await api.get('/items');
setItems(res.data);
}


useEffect(()=>{ load(); }, []);


const remove = async (id)=>{
await api.delete(`/items/${id}`);
setItems(items.filter(i=>i.id !== id));
}


return (
<section className="list">
<h2>Registered Items & Recycling Tips</h2>
{items.length === 0 ? <p>No items yet.</p> : (
<ul>
{items.map(it=> (
<li key={it.id}>
<strong>{it.name}</strong> <em>({it.category})</em>
<p>{it.description}</p>
<details>
<summary>Recycling instructions</summary>
<p>{it.recycleInstructions}</p>
</details>
<button onClick={()=>remove(it.id)}>Delete</button>
</li>
))}
</ul>
)}
</section>
);
}