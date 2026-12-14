package G1;

/** R8$$SyntheticClass */
public final class u implements android.view.View.OnKeyListener {
    public final com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment e;
    public final L3.v$a i;

    public u(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment, L3.v$a item) {
        this.e = tvDialogDnsServersListFragment;
        this.i = item;
    }

    public final boolean onKey(android.view.View view, int value, android.view.KeyEvent keyEvent) {
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment = this.e;
        L3.v$a item = this.i;
        return com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c$a.a(tvDialogDnsServersListFragment, item, view, value, keyEvent);
    }
}
