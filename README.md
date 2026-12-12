# shopping-cart-pusher

[![Java CI with Maven](https://github.com/hendisantika/shopping-cart-pusher/actions/workflows/maven.yml/badge.svg)](https://github.com/hendisantika/shopping-cart-pusher/actions/workflows/maven.yml)
![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2-brightgreen?logo=springboot)

This web application shows you how to program a simple shopping cart in React with a Java backend, using Pusher to add
realtime features. Follow the tutorial [here](https://pusher.com/tutorials/shopping-cart-java-react/).

## Screenshot

![Shopping cart home page](img/home.png)

## Tech Stack

- Java 25
- Spring Boot 4.2 (Spring MVC, Thymeleaf, Validation)
- Maven (via the bundled Maven Wrapper `./mvnw`)
- Lombok
- [Pusher Channels](https://pusher.com/channels) (`pusher-http-java`)
- React in the front-end

## Prerequisites

- [A Pusher account](https://pusher.com/)
- [JDK 25](https://adoptium.net/temurin/releases/?version=25)
- Maven is optional — use the included `./mvnw` wrapper

## Getting Started

1. Clone this repository and `cd` into it:

    ```shell
    git clone https://github.com/hendisantika/shopping-cart-pusher.git
    cd shopping-cart-pusher
    ```

2. Configure your Pusher app credentials. `src/main/resources/application.properties` reads them from environment
   variables and ships **no default credentials**:

    ```properties
    pusher.app-id=${PUSHER_APP_ID:}
    pusher.key=${PUSHER_KEY:}
    pusher.secret=${PUSHER_SECRET:}
    pusher.cluster=${PUSHER_CLUSTER:eu}
    pusher.channel=${PUSHER_CHANNEL:shopping-cart}
    ```

   Export them before starting the app. The app fails fast at startup (`must not be blank`) if any credential is missing:

    ```shell
    export PUSHER_APP_ID=your-app-id
    export PUSHER_KEY=your-key
    export PUSHER_SECRET=your-secret
    export PUSHER_CLUSTER=your-cluster
    ```

3. Run the application (or run `ShoppingCartPusherApplication` from your IDE):

    ```shell
    ./mvnw spring-boot:run
    ```

   Or build and run the jar:

    ```shell
    ./mvnw clean package
    java -jar target/shopping-cart-pusher-0.0.1-SNAPSHOT.jar
    ```

4. Open `http://localhost:8081` and start playing with the app.

## REST Endpoints

| Method   | Path          | Description                    |
|----------|---------------|--------------------------------|
| `GET`    | `/`           | Shopping cart page             |
| `GET`    | `/products`   | List available products        |
| `GET`    | `/cart/items` | List items in the cart         |
| `POST`   | `/cart/item`  | Add an item to the cart        |
| `DELETE` | `/cart/item`  | Remove an item from the cart   |
| `DELETE` | `/cart`       | Empty the cart                 |

## Continuous Integration & Dependency Updates

- **GitHub Actions** (`.github/workflows/maven.yml`) builds and tests the project with Temurin JDK 25 on every push and
  pull request to `main`, and submits the Maven dependency graph to GitHub on pushes to `main`.
- **Dependabot** (`.github/dependabot.yml`) checks Maven dependencies and GitHub Actions daily (05:00 Asia/Jakarta),
  grouping related updates (Spring Boot, Maven plugins, testing libraries, GitHub Actions) into single pull requests.

## Built With

* [Pusher](https://pusher.com/) - APIs to enable devs building realtime features
* [Maven](https://maven.apache.org/) - Dependency Management
* [Spring Boot](https://spring.io/projects/spring-boot) - To create the Spring application

## Acknowledgments

* Thanks to [Pusher](https://pusher.com/) for sponsoring this tutorial.

# License

MIT
