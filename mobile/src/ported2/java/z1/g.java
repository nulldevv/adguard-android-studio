package z1;

/** ExtensionInfo.kt */
public final class g implements X3.b {
    public static final z1.g$a n;
    public final String e;
    public String i;
    public String j;
    public String k;
    public boolean l;
    public long m;

    static {
        z1.g$a item = new z1.g$a((kotlin.jvm.internal.h) null);
        n = item;
    }

    public g() {
        this("", "", "", "", false, 0L);
    }

    public g(String name, String text, String sourcePath, String metaPath, boolean flag, long value) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) sourcePath, "sourcePath");
        kotlin.jvm.internal.p.g((Object) metaPath, "metaPath");
        this.e = name;
        this.i = text;
        this.j = sourcePath;
        this.k = metaPath;
        this.l = flag;
        this.m = value;
    }

    public final boolean a() {
        return this.l;
    }

    public final long b() {
        return this.m;
    }

    public final String c() {
        return this.k;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.j;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof z1.g;
            if (flag) {
                z1.g item = (z1.g) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.i;
                    String text4 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        String text5 = this.j;
                        String text6 = item.j;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
                        if (flag4) {
                            String text7 = this.k;
                            String text8 = item.k;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) text7, (Object) text8);
                            if (flag5) {
                                boolean flag6 = this.l;
                                boolean flag7 = item.l;
                                if (flag6 == flag7) {
                                    long value = this.m;
                                    long value2 = item.m;
                                    int value3 = Long.compare(value, value2);
                                    if (value3 == 0) {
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
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final String f() {
        return this.i;
    }

    public final void g(boolean flag) {
        this.l = flag;
    }

    public final void h(long value) {
        this.m = value;
    }

    public int hashCode() {
        String text = this.e;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.i;
        if (text2 != null) {
            int value3 = text2.hashCode();
            int value4 = (value2 + value3);
            int value5 = (value4 * 31);
            String text3 = this.j;
            int value6 = text3.hashCode();
            int value7 = (value5 + value6);
            int value8 = (value7 * 31);
            String text4 = this.k;
            int value9 = text4.hashCode();
            int value10 = (value8 + value9);
            int value11 = (value10 * 31);
            boolean flag = this.l;
            int value12 = Boolean.hashCode(flag);
            int value13 = (value11 + value12);
            int value14 = (value13 * 31);
            long value15 = this.m;
            int value16 = Long.hashCode(value15);
            return (value14 + value16);
        }
        int value17 = (value2 + 0);
        int value18 = (value17 * 31);
        String text5 = this.j;
        int value19 = text5.hashCode();
        int value20 = (value18 + value19);
        int value21 = (value20 * 31);
        String text6 = this.k;
        int value22 = text6.hashCode();
        int value23 = (value21 + value22);
        int value24 = (value23 * 31);
        boolean flag2 = this.l;
        int value25 = Boolean.hashCode(flag2);
        int value26 = (value24 + value25);
        int value27 = (value26 * 31);
        long value28 = this.m;
        int value29 = Long.hashCode(value28);
        return (value27 + value29);
    }

    public final void i(String text) {
        kotlin.jvm.internal.p.g((Object) text, "<set-?>");
        this.k = text;
    }

    public final void j(String text) {
        kotlin.jvm.internal.p.g((Object) text, "<set-?>");
        this.j = text;
    }

    public final void k(String text) {
        this.i = text;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("name", text);
        String text2 = this.i;
        view.e("url", text2);
        String text3 = this.j;
        view.e("sourcePath", text3);
        String text4 = this.k;
        view.e("metaPath", text4);
        boolean flag = this.l;
        Boolean item = Boolean.valueOf(flag);
        view.o("enabled", item);
        long value = this.m;
        Long item2 = Long.valueOf(value);
        view.f("lastUpdateTime", item2);
    }

    public String toString() {
        String text = this.e;
        String text2 = this.i;
        String text3 = this.j;
        String text4 = this.k;
        boolean flag = this.l;
        long value = this.m;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExtensionInfo(name=");
        stringBuilder.append(text);
        stringBuilder.append(", url=");
        stringBuilder.append(text2);
        stringBuilder.append(", sourcePath=");
        stringBuilder.append(text3);
        stringBuilder.append(", metaPath=");
        stringBuilder.append(text4);
        stringBuilder.append(", enabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", lastUpdateTime=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
