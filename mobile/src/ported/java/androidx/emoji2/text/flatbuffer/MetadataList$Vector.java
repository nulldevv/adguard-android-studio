package androidx.emoji2.text.flatbuffer;

/** MetadataList.java */
public final class MetadataList$Vector extends androidx.emoji2.text.flatbuffer.BaseVector {
    public MetadataList$Vector() {
        super();
    }

    public androidx.emoji2.text.flatbuffer.MetadataList$Vector __assign(int value, int value2, java.nio.ByteBuffer byteBuffer) {
        this.__reset(value, value2, byteBuffer);
        return this;
    }

    public androidx.emoji2.text.flatbuffer.MetadataList get(int value) {
        androidx.emoji2.text.flatbuffer.MetadataList metadataList = new androidx.emoji2.text.flatbuffer.MetadataList();
        return this.get(metadataList, value);
    }

    public androidx.emoji2.text.flatbuffer.MetadataList get(androidx.emoji2.text.flatbuffer.MetadataList metadataList, int value) {
        int value2 = this.__element(value);
        java.nio.ByteBuffer byteBuffer = this.bb;
        int value3 = androidx.emoji2.text.flatbuffer.MetadataList.access$000(value2, byteBuffer);
        java.nio.ByteBuffer byteBuffer2 = this.bb;
        return metadataList.__assign(value3, byteBuffer2);
    }
}
