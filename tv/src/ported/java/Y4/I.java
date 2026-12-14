package Y4;

/** XChaCha20Poly1305Parameters.java */
public final class I extends Y4.c {
    public final Y4.I$a a;

    public I(Y4.I$a item) {
        super();
        this.a = item;
    }

    public static Y4.I a(Y4.I$a item) {
        return new Y4.I(item);
    }

    public Y4.I$a b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof Y4.I;
        if (flag) {
            Y4.I item = (Y4.I) object;
            Y4.I$a item2 = item.b();
            Y4.I$a item3 = this.b();
            if (item2 != item3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        Y4.I$a item = this.a;
        return java.util.Objects.hashCode((Object) item);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("XChaCha20Poly1305 Parameters (variant: ");
        Y4.I$a item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
