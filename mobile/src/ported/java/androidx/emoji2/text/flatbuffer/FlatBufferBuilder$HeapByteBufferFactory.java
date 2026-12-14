package androidx.emoji2.text.flatbuffer;

/** FlatBufferBuilder.java */
public final class FlatBufferBuilder$HeapByteBufferFactory extends androidx.emoji2.text.flatbuffer.FlatBufferBuilder$ByteBufferFactory {
    public static final androidx.emoji2.text.flatbuffer.FlatBufferBuilder$HeapByteBufferFactory INSTANCE;

    static {
        androidx.emoji2.text.flatbuffer.FlatBufferBuilder$HeapByteBufferFactory heapByteBufferFactory = new androidx.emoji2.text.flatbuffer.FlatBufferBuilder$HeapByteBufferFactory();
        INSTANCE = heapByteBufferFactory;
    }

    public FlatBufferBuilder$HeapByteBufferFactory() {
        super();
    }

    public java.nio.ByteBuffer newByteBuffer(int value) {
        java.nio.ByteBuffer byteBuffer = java.nio.ByteBuffer.allocate(value);
        java.nio.ByteOrder byteOrder = java.nio.ByteOrder.LITTLE_ENDIAN;
        return byteBuffer.order(byteOrder);
    }
}
