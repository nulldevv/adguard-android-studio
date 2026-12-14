package a8;

/** signatureEnhancement.kt */
public final class l$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final a8.l$a e;

    static {
        a8.l$a item = new a8.l$a();
        e = item;
    }

    public l$a() {
        super(1);
    }

    public final Boolean a(A8.w0 item) {
        A8.h0 item2 = ((A8.G) item).J0();
        J7.h item3 = item2.r();
        if (item3 != null) {
            i8.f item4 = ((J7.J) item3).getName();
            I7.c item5 = I7.c.a;
            i8.c item6 = item5.h();
            i8.f item7 = item6.g();
            boolean flag = kotlin.jvm.internal.p.b((Object) item4, (Object) item7);
            if (!flag) {
                return Boolean.valueOf(false);
            }
            i8.c item8 = q8.c.h((J7.m) item3);
            i8.c item9 = item5.h();
            boolean flag2 = kotlin.jvm.internal.p.b((Object) item8, (Object) item9);
            if (!flag2) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        return Boolean.FALSE;
    }

    public Object invoke(Object object) {
        A8.w0 item = (A8.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
