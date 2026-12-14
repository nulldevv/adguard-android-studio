package L6;

/** RuntimeTypeMapper.kt */
public final class L {
    private L() {}

    public static final String a(java.lang.reflect.Method method) {
        return L6.L.b(method);
    }

    public static final String b(java.lang.reflect.Method method) {
        StringBuilder stringBuilder = new StringBuilder();
        String text = method.getName();
        stringBuilder.append(text);
        Class[] array = method.getParameterTypes();
        kotlin.jvm.internal.p.e((Object) array, "getParameterTypes(...)");
        L6.L$a item = L6.L$a.e;
        String text2 = n6.i.b0((Object[]) array, (CharSequence) "", (CharSequence) "(", (CharSequence) ")", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item, 24, (Object) null);
        stringBuilder.append(text2);
        Class type = method.getReturnType();
        kotlin.jvm.internal.p.e((Object) type, "getReturnType(...)");
        String text3 = X6.d.b(type);
        stringBuilder.append(text3);
        return stringBuilder.toString();
    }
}
