package M7;

/** AbstractTypeAliasDescriptor.kt */
public final class d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final M7.d e;

    public d$c(M7.d item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(A8.w0 item) {
        kotlin.jvm.internal.p.d((Object) item);
        boolean flag = A8.I.a((A8.G) item);
        if (flag) {
            return Boolean.valueOf(false);
        }
        M7.d item2 = this.e;
        A8.h0 item3 = ((A8.G) item).J0();
        J7.h item4 = item3.r();
        boolean flag2 = item4 instanceof J7.g0;
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        J7.g0 item5 = (J7.g0) item4;
        J7.m item6 = ((J7.n) item5).b();
        boolean flag3 = kotlin.jvm.internal.p.b((Object) item6, (Object) item2);
        if (flag3) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        A8.w0 item = (A8.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
