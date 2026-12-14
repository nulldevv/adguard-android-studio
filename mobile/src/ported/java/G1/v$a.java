package G1;

/** PlusState_N85_7efee084.kt */
public final class v$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G1.v e;

    public v$a(G1.v item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b obj) {
        kotlin.jvm.internal.p.g((Object) obj, "obj");
        G1.v item = this.e;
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
