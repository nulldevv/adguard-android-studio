package P1;
import T0.i$c$e;

/** R8$$SyntheticClass */
public final class U implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final com.adguard.android.ui.fragment.HomeFragment$i i;
    public final i$c$e j;

    public U(com.adguard.android.ui.fragment.HomeFragment homeFragment, com.adguard.android.ui.fragment.HomeFragment$i item, i$c$e item2) {
        this.e = homeFragment;
        this.i = item;
        this.j = item2;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        com.adguard.android.ui.fragment.HomeFragment$i item = this.i;
        i$c$e item2 = this.j;
        com.adguard.android.ui.fragment.HomeFragment$i$t.a(homeFragment, item, item2, view);
    }
}
