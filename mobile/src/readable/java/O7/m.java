package O7;

import P7.d;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.p;

/** ReflectKotlinClass.kt */
public final class m {
    public static final m a = new m();

    public final String a(Constructor constructor) {
        p.g(constructor, "constructor");
        StringBuilder builder = new StringBuilder();
        builder.append("(");
        Class[] parameterTypes = constructor.getParameterTypes();
        p.f(parameterTypes, "getParameterTypes(...)");

        for (Object elementOfvar5 : parameterTypes) {
            Class type = (Class) elementOfvar5;
            p.d(type);
            builder.append(d.b(type));
        }

        builder.append(")V");
        String text = builder.toString();
        p.f(text, "toString(...)");
        return text;
    }

    public final String b(Field field) {
        p.g(field, "field");
        Class type = field.getType();
        p.f(type, "getType(...)");
        return d.b(type);
    }

    public final String c(Method method) {
        p.g(method, "method");
        StringBuilder builder = new StringBuilder();
        builder.append("(");
        Class[] parameterTypes = method.getParameterTypes();
        p.f(parameterTypes, "getParameterTypes(...)");

        for (Object elementOfvar6 : parameterTypes) {
            Class type = (Class) elementOfvar6;
            p.d(type);
            builder.append(d.b(type));
        }

        builder.append(")");
        Class returnType = method.getReturnType();
        p.f(returnType, "getReturnType(...)");
        builder.append(d.b(returnType));
        String text = builder.toString();
        p.f(text, "toString(...)");
        return text;
    }
}
