package androidx.emoji2.text.flatbuffer;

/** ByteVector.java */
public final class ByteVector extends androidx.emoji2.text.flatbuffer.BaseVector {
    public ByteVector() {
        super();
    }

    public androidx.emoji2.text.flatbuffer.ByteVector __assign(int value, java.nio.ByteBuffer byteBuffer) {
        this.__reset(value, 1, byteBuffer);
        return this;
    }

    public byte get(int value) {
        java.nio.ByteBuffer byteBuffer = this.bb;
        int value2 = this.__element(value);
        return byteBuffer.get(value2);
    }

    public int getAsUnsigned(int value) {
        byte value2 = this.get(value);
        return ((int) value2 & 255);
    }
}
