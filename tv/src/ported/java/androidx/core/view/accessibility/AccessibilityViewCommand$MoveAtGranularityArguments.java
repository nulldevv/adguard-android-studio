package androidx.core.view.accessibility;

/** AccessibilityViewCommand.java */
public final class AccessibilityViewCommand$MoveAtGranularityArguments extends androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments {
    public AccessibilityViewCommand$MoveAtGranularityArguments() {
        super();
    }

    public boolean getExtendSelection() {
        android.os.Bundle bundle = this.mBundle;
        return ((android.os.BaseBundle) bundle).getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
    }

    public int getGranularity() {
        android.os.Bundle bundle = this.mBundle;
        return ((android.os.BaseBundle) bundle).getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
    }
}
