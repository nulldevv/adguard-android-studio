package W6;

import X6.d;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.p;

/** ReflectKotlinClass.kt */
public final class m {
    public static final m a = new m();

    public final String a(Constructor constructor) {
        p.f(constructor, "constructor");
        StringBuilder builder = new StringBuilder();
        builder.append("(");
        Class[] parameterTypes = constructor.getParameterTypes();
        p.e(parameterTypes, "getParameterTypes(...)");

        for (Object elementOfvar5 : parameterTypes) {
            Class type = (Class) elementOfvar5;
            p.c(type);
            builder.append(d.b(type));
        }

        builder.append(")V");
        String text = builder.toString();
        p.e(text, "toString(...)");
        return text;
    }

    public final String b(Field field) {
        p.f(field, "field");
        Class type = field.getType();
        p.e(type, "getType(...)");
        return d.b(type);
    }

    public final String c(Method method) {
        p.f(method, "method");
        StringBuilder builder = new StringBuilder();
        builder.append("(");
        Class[] parameterTypes = method.getParameterTypes();
        p.e(parameterTypes, "getParameterTypes(...)");

        for (Object elementOfvar5 : parameterTypes) {
            Class type = (Class) elementOfvar5;
            p.c(type);
            builder.append(d.b(type));
        }

        builder.append(")");
        Class returnType = method.getReturnType();
        p.e(returnType, "getReturnType(...)");
        builder.append(d.b(returnType));
        String text = builder.toString();
        p.e(text, "toString(...)");
        return text;
    }
}
