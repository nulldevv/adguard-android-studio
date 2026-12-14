package androidx.core.view.accessibility;

/** AccessibilityViewCommand.java */
public final class AccessibilityViewCommand$SetTextArguments extends androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments {
    public AccessibilityViewCommand$SetTextArguments() {
        super();
    }

    public CharSequence getText() {
        android.os.Bundle bundle = this.mBundle;
        return bundle.getCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
    }
}
