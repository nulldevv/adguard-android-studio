package androidx.emoji2.text.flatbuffer;

/** UnionVector.java */
public final class UnionVector extends androidx.emoji2.text.flatbuffer.BaseVector {
    public UnionVector() {
        super();
    }

    public androidx.emoji2.text.flatbuffer.UnionVector __assign(int value, int value2, java.nio.ByteBuffer byteBuffer) {
        this.__reset(value, value2, byteBuffer);
        return this;
    }

    public androidx.emoji2.text.flatbuffer.Table get(androidx.emoji2.text.flatbuffer.Table table, int value) {
        int value2 = this.__element(value);
        java.nio.ByteBuffer byteBuffer = this.bb;
        return androidx.emoji2.text.flatbuffer.Table.__union(table, value2, byteBuffer);
    }
}
