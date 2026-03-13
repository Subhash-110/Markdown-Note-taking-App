# Markdown Note-Taking App

A simple **RESTful Note-Taking Application** that allows users to upload notes written in Markdown, check grammar, store them, and render them as HTML.

This project demonstrates how to work with file uploads, Markdown parsing, grammar checking, and REST API design.

The application converts Markdown notes into HTML using **CommonMark** and can check grammar using tools like **LanguageTool**.

---

# Features

* Upload Markdown notes
* Check grammar of notes
* Save notes to the server
* List all saved notes
* Render Markdown notes as HTML
* REST API based architecture

---

# Technologies Used

* Java
* Spring Boot
* REST API
* Markdown parsing using **CommonMark**
* Grammar checking using **LanguageTool**

---

# Project Structure

```
markdown-note-app
│
├── src
│   └── main
│        └── java
│             └── org.example
│                  ├── controller
│                  │    └── NoteController.java
│                  │
│                  ├── service
│                  │    └── NoteService.java
│                  │
│                  └── MarkdownNoteAppApplication.java
│
├── notes
│   └── (saved markdown files)
│
├── pom.xml
└── README.md
```

---

# API Endpoints

## 1 Check Grammar

Checks grammar issues in a Markdown note.

```
POST /notes/grammar
```

Example request body:

```markdown
This are a sample note with grammar mistake.
```

Example response:

```json
{
  "errors": [
    "This are → This is"
  ]
}
```

---

# 2 Save Markdown Note

Save a Markdown note to the server.

```
POST /notes
```

Example request body:

```markdown
# My Note
This is my first markdown note.
```

Response:

```
Note saved successfully
```

---

# 3 List Saved Notes

Returns all saved notes.

```
GET /notes
```

Example response:

```json
[
  "note1.md",
  "note2.md",
  "meeting-notes.md"
]
```

---

# 4 Render Markdown to HTML

Returns the HTML version of the Markdown note.

```
GET /notes/{filename}/render
```

Example response:

```html
<h1>My Note</h1>
<p>This is my first markdown note.</p>
```

---

# Installation

Clone the repository:

```bash
git clone https://github.com/yourusername/markdown-note-app.git
cd markdown-note-app
```

Build the project:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

The API will start on:

```
http://localhost:8080
```

---

# Testing the API

You can test the endpoints using:

* Postman
* curl
* any REST client

Example:

```bash
curl -X POST http://localhost:8080/notes \
-d "# Hello\nThis is my note"
```

---

# Future Improvements

* Add user authentication
* Add note editing
* Add note deletion
* Add database storage
* Add Markdown preview UI

---
