package Q3;

/** HttpResponseJsonResult.kt */
public final class m$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final X3.c e;
    public final X3.a i;

    public m$a(X3.c item, X3.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Object a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        X3.c item = this.e;
        X3.a item2 = this.i;
        return item.b(it, item2);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        return this.a(text);
    }
}
