package a8;

/** signatureEnhancement.kt */
public final class l$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final a8.l$e e;

    static {
        a8.l$e item = new a8.l$e();
        e = item;
    }

    public l$e() {
        super(1);
    }

    public final Boolean a(A8.w0 it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof A8.N;
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        A8.w0 item = (A8.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
