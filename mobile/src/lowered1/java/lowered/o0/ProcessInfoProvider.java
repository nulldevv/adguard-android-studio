package lowered.o0;

/** ProcessInfoProvider.kt (o0.a) */
public final class ProcessInfoProvider {
    /** Lo0/a$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Landroid/content/pm/PackageManager; */
    public Object packageManager;
    /** Ljava/util/HashMap; */
    public Object processesInfoCache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o0.ProcessInfoProvider$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o0.ProcessInfoProvider$a) o0).$init(o1);
        api.o0.ProcessInfoProvider.c = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.o0.ProcessInfoProvider.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.o0.ProcessInfoProvider.d = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.java.lang.Object) self).$init();
        context = ((api.android.content.Context) context).getPackageManager();
        ((api.o0.ProcessInfoProvider) self).packageManager = context;
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.o0.ProcessInfoProvider) self).processesInfoCache = context;
        return;
    }

    /** a(I)Z */
    public static int a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.o0.ProcessInfoProvider) self).processesInfoCache;
                        o1 = api.java.lang.Integer.valueOf(arg1);
                        o0 = ((api.java.util.HashMap) o0).get(o1);
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        i1 = 0;
                        o1 = null;
                        i2 = 0;
                        o2 = null;
                        i3 = 1;
                        if (o0 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.java.lang.Iterable) o0).iterator();
                        i4 = ((api.java.util.Iterator) o0).hasNext();
                        if (i4 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 3:
                    try {
                        o4 = o2;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 4:
                    try {
                        o4 = ((api.java.util.Iterator) o0).next();
                        i5 = ((api.java.util.Iterator) o0).hasNext();
                        if (i5 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 5:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 6:
                    try {
                        o5 = o4;
                        o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                        i5 = ((api.java.lang.Number) o5).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 7:
                    try {
                        o6 = ((api.java.util.Iterator) o0).next();
                        o7 = o6;
                        o7 = bridge.Runtime.cast(o7, api.java.lang.Number.class);
                        i7 = ((api.java.lang.Number) o7).intValue();
                        if (i5 <= i7) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 8:
                    try {
                        o4 = o6;
                        i5 = i7;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    try {
                        i6 = ((api.java.util.Iterator) o0).hasNext();
                        if (i6 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 10:
                    try {
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                        if (o4 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        arg1 = ((api.java.lang.Integer) o4).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 33; continue;
                case 13:
                    oA1 = caughtError;
                    block = 40; continue;
                case 14:
                    try {
                        o0 = ((api.o0.ProcessInfoProvider) self).packageManager;
                        o0 = ((api.android.content.pm.PackageManager) o0).getPackagesForUid(arg1);
                        if (o0 == null) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 15:
                    try {
                        o4 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o4).$init();
                        i5 = java.lang.reflect.Array.getLength(o0);
                        i6 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 16:
                    try {
                        if (i6 >= i5) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 17:
                    try {
                        o7 = ((Object[]) o0)[i6];
                        o8 = ((api.o0.ProcessInfoProvider) self).packageManager;
                        o7 = ((api.android.content.pm.PackageManager) o8).getPackageInfo(o7, i1);
                        o7 = ((api.android.content.pm.PackageInfo) o7).applicationInfo;
                        if (o7 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 18:
                    try {
                        i7 = ((api.android.content.pm.ApplicationInfo) o7).targetSdkVersion;
                        o7 = api.java.lang.Integer.valueOf(i7);
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 19:
                    try {
                        o7 = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 20:
                    try {
                        if (o7 == null) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 21:
                    try {
                        ((api.java.util.Collection) o4).add(o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 22:
                    try {
                        i6 = i6 + 1;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 23:
                    try {
                        o0 = api.java.lang.Integer.valueOf(arg1);
                        o5 = ((api.o0.ProcessInfoProvider) self).processesInfoCache;
                        ((api.java.util.Map) o5).put(o0, o4);
                        o0 = ((api.java.lang.Iterable) o4).iterator();
                        i4 = ((api.java.util.Iterator) o0).hasNext();
                        if (i4 != 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 24:
                    try {
                        block = 31; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 25:
                    try {
                        o2 = ((api.java.util.Iterator) o0).next();
                        i4 = ((api.java.util.Iterator) o0).hasNext();
                        if (i4 != 0) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 26:
                    try {
                        block = 31; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 27:
                    try {
                        o4 = o2;
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        i4 = ((api.java.lang.Number) o4).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 28:
                    try {
                        o5 = ((api.java.util.Iterator) o0).next();
                        o6 = o5;
                        o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                        i6 = ((api.java.lang.Number) o6).intValue();
                        if (i4 <= i6) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 29:
                    try {
                        o2 = o5;
                        i4 = i6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 30:
                    try {
                        i5 = ((api.java.util.Iterator) o0).hasNext();
                        if (i5 != 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 31:
                    try {
                        o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                        if (o2 == null) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 32:
                    try {
                        arg1 = ((api.java.lang.Integer) o2).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 33:
                    i0 = 24;
                    if (arg1 < i0) { block = 35; continue; }
                case 34:
                    i1 = i3;
                case 35:
                    bridge.Runtime.unlock(self);
                    return i1;
                case 36:
                    try {
                        o0 = api.o0.ProcessInfoProvider.d;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Failed to get min SDK version for uid ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(arg1);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.C3.Logger) o0).debug(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 37:
                    bridge.Runtime.unlock(self);
                    return i3;
                case 38:
                    try {
                        o0 = api.o0.ProcessInfoProvider.d;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "The error occurred while checking whether packages with uid ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(arg1);
                        oA1 = " targets Nougat or newer or not";
                        ((api.java.lang.StringBuilder) o1).append(oA1);
                        oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.C3.Logger) o0).a(oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 39:
                    bridge.Runtime.unlock(self);
                    return i3;
                case 40:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }
}
