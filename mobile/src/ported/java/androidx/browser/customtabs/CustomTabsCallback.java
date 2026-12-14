package androidx.browser.customtabs;

/** CustomTabsCallback.java */
public class CustomTabsCallback {
    public static final int NAVIGATION_ABORTED = 4;
    public static final int NAVIGATION_FAILED = 3;
    public static final int NAVIGATION_FINISHED = 2;
    public static final int NAVIGATION_STARTED = 1;
    public static final String ONLINE_EXTRAS_KEY = "online";
    public static final int TAB_HIDDEN = 6;
    public static final int TAB_SHOWN = 5;

    public CustomTabsCallback() {}

    public void extraCallback(String text, android.os.Bundle bundle) {

    }

    public android.os.Bundle extraCallbackWithResult(String text, android.os.Bundle bundle) {
        return null;
    }

    public void onMessageChannelReady(android.os.Bundle bundle) {

    }

    public void onNavigationEvent(int value, android.os.Bundle bundle) {

    }

    public void onPostMessage(String text, android.os.Bundle bundle) {

    }

    public void onRelationshipValidationResult(int value, android.net.Uri uri, boolean flag, android.os.Bundle bundle) {

    }
}
