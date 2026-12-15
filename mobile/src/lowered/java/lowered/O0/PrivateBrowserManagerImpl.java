package lowered.O0;

/** PrivateBrowserManagerImpl.kt (O0.b) */
public final class PrivateBrowserManagerImpl {
    /** LO0/b$b; */
    public static Object h;
    /** LC3/n; */
    public static Object i;
    /** Landroid/content/Context; */
    public Object context;
    /** LE1/N; */
    public Object storage;
    /** Le7/g; */
    public Object popularWebsitesList;
    /** Ljava/lang/Object; */
    public Object cacheSync;
    /** LO0/b$a; */
    public Object assistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.O0.PrivateBrowserManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.O0.PrivateBrowserManagerImpl$b) o0).$init(o1);
        api.O0.PrivateBrowserManagerImpl.h = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.O0.PrivateBrowserManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.O0.PrivateBrowserManagerImpl.i = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE1/N;)V */
    public static void initialize(Object self, Object context, Object storage) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O0.PrivateBrowserManagerImpl) self).context = context;
        ((api.O0.PrivateBrowserManagerImpl) self).storage = storage;
        context = api.O0.PrivateBrowserManagerImpl$c.e;
        context = api.e7.h.b(context);
        ((api.O0.PrivateBrowserManagerImpl) self).popularWebsitesList = context;
        context = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) context).$init();
        ((api.O0.PrivateBrowserManagerImpl) self).cacheSync = context;
        context = api.O0.PrivateBrowserManagerImpl$a.$allocate();
        ((api.O0.PrivateBrowserManagerImpl$a) context).$init();
        ((api.O0.PrivateBrowserManagerImpl) self).assistant = context;
        return;
    }

    /** A2()Z */
    public static int getCanShowCreateShortcutXiaomiDialog(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o0 = ((api.E1.PrivateBrowserSettingsStorage) o0).A2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).assistant;
                    i0 = ((api.O0.PrivateBrowserManagerImpl$a) o0).getCanShowCreateShortcutXiaomiDialog();
                case 3:
                    return i0;
            }
        }
    }

    /** C9()Ljava/util/List; */
    public static Object getPopularWebsitesList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).popularWebsitesList;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.O0.PrivateBrowserManagerImpl) self).context;
                    o1 = ((api.android.content.Context) o1).getFilesDir();
                    o1 = ((api.java.io.File) o1).getParent();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "/app_webview/Default/Service Worker/CacheStorage";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.File) o0).$init(o1);
                    o1 = api.java.io.File.$allocate();
                    o2 = ((api.O0.PrivateBrowserManagerImpl) self).context;
                    o2 = ((api.android.content.Context) o2).getFilesDir();
                    o2 = ((api.java.io.File) o2).getParent();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "/app_webview/Service Worker/CacheStorage";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.io.File) o1).$init(o2);
                    o0 = new api.java.io.File[] {(api.java.io.File) o0, (api.java.io.File) o1};
                    o0 = api.f7.q.p(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.io.File.class);
                    i4 = ((api.java.io.File) o3).exists();
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    i3 = ((api.java.io.File) o3).isDirectory();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 5:
                    o0 = api.x3.CollectionExtensions.b(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.O0.PrivateBrowserManagerImpl.i;
                    o1 = "No cache directory found";
                    ((api.C3.Logger) o0).info(o1);
                    return;
                case 7:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.io.File.class);
                    o1 = ((api.java.io.File) o1).listFiles();
                    if (o1 == null) { block = 8; continue; }
                case 10:
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 11:
                    if (i4 >= i2) { block = 8; continue; }
                case 12:
                    o5 = ((Object[]) o1)[i4];
                    i6 = ((api.java.io.File) o5).isDirectory();
                    if (i6 == 0) { block = 17; continue; }
                case 13:
                    o5 = ((api.java.io.File) o5).listFiles();
                    if (o5 == null) { block = 17; continue; }
                case 14:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    i6 = java.lang.reflect.Array.getLength(o5);
                    i7 = i3;
                case 15:
                    if (i7 >= i6) { block = 17; continue; }
                case 16:
                    o8 = ((Object[]) o5)[i7];
                    api.kotlin.jvm.internal.Intrinsics.d(o8);
                    api.q7.i.l(o8);
                    i7 = i7 + 1;
                    block = 15; continue;
                case 17:
                    i4 = i4 + 1;
                    block = 11; continue;
                case 18:
                    return;
            }
        }
    }

    /** H8()V */
    public static void H8(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O0.PrivateBrowserManagerImpl) self).getCountOfOpeningPrivateBrowser();
        i0 = i0 + 1;
        ((api.O0.PrivateBrowserManagerImpl) self).setCountOfOpeningPrivateBrowser(i0);
        return;
    }

    /** Ia(Z)V */
    public static void setCanShowCreateShortcutXiaomiDialog(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.PrivateBrowserSettingsStorage) o0).A3(oA1);
        return;
    }

    /** K1()V */
    public static void K1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.O0.PrivateBrowserManagerImpl) self).context;
                    o1 = ((api.android.content.Context) o1).getFilesDir();
                    o1 = ((api.java.io.File) o1).getParent();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "/app_webview/Default/Cookies";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.File) o0).$init(o1);
                    o1 = api.java.io.File.$allocate();
                    o2 = ((api.O0.PrivateBrowserManagerImpl) self).context;
                    o2 = ((api.android.content.Context) o2).getFilesDir();
                    o2 = ((api.java.io.File) o2).getParent();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "/app_webview/Default/Cookies-journal";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.io.File) o1).$init(o2);
                    o2 = api.java.io.File.$allocate();
                    o3 = ((api.O0.PrivateBrowserManagerImpl) self).context;
                    o3 = ((api.android.content.Context) o3).getFilesDir();
                    o3 = ((api.java.io.File) o3).getParent();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = "/app_webview/Cookies";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.io.File) o2).$init(o3);
                    o3 = api.java.io.File.$allocate();
                    o4 = ((api.O0.PrivateBrowserManagerImpl) self).context;
                    o4 = ((api.android.content.Context) o4).getFilesDir();
                    o4 = ((api.java.io.File) o4).getParent();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = "/app_webview/Cookies-journal";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.io.File) o3).$init(o4);
                    o0 = new api.java.io.File[] {(api.java.io.File) o0, (api.java.io.File) o1, (api.java.io.File) o2, (api.java.io.File) o3};
                    o0 = api.f7.q.p(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.io.File.class);
                    i3 = ((api.java.io.File) o3).exists();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.x3.CollectionExtensions.b(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 9; continue; }
                case 5:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.io.File.class);
                    ((api.java.io.File) o1).delete();
                    block = 6; continue;
                case 8:
                    return;
                case 9:
                    o0 = api.O0.PrivateBrowserManagerImpl.i;
                    o1 = "No cache directory found";
                    ((api.C3.Logger) o0).info(o1);
                    return;
            }
        }
    }

    /** R0()Ld0/c; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        o8 = api.d0.PrivateBrowserSettingsImpExData.$allocate();
        o1 = ((api.O0.PrivateBrowserManagerImpl) self).getSearchEngine();
        i0 = ((api.O0.PrivateBrowserManagerImpl) self).getBrowserDefaultDialogWasShown();
        o2 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.O0.PrivateBrowserManagerImpl) self).getSearchSuggestionsEnabled();
        o3 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.O0.PrivateBrowserManagerImpl) self).getEnabledSearchSuggestionsDialogWasShown();
        o4 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.O0.PrivateBrowserManagerImpl) self).getCreateShortcutDialogWasShown();
        o5 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.O0.PrivateBrowserManagerImpl) self).getCountOfOpeningPrivateBrowser();
        o6 = api.java.lang.Integer.valueOf(i0);
        i0 = ((api.O0.PrivateBrowserManagerImpl) self).getCanShowCreateShortcutXiaomiDialog();
        o7 = api.java.lang.Boolean.valueOf(i0);
        o0 = o8;
        ((api.d0.PrivateBrowserSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** S1()Z */
    public static int getCreateShortcutDialogWasShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o0 = ((api.E1.PrivateBrowserSettingsStorage) o0).S1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).assistant;
                    i0 = ((api.O0.PrivateBrowserManagerImpl$a) o0).getCreateShortcutDialogWasShown();
                case 3:
                    return i0;
            }
        }
    }

    /** U0()Z */
    public static int getCacheCleared(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o0 = ((api.E1.PrivateBrowserSettingsStorage) o0).B3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** V6()V */
    public static void V6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.PrivateBrowserSettingsStorage) o0).D3(o1);
        return;
    }

    /** Z7()V */
    public static void Z7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).cacheSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.O0.PrivateBrowserManagerImpl) self).getCacheCleared();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.O0.PrivateBrowserManagerImpl.i;
                        o2 = "Cache already cleared";
                        ((api.C3.Logger) o1).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    o1 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        ((api.O0.PrivateBrowserManagerImpl) self).K1();
                        ((api.O0.PrivateBrowserManagerImpl) self).Z8();
                        i1 = 1;
                        ((api.O0.PrivateBrowserManagerImpl) self).setCacheCleared(i1);
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** Z8()V */
    public static void Z8(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t2.WebViewAvailabilityChecker.a;
                    o1 = api.O0.PrivateBrowserManagerImpl.i;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i0 = api.t2.WebViewAvailabilityChecker.b(o0, o1, o2, i3, o2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.android.webkit.WebStorage.getInstance();
                    ((api.android.webkit.WebStorage) o0).deleteAllData();
                    ((api.O0.PrivateBrowserManagerImpl) self).D();
                    return;
            }
        }
    }

    /** c2(Z)V */
    public static void setCacheCleared(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.PrivateBrowserSettingsStorage) o0).F3(oA1);
        return;
    }

    /** e2(I)V */
    public static void setCountOfOpeningPrivateBrowser(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.PrivateBrowserSettingsStorage) o0).z3(oA1);
        return;
    }

    /** e7(Z)V */
    public static void setSearchSuggestionsEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.PrivateBrowserSettingsStorage) o0).D3(oA1);
        return;
    }

    /** f3()Z */
    public static int getSearchSuggestionsEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o0 = ((api.E1.PrivateBrowserSettingsStorage) o0).f3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).assistant;
                    i0 = ((api.O0.PrivateBrowserManagerImpl$a) o0).getSearchSuggestionsEnabled();
                case 3:
                    return i0;
            }
        }
    }

    /** g()Z */
    public static int getEnabledSearchSuggestionsDialogWasShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o0 = ((api.E1.PrivateBrowserSettingsStorage) o0).g();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).assistant;
                    i0 = ((api.O0.PrivateBrowserManagerImpl$a) o0).getEnabledSearchSuggestionsDialogWasShown();
                case 3:
                    return i0;
            }
        }
    }

    /** g4(Z)V */
    public static void setEnabledSearchSuggestionsDialogWasShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.PrivateBrowserSettingsStorage) o0).C3(oA1);
        return;
    }

    /** k5()V */
    public static void k5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.PrivateBrowserSettingsStorage) o0).y3(o1);
        return;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.d0.PrivateBrowserSettingsImpExData.class);
        ((api.O0.PrivateBrowserManagerImpl) self).z(arg1);
        return;
    }

    /** o0()Z */
    public static int getBrowserDefaultDialogWasShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o0 = ((api.E1.PrivateBrowserSettingsStorage) o0).o0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).assistant;
                    i0 = ((api.O0.PrivateBrowserManagerImpl$a) o0).getBrowserDefaultDialogWasShown();
                case 3:
                    return i0;
            }
        }
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).R0();
        return o0;
    }

    /** v3()I */
    public static int getCountOfOpeningPrivateBrowser(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o0 = ((api.E1.PrivateBrowserSettingsStorage) o0).v3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).assistant;
                    i0 = ((api.O0.PrivateBrowserManagerImpl$a) o0).getCountOfOpeningPrivateBrowser();
                case 3:
                    return i0;
            }
        }
    }

    /** v7(Z)V */
    public static void setCreateShortcutDialogWasShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.PrivateBrowserSettingsStorage) o0).E3(oA1);
        return;
    }

    /** v8(Z)V */
    public static void setBrowserDefaultDialogWasShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.PrivateBrowserSettingsStorage) o0).G3(oA1);
        return;
    }

    /** x1()Lcom/adguard/android/model/private_browser/SearchEngine; */
    public static Object getSearchEngine(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o0 = ((api.E1.PrivateBrowserSettingsStorage) o0).x1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).assistant;
                    o0 = ((api.O0.PrivateBrowserManagerImpl$a) o0).getDefaultSearchEngine();
                case 2:
                    return o0;
            }
        }
    }

    /** y3(Lcom/adguard/android/model/private_browser/SearchEngine;)V */
    public static void setSearchEngine(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
        ((api.E1.PrivateBrowserSettingsStorage) o0).y3(arg1);
        return;
    }

    /** z(Ld0/c;)V */
    public static void z(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) params).getSearchEngine();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o1 = ((api.E1.PrivateBrowserSettingsStorage) o1).x1();
                    if (o1 == o0) { block = 3; continue; }
                case 2:
                    o1 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    ((api.E1.PrivateBrowserSettingsStorage) o1).y3(o0);
                case 3:
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) params).getBrowserDefaultDialogWasShown();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o1 = ((api.E1.PrivateBrowserSettingsStorage) o1).o0();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    ((api.E1.PrivateBrowserSettingsStorage) o1).G3(o0);
                case 6:
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) params).getSearchSuggestionsEnabled();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o1 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o1 = ((api.E1.PrivateBrowserSettingsStorage) o1).f3();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    ((api.E1.PrivateBrowserSettingsStorage) o1).D3(o0);
                case 9:
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) params).getEnabledSearchSuggestionsDialogWasShown();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o1 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o1 = ((api.E1.PrivateBrowserSettingsStorage) o1).g();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    ((api.E1.PrivateBrowserSettingsStorage) o1).C3(o0);
                case 12:
                    params = ((api.d0.PrivateBrowserSettingsImpExData) params).getCreateShortcutDialogWasShown();
                    if (params == null) { block = 15; continue; }
                case 13:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    o0 = ((api.E1.PrivateBrowserSettingsStorage) o0).S1();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, params);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.O0.PrivateBrowserManagerImpl) self).storage;
                    ((api.E1.PrivateBrowserSettingsStorage) o0).E3(params);
                case 15:
                    return;
            }
        }
    }
}
