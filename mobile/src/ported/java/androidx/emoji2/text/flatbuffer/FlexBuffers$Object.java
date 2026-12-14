package androidx.emoji2.text.flatbuffer;

/** FlexBuffers.java */
abstract class FlexBuffers$Object {
    androidx.emoji2.text.flatbuffer.ReadBuf bb;
    int byteWidth;
    int end;

    public FlexBuffers$Object(androidx.emoji2.text.flatbuffer.ReadBuf readBuf, int value, int value2) {
        this.bb = readBuf;
        this.end = value;
        this.byteWidth = value2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(128);
        StringBuilder stringBuilder2 = this.toString(stringBuilder);
        return stringBuilder2.toString();
    }

    public abstract StringBuilder toString(StringBuilder stringBuilder);
}
