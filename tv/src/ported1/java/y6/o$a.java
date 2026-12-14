package y6;

/** ReadWrite.kt */
public final class o$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.ArrayList e;

    public o$a(java.util.ArrayList arrayList) {
        super(1);
        this.e = arrayList;
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        java.util.ArrayList arrayList = this.e;
        arrayList.add((Object) it);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        m6.E item = m6.E.a;
        return item;
    }
}
