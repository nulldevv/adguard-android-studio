package i7;

/** signatureEnhancement.kt */
public final class l$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final i7.l$a e;

    static {
        i7.l$a item = new i7.l$a();
        e = item;
    }

    public l$a() {
        super(1);
    }

    public final Boolean a(I7.w0 item) {
        I7.h0 item2 = ((I7.G) item).J0();
        R6.h item3 = item2.q();
        if (item3 != null) {
            q7.f item4 = ((R6.J) item3).getName();
            Q6.c item5 = Q6.c.a;
            q7.c item6 = item5.h();
            q7.f item7 = item6.g();
            boolean flag = kotlin.jvm.internal.p.a((Object) item4, (Object) item7);
            if (!flag) {
                return Boolean.valueOf(false);
            }
            q7.c item8 = y7.c.h((R6.m) item3);
            q7.c item9 = item5.h();
            boolean flag2 = kotlin.jvm.internal.p.a((Object) item8, (Object) item9);
            if (!flag2) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        return Boolean.FALSE;
    }

    public Object invoke(Object object) {
        I7.w0 item = (I7.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
