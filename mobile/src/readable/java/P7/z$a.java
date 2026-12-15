package P7;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** ReflectJavaType.kt */
public final class z$a {
    public z$a() {
    }

    public z$a(h value) {
        this();
    }

    public final z a(Type type) {
        p.g(type, "type");
        boolean flag = type instanceof Class;
        if (flag) {
            Class type2 = (Class)type;
            if (type2.isPrimitive()) {
                x value = new x(type2);
                return value;
            }
        }

        Object value2;
        if (!(type instanceof GenericArrayType) && (!flag || !((Class)type).isArray())) {
            if (type instanceof WildcardType) {
                value2 = new C((WildcardType)type);
            } else {
                value2 = new n(type);
            }
        } else {
            value2 = new k(type);
        }

        return (z)value2;
    }
}
