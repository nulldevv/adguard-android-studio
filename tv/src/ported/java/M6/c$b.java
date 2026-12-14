package M6;

/** AnnotationConstructorCaller.kt */
public final class c$b extends kotlin.jvm.internal.r implements B6.a {
    public final Class e;
    public final java.util.Map i;

    public c$b(Class type, java.util.Map map) {
        super(0);
        this.e = type;
        this.i = map;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        Class type = this.e;
        java.util.Map map = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 64);
        String text = type.getCanonicalName();
        stringBuilder.append(text);
        java.util.Set set = map.entrySet();
        M6.c$b$a item = M6.c$b$a.e;
        n6.q.t0((Iterable) set, (Appendable) stringBuilder, (CharSequence) ", ", (CharSequence) "(", (CharSequence) ")", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item, 48, (Object) null);
        String text2 = stringBuilder.toString();
        kotlin.jvm.internal.p.e((Object) text2, "toString(...)");
        return text2;
    }
}
