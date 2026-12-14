package w7;

/** constantValues.kt */
public final class q$b$a extends w7.q$b {
    public final I7.G a;

    public q$b$a(I7.G type) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) type, "type");
        this.a = type;
    }

    public final I7.G a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof w7.q$b$a;
            if (flag) {
                w7.q$b$a item = (w7.q$b$a) object;
                I7.G item2 = this.a;
                I7.G item3 = item.a;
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
        I7.G item = this.a;
        return item.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LocalClass(type=");
        I7.G item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
