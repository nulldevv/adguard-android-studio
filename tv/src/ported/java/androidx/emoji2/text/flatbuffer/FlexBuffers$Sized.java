package androidx.emoji2.text.flatbuffer;

/** FlexBuffers.java */
abstract class FlexBuffers$Sized extends androidx.emoji2.text.flatbuffer.FlexBuffers$Object {
    protected final int size;

    public FlexBuffers$Sized(androidx.emoji2.text.flatbuffer.ReadBuf readBuf, int value, int value2) {
        super(readBuf, value, value2);
        androidx.emoji2.text.flatbuffer.ReadBuf readBuf2 = this.bb;
        int value3 = (value - value2);
        int value4 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(readBuf2, value3, value2);
        this.size = value4;
    }

    public int size() {
        return this.size;
    }
}
