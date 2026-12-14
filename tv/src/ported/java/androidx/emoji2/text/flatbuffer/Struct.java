package androidx.emoji2.text.flatbuffer;

/** Struct.java */
public class Struct {
    protected java.nio.ByteBuffer bb;
    protected int bb_pos;

    public Struct() {}

    public void __reset() {
        this.__reset(0, (java.nio.ByteBuffer) null);
    }

    public void __reset(int value, java.nio.ByteBuffer byteBuffer) {
        this.bb = byteBuffer;
        if (byteBuffer == null) {
            this.bb_pos = 0;
            return;
        }
        this.bb_pos = value;
    }
}
