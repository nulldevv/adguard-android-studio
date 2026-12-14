package i2;

/** R8$$SyntheticClass */
public final class c implements android.view.View.OnClickListener {
    public final boolean e;
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment i;
    public final int j;

    public c(boolean flag, com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, int value) {
        this.e = flag;
        this.i = appRulesFragment;
        this.j = value;
    }

    public final void onClick(android.view.View view) {
        boolean flag = this.e;
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment = this.i;
        int value = this.j;
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a.a(flag, appRulesFragment, value, view);
    }
}
