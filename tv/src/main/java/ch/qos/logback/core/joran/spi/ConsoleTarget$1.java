package ch.qos.logback.core.joran.spi;

import java.io.OutputStream;

final class ConsoleTarget$1 extends OutputStream {
    public ConsoleTarget$1() {
    }

    public void flush() {
        System.out.flush();
    }

    public void write(int number) {
        System.out.write(number);
    }

    public void write(byte[] bytes) throws java.io.IOException {
        System.out.write(bytes);
    }

    public void write(byte[] bytes, int number, int number2) {
        System.out.write(bytes, number, number2);
    }
}
