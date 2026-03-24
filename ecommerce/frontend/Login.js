import { useState } from "react";
import API from "./api";

export default function Login({ setPage }) {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");

  const login = async () => {
    const res = await API.post("/auth/login", { username, password });
    localStorage.setItem("token", res.data);
    setPage("dashboard");
  };

  return (
    <div>
      <h2>Login</h2>
      <input onChange={e=>setUsername(e.target.value)} placeholder="username"/>
      <input type="password" onChange={e=>setPassword(e.target.value)}/>
      <button onClick={login}>Login</button>
    </div>
  );
}