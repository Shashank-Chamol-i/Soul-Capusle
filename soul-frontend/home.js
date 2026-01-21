async function loadUsers() {
  try {
    const response = await fetch("http://localhost:8080/api/auth/users");
    const users = await response.json();
    const userList = document.getElementById("userList");
    userList.innerHTML = "";

    users.forEach(user => {
      const div = document.createElement("div");
      div.classList.add("user");

      const initial = user.username ? user.username.charAt(0).toUpperCase() : "?";

      div.innerHTML = `
       <div class="circle-icon">${initial}</div>
       <span>${user.username}</span>
       <i class="fa-solid fa-envelope email-icon" data-email="${user.email}"></i>
      `;

      userList.appendChild(div);
    });
  } catch (error) {
    console.error("Error fetching users:", error);
  }
}

// Load users when page opens
window.onload = loadUsers;
setInterval(loadUsers, 10000);

// 📧 Email popup handling
document.addEventListener("click", (event) => {
  if (event.target.classList.contains("email-icon")) {
    const emailPopup = document.getElementById("emailPopup");
    emailPopup.classList.add("active");
    document.getElementById("receiverEmail").value = event.target.dataset.email;
  }
});

document.getElementById("closePopupBtn").addEventListener("click", () => {
  document.getElementById("emailPopup").classList.remove("active");
});

document.getElementById("sendEmailBtn").addEventListener("click", async (event) => {
  event.preventDefault();

  const fromEmail = document.getElementById("senderEmail").value.trim();
  const toEmail = document.getElementById("receiverEmail").value.trim();
  const subject = document.getElementById("emailSubject").value.trim();
  const body = document.getElementById("emailMessage").value.trim();
  let scheduleTime = document.getElementById("emailDateTime").value;

  if (!scheduleTime) {
    alert("⚠️ Please select a date and time.");
    return;
  }
  scheduleTime += ":00";

  if (!fromEmail || !toEmail || !subject || !body || !scheduleTime) {
    alert("⚠️ Please fill all fields before scheduling the email.");
    return;
  }

  const emailData = { fromEmail, toEmail, subject, body, scheduleTime };

  try {
    const response = await fetch("http://localhost:8080/api/email/schedule", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(emailData)
    });

    if (response.ok) {
      const message = await response.text();
      alert("✅ " + message);
      document.getElementById("emailPopup").classList.remove("active");
    } else {
      const error = await response.text();
      alert("❌ Failed to schedule email: " + error);
    }
  } catch (error) {
    console.error("Error scheduling email:", error);
    alert("❌ Error: Could not connect to server.");
  }
});

// 🧠 Public message posting logic
document.getElementById("sendPublicMessageBtn").addEventListener("click", () => {
  const message = document.getElementById("publicMessage").value.trim();
  const publishTime = document.getElementById("publishDateTime").value;

  if (!message || !publishTime) {
    alert("⚠️ Please fill both message and publish time!");
    return;
  }

  const msgObj = {
    message,
    publishTime: new Date(publishTime).getTime(),
  };

  displayMessage(msgObj);
  document.getElementById("publicMessage").value = "";
});

function displayMessage(msg) {
  const container = document.getElementById("messagesContainer");

  const messageDiv = document.createElement("div");
  messageDiv.classList.add("message");

  const textDiv = document.createElement("div");
  textDiv.classList.add("text");
  textDiv.textContent = msg.message;

  messageDiv.appendChild(textDiv);
  container.appendChild(messageDiv);

  const now = Date.now();
  const timeLeft = msg.publishTime - now;

  if (timeLeft > 0) {
    messageDiv.classList.add("blurred");

    const countdown = document.createElement("div");
    countdown.classList.add("countdown");
    countdown.textContent = formatCountdown(timeLeft);
    messageDiv.appendChild(countdown);

    const interval = setInterval(() => {
      const remaining = msg.publishTime - Date.now();

      if (remaining <= 0) {
        clearInterval(interval);
        messageDiv.classList.remove("blurred");
        countdown.remove();
        addAnalyzeButton(messageDiv, msg.message);
      } else {
        countdown.textContent = formatCountdown(remaining);
      }
    }, 1000);
  } else {
    addAnalyzeButton(messageDiv, msg.message);
  }
}

function formatCountdown(ms) {
  const sec = Math.floor(ms / 1000);
  const min = Math.floor(sec / 60);
  const remSec = sec % 60;
  return `${min}m ${remSec < 10 ? "0" + remSec : remSec}s`;
}

// ✅ Fixed and integrated AI Emotion Analysis
function addAnalyzeButton(div, message) {
  const btn = document.createElement("button");
  btn.classList.add("analyze-btn");
  btn.textContent = "Analyze Emotions";

  const resultDiv = document.createElement("div");
  resultDiv.style.marginTop = "8px";
  resultDiv.style.fontSize = "14px";
  resultDiv.style.color = "#ccc";

  btn.addEventListener("click", async () => {
    btn.disabled = true;
    btn.textContent = "Analyzing...";
    resultDiv.textContent = "";

    try {
      const response = await fetch("http://localhost:8080/api/ai/chat", {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({ prompt: message }) // ✅ JSON format for backend
      });

      const data = await response.json();

      if (response.ok && data.status === "success") {
        resultDiv.textContent = `💬 Emotion: ${data.content}`;
      } else {
        resultDiv.textContent = `❌ Failed: ${data.content || "Unable to analyze."}`;
      }
    } catch (err) {
      console.error("AI Error:", err);
      resultDiv.textContent = "⚠️ Error connecting to AI server.";
    }

    btn.disabled = false;
    btn.textContent = "Analyze Emotions";
  });

  div.appendChild(btn);
  div.appendChild(resultDiv);
}
