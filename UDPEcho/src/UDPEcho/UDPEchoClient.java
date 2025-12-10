package UDPEcho;

import java.net.*;
import java.util.Scanner;

public class UDPEchoClient {

	public static void main(String[] args) {
		try {
			DatagramSocket socket = new DatagramSocket();

			Scanner sc = new Scanner(System.in);
			System.out.print("Enter message: ");
			String msg = sc.nextLine();

			byte[] data = msg.getBytes();

			InetAddress serverAddress = InetAddress.getByName("localhost");
			DatagramPacket packet = new DatagramPacket(data, data.length, serverAddress, 1234);

			socket.send(packet);

			// Receive response
			byte[] buffer = new byte[1024];
			DatagramPacket response = new DatagramPacket(buffer, buffer.length);

			socket.receive(response);

			String reply = new String(response.getData(), 0, response.getLength());
			System.out.println("CLIENT RECEIVED: " + reply);

			socket.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
