package UDPEcho;

import java.net.*;

public class UDPEchoServer {

	public static void main(String[] args) {
		try {
			DatagramSocket socket = new DatagramSocket(1234);
			System.out.println("UDP Server waiting on port 1234...");

			byte[] buffer = new byte[1024];

			while (true) {
				// Receive datagram
				DatagramPacket request = new DatagramPacket(buffer, buffer.length);
				socket.receive(request);

				String received = new String(request.getData(), 0, request.getLength());
				System.out.println("SERVER RECEIVED: " + received);

				// Prepare response
				String responseMsg = "bien reçu (UDP)";
				byte[] responseBytes = responseMsg.getBytes();

				DatagramPacket response = new DatagramPacket(responseBytes, responseBytes.length, request.getAddress(),
						request.getPort());

				socket.send(response);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
