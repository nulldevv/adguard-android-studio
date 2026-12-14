package H7;

/** FunctionTypeKindExtractor.kt */
public final class g$b {
    public final H7.f a;
    public final int b;

    public g$b(H7.f kind, int value) {
        kotlin.jvm.internal.p.g((Object) kind, "kind");
        this.a = kind;
        this.b = value;
    }

    public final H7.f a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final H7.f c() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H7.g$b;
            if (flag) {
                H7.g$b item = (H7.g$b) object;
                H7.f item2 = this.a;
                H7.f item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    int value = this.b;
                    int value2 = item.b;
                    if (value == value2) {
                        return true;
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
        H7.f item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        int value3 = this.b;
        int value4 = Integer.hashCode(value3);
        return (value2 + value4);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("KindWithArity(kind=");
        H7.f item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(", arity=");
        int value = this.b;
        stringBuilder.append(value);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
