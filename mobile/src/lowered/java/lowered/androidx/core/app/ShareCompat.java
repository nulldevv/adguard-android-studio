package lowered.androidx.core.app;

/** androidx.core.app.ShareCompat */
public final class ShareCompat {
    public static final String EXTRA_CALLING_ACTIVITY = "androidx.core.app.EXTRA_CALLING_ACTIVITY";
    public static final String EXTRA_CALLING_ACTIVITY_INTEROP = "android.support.v4.app.EXTRA_CALLING_ACTIVITY";
    public static final String EXTRA_CALLING_PACKAGE = "androidx.core.app.EXTRA_CALLING_PACKAGE";
    public static final String EXTRA_CALLING_PACKAGE_INTEROP = "android.support.v4.app.EXTRA_CALLING_PACKAGE";
    public static final String HISTORY_FILENAME_PREFIX = ".sharecompat_";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** configureMenuItem(Landroid/view/Menu;ILandroidx/core/app/ShareCompat$IntentBuilder;)V */
    public static void configureMenuItem(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.Menu) arg1).findItem(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.app.ShareCompat.configureMenuItem(arg1, arg3);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Could not find menu item with id ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    oA1 = " in the supplied menu";
                    ((api.java.lang.StringBuilder) arg3).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** configureMenuItem(Landroid/view/MenuItem;Landroidx/core/app/ShareCompat$IntentBuilder;)V */
    public static void configureMenuItem$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.MenuItem) arg1).getActionProvider();
                    i1 = (o0 instanceof api.android.widget.ShareActionProvider ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.android.widget.ShareActionProvider.$allocate();
                    o1 = ((api.androidx.core.app.ShareCompat$IntentBuilder) arg2).getContext();
                    ((api.android.widget.ShareActionProvider) o0).$init(o1);
                    block = 3; continue;
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ShareActionProvider.class);
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ".sharecompat_";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.core.app.ShareCompat$IntentBuilder) arg2).getContext();
                    o2 = ((api.java.lang.Object) o2).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.android.widget.ShareActionProvider) o0).setShareHistoryFileName(o1);
                    arg2 = ((api.androidx.core.app.ShareCompat$IntentBuilder) arg2).getIntent();
                    ((api.android.widget.ShareActionProvider) o0).setShareIntent(arg2);
                    ((api.android.view.MenuItem) arg1).setActionProvider(o0);
                    return;
            }
        }
    }

    /** getCallingActivity(Landroid/app/Activity;)Landroid/content/ComponentName; */
    public static Object getCallingActivity(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Activity) arg1).getIntent();
                    arg1 = ((api.android.app.Activity) arg1).getCallingActivity();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.app.ShareCompat.getCallingActivity(o0);
                case 2:
                    return arg1;
            }
        }
    }

    /** getCallingActivity(Landroid/content/Intent;)Landroid/content/ComponentName; */
    public static Object getCallingActivity$2(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "androidx.core.app.EXTRA_CALLING_ACTIVITY";
                    o0 = ((api.android.content.Intent) arg1).getParcelableExtra(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.content.ComponentName.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "android.support.v4.app.EXTRA_CALLING_ACTIVITY";
                    arg1 = ((api.android.content.Intent) arg1).getParcelableExtra(o0);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.content.ComponentName.class);
                case 2:
                    return o0;
            }
        }
    }

    /** getCallingPackage(Landroid/app/Activity;)Ljava/lang/String; */
    public static Object getCallingPackage(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Activity) arg1).getIntent();
                    arg1 = ((api.android.app.Activity) arg1).getCallingPackage();
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.core.app.ShareCompat.getCallingPackage(o0);
                case 3:
                    return arg1;
            }
        }
    }

    /** getCallingPackage(Landroid/content/Intent;)Ljava/lang/String; */
    public static Object getCallingPackage$2(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "androidx.core.app.EXTRA_CALLING_PACKAGE";
                    o0 = ((api.android.content.Intent) arg1).getStringExtra(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "android.support.v4.app.EXTRA_CALLING_PACKAGE";
                    o0 = ((api.android.content.Intent) arg1).getStringExtra(o0);
                case 2:
                    return o0;
            }
        }
    }

    /** migrateExtraStreamToClipData(Landroid/content/Intent;Ljava/util/ArrayList;)V */
    public static void migrateExtraStreamToClipData(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android.intent.extra.TEXT";
                    o0 = ((api.android.content.Intent) arg1).getCharSequenceExtra(o0);
                    o1 = "android.intent.extra.HTML_TEXT";
                    o1 = ((api.android.content.Intent) arg1).getStringExtra(o1);
                    o2 = api.android.content.ClipData.$allocate();
                    o3 = ((api.android.content.Intent) arg1).getType();
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o4 = api.android.content.ClipData$Item.$allocate();
                    i5 = 0;
                    o5 = null;
                    o5 = ((api.java.util.ArrayList) arg2).get(i5);
                    o5 = bridge.Runtime.cast(o5, api.android.net.Uri.class);
                    i6 = 0;
                    o6 = null;
                    ((api.android.content.ClipData$Item) o4).$init(o0, o1, o6, o5);
                    ((api.android.content.ClipData) o2).$init(o6, o3, o4);
                    i0 = ((api.java.util.ArrayList) arg2).size();
                    i1 = 1;
                    i3 = i1;
                case 1:
                    if (i3 >= i0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.ArrayList) arg2).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.android.net.Uri.class);
                    o5 = api.android.content.ClipData$Item.$allocate();
                    ((api.android.content.ClipData$Item) o5).$init(o4);
                    ((api.android.content.ClipData) o2).addItem(o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    ((api.android.content.Intent) arg1).setClipData(o2);
                    ((api.android.content.Intent) arg1).addFlags(i1);
                    return;
            }
        }
    }
}
