package V3;

/** TvFocusableNavigationFragment.kt */
public abstract class a extends W3.e {
    public a() {
        super();
    }

    public abstract android.view.View m();

    public void onStart() {
        super.onStart();
        android.view.View view = this.m();
        if (view == null) {
            return;
        }
        V3.a$a item = V3.a$a.e;
        T3.e.b(view, (kotlin.jvm.functions.Function1) item);
    }
}
