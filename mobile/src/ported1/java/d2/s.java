package d2;

/** R8$$SyntheticClass */
public final class s implements androidx.core.view.OnApplyWindowInsetsListener {
    public final androidx.constraintlayout.widget.ConstraintLayout$LayoutParams a;
    public final int b;
    public final android.widget.Button c;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT d;
    public final com.adguard.android.ui.fragment.protection.UserRulesEditorFragment e;

    public s(androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams, int value, android.widget.Button button, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment) {
        this.a = layoutParams;
        this.b = value;
        this.c = button;
        this.d = constructLEIT;
        this.e = userRulesEditorFragment;
    }

    public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams = this.a;
        int value = this.b;
        android.widget.Button button = this.c;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.d;
        com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment = this.e;
        return com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.B(layoutParams, value, button, constructLEIT, userRulesEditorFragment, view, windowInsetsCompat);
    }
}
