import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Server {
    public static void main(String[] args) throws Exception {
        DatagramSocket udpSocket = new DatagramSocket(9876);
        byte[] receiveBuffer=new byte[1024];
        byte[] sendBuffer;

        System.out.println("Server started. Waiting for message.");

        DatagramPacket receivePacket =new DatagramPacket(receiveBuffer, receiveBuffer.length);
        udpSocket.receive(receivePacket);

        String clientMessage = new String(receivePacket.getData(), 0, receivePacket.getLength());
        System.out.println("Client:"+ clientMessage);

        String serverMessage="Hello from Server!";
        sendBuffer=serverMessage.getBytes();

        DatagramPacket sendPacket=new DatagramPacket(
            sendBuffer, sendBuffer.length,
            receivePacket.getAddress(), receivePacket.getPort()
        );
        udpSocket.send(sendPacket);

        System.out.println("Reply sent");

        udpSocket.close();
    }
}           
