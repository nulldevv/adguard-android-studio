package lowered.androidx.documentfile.provider;

/** TreeDocumentFile.java (androidx.documentfile.provider.TreeDocumentFile) */
public final class TreeDocumentFile {
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/net/Uri; */
    public Object mUri;

    /** <init>(Landroidx/documentfile/provider/DocumentFile;Landroid/content/Context;Landroid/net/Uri;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.documentfile.provider.DocumentFile) self).$init(arg1);
        ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext = arg2;
        ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri = arg3;
        return;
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

    /** createFile(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri; */
    public static Object createFile(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getContentResolver();
                        arg1 = api.android.provider.DocumentsContract.createDocument(arg1, arg2, arg3, arg4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** canRead()Z */
    public static int canRead(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.canRead(o0, o1);
        return i0;
    }

    /** canWrite()Z */
    public static int canWrite(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.canWrite(o0, o1);
        return i0;
    }

    /** createDirectory(Ljava/lang/String;)Landroidx/documentfile/provider/DocumentFile; */
    public static Object createDirectory(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
                    o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
                    o2 = "vnd.android.document/directory";
                    arg1 = api.androidx.documentfile.provider.TreeDocumentFile.createFile(o0, o1, o2, arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.documentfile.provider.TreeDocumentFile.$allocate();
                    o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
                    ((api.androidx.documentfile.provider.TreeDocumentFile) o0).$init(self, o1, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** createFile(Ljava/lang/String;Ljava/lang/String;)Landroidx/documentfile/provider/DocumentFile; */
    public static Object createFile$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
                    o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
                    arg1 = api.androidx.documentfile.provider.TreeDocumentFile.createFile(o0, o1, arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.documentfile.provider.TreeDocumentFile.$allocate();
                    o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
                    ((api.androidx.documentfile.provider.TreeDocumentFile) arg2).$init(self, o0, arg1);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    return arg2;
            }
        }
    }

    /** delete()Z */
    public static int delete(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
                        o0 = ((api.android.content.Context) o0).getContentResolver();
                        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
                        i0 = api.android.provider.DocumentsContract.deleteDocument(o0, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** exists()Z */
    public static int exists(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.exists(o0, o1);
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
        o0 = api.androidx.documentfile.provider.DocumentsContractApi19.getName(o0, o1);
        return o0;
    }

    /** getType()Ljava/lang/String; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
        o0 = api.androidx.documentfile.provider.DocumentsContractApi19.getType(o0, o1);
        return o0;
    }

    /** getUri()Landroid/net/Uri; */
    public static Object getUri(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
        return o0;
    }

    /** isDirectory()Z */
    public static int isDirectory(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.isDirectory(o0, o1);
        return i0;
    }

    /** isFile()Z */
    public static int isFile(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.isFile(o0, o1);
        return i0;
    }

    /** isVirtual()Z */
    public static int isVirtual(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.isVirtual(o0, o1);
        return i0;
    }

    /** lastModified()J */
    public static long lastModified(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
        l0 = api.androidx.documentfile.provider.DocumentsContractApi19.lastModified(o0, o1);
        return l0;
    }

    /** length()J */
    public static long length(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
        l0 = api.androidx.documentfile.provider.DocumentsContractApi19.length(o0, o1);
        return l0;
    }

    /** listFiles()[Landroidx/documentfile/provider/DocumentFile; */
    public static Object listFiles(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
                    o1 = ((api.android.content.Context) o0).getContentResolver();
                    o0 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
                    o2 = api.android.provider.DocumentsContract.getDocumentId(o0);
                    o2 = api.android.provider.DocumentsContract.buildChildDocumentsUriUsingTree(o0, o2);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                case 1:
                    try {
                        o3 = "document_id";
                        o3 = new api.java.lang.String[] {(api.java.lang.String) o3};
                        i5 = 0;
                        o5 = null;
                        i6 = 0;
                        o6 = null;
                        i4 = 0;
                        o4 = null;
                        o8 = ((api.android.content.ContentResolver) o1).query(o2, o3, o4, o5, o6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.android.database.Cursor) o8).moveToNext();
                        if (i1 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.android.database.Cursor) o8).getString(i7);
                        o2 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
                        o1 = api.android.provider.DocumentsContract.buildDocumentUriUsingTree(o2, o1);
                        ((api.java.util.ArrayList) o0).add(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    o0 = caughtError;
                    block = 14; continue;
                case 6:
                    o1 = caughtError;
                    block = 8; continue;
                case 7:
                    api.androidx.documentfile.provider.TreeDocumentFile.closeQuietly(o8);
                    block = 10; continue;
                case 8:
                    try {
                        o2 = "DocumentFile";
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Failed query: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.f(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    block = 7; continue;
                case 10:
                    i1 = ((api.java.util.ArrayList) o0).size();
                    o1 = new api.android.net.Uri[i1];
                    o0 = ((api.java.util.ArrayList) o0).toArray(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.net.Uri[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o1 = new api.androidx.documentfile.provider.DocumentFile[i1];
                case 11:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i7 >= i2) { block = 13; continue; }
                case 12:
                    o2 = api.androidx.documentfile.provider.TreeDocumentFile.$allocate();
                    o3 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
                    o4 = ((Object[]) o0)[i7];
                    ((api.androidx.documentfile.provider.TreeDocumentFile) o2).$init(self, o3, o4);
                    ((Object[]) o1)[i7] = o2;
                    i7 = i7 + 1;
                    block = 11; continue;
                case 13:
                    return o1;
                case 14:
                    api.androidx.documentfile.provider.TreeDocumentFile.closeQuietly(o8);
                    throw (Throwable) o0;
            }
        }
    }

    /** renameTo(Ljava/lang/String;)Z */
    public static int renameTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mContext;
                        o1 = ((api.android.content.Context) o1).getContentResolver();
                        o2 = ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri;
                        arg1 = api.android.provider.DocumentsContract.renameDocument(o1, o2, arg1);
                        if (arg1 == null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.documentfile.provider.TreeDocumentFile) self).mUri = arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    return i0;
            }
        }
    }
}
