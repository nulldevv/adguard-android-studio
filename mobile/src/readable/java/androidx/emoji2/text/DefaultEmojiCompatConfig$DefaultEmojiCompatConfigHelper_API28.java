package androidx.emoji2.text;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API19;

/** DefaultEmojiCompatConfig.java */
public class DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API28 extends DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API19 {
    public Signature[] getSigningSignatures(PackageManager packageManager, String text) throws android.content.pm.PackageManager.NameNotFoundException {
        return packageManager.getPackageInfo(text, 64).signatures;
    }
}
