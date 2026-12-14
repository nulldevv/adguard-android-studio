package V;

/** FilterImpExEntry.kt */
public final class a implements X3.b, X3.a {
    public final V.b e;
    public String i;

    public a(V.b item, String text) {
        this.e = item;
        this.i = text;
    }

    public Object a(c4.a item) {
        V.a item2 = this.b(item);
        return item2;
    }

    public V.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        V.b$a item = V.b.t;
        Object object = view.q("meta", (X3.a) item);
        V.b item2 = (V.b) object;
        String text = view.p("relativePathToFilteringRules");
        return new V.a(item2, text);
    }

    public final V.b c() {
        return this.e;
    }

    public final String d() {
        return this.i;
    }

    public final void e(String text) {
        this.i = text;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof V.a;
            if (flag) {
                V.a item = (V.a) object;
                V.b item2 = this.e;
                V.b item3 = item.e;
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
        V.b item = this.e;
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
        V.b item = this.e;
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
        V.b item = this.e;
        String text = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilterImpExEntry(meta=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", relativePathToFilteringRules=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
