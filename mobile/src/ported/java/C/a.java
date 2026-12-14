package C;

/** Extension.kt */
public final class a implements X3.b {
    public static final C.a$a n;
    public static final C3.n o;
    public final String e;
    public boolean i;
    public final String j;
    public final String k;
    public final C.c l;
    public final long m;

    static {
        C.a$a item = new C.a$a((kotlin.jvm.internal.h) null);
        n = item;
        C3.q item2 = C3.q.a;
        Class type = C.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        o = item3;
    }

    public a(String text, boolean flag, String source, String metaInJson, C.c meta, long value) {
        kotlin.jvm.internal.p.g((Object) source, "source");
        kotlin.jvm.internal.p.g((Object) metaInJson, "metaInJson");
        kotlin.jvm.internal.p.g((Object) meta, "meta");
        this.e = text;
        this.i = flag;
        this.j = source;
        this.k = metaInJson;
        this.l = meta;
        this.m = value;
    }

    public static final C3.n a() {
        return C.a.o;
    }

    public final boolean b() {
        return this.i;
    }

    public final long c() {
        return this.m;
    }

    public final C.c d() {
        return this.l;
    }

    public final String e() {
        return this.k;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof C.a;
            if (flag) {
                C.a item = (C.a) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    boolean flag3 = this.i;
                    boolean flag4 = item.i;
                    if (flag3 == flag4) {
                        String text3 = this.j;
                        String text4 = item.j;
                        boolean flag5 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                        if (flag5) {
                            String text5 = this.k;
                            String text6 = item.k;
                            boolean flag6 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
                            if (flag6) {
                                C.c item2 = this.l;
                                C.c item3 = item.l;
                                boolean flag7 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                                if (flag7) {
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
        return this.j;
    }

    public final String g() {
        return this.e;
    }

    public final void h(boolean flag) {
        this.i = flag;
    }

    public int hashCode() {
        String text = this.e;
        if (text != null) {
            int value = text.hashCode();
            int value2 = (value * 31);
            boolean flag = this.i;
            int value3 = Boolean.hashCode(flag);
            int value4 = (value2 + value3);
            int value5 = (value4 * 31);
            String text2 = this.j;
            int value6 = text2.hashCode();
            int value7 = (value5 + value6);
            int value8 = (value7 * 31);
            String text3 = this.k;
            int value9 = text3.hashCode();
            int value10 = (value8 + value9);
            int value11 = (value10 * 31);
            C.c item = this.l;
            int value12 = item.hashCode();
            int value13 = (value11 + value12);
            int value14 = (value13 * 31);
            long value15 = this.m;
            int value16 = Long.hashCode(value15);
            return (value14 + value16);
        }
        int value17 = (0 * 31);
        boolean flag2 = this.i;
        int value18 = Boolean.hashCode(flag2);
        int value19 = (value17 + value18);
        int value20 = (value19 * 31);
        String text4 = this.j;
        int value21 = text4.hashCode();
        int value22 = (value20 + value21);
        int value23 = (value22 * 31);
        String text5 = this.k;
        int value24 = text5.hashCode();
        int value25 = (value23 + value24);
        int value26 = (value25 * 31);
        C.c item2 = this.l;
        int value27 = item2.hashCode();
        int value28 = (value26 + value27);
        int value29 = (value28 * 31);
        long value30 = this.m;
        int value31 = Long.hashCode(value30);
        return (value29 + value31);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("url", text);
        boolean flag = this.i;
        Boolean item = Boolean.valueOf(flag);
        view.o("enabled", item);
        String text2 = this.j;
        view.e("source", text2);
        String text3 = this.k;
        view.e("metaInJson", text3);
        C.c item2 = this.l;
        view.c("meta", (X3.b) item2);
        long value = this.m;
        Long item3 = Long.valueOf(value);
        view.f("lastTimeDownloaded", item3);
    }

    public String toString() {
        String text = this.e;
        boolean flag = this.i;
        String text2 = this.j;
        String text3 = this.k;
        C.c item = this.l;
        long value = this.m;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Extension(url=");
        stringBuilder.append(text);
        stringBuilder.append(", enabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", source=");
        stringBuilder.append(text2);
        stringBuilder.append(", metaInJson=");
        stringBuilder.append(text3);
        stringBuilder.append(", meta=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", lastTimeDownloaded=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
