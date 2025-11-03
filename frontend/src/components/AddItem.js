import React, {useState} from 'react';
import api from '../api';


export default function AddItem(){
const [form, setForm] = useState({name:'', category:'', description:'', recycleInstructions:''});
const [status, setStatus] = useState('');


const handle = e => setForm({...form, [e.target.name]: e.target.value});


const submit = async (e) =>{
e.preventDefault();
try{
await api.post('/items', form);
setStatus('Saved!');
setForm({name:'', category:'', description:'', recycleInstructions:''});
}catch(err){
setStatus('Error saving');
}
}


return (
<section className="add-item">
<h2>Add E-Waste Item</h2>
<form onSubmit={submit}>
<input name="name" value={form.name} onChange={handle} placeholder="Name" required />
<input name="category" value={form.category} onChange={handle} placeholder="Category (battery, mobile, pcb)" required />
<textarea name="description" value={form.description} onChange={handle} placeholder="Short description" />
<textarea name="recycleInstructions" value={form.recycleInstructions} onChange={handle} placeholder="Recycling/Handling instructions" />
<button type="submit">Save</button>
</form>
<div className="status">{status}</div>
</section>
);
}