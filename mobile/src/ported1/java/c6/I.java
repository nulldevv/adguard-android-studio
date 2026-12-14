package c6;

/** XChaCha20Poly1305Parameters.java */
public final class I extends c6.c {
    public final c6.I$a a;

    public I(c6.I$a item) {
        super();
        this.a = item;
    }

    public static c6.I a(c6.I$a item) {
        return new c6.I(item);
    }

    public c6.I$a b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof c6.I;
        if (flag) {
            c6.I item = (c6.I) object;
            c6.I$a item2 = item.b();
            c6.I$a item3 = this.b();
            if (item2 != item3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        c6.I$a item = this.a;
        return java.util.Objects.hashCode((Object) item);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("XChaCha20Poly1305 Parameters (variant: ");
        c6.I$a item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
