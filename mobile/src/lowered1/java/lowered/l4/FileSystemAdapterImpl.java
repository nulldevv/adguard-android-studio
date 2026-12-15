package lowered.l4;

/** FileSystemAdapterImpl.kt (l4.d) */
public final class FileSystemAdapterImpl {
    /** Landroid/content/Context; */
    public Object context;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.l4.FileSystemAdapterImpl) self).context = context;
        return;
    }

    /** b()Ll4/e; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.l4.FileSystemAdapterImpl) self).context;
        o0 = ((api.android.content.Context) o0).getCacheDir();
        o0 = ((api.java.io.File) o0).getAbsolutePath();
        o1 = "getAbsolutePath(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = ((api.l4.FileSystemAdapterImpl) self).k(o0);
        return o0;
    }

    /** c(Landroid/net/Uri;)Ljava/io/InputStream; */
    public static Object c(Object self, Object uri) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
                case 1:
                    try {
                        o0 = ((api.l4.FileSystemAdapterImpl) self).context;
                        o0 = ((api.android.content.Context) o0).getContentResolver();
                        uri = ((api.android.content.ContentResolver) o0).openInputStream(uri);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    uri = null;
                case 4:
                    return uri;
            }
        }
    }

    /** d()Ll4/e; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l4.FileSystemAdapterImpl) self).context;
                    o0 = ((api.android.content.Context) o0).getExternalCacheDir();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.io.File) o0).getAbsolutePath();
                    o1 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.l4.FileSystemAdapterImpl) self).k(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** e(Landroid/net/Uri;)Ljava/lang/String; */
    public static Object e(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
                    o0 = ((api.android.net.Uri) uri).getScheme();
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
                    o1 = ((api.l4.FileSystemAdapterImpl) self).x(uri);
                    block = 9; continue;
                case 6:
                    o2 = "file";
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    uri = api.androidx.core.net.UriKt.toFile(uri);
                    uri = ((api.java.io.File) uri).getAbsolutePath();
                    o0 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(uri, o0);
                    o0 = "/";
                    i2 = 2;
                    o1 = api.N8.o.U0(uri, o0, o1, i2, o1);
                case 9:
                    return o1;
            }
        }
    }

    /** f(Ll4/e;)Ll4/e; */
    public static Object f(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.l4.Url) url).a();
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
                    url = null;
                case 4:
                    return url;
            }
        }
    }

    /** g(Ll4/e;)Ll4/e; */
    public static Object g(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.l4.Url) url).a();
                    ((api.java.io.File) o0).$init(o1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.l4.FileSystemAdapterImpl) self).w(url);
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
                    url = o1;
                case 6:
                    o1 = url;
                case 7:
                    return o1;
            }
        }
    }

    /** h(Ll4/e;[B)Z */
    public static int h(Object self, Object url, Object content) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = "content";
                    api.kotlin.jvm.internal.Intrinsics.g(content, o0);
                case 1:
                    try {
                        ((api.l4.FileSystemAdapterImpl) self).w(url);
                        o0 = api.java.io.File.$allocate();
                        url = ((api.l4.Url) url).a();
                        ((api.java.io.File) o0).$init(url);
                        api.q7.i.g(o0, content);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    url = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** i(Ll4/e;)Z */
    public static int i(Object self, Object url) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = api.java.io.File.$allocate();
        url = ((api.l4.Url) url).a();
        ((api.java.io.File) o0).$init(url);
        iA1 = ((api.java.io.File) o0).isDirectory();
        return iA1;
    }

    /** j(Ll4/e;Ljava/lang/String;)Z */
    public static int j(Object self, Object url, Object content) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = "content";
                    api.kotlin.jvm.internal.Intrinsics.g(content, o0);
                case 1:
                    try {
                        ((api.l4.FileSystemAdapterImpl) self).w(url);
                        o0 = api.java.io.File.$allocate();
                        url = ((api.l4.Url) url).a();
                        ((api.java.io.File) o0).$init(url);
                        iA1 = 2;
                        i1 = 0;
                        o1 = null;
                        api.q7.i.i(o0, content, o1, iA1, o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    url = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** k(Ljava/lang/String;)Ll4/e; */
    public static Object k(Object self, Object absolutePath) throws Throwable {
        Object o0 = null;
        o0 = "absolutePath";
        api.kotlin.jvm.internal.Intrinsics.g(absolutePath, o0);
        o0 = api.l4.UrlImpl$g.$allocate();
        ((api.l4.UrlImpl$g) o0).$init(absolutePath);
        return o0;
    }

    /** l(Landroid/net/Uri;)Z */
    public static int l(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
                case 1:
                    try {
                        o0 = ((api.l4.FileSystemAdapterImpl) self).context;
                        o0 = ((api.android.content.Context) o0).getContentResolver();
                        iA1 = api.android.provider.DocumentsContract.deleteDocument(o0, uri);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 8; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    try {
                        o1 = ((api.l4.FileSystemAdapterImpl) self).context;
                        o1 = ((api.android.content.Context) o1).getContentResolver();
                        i2 = 0;
                        o2 = null;
                        iA1 = ((api.android.content.ContentResolver) o1).delete(uri, o2, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    if (iA1 <= 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    iA1 = i0;
                case 8:
                    return iA1;
            }
        }
    }

    /** m(Ll4/e;)Z */
    public static int m(Object self, Object url) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = api.java.io.File.$allocate();
        url = ((api.l4.Url) url).a();
        ((api.java.io.File) o0).$init(url);
        iA1 = api.q7.i.l(o0);
        return iA1;
    }

    /** n(Ll4/e;)Ljava/io/InputStream; */
    public static Object n(Object self, Object url) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                case 1:
                    try {
                        o0 = api.java.io.FileInputStream.$allocate();
                        url = ((api.l4.Url) url).a();
                        ((api.java.io.FileInputStream) o0).$init$2(url);
                        url = api.io.sentry.instrumentation.file.SentryFileInputStream$b.c(o0, url);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    url = null;
                case 4:
                    return url;
            }
        }
    }

    /** o(Ll4/e;)Z */
    public static int o(Object self, Object url) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = api.java.io.File.$allocate();
        url = ((api.l4.Url) url).a();
        ((api.java.io.File) o0).$init(url);
        iA1 = ((api.java.io.File) o0).exists();
        return iA1;
    }

    /** p(Ll4/e;)Ljava/lang/String; */
    public static Object p(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.io.File.$allocate();
                        url = ((api.l4.Url) url).a();
                        ((api.java.io.File) o1).$init(url);
                        iA1 = 1;
                        o0 = api.q7.i.f(o1, o0, iA1, o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return o0;
            }
        }
    }

    /** q(Ll4/e;)J */
    public static long q(Object self, Object url) throws Throwable {
        Object o0 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    l0 = 0L;
                case 1:
                    try {
                        o2 = api.java.io.File.$allocate();
                        url = ((api.l4.Url) url).a();
                        ((api.java.io.File) o2).$init(url);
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

    /** r(Ll4/e;)Ljava/util/List; */
    public static Object r(Object self, Object url) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = api.java.io.File.$allocate();
                    url = ((api.l4.Url) url).a();
                    ((api.java.io.File) o0).$init(url);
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
                    url = ((api.java.io.File) o0).listFiles();
                    if (url == null) { block = 8; continue; }
                case 5:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(url);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(url);
                    i2 = 0;
                    o2 = null;
                case 6:
                    if (i2 >= i1) { block = 9; continue; }
                case 7:
                    o3 = ((Object[]) url)[i2];
                    o4 = api.l4.UrlImpl$g.$allocate();
                    o3 = ((api.java.io.File) o3).getAbsolutePath();
                    o5 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o5);
                    ((api.l4.UrlImpl$g) o4).$init(o3);
                    ((api.java.util.Collection) o0).add(o4);
                    i2 = i2 + 1;
                    block = 6; continue;
                case 8:
                    o0 = api.f7.q.m();
                case 9:
                    return o0;
            }
        }
    }

    /** s()Ll4/e; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.l4.FileSystemAdapterImpl) self).context;
        o0 = ((api.android.content.Context) o0).getDataDir();
        o0 = ((api.java.io.File) o0).getAbsolutePath();
        o1 = "getAbsolutePath(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = ((api.l4.FileSystemAdapterImpl) self).k(o0);
        return o0;
    }

    /** t(Ll4/e;)Ljava/util/List; */
    public static Object t(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.io.File.$allocate();
                        url = ((api.l4.Url) url).a();
                        ((api.java.io.File) o1).$init(url);
                        iA1 = 1;
                        o0 = api.q7.i.d(o1, o0, iA1, o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return o0;
            }
        }
    }

    /** u(Landroid/net/Uri;)Ljava/io/OutputStream; */
    public static Object u(Object self, Object uri) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
                case 1:
                    try {
                        o0 = ((api.l4.FileSystemAdapterImpl) self).context;
                        o0 = ((api.android.content.Context) o0).getContentResolver();
                        uri = ((api.android.content.ContentResolver) o0).openOutputStream(uri);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    uri = null;
                case 4:
                    return uri;
            }
        }
    }

    /** v(Ljava/lang/String;)Ll4/a; */
    public static Object v(Object self, Object path) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "path";
                    api.kotlin.jvm.internal.Intrinsics.g(path, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.android.net.Uri.parse(path);
                        o2 = ((api.android.net.Uri) o1).getScheme();
                        o3 = "content";
                        i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                        if (i2 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        path = ((api.l4.FileSystemAdapterImpl) self).context;
                        path = ((api.android.content.Context) path).getContentResolver();
                        o2 = "r";
                        path = ((api.android.content.ContentResolver) path).openFileDescriptor(o1, o2);
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o1 = api.java.io.File.$allocate();
                        ((api.java.io.File) o1).$init(path);
                        iA1 = ((api.java.io.File) o1).exists();
                        if (iA1 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        iA1 = ((api.java.io.File) o1).canRead();
                        if (iA1 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        iA1 = 0x10000000;
                        path = api.android.os.ParcelFileDescriptor.open(o1, iA1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    path = o0;
                case 8:
                    if (path == null) { block = 10; continue; }
                case 9:
                    o0 = api.l4.FileDescriptorImpl.$allocate();
                    ((api.l4.FileDescriptorImpl) o0).$init(path);
                case 10:
                    return o0;
            }
        }
    }

    /** w(Ll4/e;)V */
    public static void w(Object self, Object url) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    url = ((api.l4.Url) url).getParent();
                    if (url != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.l4.FileSystemAdapterImpl) self).f(url);
                    return;
            }
        }
    }

    /** x(Landroid/net/Uri;)Ljava/lang/String; */
    public static Object x(Object self, Object uri) throws Throwable {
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
                        o2 = ((api.l4.FileSystemAdapterImpl) self).context;
                        o3 = ((api.android.content.Context) o2).getContentResolver();
                        o5 = new api.java.lang.String[] {(api.java.lang.String) o0};
                        i7 = 0;
                        o7 = null;
                        i8 = 0;
                        o8 = null;
                        i6 = 0;
                        o6 = null;
                        o4 = uri;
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
                        api.q7.Closeable.a(o2, o1);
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
                        api.q7.Closeable.a(o2, o0);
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
                        uri = api.android.provider.DocumentsContract.getDocumentId(uri);
                        o0 = "getDocumentId(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(uri, o0);
                        o0 = "/";
                        i2 = 2;
                        uri = api.N8.o.U0(uri, o0, o1, i2, o1);
                        i0 = api.N8.o.y(uri);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 15:
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o1 = uri;
                case 17:
                    return o1;
            }
        }
    }
}
