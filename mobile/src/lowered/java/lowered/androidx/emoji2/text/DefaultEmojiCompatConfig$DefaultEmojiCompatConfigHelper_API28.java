package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API28 */
public final class DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API28 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API19) self).$init();
        return;
    }

    /** getSigningSignatures(Landroid/content/pm/PackageManager;Ljava/lang/String;)[Landroid/content/pm/Signature; */
    public static Object getSigningSignatures(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 64;
        arg1 = ((api.android.content.pm.PackageManager) arg1).getPackageInfo(arg2, i0);
        arg1 = ((api.android.content.pm.PackageInfo) arg1).signatures;
        return arg1;
    }
}
