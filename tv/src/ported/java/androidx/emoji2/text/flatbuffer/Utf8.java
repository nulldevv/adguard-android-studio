package androidx.emoji2.text.flatbuffer;

/** Utf8.java */
public abstract class Utf8 {
    private static androidx.emoji2.text.flatbuffer.Utf8 DEFAULT;

    public Utf8() {}

    public static androidx.emoji2.text.flatbuffer.Utf8 getDefault() {
        androidx.emoji2.text.flatbuffer.Utf8 utf8 = androidx.emoji2.text.flatbuffer.Utf8.DEFAULT;
        if (utf8 != null) {
            return androidx.emoji2.text.flatbuffer.Utf8.DEFAULT;
        }
        androidx.emoji2.text.flatbuffer.Utf8Safe utf8Safe = new androidx.emoji2.text.flatbuffer.Utf8Safe();
        androidx.emoji2.text.flatbuffer.Utf8.DEFAULT = utf8Safe;
        return androidx.emoji2.text.flatbuffer.Utf8.DEFAULT;
    }

    public static void setDefault(androidx.emoji2.text.flatbuffer.Utf8 utf8) {
        androidx.emoji2.text.flatbuffer.Utf8.DEFAULT = utf8;
    }

    public abstract String decodeUtf8(java.nio.ByteBuffer byteBuffer, int value, int value2);

    public abstract void encodeUtf8(CharSequence charSequence, java.nio.ByteBuffer byteBuffer);

    public abstract int encodedLength(CharSequence charSequence);
}
