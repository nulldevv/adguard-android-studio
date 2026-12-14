package P1;

/** R8$$SyntheticClass */
public final class Z implements android.view.View.OnClickListener {
    public final kotlin.jvm.functions.Function1 e;
    public final com.adguard.android.model.Card i;

    public Z(kotlin.jvm.functions.Function1 function1, com.adguard.android.model.Card card) {
        this.e = function1;
        this.i = card;
    }

    public final void onClick(android.view.View view) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        com.adguard.android.model.Card card = this.i;
        com.adguard.android.ui.fragment.HomeFragment$m$a.a(function1, card, view);
    }
}
