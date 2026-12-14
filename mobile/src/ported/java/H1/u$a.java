package H1;

/** PlusState_N86_4509e61d.kt */
public final class u$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H1.u e;

    public u$a(H1.u item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b obj) {
        kotlin.jvm.internal.p.g((Object) obj, "obj");
        H1.u item = this.e;
        String text = item.a();
        obj.e("licenseKey", text);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
