package lowered.androidx.window.layout;

/** SidecarWindowBackend.kt (androidx.window.layout.SidecarWindowBackend$Companion) */
public final class SidecarWindowBackend$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.layout.SidecarWindowBackend$Companion) self).$init();
        return;
    }

    /** getInstance(Landroid/content/Context;)Landroidx/window/layout/SidecarWindowBackend; */
    public static Object getInstance(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = api.androidx.window.layout.SidecarWindowBackend.access$getGlobalInstance$cp();
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = api.androidx.window.layout.SidecarWindowBackend.access$getGlobalLock$cp();
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 2:
                    try {
                        o1 = api.androidx.window.layout.SidecarWindowBackend.access$getGlobalInstance$cp();
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.window.layout.SidecarWindowBackend.Companion;
                        context = ((api.androidx.window.layout.SidecarWindowBackend$Companion) o1).initAndVerifyExtension(context);
                        o1 = api.androidx.window.layout.SidecarWindowBackend.$allocate();
                        ((api.androidx.window.layout.SidecarWindowBackend) o1).$init(context);
                        api.androidx.window.layout.SidecarWindowBackend.access$setGlobalInstance$cp(o1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        context = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        context = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    block = 8; continue;
                case 7:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) context;
                case 8:
                    context = api.androidx.window.layout.SidecarWindowBackend.access$getGlobalInstance$cp();
                    api.kotlin.jvm.internal.Intrinsics.c(context);
                    return context;
            }
        }
    }

    /** initAndVerifyExtension(Landroid/content/Context;)Landroidx/window/layout/ExtensionInterfaceCompat; */
    public static Object initAndVerifyExtension(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.window.layout.SidecarCompat.Companion;
                        o1 = ((api.androidx.window.layout.SidecarCompat$Companion) o1).getSidecarVersion();
                        i1 = ((api.androidx.window.layout.SidecarWindowBackend$Companion) self).isSidecarVersionSupported(o1);
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.window.layout.SidecarCompat.$allocate();
                        ((api.androidx.window.layout.SidecarCompat) o1).$init(context);
                        iA1 = ((api.androidx.window.layout.SidecarCompat) o1).validateExtensionInterface();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    return o0;
            }
        }
    }

    /** isSidecarVersionSupported(Landroidx/window/core/Version;)Z */
    public static int isSidecarVersionSupported(Object self, Object sidecarVersion) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (sidecarVersion != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = api.androidx.window.core.Version.Companion;
                    o1 = ((api.androidx.window.core.Version$Companion) o1).getVERSION_0_1();
                    iA1 = ((api.androidx.window.core.Version) sidecarVersion).compareTo(o1);
                    if (iA1 < 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                case 4:
                    return i0;
            }
        }
    }

    /** resetInstance()V */
    public static void resetInstance(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.androidx.window.layout.SidecarWindowBackend.access$setGlobalInstance$cp(o0);
        return;
    }
}
