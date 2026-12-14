package c5;

/** R8$$SyntheticClass */
public final class k implements androidx.core.view.OnApplyWindowInsetsListener {
    public final com.adguard.mobile.multikit.common.ui.stories.b a;
    public final android.view.ViewGroup b;

    public k(com.adguard.mobile.multikit.common.ui.stories.b item, android.view.ViewGroup viewGroup) {
        this.a = item;
        this.b = viewGroup;
    }

    public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        com.adguard.mobile.multikit.common.ui.stories.b item = this.a;
        android.view.ViewGroup viewGroup = this.b;
        return com.adguard.mobile.multikit.common.ui.stories.b.x(item, viewGroup, view, windowInsetsCompat);
    }
}
