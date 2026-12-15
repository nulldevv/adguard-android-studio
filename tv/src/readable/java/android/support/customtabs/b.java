package android.support.customtabs;

import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import java.util.List;

/** ICustomTabsService.java */
public interface b extends IInterface {
    Bundle extraCommand(String text, Bundle bundle);

    boolean mayLaunchUrl(a value, Uri uri, Bundle bundle, List list);

    boolean newSession(a value);

    boolean newSessionWithExtras(a value, Bundle bundle);

    int postMessage(a value, String text, Bundle bundle);

    boolean receiveFile(a value, Uri uri, int number, Bundle bundle);

    boolean requestPostMessageChannel(a value, Uri uri);

    boolean requestPostMessageChannelWithExtras(a value, Uri uri, Bundle bundle);

    boolean updateVisuals(a value, Bundle bundle);

    boolean validateRelationship(a value, int number, Uri uri, Bundle bundle);

    boolean warmup(long number);
}
