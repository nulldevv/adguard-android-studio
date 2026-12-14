package androidx.core.view.accessibility;

/** AccessibilityViewCommand.java */
public final class AccessibilityViewCommand$MoveHtmlArguments extends androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments {
    public AccessibilityViewCommand$MoveHtmlArguments() {
        super();
    }

    public String getHTMLElement() {
        android.os.Bundle bundle = this.mBundle;
        return ((android.os.BaseBundle) bundle).getString("ACTION_ARGUMENT_HTML_ELEMENT_STRING");
    }
}
