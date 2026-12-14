package c6;

/** ChaCha20Poly1305Parameters.java */
public final class A extends c6.c {
    public final c6.A$a a;

    public A(c6.A$a item) {
        super();
        this.a = item;
    }

    public static c6.A a(c6.A$a item) {
        return new c6.A(item);
    }

    public c6.A$a b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof c6.A;
        if (flag) {
            c6.A item = (c6.A) object;
            c6.A$a item2 = item.b();
            c6.A$a item3 = this.b();
            if (item2 != item3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        c6.A$a item = this.a;
        return java.util.Objects.hashCode((Object) item);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ChaCha20Poly1305 Parameters (variant: ");
        c6.A$a item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
