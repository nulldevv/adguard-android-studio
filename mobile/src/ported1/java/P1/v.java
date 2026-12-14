package P1;

/** R8$$SyntheticClass */
public final class v implements android.view.View.OnClickListener {
    public final com.adguard.android.model.Card e;
    public final com.adguard.android.ui.fragment.HomeFragment i;
    public final kotlin.jvm.functions.Function1 j;

    public v(com.adguard.android.model.Card card, com.adguard.android.ui.fragment.HomeFragment homeFragment, kotlin.jvm.functions.Function1 function1) {
        this.e = card;
        this.i = homeFragment;
        this.j = function1;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.model.Card card = this.e;
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        com.adguard.android.ui.fragment.HomeFragment$g$a.b(card, homeFragment, function1, view);
    }
}
