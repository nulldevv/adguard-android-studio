package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper */
public final class DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getProviderInfo(Landroid/content/pm/ResolveInfo;)Landroid/content/pm/ProviderInfo; */
    public static Object getProviderInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.IllegalStateException.$allocate();
        o0 = "Unable to get provider info prior to API 19";
        ((api.java.lang.IllegalStateException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** getSigningSignatures(Landroid/content/pm/PackageManager;Ljava/lang/String;)[Landroid/content/pm/Signature; */
    public static Object getSigningSignatures(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 64;
        arg1 = ((api.android.content.pm.PackageManager) arg1).getPackageInfo(arg2, i0);
        arg1 = ((api.android.content.pm.PackageInfo) arg1).signatures;
        return arg1;
    }

    /** queryIntentContentProviders(Landroid/content/pm/PackageManager;Landroid/content/Intent;I)Ljava/util/List; */
    public static Object queryIntentContentProviders(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = api.java.util.Collections.emptyList();
        return arg1;
    }
}
