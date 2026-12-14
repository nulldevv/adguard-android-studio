package Q;

/** ExtensionImpExEntry.kt */
public final class a implements a3.b {
    public static final Q.a$a k;
    public final Q.b e;
    public final String i;
    public final String j;

    static {
        Q.a$a item = new Q.a$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public a(Q.b item, String text, String text2) {
        this.e = item;
        this.i = text;
        this.j = text2;
    }

    public final Q.b a() {
        return this.e;
    }

    public final String b() {
        return this.i;
    }

    public final String c() {
        return this.j;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Q.a;
            if (flag) {
                Q.a item = (Q.a) object;
                Q.b item2 = this.e;
                Q.b item3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    String text = this.i;
                    String text2 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                    if (flag3) {
                        String text3 = this.j;
                        String text4 = item.j;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                        if (flag4) {
                            return true;
                        }
                        return false;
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
        Q.b item = this.e;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            String text = this.i;
            if (text != null) {
                int value3 = text.hashCode();
                int value4 = (value2 + value3);
                int value5 = (value4 * 31);
                String text2 = this.j;
                if (text2 != null) {
                    int value6 = text2.hashCode();
                    return (value5 + value6);
                }
                return (value5 + 0);
            }
            int value7 = (value2 + 0);
            int value8 = (value7 * 31);
            String text3 = this.j;
            if (text3 != null) {
                int value9 = text3.hashCode();
                return (value8 + value9);
            }
            return (value8 + 0);
        }
        int value10 = (0 * 31);
        String text4 = this.i;
        if (text4 != null) {
            int value11 = text4.hashCode();
            int value12 = (value10 + value11);
            int value13 = (value12 * 31);
            String text5 = this.j;
            if (text5 != null) {
                int value14 = text5.hashCode();
                return (value13 + value14);
            }
            return (value13 + 0);
        }
        int value15 = (value10 + 0);
        int value16 = (value15 * 31);
        String text6 = this.j;
        if (text6 != null) {
            int value17 = text6.hashCode();
            return (value16 + value17);
        }
        return (value16 + 0);
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Q.b item = this.e;
        if (item == null) {
            String text = this.i;
            view.b("pathToJsonMeta", text);
            String text2 = this.j;
            view.b("pathToSource", text2);
            return;
        }
        view.n("meta", (a3.b) item);
        String text3 = this.i;
        view.b("pathToJsonMeta", text3);
        String text4 = this.j;
        view.b("pathToSource", text4);
    }

    public String toString() {
        Q.b item = this.e;
        String text = this.i;
        String text2 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExtensionImpExEntry(meta=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", pathToJsonMeta=");
        stringBuilder.append(text);
        stringBuilder.append(", pathToSource=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
