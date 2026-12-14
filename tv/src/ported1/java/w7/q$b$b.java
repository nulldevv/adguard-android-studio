package w7;

/** constantValues.kt */
public final class q$b$b extends w7.q$b {
    public final w7.f a;

    public q$b$b(w7.f value) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) value, "value");
        this.a = value;
    }

    public final int a() {
        w7.f item = this.a;
        return item.c();
    }

    public final q7.b b() {
        w7.f item = this.a;
        return item.d();
    }

    public final w7.f c() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof w7.q$b$b;
            if (flag) {
                w7.q$b$b item = (w7.q$b$b) object;
                w7.f item2 = this.a;
                w7.f item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        w7.f item = this.a;
        return item.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NormalClass(value=");
        w7.f item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
