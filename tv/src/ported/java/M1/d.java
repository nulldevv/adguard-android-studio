package M1;

/** R8$$SyntheticClass */
public final class d implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment e;
    public final String i;
    public final c2.a j;

    public d(com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment tvRemoveUserRuleFragment, String text, c2.a item) {
        this.e = tvRemoveUserRuleFragment;
        this.i = text;
        this.j = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment tvRemoveUserRuleFragment = this.e;
        String text = this.i;
        c2.a item = this.j;
        com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a.a(tvRemoveUserRuleFragment, text, item, view);
    }
}
