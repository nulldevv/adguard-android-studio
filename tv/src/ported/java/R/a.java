package R;

/** FilterImpExEntry.kt */
public final class a implements a3.b, a3.a {
    public final R.b e;
    public String i;

    public a(R.b item, String text) {
        this.e = item;
        this.i = text;
    }

    public Object a(f3.a item) {
        R.a item2 = this.b(item);
        return item2;
    }

    public R.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        R.b$a item = R.b.t;
        Object object = view.p("meta", (a3.a) item);
        R.b item2 = (R.b) object;
        String text = view.o("relativePathToFilteringRules");
        return new R.a(item2, text);
    }

    public final R.b c() {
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
            boolean flag = object instanceof R.a;
            if (flag) {
                R.a item = (R.a) object;
                R.b item2 = this.e;
                R.b item3 = item.e;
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
        R.b item = this.e;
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
        R.b item = this.e;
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
        R.b item = this.e;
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
