package androidx.emoji2.text.flatbuffer;

/** StringVector.java */
public final class StringVector extends androidx.emoji2.text.flatbuffer.BaseVector {
    private androidx.emoji2.text.flatbuffer.Utf8 utf8;

    public StringVector() {
        super();
        androidx.emoji2.text.flatbuffer.Utf8 utf8 = androidx.emoji2.text.flatbuffer.Utf8.getDefault();
        this.utf8 = utf8;
    }

    public androidx.emoji2.text.flatbuffer.StringVector __assign(int value, int value2, java.nio.ByteBuffer byteBuffer) {
        this.__reset(value, value2, byteBuffer);
        return this;
    }

    public String get(int value) {
        int value2 = this.__element(value);
        java.nio.ByteBuffer byteBuffer = this.bb;
        androidx.emoji2.text.flatbuffer.Utf8 utf82 = this.utf8;
        return androidx.emoji2.text.flatbuffer.Table.__string(value2, byteBuffer, utf82);
    }
}
