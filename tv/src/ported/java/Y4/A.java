package Y4;

/** ChaCha20Poly1305Parameters.java */
public final class A extends Y4.c {
    public final Y4.A$a a;

    public A(Y4.A$a item) {
        super();
        this.a = item;
    }

    public static Y4.A a(Y4.A$a item) {
        return new Y4.A(item);
    }

    public Y4.A$a b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof Y4.A;
        if (flag) {
            Y4.A item = (Y4.A) object;
            Y4.A$a item2 = item.b();
            Y4.A$a item3 = this.b();
            if (item2 != item3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        Y4.A$a item = this.a;
        return java.util.Objects.hashCode((Object) item);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ChaCha20Poly1305 Parameters (variant: ");
        Y4.A$a item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
