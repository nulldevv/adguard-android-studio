package H;

/** HttpCertificateAssistant.kt */
public final class e$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H.e e;

    public e$g(H.e item) {
        super(1);
        this.e = item;
    }

    public final void a(String personalCertKeyPair) {
        kotlin.jvm.internal.p.f((Object) personalCertKeyPair, "personalCertKeyPair");
        H.e item = this.e;
        item.p(personalCertKeyPair);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        m6.E item = m6.E.a;
        return item;
    }
}
