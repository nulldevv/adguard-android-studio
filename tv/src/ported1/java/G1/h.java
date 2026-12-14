package G1;

/** R8$$SyntheticClass */
public final class h implements android.view.View.OnFocusChangeListener {
    public final L3.v$a e;
    public final com.adguard.android.ui.fragment.tv.TvAppsManagementFragment i;

    public h(L3.v$a item, com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment) {
        this.e = item;
        this.i = tvAppsManagementFragment;
    }

    public final void onFocusChange(android.view.View view, boolean flag) {
        L3.v$a item = this.e;
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment = this.i;
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a.a(item, tvAppsManagementFragment, view, flag);
    }
}
