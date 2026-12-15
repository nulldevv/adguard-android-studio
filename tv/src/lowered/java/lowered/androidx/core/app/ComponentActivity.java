package lowered.androidx.core.app;

/** ComponentActivity.kt (androidx.core.app.ComponentActivity) */
public final class ComponentActivity {
    /** Landroidx/collection/SimpleArrayMap; */
    public Object extraDataMap;
    /** Landroidx/lifecycle/LifecycleRegistry; */
    public Object lifecycleRegistry;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.app.Activity) self).$init();
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        ((api.androidx.core.app.ComponentActivity) self).extraDataMap = o0;
        o0 = api.androidx.lifecycle.LifecycleRegistry.$allocate();
        ((api.androidx.lifecycle.LifecycleRegistry) o0).$init(self);
        ((api.androidx.core.app.ComponentActivity) self).lifecycleRegistry = o0;
        return;
    }

    /** getExtraDataMap$annotations()V */
    public static void getExtraDataMap$annotations() throws Throwable {
        return;
    }

    /** getLifecycleRegistry$annotations()V */
    public static void getLifecycleRegistry$annotations() throws Throwable {
        return;
    }

    /** shouldSkipDump([Ljava/lang/String;)Z */
    public static int shouldSkipDump(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (args == null) { block = 24; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(args);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 24; continue;
                case 3:
                    args = ((Object[]) args)[i0];
                    i1 = ((api.java.lang.String) args).$hashCode();
                    i2 = 1;
                    switch (i1) {
                        case -645125871: block = 20; continue;
                        case 100470631: block = 15; continue;
                        case 472614934: block = 13; continue;
                        case 1159329357: block = 8; continue;
                        case 1455016274: block = 5; continue;
                    }
                case 4:
                    block = 24; continue;
                case 5:
                    o1 = "--autofill";
                    iA1 = ((api.java.lang.String) args).$equals(o1);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 24; continue;
                case 7:
                    return i2;
                case 8:
                    o1 = "--contentcapture";
                    iA1 = ((api.java.lang.String) args).$equals(o1);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 24; continue;
                case 10:
                    iA1 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (iA1 < i1) { block = 12; continue; }
                case 11:
                    i0 = i2;
                case 12:
                    return i0;
                case 13:
                    o1 = "--list-dumpables";
                    iA1 = ((api.java.lang.String) args).$equals(o1);
                    if (iA1 != 0) { block = 17; continue; }
                case 14:
                    block = 24; continue;
                case 15:
                    o1 = "--dump-dumpable";
                    iA1 = ((api.java.lang.String) args).$equals(o1);
                    if (iA1 != 0) { block = 17; continue; }
                case 16:
                    block = 24; continue;
                case 17:
                    iA1 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (iA1 < i1) { block = 19; continue; }
                case 18:
                    i0 = i2;
                case 19:
                    return i0;
                case 20:
                    o1 = "--translation";
                    iA1 = ((api.java.lang.String) args).$equals(o1);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 24; continue;
                case 22:
                    iA1 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (iA1 < i1) { block = 24; continue; }
                case 23:
                    i0 = i2;
                case 24:
                    return i0;
            }
        }
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.f(event, o0);
                    o0 = ((api.android.app.Activity) self).getWindow();
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    o1 = "window.decorView";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = api.androidx.core.view.KeyEventDispatcher.dispatchBeforeHierarchy(o0, event);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = api.androidx.core.view.KeyEventDispatcher.dispatchKeyEvent(self, o0, self, event);
                case 3:
                    return iA1;
            }
        }
    }

    /** dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyShortcutEvent(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.f(event, o0);
                    o0 = ((api.android.app.Activity) self).getWindow();
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    o1 = "window.decorView";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = api.androidx.core.view.KeyEventDispatcher.dispatchBeforeHierarchy(o0, event);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = ((api.android.app.Activity) self).$parent$dispatchKeyShortcutEvent(event);
                case 3:
                    return iA1;
            }
        }
    }

    /** getExtraData(Ljava/lang/Class;)Landroidx/core/app/ComponentActivity$ExtraData; */
    public static Object getExtraData(Object self, Object extraDataClass) throws Throwable {
        Object o0 = null;
        o0 = "extraDataClass";
        api.kotlin.jvm.internal.Intrinsics.f(extraDataClass, o0);
        o0 = ((api.androidx.core.app.ComponentActivity) self).extraDataMap;
        extraDataClass = ((api.androidx.collection.SimpleArrayMap) o0).get(extraDataClass);
        extraDataClass = bridge.Runtime.cast(extraDataClass, api.androidx.core.app.ComponentActivity$ExtraData.class);
        return extraDataClass;
    }

    /** getLifecycle()Landroidx/lifecycle/Lifecycle; */
    public static Object getLifecycle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.ComponentActivity) self).lifecycleRegistry;
        return o0;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        ((api.android.app.Activity) self).$parent$onCreate(savedInstanceState);
        savedInstanceState = api.androidx.lifecycle.ReportFragment.Companion;
        ((api.androidx.lifecycle.ReportFragment$Companion) savedInstanceState).injectIfNeededIn(self);
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object outState) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "outState";
        api.kotlin.jvm.internal.Intrinsics.f(outState, o0);
        o0 = ((api.androidx.core.app.ComponentActivity) self).lifecycleRegistry;
        o1 = api.androidx.lifecycle.Lifecycle$State.CREATED;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).setCurrentState(o1);
        ((api.android.app.Activity) self).$parent$onSaveInstanceState(outState);
        return;
    }

    /** putExtraData(Landroidx/core/app/ComponentActivity$ExtraData;)V */
    public static void putExtraData(Object self, Object extraData) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extraData";
        api.kotlin.jvm.internal.Intrinsics.f(extraData, o0);
        o0 = ((api.androidx.core.app.ComponentActivity) self).extraDataMap;
        o1 = ((api.java.lang.Object) extraData).$getClass();
        ((api.androidx.collection.SimpleArrayMap) o0).put(o1, extraData);
        return;
    }

    /** shouldDumpInternalState([Ljava/lang/String;)Z */
    public static int shouldDumpInternalState(Object self, Object args) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.core.app.ComponentActivity) self).shouldSkipDump(args);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** superDispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int superDispatchKeyEvent(Object self, Object event) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "event";
        api.kotlin.jvm.internal.Intrinsics.f(event, o0);
        iA1 = ((api.android.app.Activity) self).$parent$dispatchKeyEvent(event);
        return iA1;
    }
}
