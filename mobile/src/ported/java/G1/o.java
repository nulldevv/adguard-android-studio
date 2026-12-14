package G1;

/** OptionalHolder_N85_7efee084.kt */
public final class o implements X3.b {
    public static final G1.o$a i;
    public X3.b e;

    static {
        G1.o$a item = new G1.o$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public o(X3.b item) {
        this.e = item;
    }

    public final X3.b a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof G1.o;
            if (flag) {
                G1.o item = (G1.o) object;
                X3.b item2 = this.e;
                X3.b item3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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
        X3.b item = this.e;
        if (item != null) {
            return item.hashCode();
        }
        return 0;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        X3.b item = this.e;
        if (item == null) {
            return;
        }
        view.c("value", item);
    }

    public String toString() {
        X3.b item = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OptionalHolder_N85_7efee084(value=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
