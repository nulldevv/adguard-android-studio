package S6;

/** annotationUtil.kt */
public final class f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final O6.h e;

    public f$a(O6.h item) {
        super(1);
        this.e = item;
    }

    public final I7.G a(R6.H module) {
        kotlin.jvm.internal.p.f((Object) module, "module");
        O6.h item = module.n();
        I7.x0 item2 = I7.x0.INVARIANT;
        O6.h item3 = this.e;
        I7.O item4 = item3.W();
        I7.O item5 = item.l(item2, (I7.G) item4);
        kotlin.jvm.internal.p.e((Object) item5, "getArrayType(...)");
        return item5;
    }

    public Object invoke(Object object) {
        R6.H item = (R6.H) object;
        I7.G item2 = this.a(item);
        return item2;
    }
}
