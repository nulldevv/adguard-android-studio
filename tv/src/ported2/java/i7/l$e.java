package i7;

/** signatureEnhancement.kt */
public final class l$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final i7.l$e e;

    static {
        i7.l$e item = new i7.l$e();
        e = item;
    }

    public l$e() {
        super(1);
    }

    public final Boolean a(I7.w0 it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof I7.N;
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        I7.w0 item = (I7.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
