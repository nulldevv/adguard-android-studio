package lowered.androidx.core.app;

/** ShareCompat.java (androidx.core.app.ShareCompat$IntentBuilder) */
public final class ShareCompat$IntentBuilder {
    /** Ljava/util/ArrayList; */
    public Object mBccAddresses;
    /** Ljava/util/ArrayList; */
    public Object mCcAddresses;
    /** Ljava/lang/CharSequence; */
    public Object mChooserTitle;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/content/Intent; */
    public Object mIntent;
    /** Ljava/util/ArrayList; */
    public Object mStreams;
    /** Ljava/util/ArrayList; */
    public Object mToAddresses;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.androidx.core.util.Preconditions.checkNotNull(arg1);
                    o0 = bridge.Runtime.cast(o0, api.android.content.Context.class);
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mContext = o0;
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                    o1 = "android.intent.action.SEND";
                    o0 = ((api.android.content.Intent) o0).setAction(o1);
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent = o0;
                    o1 = ((api.android.content.Context) arg1).getPackageName();
                    o2 = "androidx.core.app.EXTRA_CALLING_PACKAGE";
                    ((api.android.content.Intent) o0).putExtra$2(o2, o1);
                    o1 = "android.support.v4.app.EXTRA_CALLING_PACKAGE";
                    o2 = ((api.android.content.Context) arg1).getPackageName();
                    ((api.android.content.Intent) o0).putExtra$2(o1, o2);
                    i1 = 0x80000;
                    ((api.android.content.Intent) o0).addFlags(i1);
                case 1:
                    i0 = (arg1 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    block = 6; continue;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ContextWrapper.class);
                    arg1 = ((api.android.content.ContextWrapper) arg1).getBaseContext();
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.android.app.Activity) arg1).getComponentName();
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o1 = "androidx.core.app.EXTRA_CALLING_ACTIVITY";
                    ((api.android.content.Intent) o0).putExtra$6(o1, arg1);
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o1 = "android.support.v4.app.EXTRA_CALLING_ACTIVITY";
                    ((api.android.content.Intent) o0).putExtra$6(o1, arg1);
                case 8:
                    return;
            }
        }
    }

    /** combineArrayExtra(Ljava/lang/String;Ljava/util/ArrayList;)V */
    public static void combineArrayExtra(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o0 = ((api.android.content.Intent) o0).getStringArrayExtra(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    i3 = ((api.java.util.ArrayList) arg2).size();
                    i3 = i3 + i2;
                    o3 = new api.java.lang.String[i3];
                    ((api.java.util.ArrayList) arg2).toArray(o3);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    iA2 = ((api.java.util.ArrayList) arg2).size();
                    api.java.lang.System.arraycopy(o0, i1, o3, iA2, i2);
                case 5:
                    arg2 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    ((api.android.content.Intent) arg2).putExtra$4(arg1, o3);
                    return;
            }
        }
    }

    /** combineArrayExtra(Ljava/lang/String;[Ljava/lang/String;)V */
    public static void combineArrayExtra$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).getIntent();
                    o1 = ((api.android.content.Intent) o0).getStringArrayExtra(arg1);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    block = 3; continue;
                case 2:
                    i3 = i2;
                case 3:
                    i4 = java.lang.reflect.Array.getLength(arg2);
                    i4 = i4 + i3;
                    o4 = new api.java.lang.String[i4];
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    api.java.lang.System.arraycopy(o1, i2, o4, i2, i3);
                case 5:
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    api.java.lang.System.arraycopy(arg2, i2, o4, i3, i1);
                    ((api.android.content.Intent) o0).putExtra$4(arg1, o4);
                    return;
            }
        }
    }

    /** from(Landroid/app/Activity;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.ShareCompat$IntentBuilder.$allocate();
        ((api.androidx.core.app.ShareCompat$IntentBuilder) o0).$init(arg1);
        return o0;
    }

    /** addEmailBcc(Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object addEmailBcc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mBccAddresses;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mBccAddresses = o0;
                case 2:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mBccAddresses;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return self;
            }
        }
    }

    /** addEmailBcc([Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object addEmailBcc$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "android.intent.extra.BCC";
        ((api.androidx.core.app.ShareCompat$IntentBuilder) self).combineArrayExtra(o0, arg1);
        return self;
    }

    /** addEmailCc(Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object addEmailCc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mCcAddresses;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mCcAddresses = o0;
                case 2:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mCcAddresses;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return self;
            }
        }
    }

    /** addEmailCc([Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object addEmailCc$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "android.intent.extra.CC";
        ((api.androidx.core.app.ShareCompat$IntentBuilder) self).combineArrayExtra(o0, arg1);
        return self;
    }

    /** addEmailTo(Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object addEmailTo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mToAddresses;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mToAddresses = o0;
                case 2:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mToAddresses;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return self;
            }
        }
    }

    /** addEmailTo([Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object addEmailTo$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "android.intent.extra.EMAIL";
        ((api.androidx.core.app.ShareCompat$IntentBuilder) self).combineArrayExtra(o0, arg1);
        return self;
    }

    /** addStream(Landroid/net/Uri;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object addStream(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mStreams;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mStreams = o0;
                case 2:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mStreams;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return self;
            }
        }
    }

    /** createChooserIntent()Landroid/content/Intent; */
    public static Object createChooserIntent(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).getIntent();
        o1 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mChooserTitle;
        o0 = api.android.content.Intent.createChooser(o0, o1);
        return o0;
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mContext;
        return o0;
    }

    /** getIntent()Landroid/content/Intent; */
    public static Object getIntent(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mToAddresses;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = "android.intent.extra.EMAIL";
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).combineArrayExtra$2(o2, o0);
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mToAddresses = o1;
                case 2:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mCcAddresses;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o2 = "android.intent.extra.CC";
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).combineArrayExtra$2(o2, o0);
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mCcAddresses = o1;
                case 4:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mBccAddresses;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = "android.intent.extra.BCC";
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).combineArrayExtra$2(o2, o0);
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mBccAddresses = o1;
                case 6:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mStreams;
                    o2 = "android.intent.extra.STREAM";
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i3 = 1;
                    if (i0 <= i3) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o1 = "android.intent.action.SEND_MULTIPLE";
                    ((api.android.content.Intent) o0).setAction(o1);
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o1 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mStreams;
                    ((api.android.content.Intent) o0).putParcelableArrayListExtra(o2, o1);
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o1 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mStreams;
                    api.androidx.core.app.ShareCompat.migrateExtraStreamToClipData(o0, o1);
                    block = 13; continue;
                case 9:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o3 = "android.intent.action.SEND";
                    ((api.android.content.Intent) o0).setAction(o3);
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mStreams;
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o1 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mStreams;
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.java.util.ArrayList) o1).get(i3);
                    o1 = bridge.Runtime.cast(o1, api.android.os.Parcelable.class);
                    ((api.android.content.Intent) o0).putExtra$6(o2, o1);
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o1 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mStreams;
                    api.androidx.core.app.ShareCompat.migrateExtraStreamToClipData(o0, o1);
                    block = 13; continue;
                case 12:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    ((api.android.content.Intent) o0).removeExtra(o2);
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    ((api.android.content.Intent) o0).setClipData(o1);
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    i1 = ((api.android.content.Intent) o0).getFlags();
                    i1 = i1 & -2;
                    ((api.android.content.Intent) o0).setFlags(i1);
                case 13:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    return o0;
            }
        }
    }

    /** setChooserTitle(I)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object setChooserTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mContext;
        oA1 = ((api.android.content.Context) o0).getText(arg1);
        oA1 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).setChooserTitle(oA1);
        return oA1;
    }

    /** setChooserTitle(Ljava/lang/CharSequence;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object setChooserTitle$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mChooserTitle = arg1;
        return self;
    }

    /** setEmailBcc([Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object setEmailBcc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
        o1 = "android.intent.extra.BCC";
        ((api.android.content.Intent) o0).putExtra$4(o1, arg1);
        return self;
    }

    /** setEmailCc([Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object setEmailCc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
        o1 = "android.intent.extra.CC";
        ((api.android.content.Intent) o0).putExtra$4(o1, arg1);
        return self;
    }

    /** setEmailTo([Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object setEmailTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mToAddresses;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mToAddresses = o0;
                case 2:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o1 = "android.intent.extra.EMAIL";
                    ((api.android.content.Intent) o0).putExtra$4(o1, arg1);
                    return self;
            }
        }
    }

    /** setHtmlText(Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object setHtmlText(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o1 = "android.intent.extra.HTML_TEXT";
                    ((api.android.content.Intent) o0).putExtra$2(o1, arg1);
                    o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
                    o1 = "android.intent.extra.TEXT";
                    i0 = ((api.android.content.Intent) o0).hasExtra(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.android.text.Html.fromHtml(arg1);
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).setText(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** setStream(Landroid/net/Uri;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object setStream(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mStreams = o0;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.app.ShareCompat$IntentBuilder) self).addStream(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** setSubject(Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object setSubject(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
        o1 = "android.intent.extra.SUBJECT";
        ((api.android.content.Intent) o0).putExtra$2(o1, arg1);
        return self;
    }

    /** setText(Ljava/lang/CharSequence;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object setText(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
        o1 = "android.intent.extra.TEXT";
        ((api.android.content.Intent) o0).putExtra$7(o1, arg1);
        return self;
    }

    /** setType(Ljava/lang/String;)Landroidx/core/app/ShareCompat$IntentBuilder; */
    public static Object setType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mIntent;
        ((api.android.content.Intent) o0).setType(arg1);
        return self;
    }

    /** startChooser()V */
    public static void startChooser(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).mContext;
        o1 = ((api.androidx.core.app.ShareCompat$IntentBuilder) self).createChooserIntent();
        ((api.android.content.Context) o0).startActivity(o1);
        return;
    }
}
