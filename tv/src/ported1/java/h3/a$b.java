package h3;

/** DecodedValue.kt */
public final class a$b extends h3.a {
    public final Object a;

    public a$b(Object value) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f(value, "value");
        this.a = value;
    }

    public final Object b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof h3.a$b;
            if (flag) {
                h3.a$b item = (h3.a$b) object;
                Object object2 = this.a;
                Object object3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a(object2, object3);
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
        Object object = this.a;
        return object.hashCode();
    }

    public String toString() {
        Object object = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Recognized(value=");
        stringBuilder.append(object);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
