package x1;

/** OptionalHolder_N90_53d8b62d.kt */
public final class c implements a3.b {
    public static final x1.c$a i;
    public a3.b e;

    static {
        x1.c$a item = new x1.c$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public c() {
        this((a3.b) null, 1, (kotlin.jvm.internal.h) null);
    }

    public c(a3.b item) {
        this.e = item;
    }

    public c(a3.b item, int value, kotlin.jvm.internal.h item2) {
        this(((value & 1) != 0 ? null : item));
    }

    public final a3.b a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof x1.c;
            if (flag) {
                x1.c item = (x1.c) object;
                a3.b item2 = this.e;
                a3.b item3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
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
        a3.b item = this.e;
        if (item != null) {
            return item.hashCode();
        }
        return 0;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        a3.b item = this.e;
        if (item == null) {
            return;
        }
        view.n("value", item);
    }

    public String toString() {
        a3.b item = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OptionalHolder_N90_53d8b62d(value=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
