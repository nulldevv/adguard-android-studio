package androidx.browser.customtabs;

import android.os.Bundle;
import android.support.customtabs.c$a;

/** PostMessageService.java */
class PostMessageService$1 extends c$a {
    final PostMessageService this$0;

    public PostMessageService$1(PostMessageService this$0) {
        this.this$0 = this$0;
    }

    public void onMessageChannelReady(android.support.customtabs.a value, Bundle bundle) {
        value.onMessageChannelReady(bundle);
    }

    public void onPostMessage(android.support.customtabs.a value, String text, Bundle bundle) {
        value.onPostMessage(text, bundle);
    }
}
