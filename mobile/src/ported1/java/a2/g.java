package a2;

/** R8$$SyntheticClass */
public final class g implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment e;
    public final boolean i;

    public g(com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment, boolean flag) {
        this.e = proxyServerAddOrEditFragment;
        this.i = flag;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment = this.e;
        boolean flag = this.i;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.B(proxyServerAddOrEditFragment, flag, view);
    }
}
