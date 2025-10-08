# GraphQL CRUD API with Spring Boot and PostgreSQL

This project demonstrates how to build a **GraphQL CRUD API** using **Spring Boot** and **PostgreSQL**.


## Testing GraphQL Queries and Mutations

Go to [http://localhost:8080/graphiql](http://localhost:8080/graphiql). You will see a GraphQL client to test the API we have created.

### 1. Create a Book

```graphql
mutation {
  createBook(bookInput: {
    title: "GraphQL with Spring Boot",
    author: "John Doe",
    price: 29.99
  }) {
    id
    title
    author
  }
}
```

### 2. Query All Books

```graphql
mutation {
  createBook(bookInput: {
    title: "GraphQL with Spring Boot",
    author: "John Doe",
    price: 29.99
  }) {
    id
    title
    author
  }
}
```

### 3. Query Book by ID

```graphql
{
  findBookById(id: 1) {
    title
    author
    price
  }
}
```

### 4. Update a Book

```graphql
mutation {
  updateBook(id: 1, bookInput: {
    title: "Updated Title",
    author: "Jane Doe",
    price: 35.99
  }) {
    id
    title
  }
}
```

### 5. Delete a Book

```graphql
mutation {
  deleteBook(id: 1)
}
```

## Conclusion

This project demonstrates how GraphQL provides a flexible and efficient way to fetch data, reducing over-fetching and under-fetching issues commonly found in REST APIs.

Happy coding! 🚀
