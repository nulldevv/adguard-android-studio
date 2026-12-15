package lowered.androidx.browser.browseractions;

/** BrowserActionsFallbackMenuUi.java (androidx.browser.browseractions.BrowserActionsFallbackMenuUi) */
public final class BrowserActionsFallbackMenuUi {
    public static final String TAG = "BrowserActionskMenuUi";
    /** Landroidx/browser/browseractions/BrowserActionsFallbackMenuDialog; */
    public Object mBrowserActionsDialog;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Ljava/util/List; */
    public Object mMenuItems;
    /** Landroidx/browser/browseractions/BrowserActionsFallbackMenuUi$BrowserActionsFallMenuUiListener; */
    public Object mMenuUiListener;
    /** Landroid/net/Uri; */
    public Object mUri;

    /** <init>(Landroid/content/Context;Landroid/net/Uri;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mContext = arg1;
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mUri = arg2;
        arg1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).buildFallbackMenuItemList(arg3);
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mMenuItems = arg1;
        return;
    }

    /** buildCopyAction()Ljava/lang/Runnable; */
    public static Object buildCopyAction(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi$1.$allocate();
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi$1) o0).$init(self);
        return o0;
    }

    /** buildFallbackMenuItemList(Ljava/util/List;)Ljava/util/List; */
    public static Object buildFallbackMenuItemList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        o1 = api.androidx.browser.browseractions.BrowserActionItem.$allocate();
        o2 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mContext;
        i3 = api.androidx.browser.R$string.fallback_menu_item_open_in_browser;
        o2 = ((api.android.content.Context) o2).getString(i3);
        o3 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).buildOpenInBrowserAction();
        ((api.androidx.browser.browseractions.BrowserActionItem) o1).$init(o2, o3);
        ((api.java.util.List) o0).add(o1);
        o1 = api.androidx.browser.browseractions.BrowserActionItem.$allocate();
        o2 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mContext;
        i3 = api.androidx.browser.R$string.fallback_menu_item_copy_link;
        o2 = ((api.android.content.Context) o2).getString(i3);
        o3 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).buildCopyAction();
        ((api.androidx.browser.browseractions.BrowserActionItem) o1).$init$2(o2, o3);
        ((api.java.util.List) o0).add(o1);
        o1 = api.androidx.browser.browseractions.BrowserActionItem.$allocate();
        o2 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mContext;
        i3 = api.androidx.browser.R$string.fallback_menu_item_share_link;
        o2 = ((api.android.content.Context) o2).getString(i3);
        o3 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).buildShareAction();
        ((api.androidx.browser.browseractions.BrowserActionItem) o1).$init(o2, o3);
        ((api.java.util.List) o0).add(o1);
        ((api.java.util.List) o0).addAll(arg1);
        return o0;
    }

    /** buildOpenInBrowserAction()Landroid/app/PendingIntent; */
    public static Object buildOpenInBrowserAction(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.VIEW";
        o2 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mUri;
        ((api.android.content.Intent) o0).$init$2(o1, o2);
        o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mContext;
        i2 = 0;
        o2 = null;
        o0 = api.android.app.PendingIntent.getActivity(o1, i2, o0, i2);
        return o0;
    }

    /** buildShareAction()Landroid/app/PendingIntent; */
    public static Object buildShareAction(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.SEND";
        ((api.android.content.Intent) o0).$init(o1);
        o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mUri;
        o1 = ((api.android.net.Uri) o1).$toString();
        o2 = "android.intent.extra.TEXT";
        ((api.android.content.Intent) o0).putExtra$2(o2, o1);
        o1 = "text/plain";
        ((api.android.content.Intent) o0).setType(o1);
        o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mContext;
        i2 = 0;
        o2 = null;
        o0 = api.android.app.PendingIntent.getActivity(o1, i2, o0, i2);
        return o0;
    }

    /** initMenuView(Landroid/view/View;)Landroidx/browser/browseractions/BrowserActionsFallbackMenuView; */
    public static Object initMenuView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        i0 = api.androidx.browser.R$id.browser_actions_menu_view;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.androidx.browser.browseractions.BrowserActionsFallbackMenuView.class);
        i1 = api.androidx.browser.R$id.browser_actions_header_text;
        o1 = ((api.android.view.View) arg1).findViewById(i1);
        o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
        o2 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mUri;
        o2 = ((api.android.net.Uri) o2).$toString();
        ((api.android.widget.TextView) o1).setText(o2);
        o2 = api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi$3.$allocate();
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi$3) o2).$init(self, o1);
        ((api.android.view.View) o1).setOnClickListener(o2);
        i1 = api.androidx.browser.R$id.browser_actions_menu_items;
        arg1 = ((api.android.view.View) arg1).findViewById(i1);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.ListView.class);
        o1 = api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter.$allocate();
        o2 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mMenuItems;
        o3 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mContext;
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter) o1).$init(o2, o3);
        ((api.android.widget.ListView) arg1).setAdapter(o1);
        ((api.android.widget.AdapterView) arg1).setOnItemClickListener(self);
        return o0;
    }

    /** displayMenu()V */
    public static void displayMenu(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mContext;
                    o0 = api.android.view.LayoutInflater.from(o0);
                    i1 = api.androidx.browser.R$layout.browser_actions_context_menu_page;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, o2);
                    o1 = api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog.$allocate();
                    o2 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mContext;
                    o3 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).initMenuView(o0);
                    ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog) o1).$init(o2, o3);
                    ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mBrowserActionsDialog = o1;
                    ((api.android.app.Dialog) o1).setContentView(o0);
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mMenuUiListener;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mBrowserActionsDialog;
                    o2 = api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi$2.$allocate();
                    ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi$2) o2).$init(self, o0);
                    ((api.android.app.Dialog) o1).setOnShowListener(o2);
                case 2:
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mBrowserActionsDialog;
                    ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog) o0).show();
                    return;
            }
        }
    }

    /** onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V */
    public static void onItemClick(Object self, Object arg1, Object arg2, int arg3, long arg4) throws Throwable {
        Object oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mMenuItems;
                    arg1 = ((api.java.util.List) arg1).get(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.browser.browseractions.BrowserActionItem.class);
                    arg2 = ((api.androidx.browser.browseractions.BrowserActionItem) arg1).getAction();
                    oA3 = "BrowserActionskMenuUi";
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    try {
                        arg1 = ((api.androidx.browser.browseractions.BrowserActionItem) arg1).getAction();
                        ((api.android.app.PendingIntent) arg1).send();
                    } catch (caught.api.android.app.PendingIntent$CanceledException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = "Failed to send custom item action";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(oA3, arg2, arg1);
                    block = 6; continue;
                case 4:
                    arg2 = ((api.androidx.browser.browseractions.BrowserActionItem) arg1).getRunnableAction();
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.browser.browseractions.BrowserActionItem) arg1).getRunnableAction();
                    ((api.java.lang.Runnable) arg1).run();
                case 6:
                    arg1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mBrowserActionsDialog;
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = "Cannot dismiss dialog, it has already been dismissed.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA3, arg1);
                    return;
                case 8:
                    ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog) arg1).dismiss();
                    return;
            }
        }
    }

    /** setMenuUiListener(Landroidx/browser/browseractions/BrowserActionsFallbackMenuUi$BrowserActionsFallMenuUiListener;)V */
    public static void setMenuUiListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) self).mMenuUiListener = arg1;
        return;
    }
}
