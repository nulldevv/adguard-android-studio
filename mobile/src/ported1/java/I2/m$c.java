package I2;

/** AssistantViewModel.kt */
public final class m$c {
    public final String a;
    public final String b;
    public final t1.c c;
    public final long d;
    public final boolean e;

    public m$c(String domain, String normalizedDomain, t1.c item, long value, boolean flag) {
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        kotlin.jvm.internal.p.g((Object) normalizedDomain, "normalizedDomain");
        this.a = domain;
        this.b = normalizedDomain;
        this.c = item;
        this.d = value;
        this.e = flag;
    }

    public final boolean a() {
        return this.e;
    }

    public final t1.c b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public final long e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.m$c;
            if (flag) {
                I2.m$c item = (I2.m$c) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        t1.c item2 = this.c;
                        t1.c item3 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                        if (flag4) {
                            long value = this.d;
                            long value2 = item.d;
                            int value3 = Long.compare(value, value2);
                            if (value3 == 0) {
                                boolean flag5 = this.e;
                                boolean flag6 = item.e;
                                if (flag5 == flag6) {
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
        return true;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        t1.c item = this.c;
        if (item != null) {
            int value6 = item.hashCode();
            int value7 = (value5 + value6);
            int value8 = (value7 * 31);
            long value9 = this.d;
            int value10 = Long.hashCode(value9);
            int value11 = (value8 + value10);
            int value12 = (value11 * 31);
            boolean flag = this.e;
            int value13 = Boolean.hashCode(flag);
            return (value12 + value13);
        }
        int value14 = (value5 + 0);
        int value15 = (value14 * 31);
        long value16 = this.d;
        int value17 = Long.hashCode(value16);
        int value18 = (value15 + value17);
        int value19 = (value18 * 31);
        boolean flag2 = this.e;
        int value20 = Boolean.hashCode(flag2);
        return (value19 + value20);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        t1.c item = this.c;
        long value = this.d;
        boolean flag = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Website(domain=");
        stringBuilder.append(text);
        stringBuilder.append(", normalizedDomain=");
        stringBuilder.append(text2);
        stringBuilder.append(", company=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", time=");
        stringBuilder.append(value);
        stringBuilder.append(", blocked=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
