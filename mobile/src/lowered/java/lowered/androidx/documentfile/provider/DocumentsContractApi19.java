package lowered.androidx.documentfile.provider;

/** DocumentsContractApi19.java (androidx.documentfile.provider.DocumentsContractApi19) */
public final class DocumentsContractApi19 {
    public static final int FLAG_VIRTUAL_DOCUMENT = 512;
    public static final String TAG = "DocumentFile";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** canRead(Landroid/content/Context;Landroid/net/Uri;)Z */
    public static int canRead(Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = ((api.android.content.Context) arg1).checkCallingOrSelfUriPermission(arg2, i0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    arg1 = api.androidx.documentfile.provider.DocumentsContractApi19.getRawType(arg1, arg2);
                    iA0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    return i0;
            }
        }
    }

    /** canWrite(Landroid/content/Context;Landroid/net/Uri;)Z */
    public static int canWrite(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = ((api.android.content.Context) arg1).checkCallingOrSelfUriPermission(arg2, i0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o1 = api.androidx.documentfile.provider.DocumentsContractApi19.getRawType(arg1, arg2);
                    o3 = "flags";
                    iA0 = api.androidx.documentfile.provider.DocumentsContractApi19.queryForInt(arg1, arg2, o3, i2);
                    iA1 = api.android.text.TextUtils.isEmpty(o1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    iA1 = iA0 & 4;
                    i3 = 1;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    arg2 = "vnd.android.document/directory";
                    iA1 = ((api.java.lang.String) arg2).$equals(o1);
                    if (iA1 == 0) { block = 9; continue; }
                case 7:
                    iA1 = iA0 & 8;
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return i3;
                case 9:
                    iA1 = api.android.text.TextUtils.isEmpty(o1);
                    if (iA1 != 0) { block = 12; continue; }
                case 10:
                    iA0 = iA0 & i0;
                    if (iA0 == 0) { block = 12; continue; }
                case 11:
                    return i3;
                case 12:
                    return i2;
            }
        }
    }

    /** closeQuietly(Ljava/lang/AutoCloseable;)V */
    public static void closeQuietly(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    try {
                        ((api.java.lang.AutoCloseable) arg1).close();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    throw (Throwable) arg1;
                case 4:
                    return;
            }
        }
    }

    /** exists(Landroid/content/Context;Landroid/net/Uri;)Z */
    public static int exists(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getContentResolver();
                    iA0 = 0;
                    arg1 = null;
                    i6 = 0;
                    o6 = null;
                case 1:
                    try {
                        o1 = "document_id";
                        o2 = new api.java.lang.String[] {(api.java.lang.String) o1};
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        i3 = 0;
                        o3 = null;
                        o1 = arg2;
                        o6 = ((api.android.content.ContentResolver) o0).query(o1, o2, o3, o4, o5);
                        iA1 = ((api.android.database.Cursor) o6).getCount();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (iA1 <= 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                case 4:
                    api.androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(o6);
                    return iA0;
                case 5:
                    arg1 = caughtError;
                    block = 9; continue;
                case 6:
                    arg2 = caughtError;
                case 7:
                    try {
                        o0 = "DocumentFile";
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Failed query: ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append$2(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.f(o0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    api.androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(o6);
                    return iA0;
                case 9:
                    api.androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(o6);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getFlags(Landroid/content/Context;Landroid/net/Uri;)J */
    public static long getFlags(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long l1 = 0L, lA0 = 0L;
        o0 = "flags";
        l1 = 0L;
        lA0 = api.androidx.documentfile.provider.DocumentsContractApi19.queryForLong(arg1, arg2, o0, l1);
        return lA0;
    }

    /** getName(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String; */
    public static Object getName(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "_display_name";
        i1 = 0;
        o1 = null;
        arg1 = api.androidx.documentfile.provider.DocumentsContractApi19.queryForString(arg1, arg2, o0, o1);
        return arg1;
    }

    /** getRawType(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String; */
    public static Object getRawType(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "mime_type";
        i1 = 0;
        o1 = null;
        arg1 = api.androidx.documentfile.provider.DocumentsContractApi19.queryForString(arg1, arg2, o0, o1);
        return arg1;
    }

    /** getType(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String; */
    public static Object getType(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.documentfile.provider.DocumentsContractApi19.getRawType(arg1, arg2);
                    arg2 = "vnd.android.document/directory";
                    iA1 = ((api.java.lang.String) arg2).$equals(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                case 2:
                    return arg1;
            }
        }
    }

    /** isDirectory(Landroid/content/Context;Landroid/net/Uri;)Z */
    public static int isDirectory(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "vnd.android.document/directory";
        arg1 = api.androidx.documentfile.provider.DocumentsContractApi19.getRawType(arg1, arg2);
        iA0 = ((api.java.lang.String) o0).$equals(arg1);
        return iA0;
    }

    /** isFile(Landroid/content/Context;Landroid/net/Uri;)Z */
    public static int isFile(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.documentfile.provider.DocumentsContractApi19.getRawType(arg1, arg2);
                    arg2 = "vnd.android.document/directory";
                    iA1 = ((api.java.lang.String) arg2).$equals(arg1);
                    if (iA1 != 0) { block = 4; continue; }
                case 1:
                    iA0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** isVirtual(Landroid/content/Context;Landroid/net/Uri;)Z */
    public static int isVirtual(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        long l2 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.provider.DocumentsContract.isDocumentUri(arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    lA0 = api.androidx.documentfile.provider.DocumentsContractApi19.getFlags(arg1, arg2);
                    l2 = 512L;
                    lA0 = lA0 & l2;
                    l2 = 0L;
                    iA0 = Long.compare(lA0, l2);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** lastModified(Landroid/content/Context;Landroid/net/Uri;)J */
    public static long lastModified(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long l1 = 0L, lA0 = 0L;
        o0 = "last_modified";
        l1 = 0L;
        lA0 = api.androidx.documentfile.provider.DocumentsContractApi19.queryForLong(arg1, arg2, o0, l1);
        return lA0;
    }

    /** length(Landroid/content/Context;Landroid/net/Uri;)J */
    public static long length(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long l1 = 0L, lA0 = 0L;
        o0 = "_size";
        l1 = 0L;
        lA0 = api.androidx.documentfile.provider.DocumentsContractApi19.queryForLong(arg1, arg2, o0, l1);
        return lA0;
    }

    /** queryForInt(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;I)I */
    public static int queryForInt(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA0 = 0;
        long l0 = 0L, lA0 = 0L;
        l0 = (long) arg4;
        lA0 = api.androidx.documentfile.provider.DocumentsContractApi19.queryForLong(arg1, arg2, arg3, l0);
        iA0 = (int) lA0;
        return iA0;
    }

    /** queryForLong(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;J)J */
    public static long queryForLong(Object arg1, Object arg2, Object arg3, long arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        long lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getContentResolver();
                    iA0 = 0;
                    arg1 = null;
                case 1:
                    try {
                        o2 = new api.java.lang.String[] {(api.java.lang.String) arg3};
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        i3 = 0;
                        o3 = null;
                        o1 = arg2;
                        arg1 = ((api.android.content.ContentResolver) o0).query(o1, o2, o3, o4, o5);
                        iA1 = ((api.android.database.Cursor) arg1).moveToFirst();
                        if (iA1 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        iA1 = 0;
                        arg2 = null;
                        iA2 = ((api.android.database.Cursor) arg1).isNull(iA1);
                        if (iA2 != 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        lA1 = ((api.android.database.Cursor) arg1).getLong(iA1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(arg1);
                    return lA1;
                case 5:
                    arg2 = caughtError;
                    block = 10; continue;
                case 6:
                    arg2 = caughtError;
                    block = 8; continue;
                case 7:
                    api.androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(arg1);
                    return arg4;
                case 8:
                    try {
                        arg3 = "DocumentFile";
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Failed query: ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append$2(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.f(arg3, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    api.androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(arg1);
                    return arg4;
                case 10:
                    api.androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** queryForString(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object queryForString(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getContentResolver();
                    iA0 = 0;
                    arg1 = null;
                case 1:
                    try {
                        o2 = new api.java.lang.String[] {(api.java.lang.String) arg3};
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        i3 = 0;
                        o3 = null;
                        o1 = arg2;
                        arg1 = ((api.android.content.ContentResolver) o0).query(o1, o2, o3, o4, o5);
                        iA1 = ((api.android.database.Cursor) arg1).moveToFirst();
                        if (iA1 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        iA1 = 0;
                        arg2 = null;
                        iA2 = ((api.android.database.Cursor) arg1).isNull(iA1);
                        if (iA2 != 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        arg2 = ((api.android.database.Cursor) arg1).getString(iA1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(arg1);
                    return arg2;
                case 5:
                    arg2 = caughtError;
                    block = 10; continue;
                case 6:
                    arg2 = caughtError;
                    block = 8; continue;
                case 7:
                    api.androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(arg1);
                    return arg4;
                case 8:
                    try {
                        arg3 = "DocumentFile";
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Failed query: ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append$2(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.f(arg3, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    api.androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(arg1);
                    return arg4;
                case 10:
                    api.androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
