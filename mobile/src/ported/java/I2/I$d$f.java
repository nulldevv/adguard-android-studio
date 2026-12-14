package I2;

/** HttpsInstallCaViewModel.kt */
public final class I$d$f implements I2.I$d {
    public final String a;

    public I$d$f() {
        this((String) null, 1, (kotlin.jvm.internal.h) null);
    }

    public I$d$f(String settingsLabelIdentifier) {
        kotlin.jvm.internal.p.g((Object) settingsLabelIdentifier, "settingsLabelIdentifier");
        this.a = settingsLabelIdentifier;
    }

    public I$d$f(String text, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? "ca_certificate" : text));
    }

    public final String a() {
        return this.a;
    }
}
