# Testing SSE Notifications

Connect an SSE client to:

```text
GET http://localhost:8080/notifications
```

Publish a notification:

```text
GET http://localhost:8080/notifications/send?message=hello
```

Example response received by connected clients:

```json
{
  "message": "hello",
  "timestamp": 1749360123456
}
```

Every request to `/notifications/send` broadcasts a notification to all currently connected SSE clients.
