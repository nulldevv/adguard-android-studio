package lowered.androidx.browser.trusted;

/** androidx.browser.trusted.TrustedWebActivityIntent */
public final class TrustedWebActivityIntent {
    /** Landroid/content/Intent; */
    public Object mIntent;
    /** Ljava/util/List; */
    public Object mSharedFileUris;

    /** <init>(Landroid/content/Intent;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.browser.trusted.TrustedWebActivityIntent) self).mIntent = arg1;
        ((api.androidx.browser.trusted.TrustedWebActivityIntent) self).mSharedFileUris = arg2;
        return;
    }

    /** grantUriPermissionToProvider(Landroid/content/Context;)V */
    public static void grantUriPermissionToProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityIntent) self).mSharedFileUris;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.net.Uri.class);
                    o2 = ((api.androidx.browser.trusted.TrustedWebActivityIntent) self).mIntent;
                    o2 = ((api.android.content.Intent) o2).getPackage();
                    i3 = 1;
                    ((api.android.content.Context) arg1).grantUriPermission(o2, o1, i3);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getIntent()Landroid/content/Intent; */
    public static Object getIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityIntent) self).mIntent;
        return o0;
    }

    /** launchTrustedWebActivity(Landroid/content/Context;)V */
    public static void launchTrustedWebActivity(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.browser.trusted.TrustedWebActivityIntent) self).grantUriPermissionToProvider(arg1);
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityIntent) self).mIntent;
        i1 = 0;
        o1 = null;
        api.androidx.core.content.ContextCompat.startActivity(arg1, o0, o1);
        return;
    }
}
