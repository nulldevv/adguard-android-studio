package P1;

/** R8$$SyntheticClass */
public final class l implements androidx.activity.result.ActivityResultCallback {
    public final com.adguard.android.ui.fragment.HomeFragment a;
    public final android.view.View b;

    public l(com.adguard.android.ui.fragment.HomeFragment homeFragment, android.view.View view) {
        this.a = homeFragment;
        this.b = view;
    }

    public final void onActivityResult(Object object) {
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.a;
        android.view.View view = this.b;
        Boolean item = (Boolean) object;
        com.adguard.android.ui.fragment.HomeFragment.x(homeFragment, view, item);
    }
}
