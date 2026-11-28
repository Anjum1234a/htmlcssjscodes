const WebSocket = require("ws");

const server = new WebSocket.Server({ port: 8080 });

server.on("connection", function(socket) {

    console.log("Ambulance connected");

    socket.on("message", function(message) {

        console.log("Received:", message.toString());

        // Send data to connected clients
        server.clients.forEach(function(client) {

            if (client.readyState === WebSocket.OPEN) {
                client.send(message.toString());
            }

        });

    });

    socket.on("close", function() {
        console.log("Connection closed");
    });

});

console.log("WebSocket server running on port 8080");