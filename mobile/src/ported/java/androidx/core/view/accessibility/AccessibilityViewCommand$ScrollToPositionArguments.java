package androidx.core.view.accessibility;

/** AccessibilityViewCommand.java */
public final class AccessibilityViewCommand$ScrollToPositionArguments extends androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments {
    public AccessibilityViewCommand$ScrollToPositionArguments() {
        super();
    }

    public int getColumn() {
        android.os.Bundle bundle = this.mBundle;
        return ((android.os.BaseBundle) bundle).getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT");
    }

    public int getRow() {
        android.os.Bundle bundle = this.mBundle;
        return ((android.os.BaseBundle) bundle).getInt("android.view.accessibility.action.ARGUMENT_ROW_INT");
    }
}
