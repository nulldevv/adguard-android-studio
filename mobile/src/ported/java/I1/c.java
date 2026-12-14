package I1;

/** OptionalHolder_N90_53d8b62d.kt */
public final class c implements X3.b {
    public static final I1.c$a i;
    public X3.b e;

    static {
        I1.c$a item = new I1.c$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public c() {
        this((X3.b) null, 1, (kotlin.jvm.internal.h) null);
    }

    public c(X3.b item) {
        this.e = item;
    }

    public c(X3.b item, int value, kotlin.jvm.internal.h item2) {
        this(((value & 1) != 0 ? null : item));
    }

    public final X3.b a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I1.c;
            if (flag) {
                I1.c item = (I1.c) object;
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
        stringBuilder.append("OptionalHolder_N90_53d8b62d(value=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
