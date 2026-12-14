package H;

/** CertKeyPair.kt */
public final class a {
    public final byte[][] a;

    public a(byte[][] pair) {
        kotlin.jvm.internal.p.f((Object) pair, "pair");
        this.a = pair;
    }

    public final byte[] a() {
        byte[][] array = this.a;
        return array[0];
    }

    public final byte[][] b() {
        return this.a;
    }

    public final byte[] c() {
        byte[][] array = this.a;
        return array[1];
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H.a;
            if (flag) {
                byte[][] array = this.a;
                H.a item = (H.a) object;
                byte[][] array2 = item.a;
                boolean flag2 = n6.i.d((Object[]) array, (Object[]) array2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        byte[][] array = this.a;
        return n6.i.b((Object[]) array);
    }
}
