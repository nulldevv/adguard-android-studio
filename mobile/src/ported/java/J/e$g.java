package J;

/** HttpCertificateAssistant.kt */
public final class e$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J.e e;

    public e$g(J.e item) {
        super(1);
        this.e = item;
    }

    public final void a(String intermediateCertKeyPair) {
        kotlin.jvm.internal.p.g((Object) intermediateCertKeyPair, "intermediateCertKeyPair");
        J.e item = this.e;
        item.I(intermediateCertKeyPair);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
