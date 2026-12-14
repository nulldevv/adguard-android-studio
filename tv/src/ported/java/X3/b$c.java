package X3;

/** AbstractSnackBuilder.kt */
public final class b$c extends android.view.GestureDetector.SimpleOnGestureListener {
    public final B6.a a;

    public b$c(B6.a payload) {
        super();
        kotlin.jvm.internal.p.f((Object) payload, "payload");
        this.a = payload;
    }

    public boolean onSingleTapConfirmed(android.view.MotionEvent ignored) {
        kotlin.jvm.internal.p.f((Object) ignored, "ignored");
        B6.a item = this.a;
        item.invoke();
        return true;
    }
}
