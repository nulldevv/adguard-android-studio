package b8;

/** SignatureBuildingComponents.kt */
public final class A$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final b8.A$a e;

    static {
        b8.A$a item = new b8.A$a();
        e = item;
    }

    public A$a() {
        super(1);
    }

    public final CharSequence a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        b8.A item = b8.A.a;
        String text = b8.A.a(item, it);
        return text;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        CharSequence charSequence = this.a(text);
        return charSequence;
    }
}
