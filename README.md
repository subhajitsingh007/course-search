# 🧠 Course Search Application (Spring Boot + Elasticsearch)

A Spring Boot application integrated with **Elasticsearch** to perform advanced course searches based on keywords, category, type, and age filters.

---

## 🚀 Features
- Full-text search using Elasticsearch
- Filtering by category, type, and age
- Sorting (ascending/descending)
- Easy-to-use REST API endpoints

---

## 🧩 Tech Stack
- **Java 17+**
- **Spring Boot 3+**
- **Elasticsearch 8+**
- **Docker / Docker Compose**
- **Maven**

---

## ⚙️ Prerequisites

Before running this project, make sure you have:
- **Java 17+**
- **Maven**
- **Docker & Docker Compose**

---


## 📁 Project Structure

```
course-search/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/coursesearch/
│       │       ├── controller/
│       │       │   └── CourseSearchController.java
│       │       ├── model/
│       │       │   └── CourseDocument.java
│       │       ├── service/
│       │       │   └── CourseSearchService.java
│       │       └── CourseSearchApplication.java
│       │
│       └── resources/
│           ├── application.properties
│           └── sample-courses.json
│
├── docker-compose.yml
└── README.md
```







## 🐳 Step 1: Launch Elasticsearch using Docker Compose

Create a file named **`docker-compose.yml`** in the project root with the following content:

```yaml
version: "3.8"
services:
  elasticsearch:
    image: docker.elastic.co/elasticsearch/elasticsearch:8.15.0
    container_name: elasticsearch
    environment:
      - discovery.type=single-node
      - xpack.security.enabled=false
      - ES_JAVA_OPTS=-Xms1g -Xmx1g
    ports:
      - "9200:9200"
    networks:
      - elastic

networks:
  elastic:
    driver: bridge
```

Then run: docker-compose up -d
Check if Elasticsearch is running: curl http://localhost:9200
You should see a JSON response with cluster info.

---
## Step 2: Build and Run the Spring Boot Application

Build the project using Maven: mvn clean package
Then run the application:mvn spring-boot:run
Or run the generated .jar:
java -jar target/course-search-0.0.1-SNAPSHOT.jar

By default, the app runs on:
http://localhost:8080


---
## Step 3: Populate the Elasticsearch Index with Sample Data

You can insert sample course data using this cURL command:

curl -X POST "http://localhost:9200/courses/_doc" \
-H "Content-Type: application/json" \
-d '{
  "title": "Java Programming Basics",
  "description": "Learn core Java concepts",
  "category": "Programming",
  "type": "Online",
  "minAge": 16
}'

---
## Step 4: API Endpoints and Examples
1️⃣ Search Courses

GET /api/search

Example cURL:
curl -X GET "http://localhost:8080/api/search?keyword=java&category=Programming&type=Online&minAge

Example Response:

```[
  {
    "title": "Java Programming Basics",
    "description": "Learn core Java concepts",
    "category": "Programming",
    "type": "Online",
    "minAge": 16
  }
]
```

---
## Step 5: Verify Search Functionality

Try different combinations of:

keyword

category

type

minAge, maxAge

Sorting (sortBy=title&order=desc)

---
## Step 6: Stop Containers and Cleanup

When done:

docker-compose down


🧑‍💻 Author

Subhajit Singh
Spring Boot + Elasticsearch Course Search Project



