package f2;

/** R8$$SyntheticClass */
public final class H implements androidx.core.view.OnApplyWindowInsetsListener {
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView a;

    public H(com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        this.a = collapsingView;
    }

    public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.a;
        return f2.L.Y(collapsingView, view, windowInsetsCompat);
    }
}
