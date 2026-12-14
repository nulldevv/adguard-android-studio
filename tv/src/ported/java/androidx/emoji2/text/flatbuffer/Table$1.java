package androidx.emoji2.text.flatbuffer;

/** Table.java */
class Table$1 implements java.util.Comparator {
    final androidx.emoji2.text.flatbuffer.Table this$0;
    final java.nio.ByteBuffer val$bb;

    public Table$1(androidx.emoji2.text.flatbuffer.Table table, java.nio.ByteBuffer byteBuffer) {
        this.this$0 = table;
        this.val$bb = byteBuffer;
    }

    public int compare(Integer integer, Integer integer2) {
        androidx.emoji2.text.flatbuffer.Table table = this.this$0;
        java.nio.ByteBuffer byteBuffer = this.val$bb;
        return table.keysCompare(integer, integer2, byteBuffer);
    }

    public int compare(Object object, Object object2) {
        Integer integer = (Integer) object;
        Integer integer2 = (Integer) object2;
        return this.compare(integer, integer2);
    }
}
