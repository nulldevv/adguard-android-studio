package G3;

/** TvDialogFragment.kt */
public abstract class b extends V3.a {
    public b() {
        super();
    }

    public static void q(G3.b item, int value, android.os.Bundle bundle, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateTo");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.p(value, bundle);
            return;
        }
        item.p(value, (android.os.Bundle) null);
    }

    public final void dismiss() {
        G3.a item = this.o();
        if (item == null) {
            androidx.fragment.app.FragmentActivity fragmentActivity = this.getActivity();
            if (fragmentActivity == null) {
                return;
            }
            ((android.app.Activity) fragmentActivity).finish();
            return;
        }
        ((z3.c) item).dismiss();
    }

    public final void n() {
        G3.a item = this.o();
        if (item == null) {
            androidx.fragment.app.FragmentActivity fragmentActivity = this.getActivity();
            if (fragmentActivity == null) {
                return;
            }
            ((android.app.Activity) fragmentActivity).finish();
            return;
        }
        item.a();
    }

    public final G3.a o() {
        androidx.fragment.app.FragmentActivity fragmentActivity = this.getActivity();
        boolean flag = fragmentActivity instanceof G3.a;
        if (!flag) {
            return null;
        }
        G3.a item = (G3.a) fragmentActivity;
        return item;
    }

    public final void p(int value, android.os.Bundle bundle) {
        G3.a item = this.o();
        if (item == null) {
            androidx.fragment.app.FragmentActivity fragmentActivity = this.getActivity();
            if (fragmentActivity == null) {
                return;
            }
            ((android.app.Activity) fragmentActivity).finish();
            return;
        }
        item.b(value, bundle);
    }
}
