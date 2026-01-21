document.querySelector(".register-form").addEventListener("submit" , async(e)=>{
  e.preventDefault();
  
  const username = document.querySelector(".username").value;
  const email = document.querySelector(".email").value;
  const password = document.querySelector(".password").value;
  const message = document.querySelector(".message");


  const response = await fetch("http://localhost:8080/api/auth/register",{method : "POST", headers : {"Content-Type" :"application/json "},
  body : JSON.stringify({username,email,password})});

  const data = await response.json();
  message.textContent = data.message;
});