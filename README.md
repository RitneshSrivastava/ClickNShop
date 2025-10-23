
#  ClickNShop E-Commerce Platform

##  Project Overview

**ClickNShop** is a fully functional, full-stack E-Commerce solution built entirely on **Java** and the **Spring Boot** ecosystem. It serves as a comprehensive demonstration of skills in developing robust, scalable, and secure web applications.

The application follows the **Model-View-Controller (MVC)** architectural pattern and utilizes clean **RESTful APIs** for a decoupled backend.

##  Key Features

* **Full Product Management (CRUD):** Complete administrator functionality to Create, Read, Update, and Delete products, managed through dedicated Thymeleaf pages (e.g., `add-product.html`, `all-products.html`).
* **Robust Persistence Layer:** Leverages **Spring Data JPA** and **Hibernate** for efficient Object-Relational Mapping (ORM) and simplified database interactions.
* **Dynamic User Experience:** The frontend is rendered dynamically using the **Thymeleaf** templating engine, providing interactive user and admin dashboards.
* **Shopping Cart Logic:** Implements core shopping cart functionality (add items, view cart) using a custom `CartService` and in-memory storage.
* **Payment Gateway Integration:** Integrated with the **Razorpay API** to simulate a secure and seamless third-party payment process at checkout.
* **Easy Setup:** Configured by default to use the **H2 In-Memory Database**, including a `CommandLineRunner` for automatic data seeding on startup.

##  Tech Stack & Dependencies

| Category | Technology | Details |
| :--- | :--- | :--- |
| **Core Language** | Java | JDK 17+ |
| **Backend Framework** | Spring Boot | 3.2.5 |
| **ORM / Data** | Spring Data JPA & Hibernate | Persistence layer |
| **Web Layer** | Spring Web MVC | RESTful Controllers |
| **Database (Dev)** | H2 Database | In-Memory, quick setup |
| **Template Engine** | Thymeleaf | Dynamic HTML generation |
| **Tools** | Maven, Git, Postman | Build automation, version control, API testing |

##  Getting Started

Follow these steps to run the application locally in minutes.

### Prerequisites

* Java Development Kit (JDK) 17 or higher
* Apache Maven (or utilize the provided Maven Wrapper scripts: `mvnw` / `mvnw.cmd`)

### Installation & Run

1.  **Clone the Repository**
    ```bash
    git clone [YOUR-GITHUB-REPO-URL-HERE]
    cd ClickNShop
    ```

2.  **Build the Project**
    ```bash
    # This command compiles the code and downloads all dependencies
    ./mvnw clean install
    ```

3.  **Launch the Application**
    ```bash
    # Runs the Spring Boot application on port 8080
    ./mvnw spring-boot:run
    ```

### Application Access

| Dashboard | URL | Notes |
| :--- | :--- | :--- |
| **Home Page** | `http://localhost:8080/` | Landing page to select your role (User/Admin). |
| **User Dashboard** | `http://localhost:8080/product/user-login` | Main shopping page to browse and add products to the cart. |
| **Admin Dashboard**| `http://localhost:8080/product/admin-login` | Gateway for all product CRUD operations. |
| **H2 Console** | `http://localhost:8080/h2-console` | Access the embedded database (JDBC URL: `jdbc:h2:mem:clicknshopdb`). |

## 🧑‍💻 Author

| Name | Role | Contact |
| :--- | :--- | :--- |
| **Ritnesh Kr Srivastava** | Full Stack Developer | `ritneshntv@gmail.com` |
| | | **LinkedIn:** [Your LinkedIn Profile](https://www.linkedin.com/in/ritneshks/) |
| | | **GitHub:** [Your GitHub Profile](https://github.com/your-username/) |

***

## Made with ❤️ Ritnesh

This project is a testament to applying fundamental Java and Spring concepts to build scalable, real-world solutions
