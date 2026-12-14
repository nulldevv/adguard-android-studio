package androidx.emoji2.text.flatbuffer;

/** FloatVector.java */
public final class FloatVector extends androidx.emoji2.text.flatbuffer.BaseVector {
    public FloatVector() {
        super();
    }

    public androidx.emoji2.text.flatbuffer.FloatVector __assign(int value, java.nio.ByteBuffer byteBuffer) {
        this.__reset(value, 4, byteBuffer);
        return this;
    }

    public float get(int value) {
        java.nio.ByteBuffer byteBuffer = this.bb;
        int value2 = this.__element(value);
        return byteBuffer.getFloat(value2);
    }
}
