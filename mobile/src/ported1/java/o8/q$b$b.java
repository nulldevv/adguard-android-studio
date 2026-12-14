package o8;

/** constantValues.kt */
public final class q$b$b extends o8.q$b {
    public final o8.f a;

    public q$b$b(o8.f value) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) value, "value");
        this.a = value;
    }

    public final int a() {
        o8.f item = this.a;
        return item.c();
    }

    public final i8.b b() {
        o8.f item = this.a;
        return item.d();
    }

    public final o8.f c() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o8.q$b$b;
            if (flag) {
                o8.q$b$b item = (o8.q$b$b) object;
                o8.f item2 = this.a;
                o8.f item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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
        o8.f item = this.a;
        return item.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NormalClass(value=");
        o8.f item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
