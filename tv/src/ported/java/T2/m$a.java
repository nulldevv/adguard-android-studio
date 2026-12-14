package T2;

/** HttpResponseJsonResult.kt */
public final class m$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a3.c e;
    public final a3.a i;

    public m$a(a3.c item, a3.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Object a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        a3.c item = this.e;
        a3.a item2 = this.i;
        return item.a(it, item2);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        return this.a(text);
    }
}
