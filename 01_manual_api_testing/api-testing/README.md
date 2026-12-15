# API Testing – JSONPlaceholder

## Objective

Practice REST API testing with Postman using the public JSONPlaceholder mock API.

**Base URL:** `https://jsonplaceholder.typicode.com`

## Requests included

| Request | Method | Endpoint | Main checks |
|---|---|---|---|
| Get all posts | GET | `/posts` | 200, JSON array, expected fields |
| Get post by ID | GET | `/posts/1` | 200, ID and field types |
| Get non-existing post | GET | `/posts/9999` | 404-style empty response behavior |
| Create post | POST | `/posts` | 201, response contains submitted fields and generated ID |
| Replace post | PUT | `/posts/1` | 200, response reflects submitted fields |
| Update post | PATCH | `/posts/1` | 200, response contains updated field |
| Delete post | DELETE | `/posts/1` | 200, empty response body |

## Import and run

1. Open Postman.
2. Import `jsonplaceholder.postman_collection.json`.
3. Import `jsonplaceholder.postman_environment.json`.
4. Select **JSONPlaceholder – Portfolio** as the active environment.
5. Run the collection with the Collection Runner.
6. Review the Tests results for each request.

## Important limitation

JSONPlaceholder is a mock API. POST, PUT, PATCH, and DELETE responses simulate write operations; changes are not persisted as they would be in a production database. The collection checks the returned response, not durable data persistence.

## Assertions

The collection checks HTTP status codes, content type, response data types, and selected response fields.
