package U6;

/** AbstractTypeAliasDescriptor.kt */
public final class d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final U6.d e;

    public d$c(U6.d item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(I7.w0 item) {
        kotlin.jvm.internal.p.c((Object) item);
        boolean flag = I7.I.a((I7.G) item);
        if (flag) {
            return Boolean.valueOf(false);
        }
        U6.d item2 = this.e;
        I7.h0 item3 = ((I7.G) item).J0();
        R6.h item4 = item3.q();
        boolean flag2 = item4 instanceof R6.g0;
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        R6.g0 item5 = (R6.g0) item4;
        R6.m item6 = ((R6.n) item5).b();
        boolean flag3 = kotlin.jvm.internal.p.a((Object) item6, (Object) item2);
        if (flag3) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        I7.w0 item = (I7.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
