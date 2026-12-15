package lowered.androidx.browser.customtabs;

/** CustomTabsClient.java (androidx.browser.customtabs.CustomTabsClient$2) */
public final class CustomTabsClient$2 {
    /** Landroid/os/Handler; */
    public Object mHandler;
    /** Landroidx/browser/customtabs/CustomTabsClient; */
    public Object this$0;
    /** Landroidx/browser/customtabs/CustomTabsCallback; */
    public Object val$callback;

    /** <init>(Landroidx/browser/customtabs/CustomTabsClient;Landroidx/browser/customtabs/CustomTabsCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.browser.customtabs.CustomTabsClient$2) self).this$0 = arg1;
        ((api.androidx.browser.customtabs.CustomTabsClient$2) self).val$callback = arg2;
        ((api.android.support.customtabs.ICustomTabsCallback$a) self).$init();
        arg1 = api.android.os.Handler.$allocate();
        arg2 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) arg1).$init(arg2);
        ((api.androidx.browser.customtabs.CustomTabsClient$2) self).mHandler = arg1;
        return;
    }

    /** extraCallback(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void extraCallback(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsClient$2) self).val$callback;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsClient$2) self).mHandler;
                    o1 = api.androidx.browser.customtabs.CustomTabsClient$2$2.$allocate();
                    ((api.androidx.browser.customtabs.CustomTabsClient$2$2) o1).$init(self, arg1, arg2);
                    ((api.android.os.Handler) o0).post(o1);
                    return;
            }
        }
    }

    /** extraCallbackWithResult(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object extraCallbackWithResult(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsClient$2) self).val$callback;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.browser.customtabs.CustomTabsCallback) o0).extraCallbackWithResult(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** onMessageChannelReady(Landroid/os/Bundle;)V */
    public static void onMessageChannelReady(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsClient$2) self).val$callback;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsClient$2) self).mHandler;
                    o1 = api.androidx.browser.customtabs.CustomTabsClient$2$3.$allocate();
                    ((api.androidx.browser.customtabs.CustomTabsClient$2$3) o1).$init(self, arg1);
                    ((api.android.os.Handler) o0).post(o1);
                    return;
            }
        }
    }

    /** onNavigationEvent(ILandroid/os/Bundle;)V */
    public static void onNavigationEvent(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsClient$2) self).val$callback;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsClient$2) self).mHandler;
                    o1 = api.androidx.browser.customtabs.CustomTabsClient$2$1.$allocate();
                    ((api.androidx.browser.customtabs.CustomTabsClient$2$1) o1).$init(self, arg1, arg2);
                    ((api.android.os.Handler) o0).post(o1);
                    return;
            }
        }
    }

    /** onPostMessage(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onPostMessage(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsClient$2) self).val$callback;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsClient$2) self).mHandler;
                    o1 = api.androidx.browser.customtabs.CustomTabsClient$2$4.$allocate();
                    ((api.androidx.browser.customtabs.CustomTabsClient$2$4) o1).$init(self, arg1, arg2);
                    ((api.android.os.Handler) o0).post(o1);
                    return;
            }
        }
    }

    /** onRelationshipValidationResult(ILandroid/net/Uri;ZLandroid/os/Bundle;)V */
    public static void onRelationshipValidationResult(Object self, int arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null;
        int i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsClient$2) self).val$callback;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsClient$2) self).mHandler;
                    o7 = api.androidx.browser.customtabs.CustomTabsClient$2$5.$allocate();
                    o1 = o7;
                    o2 = self;
                    i3 = arg1;
                    o4 = arg2;
                    i5 = arg3;
                    o6 = arg4;
                    ((api.androidx.browser.customtabs.CustomTabsClient$2$5) o1).$init(o2, i3, o4, i5, o6);
                    ((api.android.os.Handler) o0).post(o7);
                    return;
            }
        }
    }
}
