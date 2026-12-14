package H;

/** HttpCertificateAssistant.kt */
public final class e$i extends kotlin.jvm.internal.n implements B6.a {
    public e$i(Object object) {
        super(0, object, H.e.class, "getOrCreatePersonalCertKeyPair", "getOrCreatePersonalCertKeyPair()Lcom/adguard/android/management/https/CertKeyPair;", 0);
    }

    public Object invoke() {
        H.a item = this.t();
        return item;
    }

    public final H.a t() {
        Object object = this.receiver;
        H.e item = (H.e) object;
        return H.e.c(item);
    }
}
