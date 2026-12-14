package lowered.androidx.browser.browseractions;

/** androidx.browser.browseractions.BrowserActionsIntent$Builder */
public final class BrowserActionsIntent$Builder {
    /** Landroid/content/Context; */
    public Object mContext;
    /** Ljava/util/List; */
    public Object mImageUris;
    /** Landroid/content/Intent; */
    public Object mIntent;
    /** Ljava/util/ArrayList; */
    public Object mMenuItems;
    /** Landroid/app/PendingIntent; */
    public Object mOnItemSelectedPendingIntent;
    public int mType;
    /** Landroid/net/Uri; */
    public Object mUri;

    /** <init>(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.content.Intent.$allocate();
        o1 = "androidx.browser.browseractions.browser_action_open";
        ((api.android.content.Intent) o0).$init(o1);
        ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mIntent = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mType = i0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mMenuItems = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mOnItemSelectedPendingIntent = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mImageUris = o0;
        ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mContext = arg1;
        ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mUri = arg2;
        return;
    }

    /** getBundleFromItem(Landroidx/browser/browseractions/BrowserActionItem;)Landroid/os/Bundle; */
    public static Object getBundleFromItem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.browser.browseractions.BrowserActionItem) arg1).getTitle();
                    o2 = "androidx.browser.browseractions.TITLE";
                    ((api.android.os.BaseBundle) o0).putString(o2, o1);
                    o1 = "androidx.browser.browseractions.ACTION";
                    o2 = ((api.androidx.browser.browseractions.BrowserActionItem) arg1).getAction();
                    ((api.android.os.Bundle) o0).putParcelable(o1, o2);
                    i1 = ((api.androidx.browser.browseractions.BrowserActionItem) arg1).getIconId();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = "androidx.browser.browseractions.ICON_ID";
                    i2 = ((api.androidx.browser.browseractions.BrowserActionItem) arg1).getIconId();
                    ((api.android.os.BaseBundle) o0).putInt(o1, i2);
                case 2:
                    o1 = ((api.androidx.browser.browseractions.BrowserActionItem) arg1).getIconUri();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = "androidx.browser.browseractions.ICON_URI";
                    arg1 = ((api.androidx.browser.browseractions.BrowserActionItem) arg1).getIconUri();
                    ((api.android.os.Bundle) o0).putParcelable(o1, arg1);
                case 4:
                    return o0;
            }
        }
    }

    /** build()Landroidx/browser/browseractions/BrowserActionsIntent; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mIntent;
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mUri;
                    ((api.android.content.Intent) o0).setData(o1);
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mIntent;
                    o1 = "androidx.browser.browseractions.extra.TYPE";
                    i2 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mType;
                    ((api.android.content.Intent) o0).putExtra$2(o1, i2);
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mIntent;
                    o1 = "androidx.browser.browseractions.extra.MENU_ITEMS";
                    o2 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mMenuItems;
                    ((api.android.content.Intent) o0).putParcelableArrayListExtra(o1, o2);
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mContext;
                    o1 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o1).$init();
                    i2 = 0;
                    o2 = null;
                    o0 = api.android.app.PendingIntent.getActivity(o0, i2, o1, i2);
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mIntent;
                    o2 = "androidx.browser.browseractions.APP_ID";
                    ((api.android.content.Intent) o1).putExtra$5(o2, o0);
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mOnItemSelectedPendingIntent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mIntent;
                    o2 = "androidx.browser.browseractions.extra.SELECTED_ACTION_PENDING_INTENT";
                    ((api.android.content.Intent) o1).putExtra$5(o2, o0);
                case 2:
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mIntent;
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mImageUris;
                    o2 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mContext;
                    api.androidx.browser.browseractions.BrowserServiceFileProvider.grantReadPermission(o0, o1, o2);
                    o0 = api.androidx.browser.browseractions.BrowserActionsIntent.$allocate();
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mIntent;
                    ((api.androidx.browser.browseractions.BrowserActionsIntent) o0).$init(o1);
                    return o0;
            }
        }
    }

    /** setCustomItems(Ljava/util/ArrayList;)Landroidx/browser/browseractions/BrowserActionsIntent$Builder; */
    public static Object setCustomItems(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i1 = 5;
                    if (i0 > i1) { block = 10; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    i1 = ((api.java.util.ArrayList) arg1).size();
                    if (i0 >= i1) { block = 9; continue; }
                case 3:
                    o1 = ((api.java.util.ArrayList) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.browser.browseractions.BrowserActionItem.class);
                    o1 = ((api.androidx.browser.browseractions.BrowserActionItem) o1).getTitle();
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 != 0) { block = 8; continue; }
                case 4:
                    o1 = ((api.java.util.ArrayList) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.browser.browseractions.BrowserActionItem.class);
                    o1 = ((api.androidx.browser.browseractions.BrowserActionItem) o1).getAction();
                    if (o1 == null) { block = 8; continue; }
                case 5:
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mMenuItems;
                    o2 = ((api.java.util.ArrayList) arg1).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.browser.browseractions.BrowserActionItem.class);
                    o2 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).getBundleFromItem(o2);
                    ((api.java.util.ArrayList) o1).add(o2);
                    o1 = ((api.java.util.ArrayList) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.browser.browseractions.BrowserActionItem.class);
                    o1 = ((api.androidx.browser.browseractions.BrowserActionItem) o1).getIconUri();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mImageUris;
                    o2 = ((api.java.util.ArrayList) arg1).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.browser.browseractions.BrowserActionItem.class);
                    o2 = ((api.androidx.browser.browseractions.BrowserActionItem) o2).getIconUri();
                    ((api.java.util.List) o1).add(o2);
                case 7:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Custom item should contain a non-empty title and non-null intent.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 9:
                    return self;
                case 10:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Exceeded maximum toolbar item count of 5";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setCustomItems([Landroidx/browser/browseractions/BrowserActionItem;)Landroidx/browser/browseractions/BrowserActionsIntent$Builder; */
    public static Object setCustomItems$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        arg1 = api.java.util.Arrays.asList(arg1);
        ((api.java.util.ArrayList) o0).$init(arg1);
        arg1 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).setCustomItems(o0);
        return arg1;
    }

    /** setOnItemSelectedAction(Landroid/app/PendingIntent;)Landroidx/browser/browseractions/BrowserActionsIntent$Builder; */
    public static Object setOnItemSelectedAction(Object self, Object arg1) throws Throwable {
        ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mOnItemSelectedPendingIntent = arg1;
        return self;
    }

    /** setUrlType(I)Landroidx/browser/browseractions/BrowserActionsIntent$Builder; */
    public static Object setUrlType(Object self, int arg1) throws Throwable {
        ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) self).mType = arg1;
        return self;
    }
}
