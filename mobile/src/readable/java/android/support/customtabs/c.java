package android.support.customtabs;

import android.os.Bundle;
import android.os.IInterface;

/** IPostMessageService.java */
public interface c extends IInterface {
    void onMessageChannelReady(a value, Bundle bundle);

    void onPostMessage(a value, String text, Bundle bundle);
}
