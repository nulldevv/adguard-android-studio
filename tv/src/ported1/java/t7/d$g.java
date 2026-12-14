package t7;

/** DescriptorRendererImpl.kt */
public final class d$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t7.d$g e;

    static {
        t7.d$g item = new t7.d$g();
        e = item;
    }

    public d$g() {
        super(1);
    }

    public final Object a(I7.G it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof I7.X;
        if (!flag) {
            return it;
        }
        I7.X item = (I7.X) it;
        J7.n item2 = ((I7.e) item).S0();
        return item2;
    }

    public Object invoke(Object object) {
        I7.G item = (I7.G) object;
        return this.a(item);
    }
}
