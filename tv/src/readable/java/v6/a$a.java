package v6;

import java.lang.reflect.Method;
import kotlin.jvm.internal.p;
import n6.i;

/** PlatformImplementations.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\b\b\u0010\u0006\u00a8\u0006\n"},
    d2 = {"Lv6/a$a;", "", "<init>", "()V", "Ljava/lang/reflect/Method;", "b", "Ljava/lang/reflect/Method;", "addSuppressed", "c", "getSuppressed", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public final class a$a {
    public static final a$a a = new a$a();
    public static final Method b;
    public static final Method c;

    static {
        Method[] methods = Throwable.class.getMethods();
        p.c(methods);
        int number = methods.length;
        byte octet = 0;
        int number2 = 0;

        Method method;
        Object value;
        while (true) {
            value = null;
            if (number2 >= number) {
                method = null;
                break;
            }

            method = methods[number2];
            if (p.a(method.getName(), "addSuppressed")) {
                Class[] parameterTypes = method.getParameterTypes();
                p.e(parameterTypes, "getParameterTypes(...)");
                if (p.a(i.i0(parameterTypes), Throwable.class)) {
                    break;
                }
            }

            number2++;
        }

        b = method;
        number = methods.length;
        number2 = octet;

        while (true) {
            method = (Method)value;
            if (number2 >= number) {
                break;
            }

            method = methods[number2];
            if (p.a(method.getName(), "getSuppressed")) {
                break;
            }

            number2++;
        }

        c = method;
    }
}
