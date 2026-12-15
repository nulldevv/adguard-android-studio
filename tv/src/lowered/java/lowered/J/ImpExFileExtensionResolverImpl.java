package lowered.J;

/** ImpExFileExtensionResolverImpl.kt (J.f) */
public final class ImpExFileExtensionResolverImpl {
    /** LJ/f$a; */
    public static Object b;
    /** LF2/n; */
    public static Object c;
    /** Landroid/content/Context; */
    public Object context;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.J.ImpExFileExtensionResolverImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.J.ImpExFileExtensionResolverImpl$a) o0).$init(o1);
        api.J.ImpExFileExtensionResolverImpl.b = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.J.ImpExFileExtensionResolverImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.J.ImpExFileExtensionResolverImpl.c = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.J.ImpExFileExtensionResolverImpl) self).context = context;
        return;
    }

    /** a(Landroid/net/Uri;)LJ/e$a; */
    public static Object a(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.f(uri, o0);
                    o0 = ((api.J.ImpExFileExtensionResolverImpl) self).context;
                    o0 = ((api.J.ImpExFileExtensionResolverImpl) self).b(o0, uri);
                    o1 = api.M.ImpExFileExtension.Companion;
                    o2 = ((api.J.ImpExFileExtensionResolverImpl) self).context;
                    o2 = ((api.android.content.Context) o2).getContentResolver();
                    o2 = ((api.android.content.ContentResolver) o2).getType(uri);
                    o2 = ((api.M.ImpExFileExtension$a) o1).d(o2);
                    if (o2 != null) { block = 3; continue; }
                case 1:
                    o2 = ((api.M.ImpExFileExtension$a) o1).a(o0);
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    o2 = ((api.M.ImpExFileExtension$a) o1).c(uri);
                case 3:
                    uri = api.J.ImpExFileExtensionResolver$a.$allocate();
                    ((api.J.ImpExFileExtensionResolver$a) uri).$init(o2, o0);
                    return uri;
            }
        }
    }

    /** b(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String; */
    public static Object b(Object self, Object context, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.android.content.Context) context).getContentResolver();
                        i5 = 0;
                        o5 = null;
                        i6 = 0;
                        o6 = null;
                        i3 = 0;
                        o3 = null;
                        i4 = 0;
                        o4 = null;
                        o2 = arg2;
                        context = ((api.android.content.ContentResolver) o1).query(o2, o3, o4, o5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (context == null) { block = 15; continue; }
                case 3:
                    try {
                        o1 = "_display_name";
                        i1 = ((api.android.database.Cursor) context).getColumnIndexOrThrow(o1);
                        i2 = ((api.android.database.Cursor) context).moveToFirst();
                        if (i2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.android.database.Cursor) context).getString(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        api.y6.Closeable.a(context, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return o1;
                case 7:
                    context = caughtError;
                    block = 16; continue;
                case 8:
                    o1 = caughtError;
                    block = 12; continue;
                case 9:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        api.y6.Closeable.a(context, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    block = 15; continue;
                case 12:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    o2 = caughtError;
                case 14:
                    try {
                        api.y6.Closeable.a(context, o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    return o0;
                case 16:
                    o1 = api.J.ImpExFileExtensionResolverImpl.c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to get column index for uri=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).error(arg2, context);
                    return o0;
            }
        }
    }
}
