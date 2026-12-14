package n5;

/** SecretBytes.java */
public final class b {
    public final n5.a a;

    public b(n5.a item) {
        this.a = item;
    }

    public static n5.b a(byte[] array, X4.y item) {
        if (item == null) {
            NullPointerException nullPointerException = new NullPointerException("SecretKeyAccess required");
            throw nullPointerException;
        }
        n5.a item2 = n5.a.a(array);
        return new n5.b(item2);
    }

    public int b() {
        n5.a item = this.a;
        return item.c();
    }
}
