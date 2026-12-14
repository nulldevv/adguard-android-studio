package lowered.o3;

/** o3.b */
public final class b {
    /** Landroid/content/Context; */
    public Object a;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o3.b) self).a = arg1;
        return;
    }

    /** b()Lo3/c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.o3.b) self).a;
        o0 = ((api.android.content.Context) o0).getCacheDir();
        o0 = ((api.java.io.File) o0).getAbsolutePath();
        o1 = "getAbsolutePath(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = ((api.o3.b) self).j(o0);
        return o0;
    }

    /** c(Lo3/c;)Ljava/util/List; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.java.io.File.$allocate();
                    arg1 = ((api.o3.c) arg1).a();
                    ((api.java.io.File) o0).$init(arg1);
                    iA1 = ((api.java.io.File) o0).isDirectory();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    arg1 = ((api.java.io.File) o0).listFiles();
                    if (arg1 == null) { block = 8; continue; }
                case 5:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 6:
                    if (i2 >= i1) { block = 9; continue; }
                case 7:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = api.o3.e.$allocate();
                    o3 = ((api.java.io.File) o3).getAbsolutePath();
                    o5 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.p.e(o3, o5);
                    ((api.o3.e) o4).$init(o3);
                    ((api.java.util.Collection) o0).add(o4);
                    i2 = i2 + 1;
                    block = 6; continue;
                case 8:
                    o0 = api.n6.q.m();
                case 9:
                    return o0;
            }
        }
    }

    /** d(Landroid/net/Uri;)Ljava/io/InputStream; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.o3.b) self).a;
                        o0 = ((api.android.content.Context) o0).getContentResolver();
                        arg1 = ((api.android.content.ContentResolver) o0).openInputStream(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** e()Lo3/c; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o3.b) self).a;
                    o0 = ((api.android.content.Context) o0).getExternalCacheDir();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.io.File) o0).getAbsolutePath();
                    o1 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = ((api.o3.b) self).j(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** f(Landroid/net/Uri;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.android.net.Uri) arg1).getScheme();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i2 = ((api.java.lang.String) o0).$hashCode();
                    i3 = 0x2ff57c;
                    if (i2 == i3) { block = 6; continue; }
                case 2:
                    i3 = 0x38b73479;
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    o2 = "content";
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    o1 = ((api.o3.b) self).v(arg1);
                    block = 9; continue;
                case 6:
                    o2 = "file";
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = api.androidx.core.net.UriKt.toFile(arg1);
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    o0 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    o0 = "/";
                    i2 = 2;
                    o1 = api.V7.o.U0(arg1, o0, o1, i2, o1);
                case 9:
                    return o1;
            }
        }
    }

    /** g(Lo3/c;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.io.File.$allocate();
                        arg1 = ((api.o3.c) arg1).a();
                        ((api.java.io.File) o1).$init(arg1);
                        iA1 = 1;
                        o0 = api.y6.i.f(o1, o0, iA1, o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return o0;
            }
        }
    }

    /** h(Lo3/c;)Ljava/io/InputStream; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        o0 = api.java.io.FileInputStream.$allocate();
                        arg1 = ((api.o3.c) arg1).a();
                        ((api.java.io.FileInputStream) o0).$init$2(arg1);
                        arg1 = api.io.sentry.instrumentation.file.h$b.c(o0, arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** i(Lo3/c;)Lo3/c; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.o3.c) arg1).a();
                    ((api.java.io.File) o0).$init(o1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.o3.b) self).u(arg1);
                        i2 = ((api.java.io.File) o0).createNewFile();
                        if (i2 != 0) { block = 6; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.java.io.File) o0).exists();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = o1;
                case 6:
                    o1 = arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** j(Ljava/lang/String;)Lo3/c; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "absolutePath";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.o3.e.$allocate();
        ((api.o3.e) o0).$init(arg1);
        return o0;
    }

    /** k(Lo3/c;)J */
    public static long k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    l0 = 0L;
                case 1:
                    try {
                        o2 = api.java.io.File.$allocate();
                        arg1 = ((api.o3.c) arg1).a();
                        ((api.java.io.File) o2).$init(arg1);
                        iA1 = ((api.java.io.File) o2).isFile();
                        if (iA1 == 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (o2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        l0 = ((api.java.io.File) o2).length();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    return l0;
            }
        }
    }

    /** l(Lo3/c;Ljava/lang/String;)Z */
    public static int l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "content";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                case 1:
                    try {
                        ((api.o3.b) self).u(arg1);
                        o0 = api.java.io.File.$allocate();
                        arg1 = ((api.o3.c) arg1).a();
                        ((api.java.io.File) o0).$init(arg1);
                        iA1 = 2;
                        i1 = 0;
                        o1 = null;
                        api.y6.i.i(o0, arg2, o1, iA1, o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** m(Lo3/c;)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.java.io.File.$allocate();
        arg1 = ((api.o3.c) arg1).a();
        ((api.java.io.File) o0).$init(arg1);
        iA1 = api.y6.i.l(o0);
        return iA1;
    }

    /** n(Lo3/c;)Lo3/c; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.o3.c) arg1).a();
                    ((api.java.io.File) o0).$init(o1);
                    i1 = ((api.java.io.File) o0).mkdirs();
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.io.File) o0).exists();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** o(Lo3/c;[B)Z */
    public static int o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "content";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                case 1:
                    try {
                        ((api.o3.b) self).u(arg1);
                        o0 = api.java.io.File.$allocate();
                        arg1 = ((api.o3.c) arg1).a();
                        ((api.java.io.File) o0).$init(arg1);
                        api.y6.i.g(o0, arg2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** p(Lo3/c;)Ljava/util/List; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.io.File.$allocate();
                        arg1 = ((api.o3.c) arg1).a();
                        ((api.java.io.File) o1).$init(arg1);
                        iA1 = 1;
                        o0 = api.y6.i.d(o1, o0, iA1, o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return o0;
            }
        }
    }

    /** q()Lo3/c; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.o3.b) self).a;
        o0 = ((api.android.content.Context) o0).getDataDir();
        o0 = ((api.java.io.File) o0).getAbsolutePath();
        o1 = "getAbsolutePath(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = ((api.o3.b) self).j(o0);
        return o0;
    }

    /** r(Lo3/c;)Z */
    public static int r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.java.io.File.$allocate();
        arg1 = ((api.o3.c) arg1).a();
        ((api.java.io.File) o0).$init(arg1);
        iA1 = ((api.java.io.File) o0).exists();
        return iA1;
    }

    /** s(Landroid/net/Uri;)Ljava/io/OutputStream; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.o3.b) self).a;
                        o0 = ((api.android.content.Context) o0).getContentResolver();
                        arg1 = ((api.android.content.ContentResolver) o0).openOutputStream(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** t(Lo3/c;)Z */
    public static int t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.java.io.File.$allocate();
        arg1 = ((api.o3.c) arg1).a();
        ((api.java.io.File) o0).$init(arg1);
        iA1 = ((api.java.io.File) o0).isDirectory();
        return iA1;
    }

    /** u(Lo3/c;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.o3.c) arg1).getParent();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.o3.b) self).n(arg1);
                    return;
            }
        }
    }

    /** v(Landroid/net/Uri;)Ljava/lang/String; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "_display_name";
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.o3.b) self).a;
                        o3 = ((api.android.content.Context) o2).getContentResolver();
                        o5 = new api.java.lang.String[] {(api.java.lang.String) o0};
                        i7 = 0;
                        o7 = null;
                        i8 = 0;
                        o8 = null;
                        i6 = 0;
                        o6 = null;
                        o4 = arg1;
                        o2 = ((api.android.content.ContentResolver) o3).query(o4, o5, o6, o7, o8);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 2:
                    if (o2 == null) { block = 17; continue; }
                case 3:
                    try {
                        i3 = ((api.android.database.Cursor) o2).moveToFirst();
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i0 = ((api.android.database.Cursor) o2).getColumnIndex(o0);
                        if (i0 < 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.android.database.Cursor) o2).getString(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    o0 = caughtError;
                    block = 11; continue;
                case 8:
                    o0 = o1;
                case 9:
                    try {
                        api.y6.c.a(o2, o1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 10:
                    o1 = o0;
                    block = 17; continue;
                case 11:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o3 = caughtError;
                case 13:
                    try {
                        api.y6.c.a(o2, o0);
                        throw (Throwable) o3;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 14:
                    try {
                        arg1 = api.android.provider.DocumentsContract.getDocumentId(arg1);
                        o0 = "getDocumentId(...)";
                        api.kotlin.jvm.internal.p.e(arg1, o0);
                        o0 = "/";
                        i2 = 2;
                        arg1 = api.V7.o.U0(arg1, o0, o1, i2, o1);
                        i0 = api.V7.o.y(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 15:
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o1 = arg1;
                case 17:
                    return o1;
            }
        }
    }
}
