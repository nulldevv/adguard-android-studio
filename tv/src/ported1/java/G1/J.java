package G1;

/** TvFocusableNavigationFragment.kt */
public abstract class J extends W3.e {
    public J() {
        super();
    }

    public abstract android.view.View m();

    public void onStart() {
        super.onStart();
        android.view.View view = this.m();
        if (view == null) {
            return;
        }
        G1.J$a item = G1.J$a.e;
        T3.e.b(view, (kotlin.jvm.functions.Function1) item);
    }
}
