import {apiClient, type BookResponse}from "./api/client";
import {useEffect, useState} from "react";

export default function App() {
  const [books, setBooks] = useState<BookResponse[]>([]);

async function loadBooks (){
  const { data, error } = await apiClient.GET("/api/books");
  if (error) {
    console.error("Failed to fetch books:", error);
    return;
  }
  if (data) {
    setBooks(data);
  }
}

async function handleCreateSampleBook() {
  const { error } = await apiClient.POST("/api/books", {
    body: {
      title: "Clean Code",
      author: "Robert C. Martin",
      publishedYear: 2008,
    },
  });

  if (error) {
    console.error("Failed to create book:", error);
    return;
  }

  await loadBooks();
}

useEffect(() => {
  loadBooks();
}, []);

return (
  <main style={{ padding: "2rem", fontFamily: "sans-serif" }}>
    <h1>Book Catalogue</h1>
    <button onClick={handleCreateSampleBook}>Add Sample Book</button>

    <ul>
      {books.map((book) => (
        <li key={book.id}>
          <strong>{book.title}</strong> — {book.author} ({book.publishedYear})
        </li>
      ))}
    </ul>
  </main>
);
}