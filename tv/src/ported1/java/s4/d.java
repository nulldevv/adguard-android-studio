package s4;

/** R8$$SyntheticClass */
public final class d implements android.view.View.OnFocusChangeListener {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI e;
    public final com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView i;

    public d(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI, com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView tvNavigationDrawerView) {
        this.e = constructITI;
        this.i = tvNavigationDrawerView;
    }

    public final void onFocusChange(android.view.View view, boolean flag) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = this.e;
        com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView tvNavigationDrawerView = this.i;
        com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView.a(constructITI, tvNavigationDrawerView, view, flag);
    }
}
