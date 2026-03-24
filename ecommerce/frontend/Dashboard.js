import { useEffect, useState } from "react";
import API from "./api";

export default function Dashboard() {
  const [products, setProducts] = useState([]);
  const [name, setName] = useState("");
  const [price, setPrice] = useState("");

  const load = () => {
    API.get("/products").then(res => setProducts(res.data));
  };

  const add = async () => {
    await API.post("/products", { name, price });
    load();
  };

  useEffect(load, []);

  return (
    <div>
      <h2>Products</h2>

      <input placeholder="name" onChange={e=>setName(e.target.value)} />
      <input placeholder="price" onChange={e=>setPrice(e.target.value)} />
      <button onClick={add}>Add</button>

      {products.map(p => (
        <div key={p.id}>
          {p.name} - ₹{p.price}
        </div>
      ))}
    </div>
  );
}