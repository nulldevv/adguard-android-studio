package androidx.emoji2.text.flatbuffer;

/** IntVector.java */
public final class IntVector extends androidx.emoji2.text.flatbuffer.BaseVector {
    public IntVector() {
        super();
    }

    public androidx.emoji2.text.flatbuffer.IntVector __assign(int value, java.nio.ByteBuffer byteBuffer) {
        this.__reset(value, 4, byteBuffer);
        return this;
    }

    public int get(int value) {
        java.nio.ByteBuffer byteBuffer = this.bb;
        int value2 = this.__element(value);
        return byteBuffer.getInt(value2);
    }

    public long getAsUnsigned(int value) {
        int value2 = this.get(value);
        long value3 = (long) value2;
        return (value3 & 4294967295L);
    }
}
