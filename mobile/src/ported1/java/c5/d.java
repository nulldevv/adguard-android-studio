package c5;

/** R8$$SyntheticClass */
public final class d implements androidx.core.view.OnApplyWindowInsetsListener {
    public final com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer a;

    public d(com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer) {
        this.a = storiesPagerContainer;
    }

    public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = this.a;
        return com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.c(storiesPagerContainer, view, windowInsetsCompat);
    }
}
