package L1;

/** UserscriptJsonDto_N93_3707ec4543.kt */
public final class N implements X3.b {
    public static final L1.N$a k;
    public final L1.O e;
    public final String i;
    public final String j;

    static {
        L1.N$a item = new L1.N$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public N(L1.O item, String text, String text2) {
        this.e = item;
        this.i = text;
        this.j = text2;
    }

    public final L1.O a() {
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
            boolean flag = object instanceof L1.N;
            if (flag) {
                L1.N item = (L1.N) object;
                L1.O item2 = this.e;
                L1.O item3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    String text = this.i;
                    String text2 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag3) {
                        String text3 = this.j;
                        String text4 = item.j;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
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
        L1.O item = this.e;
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

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L1.O item = this.e;
        if (item == null) {
            String text = this.i;
            view.e("pathToJsonMeta", text);
            String text2 = this.j;
            view.e("pathToSource", text2);
            return;
        }
        view.c("meta", (X3.b) item);
        String text3 = this.i;
        view.e("pathToJsonMeta", text3);
        String text4 = this.j;
        view.e("pathToSource", text4);
    }

    public String toString() {
        L1.O item = this.e;
        String text = this.i;
        String text2 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UserscriptJsonDto_N93_3707ec4543(meta=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", pathToJsonMeta=");
        stringBuilder.append(text);
        stringBuilder.append(", pathToSource=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
