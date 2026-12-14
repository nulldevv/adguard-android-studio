package m6;

/** Standard.kt */
public final class m extends Error {
    public m() {
        this((String) null, 1, (kotlin.jvm.internal.h) null);
    }

    public m(String message) {
        super(message);
        kotlin.jvm.internal.p.f((Object) message, "message");
    }

    public m(String text, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? "An operation is not implemented." : text));
    }
}
