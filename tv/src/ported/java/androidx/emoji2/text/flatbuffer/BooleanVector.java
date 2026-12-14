package androidx.emoji2.text.flatbuffer;

/** BooleanVector.java */
public final class BooleanVector extends androidx.emoji2.text.flatbuffer.BaseVector {
    public BooleanVector() {
        super();
    }

    public androidx.emoji2.text.flatbuffer.BooleanVector __assign(int value, java.nio.ByteBuffer byteBuffer) {
        this.__reset(value, 1, byteBuffer);
        return this;
    }

    public boolean get(int value) {
        java.nio.ByteBuffer byteBuffer = this.bb;
        int value2 = this.__element(value);
        byte value3 = byteBuffer.get(value2);
        if ((int) value3 == 0) {
            return false;
        }
        return true;
    }
}
