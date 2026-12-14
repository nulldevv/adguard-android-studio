package i8;

/** CallableId.kt */
public final class a {
    public static final i8.a$a e;
    public static final i8.f f;
    public static final i8.c g;
    public final i8.c a;
    public final i8.c b;
    public final i8.f c;
    public final i8.c d;

    static {
        i8.a$a item = new i8.a$a((kotlin.jvm.internal.h) null);
        e = item;
        i8.f item2 = i8.h.l;
        f = item2;
        i8.c item3 = i8.c.k(item2);
        kotlin.jvm.internal.p.f((Object) item3, "topLevel(...)");
        g = item3;
    }

    public a(i8.c packageName, i8.c item, i8.f callableName, i8.c item2) {
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) callableName, "callableName");
        this.a = packageName;
        this.b = item;
        this.c = callableName;
        this.d = item2;
    }

    public a(i8.c item, i8.c item2, i8.f item3, i8.c item4, int value, kotlin.jvm.internal.h item5) {
        this(item, item2, item3, ((value & 8) != 0 ? null : item4));
    }

    public a(i8.c packageName, i8.f callableName) {
        this(packageName, (i8.c) null, callableName, (i8.c) null, 8, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) callableName, "callableName");
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof i8.a;
            if (flag) {
                i8.a item = (i8.a) object;
                i8.c item2 = this.a;
                i8.c item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    i8.c item4 = this.b;
                    i8.c item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                    if (flag3) {
                        i8.f item6 = this.c;
                        i8.f item7 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
                        if (flag4) {
                            i8.c item8 = this.d;
                            i8.c item9 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) item8, (Object) item9);
                            if (flag5) {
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
        return true;
    }

    public int hashCode() {
        i8.c item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        i8.c item2 = this.b;
        if (item2 != null) {
            int value3 = item2.hashCode();
            int value4 = (value2 + value3);
            int value5 = (value4 * 31);
            i8.f item3 = this.c;
            int value6 = item3.hashCode();
            int value7 = (value5 + value6);
            int value8 = (value7 * 31);
            i8.c item4 = this.d;
            if (item4 != null) {
                int value9 = item4.hashCode();
                return (value8 + value9);
            }
            return (value8 + 0);
        }
        int value10 = (value2 + 0);
        int value11 = (value10 * 31);
        i8.f item5 = this.c;
        int value12 = item5.hashCode();
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        i8.c item6 = this.d;
        if (item6 != null) {
            int value15 = item6.hashCode();
            return (value14 + value15);
        }
        return (value14 + 0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        i8.c item = this.a;
        String text = item.b();
        kotlin.jvm.internal.p.f((Object) text, "asString(...)");
        String text2 = N8.o.D(text, (char) 46, (char) 47, false, 4, (Object) null);
        stringBuilder.append(text2);
        stringBuilder.append("/");
        i8.c item2 = this.b;
        if (item2 == null) {
            i8.f item3 = this.c;
            stringBuilder.append((Object) item3);
            String text3 = stringBuilder.toString();
            kotlin.jvm.internal.p.f((Object) text3, "toString(...)");
            return text3;
        }
        stringBuilder.append((Object) item2);
        stringBuilder.append(".");
        i8.f item4 = this.c;
        stringBuilder.append((Object) item4);
        String text4 = stringBuilder.toString();
        kotlin.jvm.internal.p.f((Object) text4, "toString(...)");
        return text4;
    }
}
