package androidx.emoji2.text;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import java.util.Collections;
import java.util.List;

/** DefaultEmojiCompatConfig.java */
public class DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper {
    public ProviderInfo getProviderInfo(ResolveInfo resolveInfo) {
        throw new IllegalStateException("Unable to get provider info prior to API 19");
    }

    public Signature[] getSigningSignatures(PackageManager packageManager, String text) throws android.content.pm.PackageManager.NameNotFoundException {
        return packageManager.getPackageInfo(text, 64).signatures;
    }

    public List queryIntentContentProviders(PackageManager packageManager, Intent intent, int number) {
        return Collections.emptyList();
    }
}
