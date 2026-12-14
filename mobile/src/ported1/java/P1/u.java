package P1;

/** R8$$SyntheticClass */
public final class u implements android.view.View.OnClickListener {
    public final com.adguard.android.model.Card e;
    public final com.adguard.android.ui.fragment.HomeFragment i;
    public final N4.P$b j;
    public final N4.e0$a k;

    public u(com.adguard.android.model.Card card, com.adguard.android.ui.fragment.HomeFragment homeFragment, N4.P$b item, N4.e0$a item2) {
        this.e = card;
        this.i = homeFragment;
        this.j = item;
        this.k = item2;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.model.Card card = this.e;
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.i;
        N4.P$b item = this.j;
        N4.e0$a item2 = this.k;
        com.adguard.android.ui.fragment.HomeFragment$g$a.a(card, homeFragment, item, item2, view);
    }
}
