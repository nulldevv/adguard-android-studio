package H;

/** HttpCertificateAssistant.kt */
public final class e$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H.e e;

    public e$f(H.e item) {
        super(1);
        this.e = item;
    }

    public final void a(String intermediateCertKeyPair) {
        kotlin.jvm.internal.p.f((Object) intermediateCertKeyPair, "intermediateCertKeyPair");
        H.e item = this.e;
        item.q(intermediateCertKeyPair);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        m6.E item = m6.E.a;
        return item;
    }
}
