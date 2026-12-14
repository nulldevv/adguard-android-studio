package androidx.core.view.accessibility;

/** AccessibilityViewCommand.java */
public final class AccessibilityViewCommand$MoveWindowArguments extends androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments {
    public AccessibilityViewCommand$MoveWindowArguments() {
        super();
    }

    public int getX() {
        android.os.Bundle bundle = this.mBundle;
        return ((android.os.BaseBundle) bundle).getInt("ACTION_ARGUMENT_MOVE_WINDOW_X");
    }

    public int getY() {
        android.os.Bundle bundle = this.mBundle;
        return ((android.os.BaseBundle) bundle).getInt("ACTION_ARGUMENT_MOVE_WINDOW_Y");
    }
}
