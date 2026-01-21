document.querySelector(".login-form").addEventListener("submit" , async (e)=>{
  e.preventDefault();

  const username = document.querySelector(".user").value;
  const password = document.querySelector(".password").value;
  const message = document.querySelector(".message");

  const response = await fetch("http://localhost:8080/api/auth/login" ,{
    method : "POST",
    headers : {"Content-Type" : "application/json"},
    body : JSON.stringify({username,password})
  });

  const data = await response.json();
  
  console.log(data.message);
  if(data.message === 'Login Successfully'){
    
    window.location.href="/home.html"
  }else{
    message.textContent = data.message;
  }

});

