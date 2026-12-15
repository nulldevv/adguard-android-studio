package lowered.androidx.core.app;

/** ShareCompat.java (androidx.core.app.ShareCompat$IntentReader) */
public final class ShareCompat$IntentReader {
    public static final String TAG = "IntentReader";
    /** Landroid/content/ComponentName; */
    public Object mCallingActivity;
    public String mCallingPackage;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/content/Intent; */
    public Object mIntent;
    /** Ljava/util/ArrayList; */
    public Object mStreams;

    /** <init>(Landroid/app/Activity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.util.Preconditions.checkNotNull(arg1);
        o0 = bridge.Runtime.cast(o0, api.android.content.Context.class);
        arg1 = ((api.android.app.Activity) arg1).getIntent();
        ((api.androidx.core.app.ShareCompat$IntentReader) self).$init(o0, arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = api.androidx.core.util.Preconditions.checkNotNull(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        ((api.androidx.core.app.ShareCompat$IntentReader) self).mContext = arg1;
        arg1 = api.androidx.core.util.Preconditions.checkNotNull(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Intent.class);
        ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent = arg1;
        arg1 = api.androidx.core.app.ShareCompat.getCallingPackage(arg2);
        ((api.androidx.core.app.ShareCompat$IntentReader) self).mCallingPackage = arg1;
        arg1 = api.androidx.core.app.ShareCompat.getCallingActivity(arg2);
        ((api.androidx.core.app.ShareCompat$IntentReader) self).mCallingActivity = arg1;
        return;
    }

    /** from(Landroid/app/Activity;)Landroidx/core/app/ShareCompat$IntentReader; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.ShareCompat$IntentReader.$allocate();
        ((api.androidx.core.app.ShareCompat$IntentReader) o0).$init(arg1);
        return o0;
    }

    /** getCallingActivity()Landroid/content/ComponentName; */
    public static Object getCallingActivity(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mCallingActivity;
        return o0;
    }

    /** getCallingActivityIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getCallingActivityIcon(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mCallingActivity;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mContext;
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                case 3:
                    try {
                        o2 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mCallingActivity;
                        o0 = ((api.android.content.pm.PackageManager) o0).getActivityIcon(o2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return o0;
                case 5:
                    o0 = caughtError;
                    o2 = "IntentReader";
                    o3 = "Could not retrieve icon for calling activity";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o3, o0);
                    return o1;
            }
        }
    }

    /** getCallingApplicationIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getCallingApplicationIcon(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mCallingPackage;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mContext;
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                case 3:
                    try {
                        o2 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mCallingPackage;
                        o0 = ((api.android.content.pm.PackageManager) o0).getApplicationIcon(o2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return o0;
                case 5:
                    o0 = caughtError;
                    o2 = "IntentReader";
                    o3 = "Could not retrieve icon for calling application";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o3, o0);
                    return o1;
            }
        }
    }

    /** getCallingApplicationLabel()Ljava/lang/CharSequence; */
    public static Object getCallingApplicationLabel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mCallingPackage;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mContext;
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                case 3:
                    try {
                        o2 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mCallingPackage;
                        i3 = 0;
                        o3 = null;
                        o2 = ((api.android.content.pm.PackageManager) o0).getApplicationInfo(o2, i3);
                        o0 = ((api.android.content.pm.PackageManager) o0).getApplicationLabel(o2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return o0;
                case 5:
                    o0 = caughtError;
                    o2 = "IntentReader";
                    o3 = "Could not retrieve label for calling application";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o3, o0);
                    return o1;
            }
        }
    }

    /** getCallingPackage()Ljava/lang/String; */
    public static Object getCallingPackage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mCallingPackage;
        return o0;
    }

    /** getEmailBcc()[Ljava/lang/String; */
    public static Object getEmailBcc(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
        o1 = "android.intent.extra.BCC";
        o0 = ((api.android.content.Intent) o0).getStringArrayExtra(o1);
        return o0;
    }

    /** getEmailCc()[Ljava/lang/String; */
    public static Object getEmailCc(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
        o1 = "android.intent.extra.CC";
        o0 = ((api.android.content.Intent) o0).getStringArrayExtra(o1);
        return o0;
    }

    /** getEmailTo()[Ljava/lang/String; */
    public static Object getEmailTo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
        o1 = "android.intent.extra.EMAIL";
        o0 = ((api.android.content.Intent) o0).getStringArrayExtra(o1);
        return o0;
    }

    /** getHtmlText()Ljava/lang/String; */
    public static Object getHtmlText(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
                    o1 = "android.intent.extra.HTML_TEXT";
                    o0 = ((api.android.content.Intent) o0).getStringExtra(o1);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o1 = ((api.androidx.core.app.ShareCompat$IntentReader) self).getText();
                    i2 = (o1 instanceof api.android.text.Spanned ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o1 = bridge.Runtime.cast(o1, api.android.text.Spanned.class);
                    o0 = api.android.text.Html.toHtml(o1);
                    block = 5; continue;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o0 = api.android.text.Html.escapeHtml(o1);
                case 5:
                    return o0;
            }
        }
    }

    /** getStream()Landroid/net/Uri; */
    public static Object getStream(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
        o1 = "android.intent.extra.STREAM";
        o0 = ((api.android.content.Intent) o0).getParcelableExtra(o1);
        o0 = bridge.Runtime.cast(o0, api.android.net.Uri.class);
        return o0;
    }

    /** getStream(I)Landroid/net/Uri; */
    public static Object getStream$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mStreams;
                    o1 = "android.intent.extra.STREAM";
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).isMultipleShare();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
                    o0 = ((api.android.content.Intent) o0).getParcelableArrayListExtra(o1);
                    ((api.androidx.core.app.ShareCompat$IntentReader) self).mStreams = o0;
                case 3:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mStreams;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.android.net.Uri.class);
                    return oA1;
                case 5:
                    if (arg1 != 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
                    oA1 = ((api.android.content.Intent) oA1).getParcelableExtra(o1);
                    oA1 = bridge.Runtime.cast(oA1, api.android.net.Uri.class);
                    return oA1;
                case 7:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Stream items available: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.core.app.ShareCompat$IntentReader) self).getStreamCount();
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " index requested: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getStreamCount()I */
    public static int getStreamCount(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mStreams;
                    o1 = "android.intent.extra.STREAM";
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).isMultipleShare();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
                    o0 = ((api.android.content.Intent) o0).getParcelableArrayListExtra(o1);
                    ((api.androidx.core.app.ShareCompat$IntentReader) self).mStreams = o0;
                case 3:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mStreams;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    return i0;
                case 5:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
                    i0 = ((api.android.content.Intent) o0).hasExtra(o1);
                    return i0;
            }
        }
    }

    /** getSubject()Ljava/lang/String; */
    public static Object getSubject(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
        o1 = "android.intent.extra.SUBJECT";
        o0 = ((api.android.content.Intent) o0).getStringExtra(o1);
        return o0;
    }

    /** getText()Ljava/lang/CharSequence; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
        o1 = "android.intent.extra.TEXT";
        o0 = ((api.android.content.Intent) o0).getCharSequenceExtra(o1);
        return o0;
    }

    /** getType()Ljava/lang/String; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
        o0 = ((api.android.content.Intent) o0).getType();
        return o0;
    }

    /** isMultipleShare()Z */
    public static int isMultipleShare(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
        o0 = ((api.android.content.Intent) o0).getAction();
        o1 = "android.intent.action.SEND_MULTIPLE";
        i0 = ((api.java.lang.String) o1).$equals(o0);
        return i0;
    }

    /** isShareIntent()Z */
    public static int isShareIntent(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
                    o0 = ((api.android.content.Intent) o0).getAction();
                    o1 = "android.intent.action.SEND";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    o1 = "android.intent.action.SEND_MULTIPLE";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isSingleShare()Z */
    public static int isSingleShare(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.app.ShareCompat$IntentReader) self).mIntent;
        o0 = ((api.android.content.Intent) o0).getAction();
        o1 = "android.intent.action.SEND";
        i0 = ((api.java.lang.String) o1).$equals(o0);
        return i0;
    }
}
