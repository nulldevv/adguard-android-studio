package l8;

/** DescriptorRendererImpl.kt */
public final class d$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final l8.d$g e;

    static {
        l8.d$g item = new l8.d$g();
        e = item;
    }

    public d$g() {
        super(1);
    }

    public final Object a(A8.G it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof A8.X;
        if (!flag) {
            return it;
        }
        A8.X item = (A8.X) it;
        B8.n item2 = ((A8.e) item).S0();
        return item2;
    }

    public Object invoke(Object object) {
        A8.G item = (A8.G) object;
        return this.a(item);
    }
}
