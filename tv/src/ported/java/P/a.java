package P;

/** DnsFilterImpExEntry.kt */
public final class a implements a3.b {
    public static final P.a$a j;
    public final P.b e;
    public String i;

    static {
        P.a$a item = new P.a$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public a(P.b item, String text) {
        this.e = item;
        this.i = text;
    }

    public final P.b a() {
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
            boolean flag = object instanceof P.a;
            if (flag) {
                P.a item = (P.a) object;
                P.b item2 = this.e;
                P.b item3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    String text = this.i;
                    String text2 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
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
        P.b item = this.e;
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

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        P.b item = this.e;
        if (item == null) {
            String text = this.i;
            view.b("relativePathToFilteringRules", text);
            return;
        }
        view.n("meta", (a3.b) item);
        String text2 = this.i;
        view.b("relativePathToFilteringRules", text2);
    }

    public String toString() {
        P.b item = this.e;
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
