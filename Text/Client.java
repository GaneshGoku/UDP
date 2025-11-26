import java.net.*;

public class Client {
    public static void main(String[] args) throws Exception {
        DatagramSocket udpClientSocket =new DatagramSocket();
        InetAddress serverIP = InetAddress.getByName("localhost");

        String outboundMsg="Hello from Client!";
        byte[] outboundData = outboundMsg.getBytes();
        byte[] inboundBuffer = new byte[1024];

        DatagramPacket outboundPacket =new DatagramPacket(outboundData, outboundData.length, serverIP, 9876);
        udpClientSocket.send(outboundPacket);

        DatagramPacket inboundPacket = new DatagramPacket(inboundBuffer, inboundBuffer.length);
        udpClientSocket.receive(inboundPacket);

        String inboundMsg = new String(inboundPacket.getData()).trim();
        System.out.println("Server : " + inboundMsg);

        udpClientSocket.close();
    }
}
