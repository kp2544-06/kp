import React from 'react';
import './App.css';
import ItemList from './components/ItemList';
import AddItem from './components/AddItem';


function App() {
return (
<div className="App">
<header>
<h1>E‑Waste Management & Recycling Guide</h1>
<p>Learn how to recycle electronics safely and register e-waste items in your locality.</p>
</header>


<main>
<AddItem />
<ItemList />
</main>


<footer>
<small>Developed for demo — adapt before production.</small>
</footer>
</div>
);
}


export default App;