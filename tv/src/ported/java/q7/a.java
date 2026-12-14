package q7;

/** CallableId.kt */
public final class a {
    public static final q7.a$a e;
    public static final q7.f f;
    public static final q7.c g;
    public final q7.c a;
    public final q7.c b;
    public final q7.f c;
    public final q7.c d;

    static {
        q7.a$a item = new q7.a$a((kotlin.jvm.internal.h) null);
        e = item;
        q7.f item2 = q7.h.l;
        f = item2;
        q7.c item3 = q7.c.k(item2);
        kotlin.jvm.internal.p.e((Object) item3, "topLevel(...)");
        g = item3;
    }

    public a(q7.c packageName, q7.c item, q7.f callableName, q7.c item2) {
        kotlin.jvm.internal.p.f((Object) packageName, "packageName");
        kotlin.jvm.internal.p.f((Object) callableName, "callableName");
        this.a = packageName;
        this.b = item;
        this.c = callableName;
        this.d = item2;
    }

    public a(q7.c item, q7.c item2, q7.f item3, q7.c item4, int value, kotlin.jvm.internal.h item5) {
        this(item, item2, item3, ((value & 8) != 0 ? null : item4));
    }

    public a(q7.c packageName, q7.f callableName) {
        this(packageName, (q7.c) null, callableName, (q7.c) null, 8, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) packageName, "packageName");
        kotlin.jvm.internal.p.f((Object) callableName, "callableName");
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof q7.a;
            if (flag) {
                q7.a item = (q7.a) object;
                q7.c item2 = this.a;
                q7.c item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    q7.c item4 = this.b;
                    q7.c item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                    if (flag3) {
                        q7.f item6 = this.c;
                        q7.f item7 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) item6, (Object) item7);
                        if (flag4) {
                            q7.c item8 = this.d;
                            q7.c item9 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.a((Object) item8, (Object) item9);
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
        q7.c item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        q7.c item2 = this.b;
        if (item2 != null) {
            int value3 = item2.hashCode();
            int value4 = (value2 + value3);
            int value5 = (value4 * 31);
            q7.f item3 = this.c;
            int value6 = item3.hashCode();
            int value7 = (value5 + value6);
            int value8 = (value7 * 31);
            q7.c item4 = this.d;
            if (item4 != null) {
                int value9 = item4.hashCode();
                return (value8 + value9);
            }
            return (value8 + 0);
        }
        int value10 = (value2 + 0);
        int value11 = (value10 * 31);
        q7.f item5 = this.c;
        int value12 = item5.hashCode();
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        q7.c item6 = this.d;
        if (item6 != null) {
            int value15 = item6.hashCode();
            return (value14 + value15);
        }
        return (value14 + 0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        q7.c item = this.a;
        String text = item.b();
        kotlin.jvm.internal.p.e((Object) text, "asString(...)");
        String text2 = V7.o.D(text, (char) 46, (char) 47, false, 4, (Object) null);
        stringBuilder.append(text2);
        stringBuilder.append("/");
        q7.c item2 = this.b;
        if (item2 == null) {
            q7.f item3 = this.c;
            stringBuilder.append((Object) item3);
            String text3 = stringBuilder.toString();
            kotlin.jvm.internal.p.e((Object) text3, "toString(...)");
            return text3;
        }
        stringBuilder.append((Object) item2);
        stringBuilder.append(".");
        q7.f item4 = this.c;
        stringBuilder.append((Object) item4);
        String text4 = stringBuilder.toString();
        kotlin.jvm.internal.p.e((Object) text4, "toString(...)");
        return text4;
    }
}
