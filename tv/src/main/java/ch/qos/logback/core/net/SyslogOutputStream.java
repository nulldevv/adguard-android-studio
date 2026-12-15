package ch.qos.logback.core.net;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class SyslogOutputStream extends OutputStream {
    private static final int MAX_LEN = 1024;
    private InetAddress address;
    private ByteArrayOutputStream baos = new ByteArrayOutputStream();
    private DatagramSocket ds;
    private final int port;

    public SyslogOutputStream(String text, int port) {
        try {
            this.address = InetAddress.getByName(text);
            this.port = port;
            this.ds = new DatagramSocket();
        } catch (java.net.SocketException | java.net.UnknownHostException failure) {
            throw propagate(failure);
        }
    }

    public void close() {
        DatagramSocket datagramSocket = this.ds;
        if (datagramSocket != null) {
            datagramSocket.close();
        }

        this.address = null;
        this.ds = null;
    }

    public void flush() throws java.io.IOException {
        byte[] bytes = this.baos.toByteArray();
        DatagramPacket datagramPacket = new DatagramPacket(bytes, bytes.length, this.address, this.port);
        if (this.baos.size() > 1024) {
            this.baos = new ByteArrayOutputStream();
        } else {
            this.baos.reset();
        }

        if (bytes.length != 0) {
            DatagramSocket datagramSocket = this.ds;
            if (datagramSocket != null) {
                datagramSocket.send(datagramPacket);
            }
        }
    }

    public int getPort() {
        return this.port;
    }

    public int getSendBufferSize() throws java.net.SocketException {
        return this.ds.getSendBufferSize();
    }

    public void write(int number) {
        this.baos.write(number);
    }

    public void write(byte[] bytes, int number, int number2) {
        this.baos.write(bytes, number, number2);
    }

    // Match the Android signature while preserving the original exception object.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException propagate(Throwable failure) throws T {
        throw (T) failure;
    }
}
