   /**
     * Handles one client connection.
     * Each client has:
     *  - its own thread
     *  - its own input/output streams
     *
     * Supported commands (example set):
     * GET_AVAILABLE <timeslotId>
     * BOOK <userId> <timeslotId> <seat1,seat2,...>
     * CANCEL <reservationId>
     * EXIT
     */
    private class ClientHandler implements Runnable {

        private final Socket socket;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));
                    PrintWriter out = new PrintWriter(
                            socket.getOutputStream(), true)
            ) {
                out.println("CONNECTED");

                String line;
                while ((line = in.readLine()) != null) {
                    String response = handleCommand(line.trim());
                    out.println(response);
                }

            } catch (Exception e) {
                System.out.println("[SERVER] Client disconnected.");
            }
        }

        /** Parses and handles client text commands */
        private String handleCommand(String msg) {
            try {
                String[] parts = msg.split(" ");
                String cmd = parts[0].toUpperCase();

                switch (cmd) {

                    case "GET_AVAILABLE": {
                        if (parts.length < 2) return "ERROR Missing timeslotId";
                        UUID timeslotId = UUID.fromString(parts[1]);

                        List<?> seats = database.getAvailableSeats(timeslotId);
                        return "AVAILABLE " + seats.size();
                    }

                    case "BOOK": {
                        if (parts.length < 4) return "ERROR Missing parameters";

                        UUID userId = UUID.fromString(parts[1]);
                        UUID timeslotId = UUID.fromString(parts[2]);
                        List<String> seatIds = Arrays.asList(parts[3].split(","));

                        var reservation = database.bookSeats(userId, timeslotId, seatIds);
                        if (reservation == null) return "ERROR Could not book seats";

                        database.save(); // persist

                        return "BOOKED " + reservation.getId();
                    }

                    case "CANCEL": {
                        if (parts.length < 2) return "ERROR Missing reservationId";
                        UUID reservationId = UUID.fromString(parts[1]);

                        boolean ok = database.cancelReservation(reservationId);
                        if (!ok) return "ERROR Cannot cancel";

                        database.save();
                        return "CANCELLED";
                    }

                    case "EXIT":
                        return "BYE";

                }

                return "ERROR Unknown command";

            } catch (Exception e) {
                e.printStackTrace();
                return "ERROR " + e.getMessage();
            }
        }
    }
}
