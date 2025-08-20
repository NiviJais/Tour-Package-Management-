# MapMyTour - Tour Package Service (Spring Boot REST API)

A Spring Boot REST API for managing tour packages with CRUD operations and filtering by `id` or `location`.

---

##  Features
- Create a new tour package
- Get all tour packages
- Get tour package by ID
- Get tours by location
- Secured with API Key authentication (header)

---

##  Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA (MySQL)
- Spring Security (API Key auth)
- Lombok

---

##  API Documentation

### 1. Create Tour
http://localhost:8080/api/tours

{
      "image": "https://images.unsplash.com/photo-1598275277521-1885382d523a",
      "discountInPercentage": "50%",
      "title": "Leh Vacations",
      "location": "Leh",
      "description": "20-day trek",
      "duration": "20Days/19Nights",
      "actualPrice": "$12000",
      "discountedPrice": "$6000"
    }

   <img width="1339" height="664" alt="Screenshot (21)" src="https://github.com/user-attachments/assets/1ffa84c5-80c5-4fc6-b740-3b9499c84182" />


### 2. All Tours

http://localhost:8080/api/tours
<img width="1343" height="654" alt="Screenshot (24)" src="https://github.com/user-attachments/assets/a19e25c0-933b-4c6e-b72f-99cceac1c85d" />


### 3. Find Tour By Id

http://localhost:8080/api/tours
<img width="1345" height="673" alt="Screenshot (23)" src="https://github.com/user-attachments/assets/c24100f4-bdc0-4a74-8854-64f5533f4b8f" />


### 4. Find Tour By Location

http://localhost:8080/api/tours?location=Mumbai
<img width="1354" height="621" alt="Screenshot (22)" src="https://github.com/user-attachments/assets/bf4518f8-602b-4789-bac3-2853246b306f" />

