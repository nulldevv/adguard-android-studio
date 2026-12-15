package lowered.C;

/** ExtensionDownloader.kt (C.b) */
public final class ExtensionDownloader {
    /** LC/b$a; */
    public static Object f;
    /** LC3/n; */
    public static Object g;
    /** Landroid/content/Context; */
    public Object context;
    public String url;
    public String fallbackDomain;
    /** Lq4/a; */
    public Object fsAdapter;
    /** LQ3/a; */
    public Object httpClient;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C.ExtensionDownloader$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C.ExtensionDownloader$a) o0).$init(o1);
        api.C.ExtensionDownloader.f = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.C.ExtensionDownloader.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.C.ExtensionDownloader.g = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lq4/a;LQ3/a;)V */
    public static void initialize(Object self, Object context, Object url, Object fallbackDomain, Object fsAdapter, Object httpClient) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.g(httpClient, o0);
        ((api.java.lang.Object) self).$init();
        ((api.C.ExtensionDownloader) self).context = context;
        ((api.C.ExtensionDownloader) self).url = url;
        ((api.C.ExtensionDownloader) self).fallbackDomain = fallbackDomain;
        ((api.C.ExtensionDownloader) self).fsAdapter = fsAdapter;
        ((api.C.ExtensionDownloader) self).httpClient = httpClient;
        return;
    }

    /** a(LC/b;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.C.ExtensionDownloader) arg1).fallbackDomain;
        return arg1;
    }

    /** b()LC/b$c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C.ExtensionDownloader.g;
                    o1 = ((api.C.ExtensionDownloader) self).url;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Download extension from ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    o1 = api.x5.Urlizer.a;
                    o2 = ((api.C.ExtensionDownloader) self).url;
                    i1 = ((api.x5.Urlizer) o1).h(o2);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 23; continue; }
                case 1:
                    try {
                        o1 = ((api.C.ExtensionDownloader) self).url;
                        o1 = api.android.net.Uri.parse(o1);
                        o3 = ((api.C.ExtensionDownloader) self).fsAdapter;
                        o1 = ((api.l4.FileSystemAdapter) o3).c(o1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    if (o1 == null) { block = 17; continue; }
                case 3:
                    try {
                        o3 = api.N8.Charsets.b;
                        o4 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o4).$init(o1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o3 = api.q7.ReadWrite$o.f(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        api.q7.Closeable.a(o4, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        api.q7.Closeable.a(o1, o2);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 18; continue;
                case 8:
                    o0 = caughtError;
                    block = 22; continue;
                case 9:
                    o0 = caughtError;
                    block = 14; continue;
                case 10:
                    o0 = caughtError;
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
                        api.q7.Closeable.a(o4, o0);
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    o3 = caughtError;
                case 16:
                    try {
                        api.q7.Closeable.a(o1, o0);
                        throw (Throwable) o3;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        o3 = o2;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        if (o3 != null) { block = 20; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        o1 = ((api.C.ExtensionDownloader) self).url;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "File with extension not found by uri ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.Logger) o0).warn(o1);
                        o0 = api.C.ExtensionDownloader$c.$allocate();
                        o1 = api.C.ExtensionDownloader$b.LocalFileNotFound;
                        o3 = ((api.C.ExtensionDownloader) self).url;
                        ((api.C.ExtensionDownloader$c) o0).$init(o2, o1, o3);
                        block = 21; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        o0 = api.C.ExtensionDownloader$c.$allocate();
                        o1 = api.C.ExtensionDownloader$b.AllOkay;
                        o4 = ((api.C.ExtensionDownloader) self).url;
                        ((api.C.ExtensionDownloader$c) o0).$init(o3, o1, o4);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    return o0;
                case 22:
                    o1 = api.C.ExtensionDownloader.g;
                    o3 = ((api.C.ExtensionDownloader) self).url;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "The error occurred while opening input stream by url ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o1).error(o3, o0);
                    o0 = api.C.ExtensionDownloader$c.$allocate();
                    o1 = api.C.ExtensionDownloader$b.LocalFileNotAllowedToOpen;
                    o3 = ((api.C.ExtensionDownloader) self).url;
                    ((api.C.ExtensionDownloader$c) o0).$init(o2, o1, o3);
                    return o0;
                case 23:
                    o1 = ((api.C.ExtensionDownloader) self).httpClient;
                    o3 = ((api.C.ExtensionDownloader) self).url;
                    o4 = api.C.ExtensionDownloader$d.$allocate();
                    ((api.C.ExtensionDownloader$d) o4).$init(self);
                    o1 = ((api.Q3.HttpClient) o1).d(o3, o4);
                    o3 = ((api.Q3.HttpResponse) o1).b();
                    o4 = api.C.ExtensionDownloader$e.$allocate();
                    ((api.C.ExtensionDownloader$e) o4).$init(o1);
                    ((api.C3.Logger) o0).g(o3, o4);
                    o0 = ((api.Q3.HttpResponse) o1).b();
                    i3 = (o0 instanceof api.Q3.Exceptions$r ? 1 : 0);
                    if (i3 == 0) { block = 25; continue; }
                case 24:
                    o0 = api.C.ExtensionDownloader$c.$allocate();
                    o1 = api.C.ExtensionDownloader$b.DownloadedFileTooLarge;
                    o3 = ((api.C.ExtensionDownloader) self).url;
                    ((api.C.ExtensionDownloader$c) o0).$init(o2, o1, o3);
                    block = 28; continue;
                case 25:
                    if (o0 != null) { block = 27; continue; }
                case 26:
                    o0 = ((api.C.ExtensionDownloader) self).c(o1);
                    block = 28; continue;
                case 27:
                    o0 = api.C.ExtensionDownloader$c.$allocate();
                    o1 = api.C.ExtensionDownloader$b.FileNotDownloaded;
                    o3 = ((api.C.ExtensionDownloader) self).url;
                    ((api.C.ExtensionDownloader$c) o0).$init(o2, o1, o3);
                case 28:
                    return o0;
            }
        }
    }

    /** c(LQ3/l;)LC/b$c; */
    public static Object c(Object self, Object response) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    response = ((api.Q3.HttpResponse) response).a();
                    if (response != null) { block = 2; continue; }
                case 1:
                    o0 = api.C.ExtensionDownloader.g;
                    o1 = ((api.C.ExtensionDownloader) self).url;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Extension has not been downloaded by URL ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    o0 = api.C.ExtensionDownloader$b.FileNotDownloaded;
                    block = 3; continue;
                case 2:
                    o0 = api.C.ExtensionDownloader$b.AllOkay;
                case 3:
                    o1 = api.C.ExtensionDownloader$c.$allocate();
                    o2 = ((api.C.ExtensionDownloader) self).url;
                    ((api.C.ExtensionDownloader$c) o1).$init(response, o0, o2);
                    return o1;
            }
        }
    }
}
