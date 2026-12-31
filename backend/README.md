# URL Shortener

A beginner-friendly URL shortener built with Java and Spring Boot.

## Features

- Accepts web addresses beginning with `http://` or `https://`
- Generates a short code for each valid URL
- Redirects short links to their original destinations
- Saves links in an H2 database so they remain after restarting the app
- Shows an error for invalid URLs or unknown short codes

## Requirements

- Java 17 or newer
- Maven

## Run the application

Open PowerShell in the project folder—the folder containing `pom.xml`—and run:

```powershell
mvn spring-boot:run
```

Then open [http://localhost:8081](http://localhost:8081).

Stop the app with **Ctrl+C** in the terminal.

## Run the tests

From the project folder, run:

```powershell
mvn test
```

## How it works

1. `HomeController` displays the page, handles submitted URLs, and redirects short links.
2. `ShortLinkService` creates codes and looks links up.
3. `ShortLinkRepository` saves and retrieves links through Spring Data JPA.
4. `ShortLink` represents a saved link in the database.
5. `index.html` is the page shown in the browser.
6. H2 stores the link records locally.

## Project structure

```text
src/
  main/
    java/com/example/url_shortner/
      HomeController.java
      ShortLink.java
      ShortLinkRepository.java
      ShortLinkService.java
      UrlShortnerApplication.java
    resources/
      templates/index.html
      application.properties
  test/
    java/com/example/url_shortner/
      ShortLinkRepositoryTests.java
      UrlShortnerApplicationTests.java
```

The generated links currently use `localhost`, so they’re for local testing. To share them publicly, the app will need to be deployed and configured with a public domain.