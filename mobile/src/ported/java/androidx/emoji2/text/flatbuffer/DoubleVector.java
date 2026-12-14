package androidx.emoji2.text.flatbuffer;

/** DoubleVector.java */
public final class DoubleVector extends androidx.emoji2.text.flatbuffer.BaseVector {
    public DoubleVector() {
        super();
    }

    public androidx.emoji2.text.flatbuffer.DoubleVector __assign(int value, java.nio.ByteBuffer byteBuffer) {
        this.__reset(value, 8, byteBuffer);
        return this;
    }

    public double get(int value) {
        java.nio.ByteBuffer byteBuffer = this.bb;
        int value2 = this.__element(value);
        return byteBuffer.getDouble(value2);
    }
}
