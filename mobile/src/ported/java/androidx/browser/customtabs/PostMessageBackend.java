package androidx.browser.customtabs;

/** PostMessageBackend.java */
public interface PostMessageBackend {
    void onDisconnectChannel(android.content.Context context);

    boolean onNotifyMessageChannelReady(android.os.Bundle bundle);

    boolean onPostMessage(String text, android.os.Bundle bundle);
}
