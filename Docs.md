# Larping Squirrels — Project Docs

## Overview
Larping Squirrels is a Java-based LAN chat application built as a university-level project.  
It uses:
- **Java Swing** for the GUI
- **Java Sockets** for real-time client-server communication
- **Microsoft SQL Server + JDBC** for persistent storage
- **Manually implemented data structures** (Singly Linked List, Doubly Linked List, Stack, Queue)

The app supports user registration/login, multiple chatrooms, real-time messaging, and message history stored in SQL Server.

---

## Project Structure

```text
SquirrelsLarping/
├── Run.sh                      # Compile + run GUI client (LoginFrame)
├── RunServer.sh                # Compile + run chat server
├── Docs.md                     # Project documentation
├── src/
│   ├── client/
│   │   ├── ServerConnection.java   # Socket connection to server (send/receive)
│   │   └── UserSession.java        # Stores logged-in user id + username
│   ├── database/
│   │   ├── DBConnection.java       # JDBC connection + SQL operations
│   │   └── Squirrels.sql           # SQL Server schema/script
│   ├── datatypes/
│   │   ├── LinkedList.java         # Manual singly linked list
│   │   ├── DoublyLinkedList.java   # Manual doubly linked list
│   │   ├── Stack.java              # Manual stack
│   │   ├── Queue.java              # Manual queue
│   │   └── BST.java                # (old/commented file, not used)
│   ├── gui/
│   │   ├── LoginFrame.java         # Login screen
│   │   ├── RegisterFrame.java      # Registration screen
│   │   ├── ChatFrame.java          # Main chat UI
│   │   └── components/
│   │       └── MyThemes.java       # Shared UI colors/theme constants
│   ├── models/
│   │   └── ChatMessage.java        # Message model (sender, room, content, type)
│   └── server/
│       ├── ChatServer.java         # Main server (accepts clients)
│       ├── ClientHandler.java      # Handles one connected client
│       ├── ClientManager.java      # Tracks connected clients/room members
│       └── MessageProcessor.java   # Saves + broadcasts queued messages
└── out/                        # Compiled classes (build output)
```

---

## How the App Works

### 1. Login / Register (GUI + Database)
- `LoginFrame` and `RegisterFrame` use `DBConnection` (JDBC) to authenticate/register users.
- On successful login, the app stores the user in `UserSession` and opens `ChatFrame`.

### 2. Real-time Chat (Sockets)
- `ChatFrame` connects to the chat server using `ServerConnection`.
- The client sends an auth message (`AUTH|userId|username`).
- When a room is selected, the client sends `JOIN|roomId`.
- When a message is sent, the client sends `MSG|roomId|content`.

### 3. Server-side Message Flow
- `ChatServer` accepts socket connections on port `5000`.
- Each client is handled by a `ClientHandler`.
- Incoming chat messages are placed into a manual queue.
- `MessageProcessor`:
  1. takes a message from the queue,
  2. saves it to SQL Server (`MESSAGES` table),
  3. broadcasts it to clients in the same room.

### 4. Message History (Database + GUI)
- When a user joins a room, the server loads previous messages from SQL Server and sends them as `HISTORY` messages.
- The GUI displays them in the chat panel.

---

## Database

### Database Name
`LarpingSqurriels` (Microsoft SQL Server)

### Main Tables (from `Squirrels.sql`)
- `USERS` — user accounts
- `CHATROOMS` — chat rooms/channels
- `ROOM_MEMBERS` — room membership table (schema exists)
- `MESSAGES` — stored chat messages

### JDBC
`DBConnection.java` handles:
- DB connection (`getConnection()`)
- register/login
- get user ID / username
- save message
- load room messages
- ensure default rooms exist
- get room ID by room name

**Note:** The DB password is read from the `SQLSERVER_PASSWORD` environment variable.

---

## Manual Data Structures (Used in the Project)

This project implements data structures manually (no Java built-in `LinkedList`, `Stack`, or `Queue`).

### Singly Linked List (`datatypes/LinkedList.java`)
**Used in:** `server/ClientManager.java`
- Stores all connected clients.
- Stores clients in each chatroom.
- Useful for adding/removing/traversing connected clients.

### Doubly Linked List (`datatypes/DoublyLinkedList.java`)
**Used in:** `database/DBConnection.java`, `gui/ChatFrame.java`
- Stores message history loaded from the database.
- Stores current room messages in the GUI for rendering.
- Useful because messages are a sequence and doubly linked lists support forward/backward traversal.

### Stack (`datatypes/Stack.java`)
**Used in:** `gui/ChatFrame.java`
- Stores previously visited room names.
- Used by the **Back** button to return to the previous room (LIFO).

### Queue (`datatypes/Queue.java`)
**Used in:** `server/ChatServer.java`, `gui/ChatFrame.java`
- Server: queues incoming connections and incoming chat messages.
- Client (GUI): queues outgoing messages before sending.
- Useful for FIFO processing (enqueue/dequeue).

---

## Socket Protocol (Simple Text Protocol)

Messages are sent as simple `|`-separated strings.

### Client -> Server
- `AUTH|userId|username`
- `JOIN|roomId`
- `MSG|roomId|content`

### Server -> Client
- `AUTH_OK|userId|username`
- `JOIN_OK|roomId`
- `HISTORY|roomId|senderName|content`
- `MSG|roomId|senderName|content`
- `ERROR|message`

---

## How to Run

### Prerequisites
- Java JDK installed (`javac`, `java`)
- Microsoft SQL Server running and accessible
- JDBC driver present in `src/drivers/` (already included)
- `SQLSERVER_PASSWORD` environment variable set

Example:
```bash
export SQLSERVER_PASSWORD='your_password'
```

### 1. Start the Server
```bash
./RunServer.sh
```
This compiles the project and starts `server.ChatServer` on port `5000`.

### 2. Start the Client (GUI)
Open another terminal:
```bash
./Run.sh
```
This compiles the project and starts `gui.LoginFrame`.

### 3. Test Multi-user Chat
- Run multiple GUI clients (on same machine or LAN).
- Login with different users.
- Join the same room and send messages.

---

## Notes / Current Limitations
- `ChatFrame` currently connects to `127.0.0.1:5000` (localhost). For real LAN use, change the host to the server machine IP.
- `DBConnection` currently uses a hardcoded SQL Server host/user (`192.168.18.171`, user `sa`).
- Passwords are stored as plain text (simple for learning project).
- `ROOM_MEMBERS` table exists in the schema but is not fully used in the app logic yet.
- The project is intentionally simple (no advanced frameworks/patterns) for learning and viva explanation.
