package T;

/** DnsFilterImpExEntry.kt */
public final class a implements X3.b {
    public static final T.a$a j;
    public final T.b e;
    public String i;

    static {
        T.a$a item = new T.a$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public a(T.b item, String text) {
        this.e = item;
        this.i = text;
    }

    public final T.b a() {
        return this.e;
    }

    public final String b() {
        return this.i;
    }

    public final void c(String text) {
        this.i = text;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof T.a;
            if (flag) {
                T.a item = (T.a) object;
                T.b item2 = this.e;
                T.b item3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    String text = this.i;
                    String text2 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        T.b item = this.e;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            String text = this.i;
            if (text != null) {
                int value3 = text.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        String text2 = this.i;
        if (text2 != null) {
            int value5 = text2.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        T.b item = this.e;
        if (item == null) {
            String text = this.i;
            view.e("relativePathToFilteringRules", text);
            return;
        }
        view.c("meta", (X3.b) item);
        String text2 = this.i;
        view.e("relativePathToFilteringRules", text2);
    }

    public String toString() {
        T.b item = this.e;
        String text = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DnsFilterImpExEntry(meta=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", relativePathToFilteringRules=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
