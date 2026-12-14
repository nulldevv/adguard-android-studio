package androidx.emoji2.text.flatbuffer;

/** FlexBuffers.java */
public class FlexBuffers$TypedVector extends androidx.emoji2.text.flatbuffer.FlexBuffers$Vector {
    private static final androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector EMPTY_VECTOR;
    private final int elemType;

    static {
        androidx.emoji2.text.flatbuffer.ReadBuf readBuf = androidx.emoji2.text.flatbuffer.FlexBuffers.access$000();
        androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector typedVector = new androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector(readBuf, 1, 1, 1);
        EMPTY_VECTOR = typedVector;
    }

    public FlexBuffers$TypedVector(androidx.emoji2.text.flatbuffer.ReadBuf readBuf, int value, int value2, int value3) {
        super(readBuf, value, value2);
        this.elemType = value3;
    }

    public static androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector empty() {
        return androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector.EMPTY_VECTOR;
    }

    public androidx.emoji2.text.flatbuffer.FlexBuffers$Reference get(int value) {
        int value2 = this.size();
        if (value < value2) {
            int value3 = this.end;
            int value4 = this.byteWidth;
            int value5 = (value * value4);
            int value6 = (value3 + value5);
            androidx.emoji2.text.flatbuffer.ReadBuf readBuf = this.bb;
            int value7 = this.byteWidth;
            int value8 = this.elemType;
            androidx.emoji2.text.flatbuffer.FlexBuffers$Reference reference = new androidx.emoji2.text.flatbuffer.FlexBuffers$Reference(readBuf, value6, value7, 1, value8);
            return reference;
        }
        return androidx.emoji2.text.flatbuffer.FlexBuffers$Reference.access$600();
    }

    public int getElemType() {
        return this.elemType;
    }

    public boolean isEmptyVector() {
        androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector typedVector = androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector.EMPTY_VECTOR;
        if (this != typedVector) {
            return false;
        }
        return true;
    }
}
