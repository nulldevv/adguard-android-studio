package androidx.emoji2.text.flatbuffer;

/** LongVector.java */
public final class LongVector extends androidx.emoji2.text.flatbuffer.BaseVector {
    public LongVector() {
        super();
    }

    public androidx.emoji2.text.flatbuffer.LongVector __assign(int value, java.nio.ByteBuffer byteBuffer) {
        this.__reset(value, 8, byteBuffer);
        return this;
    }

    public long get(int value) {
        java.nio.ByteBuffer byteBuffer = this.bb;
        int value2 = this.__element(value);
        return byteBuffer.getLong(value2);
    }
}
