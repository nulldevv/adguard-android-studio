package l2;
import y4.b;
import h.d$d;

/** R8$$SyntheticClass */
public final class T implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment e;
    public final d$d i;
    public final b j;

    public T(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, d$d item, b item2) {
        this.e = filterRequestsFragment;
        this.i = item;
        this.j = item2;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.e;
        d$d item = this.i;
        b item2 = this.j;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$c$a.a(filterRequestsFragment, item, item2, view);
    }
}
