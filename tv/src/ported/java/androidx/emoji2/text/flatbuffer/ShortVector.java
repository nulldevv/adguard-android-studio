package androidx.emoji2.text.flatbuffer;

/** ShortVector.java */
public final class ShortVector extends androidx.emoji2.text.flatbuffer.BaseVector {
    public ShortVector() {
        super();
    }

    public androidx.emoji2.text.flatbuffer.ShortVector __assign(int value, java.nio.ByteBuffer byteBuffer) {
        this.__reset(value, 2, byteBuffer);
        return this;
    }

    public short get(int value) {
        java.nio.ByteBuffer byteBuffer = this.bb;
        int value2 = this.__element(value);
        return byteBuffer.getShort(value2);
    }

    public int getAsUnsigned(int value) {
        short value2 = this.get(value);
        return ((int) value2 & 65535);
    }
}
