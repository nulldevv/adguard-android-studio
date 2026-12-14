package j7;

/** SignatureBuildingComponents.kt */
public final class A$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final j7.A$a e;

    static {
        j7.A$a item = new j7.A$a();
        e = item;
    }

    public A$a() {
        super(1);
    }

    public final CharSequence a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        j7.A item = j7.A.a;
        String text = j7.A.a(item, it);
        return text;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        CharSequence charSequence = this.a(text);
        return charSequence;
    }
}
