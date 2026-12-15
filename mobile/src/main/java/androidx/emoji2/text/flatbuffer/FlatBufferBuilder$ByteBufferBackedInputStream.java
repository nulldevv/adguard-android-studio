package androidx.emoji2.text.flatbuffer;

import java.io.InputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/** FlatBufferBuilder.java */
class FlatBufferBuilder$ByteBufferBackedInputStream extends InputStream {
    ByteBuffer buf;

    public FlatBufferBuilder$ByteBufferBackedInputStream(ByteBuffer buf) {
        this.buf = buf;
    }

    public int read() {
        byte octet;
        try {
            octet = this.buf.get();
        } catch (BufferUnderflowException bufferUnderflowException) {
            return -1;
        }

        return octet & 0xFF;
    }
}
