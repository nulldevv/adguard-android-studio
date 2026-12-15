package lowered.androidx.emoji2.text;

/** DefaultEmojiCompatConfig.java (androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) */
public final class DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory {
    public static final String DEFAULT_EMOJI_QUERY = "emojicompat-emoji-font";
    public static final String INTENT_LOAD_EMOJI_FONT = "androidx.content.action.LOAD_EMOJI_FONT";
    public static final String TAG = "emoji2.text.DefaultEmojiConfig";
    /** Landroidx/emoji2/text/DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper; */
    public Object mHelper;

    /** <init>(Landroidx/emoji2/text/DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory.getHelperForApi();
                case 3:
                    ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) self).mHelper = arg1;
                    return;
            }
        }
    }

    /** configOrNull(Landroid/content/Context;Landroidx/core/provider/FontRequest;)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object configOrNull(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.androidx.emoji2.text.FontRequestEmojiCompatConfig.$allocate();
                    ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig) o0).$init(arg1, arg2);
                    return o0;
            }
        }
    }

    /** convertToByteArray([Landroid/content/pm/Signature;)Ljava/util/List; */
    public static Object convertToByteArray(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = ((api.android.content.pm.Signature) o3).toByteArray();
                    ((api.java.util.List) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = api.java.util.Collections.singletonList(o0);
                    return arg1;
            }
        }
    }

    /** generateFontRequestFrom(Landroid/content/pm/ProviderInfo;Landroid/content/pm/PackageManager;)Landroidx/core/provider/FontRequest; */
    public static Object generateFontRequestFrom(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.android.content.pm.ProviderInfo) arg1).authority;
        arg1 = ((api.android.content.pm.ProviderInfo) arg1).packageName;
        o1 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) self).mHelper;
        arg2 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper) o1).getSigningSignatures(arg2, arg1);
        arg2 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) self).convertToByteArray(arg2);
        o1 = api.androidx.core.provider.FontRequest.$allocate();
        o2 = "emojicompat-emoji-font";
        ((api.androidx.core.provider.FontRequest) o1).$init(o0, arg1, o2, arg2);
        return o1;
    }

    /** getHelperForApi()Landroidx/emoji2/text/DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper; */
    public static Object getHelperForApi() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API28.$allocate();
        ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API28) o0).$init();
        return o0;
    }

    /** hasFlagSystem(Landroid/content/pm/ProviderInfo;)Z */
    public static int hasFlagSystem(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.android.content.pm.ProviderInfo) arg1).applicationInfo;
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    iA1 = ((api.android.content.pm.ApplicationInfo) arg1).flags;
                    i0 = 1;
                    iA1 = iA1 & i0;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** queryDefaultInstalledContentProvider(Landroid/content/pm/PackageManager;)Landroid/content/pm/ProviderInfo; */
    public static Object queryDefaultInstalledContentProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) self).mHelper;
                    o1 = api.android.content.Intent.$allocate();
                    o2 = "androidx.content.action.LOAD_EMOJI_FONT";
                    ((api.android.content.Intent) o1).$init(o2);
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper) o0).queryIntentContentProviders(arg1, o1, i2);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ResolveInfo.class);
                    o1 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) self).mHelper;
                    o0 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper) o1).getProviderInfo(o0);
                    i1 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) self).hasFlagSystem(o0);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    return o0;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** create(Landroid/content/Context;)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object create(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) self).queryForDefaultFontRequest(arg1);
        arg1 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) self).configOrNull(arg1, o0);
        return arg1;
    }

    /** queryForDefaultFontRequest(Landroid/content/Context;)Landroidx/core/provider/FontRequest; */
    public static Object queryForDefaultFontRequest(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getPackageManager();
                    o0 = "Package manager required to locate emoji font provider";
                    api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
                    o0 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) self).queryDefaultInstalledContentProvider(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    try {
                        arg1 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) self).generateFontRequestFrom(o0, arg1);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    o0 = "emoji2.text.DefaultEmojiConfig";
                    api.io.sentry.android.core.SentryLogcatAdapter.i(o0, arg1);
                    return o1;
            }
        }
    }
}
