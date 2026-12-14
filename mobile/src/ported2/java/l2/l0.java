package l2;
import H.w;

/** R8$$SyntheticClass */
public final class l0 implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment e;
    public final boolean i;
    public final w j;
    public final int k;

    public l0(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, boolean flag, w item, int value) {
        this.e = requestDetailsFragment;
        this.i = flag;
        this.j = item;
        this.k = value;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.e;
        boolean flag = this.i;
        w item = this.j;
        int value = this.k;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a.a(requestDetailsFragment, flag, item, value, view);
    }
}
