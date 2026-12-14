package a2;

/** R8$$SyntheticClass */
public final class i implements android.view.View.OnClickListener {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment i;

    public i(android.widget.ImageView imageView, com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment) {
        this.e = imageView;
        this.i = proxyServerFragment;
    }

    public final void onClick(android.view.View view) {
        android.widget.ImageView imageView = this.e;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment = this.i;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.B(imageView, proxyServerFragment, view);
    }
}
