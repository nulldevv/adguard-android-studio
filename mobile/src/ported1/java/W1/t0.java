package W1;

/** R8$$SyntheticClass */
public final class t0 implements androidx.core.view.OnApplyWindowInsetsListener {
    public final android.widget.Button a;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT b;
    public final androidx.constraintlayout.widget.ConstraintLayout$LayoutParams c;
    public final int d;
    public final com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment e;

    public t0(android.widget.Button button, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams, int value, com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment) {
        this.a = button;
        this.b = constructLEIT;
        this.c = layoutParams;
        this.d = value;
        this.e = extensionEditorFragment;
    }

    public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        android.widget.Button button = this.a;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.b;
        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams = this.c;
        int value = this.d;
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment = this.e;
        return com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment.B(button, constructLEIT, layoutParams, value, extensionEditorFragment, view, windowInsetsCompat);
    }
}
