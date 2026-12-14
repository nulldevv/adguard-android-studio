package c4;

/** SplashPreDrawListener.kt */
public final class i$a implements android.view.ViewTreeObserver.OnPreDrawListener {
    public final c4.i e;

    public i$a(c4.i item) {
        this.e = item;
    }

    public boolean onPreDraw() {
        c4.i item = this.e;
        p2.b item2 = c4.i.b(item);
        Object object = item2.a();
        Boolean item3 = (Boolean) object;
        boolean flag = item3.booleanValue();
        if (!flag) {
            return false;
        }
        c4.i item4 = this.e;
        android.view.View view = c4.i.a(item4);
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.removeOnPreDrawListener((android.view.ViewTreeObserver.OnPreDrawListener) this);
        return true;
    }
}
