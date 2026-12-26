# API

## 1. Create a short link (everyone)
POST /api/links

You send:
{ "longUrl": "https://example.com/a/very/long/page" }

You get:
{ "shortCode": "aZ3k" }

Optional: "customAlias" (your own name), "expiresAt" (end date)

## 2. Open a short link (everyone)
GET /{code}

Sends you to the long link.

## 3. See click count (everyone)
GET /api/links/{code}/stats

## 4. See all links (admin only)
GET /api/links

## 5. Delete a link (admin only)
DELETE /api/links/{code}

## Error codes
- 400: bad input
- 401: missing or wrong admin password
- 404: link not found
- 409: name already taken
- 410: link expired
- 429: too many requests