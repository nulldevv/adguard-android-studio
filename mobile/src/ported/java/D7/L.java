package D7;

/** RuntimeTypeMapper.kt */
public final class L {
    private L() {}

    public static final String a(java.lang.reflect.Method method) {
        return D7.L.b(method);
    }

    public static final String b(java.lang.reflect.Method method) {
        StringBuilder stringBuilder = new StringBuilder();
        String text = method.getName();
        stringBuilder.append(text);
        Class[] array = method.getParameterTypes();
        kotlin.jvm.internal.p.f((Object) array, "getParameterTypes(...)");
        D7.L$a item = D7.L$a.e;
        String text2 = f7.i.e0((Object[]) array, (CharSequence) "", (CharSequence) "(", (CharSequence) ")", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item, 24, (Object) null);
        stringBuilder.append(text2);
        Class type = method.getReturnType();
        kotlin.jvm.internal.p.f((Object) type, "getReturnType(...)");
        String text3 = P7.d.b(type);
        stringBuilder.append(text3);
        return stringBuilder.toString();
    }
}
