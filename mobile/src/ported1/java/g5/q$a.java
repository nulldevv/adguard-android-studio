package g5;

/** SoftInputModeAssistant.kt */
public final class q$a implements android.view.View.OnAttachStateChangeListener {
    public final g5.q e;
    public final android.view.View i;

    public q$a(g5.q item, android.view.View view) {
        this.e = item;
        this.i = view;
    }

    public void onViewAttachedToWindow(android.view.View v) {
        kotlin.jvm.internal.p.g((Object) v, "v");
    }

    public void onViewDetachedFromWindow(android.view.View v) {
        kotlin.jvm.internal.p.g((Object) v, "v");
        g5.q item = this.e;
        android.view.View view = g5.q.f(item);
        if (view == null) {
            g5.q item2 = this.e;
            g5.q.i(item2, (android.view.ViewTreeObserver.OnGlobalLayoutListener) null);
            g5.q item3 = this.e;
            g5.q.j(item3, (android.view.View) null);
            android.view.View view2 = this.i;
            view2.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
            return;
        }
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver == null) {
            g5.q item4 = this.e;
            g5.q.i(item4, (android.view.ViewTreeObserver.OnGlobalLayoutListener) null);
            g5.q item5 = this.e;
            g5.q.j(item5, (android.view.View) null);
            android.view.View view3 = this.i;
            view3.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
            return;
        }
        g5.q item6 = this.e;
        android.view.ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = g5.q.e(item6);
        if (onGlobalLayoutListener != null) {
            boolean flag = viewTreeObserver.isAlive();
            if (!flag) {
                g5.q item7 = this.e;
                g5.q.i(item7, (android.view.ViewTreeObserver.OnGlobalLayoutListener) null);
                g5.q item8 = this.e;
                g5.q.j(item8, (android.view.View) null);
                android.view.View view4 = this.i;
                view4.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
                return;
            }
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            g5.q item9 = this.e;
            g5.q.i(item9, (android.view.ViewTreeObserver.OnGlobalLayoutListener) null);
            g5.q item10 = this.e;
            g5.q.j(item10, (android.view.View) null);
            android.view.View view5 = this.i;
            view5.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
            return;
        }
        g5.q item11 = this.e;
        g5.q.i(item11, (android.view.ViewTreeObserver.OnGlobalLayoutListener) null);
        g5.q item12 = this.e;
        g5.q.j(item12, (android.view.View) null);
        android.view.View view6 = this.i;
        view6.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
    }
}
