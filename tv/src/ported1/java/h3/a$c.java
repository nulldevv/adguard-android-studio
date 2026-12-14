package h3;

/** DecodedValue.kt */
public final class a$c extends h3.a {
    public final Object a;

    public a$c(Object rawValue) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f(rawValue, "rawValue");
        this.a = rawValue;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof h3.a$c;
            if (flag) {
                h3.a$c item = (h3.a$c) object;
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
        stringBuilder.append("Unrecognized(rawValue=");
        stringBuilder.append(object);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
