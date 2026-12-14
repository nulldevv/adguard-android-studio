package N4;

/** EntityPositionInfo.kt */
public final class I {
    public final N4.S a;
    public final int b;

    public I(N4.S entity, int value) {
        kotlin.jvm.internal.p.g((Object) entity, "entity");
        this.a = entity;
        this.b = value;
    }

    public final N4.S a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N4.I;
            if (flag) {
                N4.I item = (N4.I) object;
                N4.S item2 = this.a;
                N4.S item3 = item.a;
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
        N4.S item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        int value3 = this.b;
        int value4 = Integer.hashCode(value3);
        return (value2 + value4);
    }

    public String toString() {
        N4.S item = this.a;
        int value = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("EntityPositionInfo(entity=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", entityPosition=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
