package lowered.com.google.android.material.color;

/** ColorResourcesLoaderCreator.java (com.google.android.material.color.ColorResourcesLoaderCreator) */
public final class ColorResourcesLoaderCreator {
    public static final String TAG = "ColorResourcesLoaderCreator";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** create(Landroid/content/Context;Ljava/util/Map;)Landroid/content/res/loader/ResourcesLoader; */
    public static Object create(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = api.com.google.android.material.color.ColorResourcesTableCreator.create(arg1, arg2);
                        arg2 = api.com.google.android.material.color.ColorResourcesLoaderCreator.TAG;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Table created, length: ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        i2 = java.lang.reflect.Array.getLength(arg1);
                        ((api.java.lang.StringBuilder) o1).append(i2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        api.android.util.Log.i(arg2, o1);
                        iA1 = java.lang.reflect.Array.getLength(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 2:
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    try {
                        arg2 = "temp.arsc";
                        i1 = 0;
                        o1 = null;
                        arg2 = api.com.google.android.material.color.a.a(arg2, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 5:
                    try {
                        o1 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o1).$init$2(arg2);
                        o1 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.c(o1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 6:
                    try {
                        ((api.java.io.OutputStream) o1).write(arg1);
                        arg1 = api.android.os.ParcelFileDescriptor.dup(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        api.com.google.android.material.color.e.a();
                        o2 = api.com.google.android.material.color.d.a();
                        o3 = api.com.google.android.material.color.b.a(arg1, o0);
                        api.com.google.android.material.color.c.a(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 8:
                    if (arg1 == null) { block = 12; continue; }
                case 9:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = caughtError;
                    block = 25; continue;
                case 12:
                    try {
                        ((api.java.io.OutputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 13:
                    if (arg2 == null) { block = 17; continue; }
                case 14:
                    try {
                        api.android.system.Os.close(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    arg1 = caughtError;
                    block = 34; continue;
                case 17:
                    return o2;
                case 18:
                    arg1 = caughtError;
                    block = 31; continue;
                case 19:
                    o2 = caughtError;
                    if (arg1 == null) { block = 24; continue; }
                case 20:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    block = 24; continue;
                case 22:
                    arg1 = caughtError;
                case 23:
                    try {
                        ((api.java.lang.Throwable) o2).addSuppressed(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 24:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 25:
                    try {
                        ((api.java.io.OutputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 26:
                    block = 29; continue;
                case 27:
                    o1 = caughtError;
                case 28:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 29:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 30:
                    arg1 = caughtError;
                    arg2 = o0;
                case 31:
                    if (arg2 == null) { block = 33; continue; }
                case 32:
                    try {
                        api.android.system.Os.close(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 33:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 34:
                    arg2 = api.com.google.android.material.color.ColorResourcesLoaderCreator.TAG;
                    o1 = "Failed to create the ColorResourcesTableCreator.";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(arg2, o1, arg1);
                    return o0;
            }
        }
    }
}
