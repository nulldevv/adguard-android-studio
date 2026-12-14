package androidx.emoji2.text;

/** MetadataRepo.java */
class MetadataRepo$Node {
    private final android.util.SparseArray mChildren;
    private androidx.emoji2.text.TypefaceEmojiRasterizer mData;

    private MetadataRepo$Node() {
        this(1);
    }

    public MetadataRepo$Node(int value) {
        android.util.SparseArray sparseArray = new android.util.SparseArray(value);
        this.mChildren = sparseArray;
    }

    public androidx.emoji2.text.MetadataRepo$Node get(int value) {
        android.util.SparseArray sparseArray = this.mChildren;
        if (sparseArray != null) {
            Object object = sparseArray.get(value);
            return (androidx.emoji2.text.MetadataRepo$Node) object;
        }
        return null;
    }

    public final androidx.emoji2.text.TypefaceEmojiRasterizer getData() {
        return this.mData;
    }

    public void put(androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer, int value, int value2) {
        int value3 = typefaceEmojiRasterizer.getCodepointAt(value);
        androidx.emoji2.text.MetadataRepo$Node node = this.get(value3);
        if (node != null) {
            if (value2 <= value) {
                node.mData = typefaceEmojiRasterizer;
                return;
            }
            int value4 = (value + 1);
            node.put(typefaceEmojiRasterizer, value4, value2);
            return;
        }
        androidx.emoji2.text.MetadataRepo$Node node2 = new androidx.emoji2.text.MetadataRepo$Node();
        android.util.SparseArray sparseArray = this.mChildren;
        int value5 = typefaceEmojiRasterizer.getCodepointAt(value);
        sparseArray.put(value5, (Object) node2);
        if (value2 <= value) {
            node2.mData = typefaceEmojiRasterizer;
            return;
        }
        int value6 = (value + 1);
        node2.put(typefaceEmojiRasterizer, value6, value2);
    }
}
