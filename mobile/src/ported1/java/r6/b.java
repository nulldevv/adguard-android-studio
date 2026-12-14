package r6;

/** SecretBytes.java */
public final class b {
    public final r6.a a;

    public b(r6.a item) {
        this.a = item;
    }

    public static r6.b a(byte[] array, b6.y item) {
        if (item == null) {
            NullPointerException nullPointerException = new NullPointerException("SecretKeyAccess required");
            throw nullPointerException;
        }
        r6.a item2 = r6.a.a(array);
        return new r6.b(item2);
    }

    public int b() {
        r6.a item = this.a;
        return item.c();
    }
}
