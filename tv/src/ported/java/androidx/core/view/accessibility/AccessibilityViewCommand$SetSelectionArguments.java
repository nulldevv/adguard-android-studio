package androidx.core.view.accessibility;

/** AccessibilityViewCommand.java */
public final class AccessibilityViewCommand$SetSelectionArguments extends androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments {
    public AccessibilityViewCommand$SetSelectionArguments() {
        super();
    }

    public int getEnd() {
        android.os.Bundle bundle = this.mBundle;
        return ((android.os.BaseBundle) bundle).getInt("ACTION_ARGUMENT_SELECTION_END_INT");
    }

    public int getStart() {
        android.os.Bundle bundle = this.mBundle;
        return ((android.os.BaseBundle) bundle).getInt("ACTION_ARGUMENT_SELECTION_START_INT");
    }
}
