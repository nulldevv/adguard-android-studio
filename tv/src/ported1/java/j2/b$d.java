package j2;

/** IntegrationEmbryo.kt */
public final class b$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$d(Object object) {
        super(1, object, j2.b.class, "provideBundleSync", "provideBundleSync(B)Landroid/os/Bundle;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        byte value = number.byteValue();
        android.os.Bundle bundle = this.t(value);
        return bundle;
    }

    public final android.os.Bundle t(byte value) {
        Object object = this.receiver;
        j2.b item = (j2.b) object;
        return item.f2(value);
    }
}
