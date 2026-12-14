package P1;

/** R8$$SyntheticClass */
public final class z implements android.view.View.OnLongClickListener {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final int i;
    public final android.os.Bundle j;

    public z(com.adguard.android.ui.fragment.HomeFragment homeFragment, int value, android.os.Bundle bundle) {
        this.e = homeFragment;
        this.i = value;
        this.j = bundle;
    }

    public final boolean onLongClick(android.view.View view) {
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        int value = this.i;
        android.os.Bundle bundle = this.j;
        return com.adguard.android.ui.fragment.HomeFragment$h.d(homeFragment, value, bundle, view);
    }
}
