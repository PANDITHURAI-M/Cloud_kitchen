# 🍽️ Cloud Kitchen Management System

A scalable, microservices-based Cloud Kitchen platform designed to streamline food ordering, user management, and payment processing for modern online food businesses.

## 🚀 Overview

The Cloud Kitchen system enables restaurants to operate without a physical dine-in space by managing orders, users, and payments through a robust backend architecture. Built with a focus on scalability, security, and performance, the platform supports real-time operations and seamless integration with third-party services.

## 🛠️ Tech Stack

* **Backend:** Spring Boot (Java)
* **Database:** PostgreSQL
* **Cache & Messaging:** Redis
* **Authentication:** JWT (JSON Web Token)
* **Architecture:** Microservices
* **Payment Integration:** Razorpay, PayPal
* **Email Service:** SMTP (Gmail)

## ✨ Key Features

* 🔐 Secure user authentication & authorization using JWT
* 👤 User and role management (Admin/User)
* 🛒 Order processing and management system
* 💳 Integrated payment gateways (Razorpay & PayPal)
* ⚡ High-performance caching with Redis
* 📩 Email notifications for user actions
* 🔄 Scalable microservices architecture

## 📦 Modules (Microservices)

* **Auth Service** – Handles authentication, JWT token generation, and user security
* **User Management Service** – Manages user profiles and roles
* **Order Service** – Processes and tracks orders
* **Payment Service** – Handles payment gateway integrations

## 🔐 Security

* Sensitive data managed via environment variables
* Token-based authentication (JWT)
* Secure API design with role-based access control

## ⚙️ Getting Started

1. Clone the repository
2. Configure environment variables (`.env` or system variables)
3. Set up PostgreSQL and Redis
4. Run each microservice independently
5. Access APIs via Swagger/Postman

## 📈 Future Enhancements

* 📊 Admin dashboard & analytics
* 📱 Mobile app integration
* 🔔 Real-time order tracking with WebSockets
* 🧾 Invoice generation system

## 👨‍💻 Author

**Pandi Thurai**
Cloud Kitchen Project | MERN + Spring Boot Enthusiast 🚀
