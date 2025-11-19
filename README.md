# MultiThreadedEventBoard

MultiThreadedEventBoard is a Java TCP client–server application that manages a shared event board across multiple concurrent clients using sockets, threads, and custom protocol commands.

MultiThreadedEventBoard is a Java client–server application that implements a shared, in-memory event board over TCP. Multiple clients can connect at the same time, send commands, and view or modify events in real time. The server is multi-threaded, uses a custom text-based protocol, and demonstrates core networking and concurrency concepts.

Each client sends simple commands like `add`, `remove`, and `list` (e.g.
`add; 2 November 2025; 6 pm; Fireworks Dublin City Centre`) and the server replies with an up-to-date, sorted list of events for that date. The server safely shares a single event collection between all connected clients using Java threads and synchronized access.

The project showcases:

**TCP networking** with `ServerSocket` and `Socket`
**Multithreading** (one thread per client) and shared state
**Thread-safe access** to a common in-memory event store
**Custom application protocol** using semicolon-separated commands
**Robust error handling** with a custom `InvalidCommandException`
**HTTP GET integration** on the client to import events from a remote `events.txt` file

MultiThreadedEventBoard is designed as a learning project to bring together Java networking, concurrency, exception handling, and simple protocol design in a single, practical application.
