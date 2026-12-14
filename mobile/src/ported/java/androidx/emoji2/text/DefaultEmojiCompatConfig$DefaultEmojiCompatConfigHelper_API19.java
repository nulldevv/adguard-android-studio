package androidx.emoji2.text;

/** DefaultEmojiCompatConfig.java */
public class DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API19 extends androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper {
    public DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API19() {
        super();
    }

    public android.content.pm.ProviderInfo getProviderInfo(android.content.pm.ResolveInfo resolveInfo) {
        return resolveInfo.providerInfo;
    }

    public java.util.List queryIntentContentProviders(android.content.pm.PackageManager packageManager, android.content.Intent intent, int value) {
        return packageManager.queryIntentContentProviders(intent, value);
    }
}
