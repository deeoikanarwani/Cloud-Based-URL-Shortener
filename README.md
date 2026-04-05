# Cloud-Based URL Shortener

## 🚀 Features
- Shorten long URLs
- Redirect to original URL
- Track click count
- Store user IP
- Timestamp logging
- Cloud database (MongoDB Atlas)

## 🛠 Tech Stack
- Java
- Spring Boot
- MongoDB Atlas
- REST APIs

## 🌐 How to Run
1. Configure MongoDB Atlas URI
2. Run Spring Boot application
3. Open:
   http://localhost:8081/api/shorten?url=https://google.com

## 📌 Example
Short URL → http://localhost:8081/abc123  
Redirect → https://google.com

## 📊 Data Stored
- Original URL
- Short URL
- Click Count
- User IP
- Timestamp
