package J;

/** HttpCertificateAssistant.kt */
public final class e$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J.e e;

    public e$h(J.e item) {
        super(1);
        this.e = item;
    }

    public final void a(String personalCertKeyPair) {
        kotlin.jvm.internal.p.g((Object) personalCertKeyPair, "personalCertKeyPair");
        J.e item = this.e;
        item.H(personalCertKeyPair);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
