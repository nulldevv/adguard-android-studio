package androidx.emoji2.text.flatbuffer;

/** BaseVector.java */
public class BaseVector {
    protected java.nio.ByteBuffer bb;
    private int element_size;
    private int length;
    private int vector;

    public BaseVector() {}

    public int __element(int value) {
        int value2 = this.vector;
        int value3 = this.element_size;
        int value4 = (value * value3);
        return (value2 + value4);
    }

    public void __reset(int value, int value2, java.nio.ByteBuffer byteBuffer) {
        this.bb = byteBuffer;
        if (byteBuffer == null) {
            this.vector = 0;
            this.length = 0;
            this.element_size = 0;
            return;
        }
        this.vector = value;
        int value3 = (value + -4);
        int value4 = byteBuffer.getInt(value3);
        this.length = value4;
        this.element_size = value2;
    }

    public int __vector() {
        return this.vector;
    }

    public int length() {
        return this.length;
    }

    public void reset() {
        this.__reset(0, 0, (java.nio.ByteBuffer) null);
    }
}
