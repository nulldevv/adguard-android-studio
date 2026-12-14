package lowered.androidx.documentfile.provider;

/** androidx.documentfile.provider.SingleDocumentFile */
public final class SingleDocumentFile {
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/net/Uri; */
    public Object mUri;

    /** <init>(Landroidx/documentfile/provider/DocumentFile;Landroid/content/Context;Landroid/net/Uri;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.documentfile.provider.DocumentFile) self).$init(arg1);
        ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext = arg2;
        ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri = arg3;
        return;
    }

    /** canRead()Z */
    public static int canRead(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.canRead(o0, o1);
        return i0;
    }

    /** canWrite()Z */
    public static int canWrite(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.canWrite(o0, o1);
        return i0;
    }

    /** createDirectory(Ljava/lang/String;)Landroidx/documentfile/provider/DocumentFile; */
    public static Object createDirectory(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** createFile(Ljava/lang/String;Ljava/lang/String;)Landroidx/documentfile/provider/DocumentFile; */
    public static Object createFile(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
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
                        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext;
                        o0 = ((api.android.content.Context) o0).getContentResolver();
                        o1 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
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
        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.exists(o0, o1);
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
        o0 = api.androidx.documentfile.provider.DocumentsContractApi19.getName(o0, o1);
        return o0;
    }

    /** getType()Ljava/lang/String; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
        o0 = api.androidx.documentfile.provider.DocumentsContractApi19.getType(o0, o1);
        return o0;
    }

    /** getUri()Landroid/net/Uri; */
    public static Object getUri(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
        return o0;
    }

    /** isDirectory()Z */
    public static int isDirectory(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.isDirectory(o0, o1);
        return i0;
    }

    /** isFile()Z */
    public static int isFile(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.isFile(o0, o1);
        return i0;
    }

    /** isVirtual()Z */
    public static int isVirtual(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
        i0 = api.androidx.documentfile.provider.DocumentsContractApi19.isVirtual(o0, o1);
        return i0;
    }

    /** lastModified()J */
    public static long lastModified(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
        l0 = api.androidx.documentfile.provider.DocumentsContractApi19.lastModified(o0, o1);
        return l0;
    }

    /** length()J */
    public static long length(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        o0 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mContext;
        o1 = ((api.androidx.documentfile.provider.SingleDocumentFile) self).mUri;
        l0 = api.androidx.documentfile.provider.DocumentsContractApi19.length(o0, o1);
        return l0;
    }

    /** listFiles()[Landroidx/documentfile/provider/DocumentFile; */
    public static Object listFiles(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }

    /** renameTo(Ljava/lang/String;)Z */
    public static int renameTo(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }
}
