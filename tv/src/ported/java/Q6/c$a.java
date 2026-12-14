package Q6;

/** JavaToKotlinClassMap.kt */
public final class c$a {
    public final q7.b a;
    public final q7.b b;
    public final q7.b c;

    public c$a(q7.b javaClass, q7.b kotlinReadOnly, q7.b kotlinMutable) {
        kotlin.jvm.internal.p.f((Object) javaClass, "javaClass");
        kotlin.jvm.internal.p.f((Object) kotlinReadOnly, "kotlinReadOnly");
        kotlin.jvm.internal.p.f((Object) kotlinMutable, "kotlinMutable");
        this.a = javaClass;
        this.b = kotlinReadOnly;
        this.c = kotlinMutable;
    }

    public final q7.b a() {
        return this.a;
    }

    public final q7.b b() {
        return this.b;
    }

    public final q7.b c() {
        return this.c;
    }

    public final q7.b d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Q6.c$a;
            if (flag) {
                Q6.c$a item = (Q6.c$a) object;
                q7.b item2 = this.a;
                q7.b item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    q7.b item4 = this.b;
                    q7.b item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                    if (flag3) {
                        q7.b item6 = this.c;
                        q7.b item7 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) item6, (Object) item7);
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
        q7.b item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        q7.b item2 = this.b;
        int value3 = item2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        q7.b item3 = this.c;
        int value6 = item3.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlatformMutabilityMapping(javaClass=");
        q7.b item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(", kotlinReadOnly=");
        q7.b item2 = this.b;
        stringBuilder.append((Object) item2);
        stringBuilder.append(", kotlinMutable=");
        q7.b item3 = this.c;
        stringBuilder.append((Object) item3);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
