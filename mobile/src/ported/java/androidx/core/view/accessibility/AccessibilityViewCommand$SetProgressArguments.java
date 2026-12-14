package androidx.core.view.accessibility;

/** AccessibilityViewCommand.java */
public final class AccessibilityViewCommand$SetProgressArguments extends androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments {
    public AccessibilityViewCommand$SetProgressArguments() {
        super();
    }

    public float getProgress() {
        android.os.Bundle bundle = this.mBundle;
        return bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
    }
}
