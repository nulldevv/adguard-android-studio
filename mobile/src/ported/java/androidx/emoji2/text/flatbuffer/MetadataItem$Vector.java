package androidx.emoji2.text.flatbuffer;

/** MetadataItem.java */
public final class MetadataItem$Vector extends androidx.emoji2.text.flatbuffer.BaseVector {
    public MetadataItem$Vector() {
        super();
    }

    public androidx.emoji2.text.flatbuffer.MetadataItem$Vector __assign(int value, int value2, java.nio.ByteBuffer byteBuffer) {
        this.__reset(value, value2, byteBuffer);
        return this;
    }

    public androidx.emoji2.text.flatbuffer.MetadataItem get(int value) {
        androidx.emoji2.text.flatbuffer.MetadataItem metadataItem = new androidx.emoji2.text.flatbuffer.MetadataItem();
        return this.get(metadataItem, value);
    }

    public androidx.emoji2.text.flatbuffer.MetadataItem get(androidx.emoji2.text.flatbuffer.MetadataItem metadataItem, int value) {
        int value2 = this.__element(value);
        java.nio.ByteBuffer byteBuffer = this.bb;
        int value3 = androidx.emoji2.text.flatbuffer.MetadataItem.access$000(value2, byteBuffer);
        java.nio.ByteBuffer byteBuffer2 = this.bb;
        return metadataItem.__assign(value3, byteBuffer2);
    }
}
