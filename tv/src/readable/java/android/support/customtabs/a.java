package android.support.customtabs;

import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;

/** ICustomTabsCallback.java */
public interface a extends IInterface {
    void extraCallback(String text, Bundle bundle);

    Bundle extraCallbackWithResult(String text, Bundle bundle);

    void onMessageChannelReady(Bundle bundle);

    void onNavigationEvent(int number, Bundle bundle);

    void onPostMessage(String text, Bundle bundle);

    void onRelationshipValidationResult(int number, Uri uri, boolean flag, Bundle bundle);
}
