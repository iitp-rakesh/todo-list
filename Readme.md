# Todo List Project API Documentation
This document provides a comprehensive overview of the API endpoints available for the Todo List project. Each endpoint is described with its purpose, request method, required headers, and sample request bodies where applicable.

## API Endpoints
View in the api.http file.

## Authentication
The API uses JWT (JSON Web Tokens) for authentication. Users must log in to receive a token, which should be included in the `Authorization` header of subsequent requests.

## Error Handling
The API returns standard HTTP status codes to indicate the success or failure of a request. Common status codes include:
- `200 OK`: The request was successful.
- `201 Created`: A new resource was successfully created.
- `400 Bad Request`: The request was invalid or cannot be served.
- `401 Unauthorized`: Authentication is required and has failed or has not yet been provided.
- `404 Not Found`: The requested resource could not be found.
- `500 Internal Server Error`: An error occurred on the server.

## Pagination
For endpoints that return lists of items, pagination is implemented using `page` and `limit` query parameters. This allows clients to specify which page of results they want and how many items per page.

## Example Requests
See the `api.http` file for example requests for each endpoint.