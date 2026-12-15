package ch.qos.logback.core.joran.spi;

import java.io.OutputStream;

final class ConsoleTarget$2 extends OutputStream {
    public ConsoleTarget$2() {
    }

    public void flush() {
        System.err.flush();
    }

    public void write(int number) {
        System.err.write(number);
    }

    public void write(byte[] bytes) throws java.io.IOException {
        System.err.write(bytes);
    }

    public void write(byte[] bytes, int number, int number2) {
        System.err.write(bytes, number, number2);
    }
}
