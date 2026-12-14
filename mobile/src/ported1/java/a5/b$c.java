package a5;

/** AbstractSnackBuilder.kt */
public final class b$c extends android.view.GestureDetector.SimpleOnGestureListener {
    public final t7.a a;

    public b$c(t7.a payload) {
        super();
        kotlin.jvm.internal.p.g((Object) payload, "payload");
        this.a = payload;
    }

    public boolean onSingleTapConfirmed(android.view.MotionEvent ignored) {
        kotlin.jvm.internal.p.g((Object) ignored, "ignored");
        t7.a item = this.a;
        item.invoke();
        return true;
    }
}
