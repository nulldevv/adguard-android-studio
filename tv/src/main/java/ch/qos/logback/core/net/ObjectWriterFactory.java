package ch.qos.logback.core.net;

import java.io.ObjectOutputStream;
import java.io.OutputStream;

public class ObjectWriterFactory {
    public AutoFlushingObjectWriter newAutoFlushingObjectWriter(OutputStream outputStream) throws java.io.IOException {
        return new AutoFlushingObjectWriter(new ObjectOutputStream(outputStream), 70);
    }
}
