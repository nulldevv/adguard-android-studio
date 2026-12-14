package I7;

/** JavaToKotlinClassMap.kt */
public final class c$a {
    public final i8.b a;
    public final i8.b b;
    public final i8.b c;

    public c$a(i8.b javaClass, i8.b kotlinReadOnly, i8.b kotlinMutable) {
        kotlin.jvm.internal.p.g((Object) javaClass, "javaClass");
        kotlin.jvm.internal.p.g((Object) kotlinReadOnly, "kotlinReadOnly");
        kotlin.jvm.internal.p.g((Object) kotlinMutable, "kotlinMutable");
        this.a = javaClass;
        this.b = kotlinReadOnly;
        this.c = kotlinMutable;
    }

    public final i8.b a() {
        return this.a;
    }

    public final i8.b b() {
        return this.b;
    }

    public final i8.b c() {
        return this.c;
    }

    public final i8.b d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I7.c$a;
            if (flag) {
                I7.c$a item = (I7.c$a) object;
                i8.b item2 = this.a;
                i8.b item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    i8.b item4 = this.b;
                    i8.b item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                    if (flag3) {
                        i8.b item6 = this.c;
                        i8.b item7 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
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
        i8.b item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        i8.b item2 = this.b;
        int value3 = item2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        i8.b item3 = this.c;
        int value6 = item3.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlatformMutabilityMapping(javaClass=");
        i8.b item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(", kotlinReadOnly=");
        i8.b item2 = this.b;
        stringBuilder.append((Object) item2);
        stringBuilder.append(", kotlinMutable=");
        i8.b item3 = this.c;
        stringBuilder.append((Object) item3);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
