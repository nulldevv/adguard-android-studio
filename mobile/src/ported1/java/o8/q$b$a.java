package o8;

/** constantValues.kt */
public final class q$b$a extends o8.q$b {
    public final A8.G a;

    public q$b$a(A8.G type) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) type, "type");
        this.a = type;
    }

    public final A8.G a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o8.q$b$a;
            if (flag) {
                o8.q$b$a item = (o8.q$b$a) object;
                A8.G item2 = this.a;
                A8.G item3 = item.a;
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
        A8.G item = this.a;
        return item.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LocalClass(type=");
        A8.G item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
