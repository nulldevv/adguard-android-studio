package kotlin.jvm.internal;

/** ReflectionFactory.java */
public class H {
    public H() {}

    public I6.f a(kotlin.jvm.internal.m item) {
        return item;
    }

    public kotlin.reflect.KClass b(Class type) {
        kotlin.jvm.internal.f item = new kotlin.jvm.internal.f(type);
        return item;
    }

    public I6.e c(Class type, String text) {
        kotlin.jvm.internal.x item = new kotlin.jvm.internal.x(type, text);
        return item;
    }

    public I6.h d(kotlin.jvm.internal.s item) {
        return item;
    }

    public I6.i e(kotlin.jvm.internal.u item) {
        return item;
    }

    public I6.l f(kotlin.jvm.internal.y item) {
        return item;
    }

    public I6.m g(kotlin.jvm.internal.A item) {
        return item;
    }

    public String h(kotlin.jvm.internal.l item) {
        Class type = item.getClass();
        java.lang.reflect.Type[] array = type.getGenericInterfaces();
        java.lang.reflect.Type type2 = array[0];
        String text = type2.toString();
        boolean flag = text.startsWith("kotlin.jvm.functions.");
        if (!flag) {
            return text;
        }
        return text.substring(21);
    }

    public String i(kotlin.jvm.internal.r item) {
        return this.h((kotlin.jvm.internal.l) item);
    }
}
