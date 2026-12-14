package g5;

/** SplashPreDrawListener.kt */
public final class s$a implements android.view.ViewTreeObserver.OnPreDrawListener {
    public final g5.s e;

    public s$a(g5.s item) {
        this.e = item;
    }

    public boolean onPreDraw() {
        g5.s item = this.e;
        m3.b item2 = g5.s.b(item);
        Object object = item2.a();
        Boolean item3 = (Boolean) object;
        boolean flag = item3.booleanValue();
        if (!flag) {
            return false;
        }
        g5.s item4 = this.e;
        android.view.View view = g5.s.a(item4);
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.removeOnPreDrawListener((android.view.ViewTreeObserver.OnPreDrawListener) this);
        return true;
    }
}
