# MLOpsAPI #
Student Information
Name: Biniam Araya  
Student ID: w2084598

Project Description
This project is a RESTful API developed using Jakarta EE and Maven. It manages machine learning workspaces, models and evaluation metrics using JSON.

Technologies Used
- Java
- Jakarta EE (JAX-RS)
- Maven
- Apache Tomcat 9
- NetBeans 25
- Postman
 API Endpoints

Workspaces
- GET /api/mlworkspaces
- GET /api/mlworkspaces/{id}
- POST /api/mlworkspaces
- PUT /api/mlworkspaces/{id}
- DELETE /api/mlworkspaces/{id}

Models
- GET /api/models
- POST /api/models

Evaluation Metrics
- GET /api/metrics

Testing
The API endpoints were tested successfully using Postman.

---

# Build and Run Instructions

1. Open the project in NetBeans.
2. Build the project using Maven.
3. Deploy the project to Apache Tomcat 9.
4. Start the Tomcat server.
5. Open the API using:
   http://localhost:8080/MLOpsAPI/api

---

# Sample cURL Commands

## Get all Workspaces
```bash
curl http://localhost:8080/MLOpsAPI/api/mlworkspaces
```

## Create a Workspace
```bash
curl -X POST http://localhost:8080/MLOpsAPI/api/mlworkspaces -H "Content-Type: application/json" -d "{\"id\":\"WS008\",\"teamName\":\"Test AI\",\"storageQuotaGb\":100,\"modelIds\":[]}"
```

## Update a Workspace
```bash
curl -X PUT http://localhost:8080/MLOpsAPI/api/mlworkspaces/WS003 -H "Content-Type: application/json" -d "{\"id\":\"WS003\",\"teamName\":\"Cloud AI Updated\",\"storageQuotaGb\":400,\"modelIds\":[\"M003\"]}"
```

## Delete a Workspace
```bash
curl -X DELETE http://localhost:8080/MLOpsAPI/api/mlworkspaces/WS003
```

## Get all Models
```bash
curl http://localhost:8080/MLOpsAPI/api/models
```

---
## Video Demonstration

[Watch the demonstration video](https://drive.google.com/file/d/1RDJSHswXhj23s0Kb1zp0fqluRCt58yRk/view?usp=sharing)

# Answers to Coursework Questions

## Part 1
### Question 1
A MessageBodyWriter or JSON provider such as Jackson converts Java objects into JSON automatically when they are returned by a REST endpoint. It serialises Java classes into JSON format so clients can easily read the response. Without a JSON provider, the API would not be able to send Java objects as JSON.

### Question 2

REST APIs are stateless, which means the server does not store client session information between requests. Every request must contain all the information needed to process it. This makes cloud APIs easier to scale because any server can handle any request without depending on previous interactions.

### Question 3

The @Path annotation defines the URL used to access a REST resource. It can be placed on a class to define the base path and on methods to define specific endpoints. For example, @Path("/mlworkspaces") creates the endpoint for workspace resources.

### Question 4

The @GET annotation is used to retrieve data from the server without changing it. The @POST annotation is used to create a new resource by sending data to the server.

### Question 5

@PathParam extracts values from the URL path, while @QueryParam reads values from the query string. For example, /api/models/1 uses @PathParam, whereas /api/models?name=AI uses @QueryParam.

### Question 6

HTTP status codes tell the client whether a request was successful. Common examples are 200 OK for successful requests, 201 Created when a new resource is created, 404 Not Found when a resource does not exist, and 500 Internal Server Error when something goes wrong on the server.

## Part 2

### Question 7

The project was tested using Postman. Each endpoint was tested by sending HTTP requests and checking that the correct JSON response and HTTP status code were returned.

<img width="1096" height="694" alt="10" src="https://github.com/user-attachments/assets/0a117299-c469-49fd-9cf2-2fd75661e8fa" />
<img width="1112" height="638" alt="9" src="https://github.com/user-attachments/assets/e74493af-2ee4-475b-b736-95521651f026" />
<img width="802" height="854" alt="Screenshot 2026-06-30 at 08 00 09" src="https://github.com/user-attachments/assets/19fa0404-a96f-4b8a-9329-0f2f5a116871" />
<img width="1104" height="746" alt="8" src="https://github.com/user-attachments/assets/9ebd4986-58aa-46ed-86b2-9d24586ccebc" />
<img width="1104" height="680" alt="7" src="https://github.com/user-attachments/assets/113abea1-b4e9-47ae-9e8c-3e454ab34162" />
<img width="1043" height="856" alt="17" src="https://github.com/user-attachments/assets/280bf407-5d0c-448d-aff7-ab3f375a9a69" />
<img width="661" height="268" alt="5" src="https://github.com/user-attachments/assets/dd9a78c7-a258-4e2a-be1f-03ade2ef1f47" />
<img width="1048" height="775" alt="16" src="https://github.com/user-attachments/assets/a0cf18b8-1e49-4e2a-b174-a7ff8b175c6f" />
<img width="657" height="306" alt="4" src="https://github.com/user-attachments/assets/66e024b7-b148-4bba-b02a-4db26ec78f5c" />
<img width="662" height="290" alt="3" src="https://github.com/user-attachments/assets/07d4f106-d2f8-47d7-9178-9db7cf692df2" />
<img width="1077" height="803" alt="2" src="https://github.com/user-attachments/assets/9595c6ff-b535-4bb0-9f3e-51434e39179d" />
<img width="1465" height="890" alt="13" src="https://github.com/user-attachments/assets/bccf9d43-36be-435e-a173-b1315d913c0c" />
<img width="1048" height="790" alt="14" src="https://github.com/user-attachments/assets/f852a955-93a7-4c45-bea7-b96a198df06f" />
<img width="1048" height="844" alt="12" src="https://github.com/user-attachments/assets/e5da86a7-57ca-4c25-9bd2-eebc773df065" />
<img width="597" height="847" alt="Screenshot 2026-06-30 at 08 01 34" src="https://github.com/user-attachments/assets/a08989fc-5832-4494-b8ed-d2eb5dff8df9" />

The REST API was successfully tested using Postman. All CRUD operations (GET, POST, PUT and DELETE) returned the expected HTTP status codes and JSON responses. The API endpoints were also verified in the browser.
