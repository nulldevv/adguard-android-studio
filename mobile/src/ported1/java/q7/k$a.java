package q7;

/** FileReadWrite.kt */
public final class k$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.ArrayList e;

    public k$a(java.util.ArrayList arrayList) {
        super(1);
        this.e = arrayList;
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        java.util.ArrayList arrayList = this.e;
        arrayList.add((Object) it);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
