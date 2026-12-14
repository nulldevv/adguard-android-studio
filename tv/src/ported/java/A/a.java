package A;

/** Extension.kt */
public final class a implements a3.b {
    public static final A.a$a n;
    public static final F2.n o;
    public final String e;
    public boolean i;
    public final String j;
    public final String k;
    public final A.c l;
    public final long m;

    static {
        A.a$a item = new A.a$a((kotlin.jvm.internal.h) null);
        n = item;
        F2.q item2 = F2.q.a;
        Class type = A.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        o = item3;
    }

    public a(String text, boolean flag, String source, String metaInJson, A.c meta, long value) {
        kotlin.jvm.internal.p.f((Object) source, "source");
        kotlin.jvm.internal.p.f((Object) metaInJson, "metaInJson");
        kotlin.jvm.internal.p.f((Object) meta, "meta");
        this.e = text;
        this.i = flag;
        this.j = source;
        this.k = metaInJson;
        this.l = meta;
        this.m = value;
    }

    public static final F2.n a() {
        return A.a.o;
    }

    public final boolean b() {
        return this.i;
    }

    public final long c() {
        return this.m;
    }

    public final A.c d() {
        return this.l;
    }

    public final String e() {
        return this.k;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof A.a;
            if (flag) {
                A.a item = (A.a) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    boolean flag3 = this.i;
                    boolean flag4 = item.i;
                    if (flag3 == flag4) {
                        String text3 = this.j;
                        String text4 = item.j;
                        boolean flag5 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                        if (flag5) {
                            String text5 = this.k;
                            String text6 = item.k;
                            boolean flag6 = kotlin.jvm.internal.p.a((Object) text5, (Object) text6);
                            if (flag6) {
                                A.c item2 = this.l;
                                A.c item3 = item.l;
                                boolean flag7 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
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
            A.c item = this.l;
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
        A.c item2 = this.l;
        int value27 = item2.hashCode();
        int value28 = (value26 + value27);
        int value29 = (value28 * 31);
        long value30 = this.m;
        int value31 = Long.hashCode(value30);
        return (value29 + value31);
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = this.e;
        view.b("url", text);
        boolean flag = this.i;
        Boolean item = Boolean.valueOf(flag);
        view.l("enabled", item);
        String text2 = this.j;
        view.b("source", text2);
        String text3 = this.k;
        view.b("metaInJson", text3);
        A.c item2 = this.l;
        view.n("meta", (a3.b) item2);
        long value = this.m;
        Long item3 = Long.valueOf(value);
        view.c("lastTimeDownloaded", item3);
    }

    public String toString() {
        String text = this.e;
        boolean flag = this.i;
        String text2 = this.j;
        String text3 = this.k;
        A.c item = this.l;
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
