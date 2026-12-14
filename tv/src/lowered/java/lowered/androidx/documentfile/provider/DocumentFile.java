package lowered.androidx.documentfile.provider;

/** androidx.documentfile.provider.DocumentFile */
public abstract class DocumentFile {
    public static final String TAG = "DocumentFile";
    /** Landroidx/documentfile/provider/DocumentFile; */
    public Object mParent;

    /** canRead()Z */
    public abstract boolean canRead();

    /** canWrite()Z */
    public abstract boolean canWrite();

    /** createDirectory(Ljava/lang/String;)Landroidx/documentfile/provider/DocumentFile; */
    public abstract Object createDirectory(String arg1);

    /** createFile(Ljava/lang/String;Ljava/lang/String;)Landroidx/documentfile/provider/DocumentFile; */
    public abstract Object createFile(String arg1, String arg2);

    /** delete()Z */
    public abstract boolean delete();

    /** exists()Z */
    public abstract boolean exists();

    /** getName()Ljava/lang/String; */
    public abstract String getName();

    /** getType()Ljava/lang/String; */
    public abstract String getType();

    /** getUri()Landroid/net/Uri; */
    public abstract Object getUri();

    /** isDirectory()Z */
    public abstract boolean isDirectory();

    /** isFile()Z */
    public abstract boolean isFile();

    /** isVirtual()Z */
    public abstract boolean isVirtual();

    /** lastModified()J */
    public abstract long lastModified();

    /** length()J */
    public abstract long length();

    /** listFiles()[Landroidx/documentfile/provider/DocumentFile; */
    public abstract Object[] listFiles();

    /** renameTo(Ljava/lang/String;)Z */
    public abstract boolean renameTo(String arg1);

    /** <init>(Landroidx/documentfile/provider/DocumentFile;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.documentfile.provider.DocumentFile) self).mParent = arg1;
        return;
    }

    /** fromFile(Ljava/io/File;)Landroidx/documentfile/provider/DocumentFile; */
    public static Object fromFile(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.documentfile.provider.RawDocumentFile.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.documentfile.provider.RawDocumentFile) o0).$init(o1, arg1);
        return o0;
    }

    /** fromSingleUri(Landroid/content/Context;Landroid/net/Uri;)Landroidx/documentfile/provider/DocumentFile; */
    public static Object fromSingleUri(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.documentfile.provider.SingleDocumentFile.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.documentfile.provider.SingleDocumentFile) o0).$init(o1, arg1, arg2);
        return o0;
    }

    /** fromTreeUri(Landroid/content/Context;Landroid/net/Uri;)Landroidx/documentfile/provider/DocumentFile; */
    public static Object fromTreeUri(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.provider.DocumentsContract.getTreeDocumentId(arg2);
                    i1 = api.android.provider.DocumentsContract.isDocumentUri(arg1, arg2);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.android.provider.DocumentsContract.getDocumentId(arg2);
                case 2:
                    o1 = api.androidx.documentfile.provider.TreeDocumentFile.$allocate();
                    i2 = 0;
                    o2 = null;
                    arg2 = api.android.provider.DocumentsContract.buildDocumentUriUsingTree(arg2, o0);
                    ((api.androidx.documentfile.provider.TreeDocumentFile) o1).$init(o2, arg1, arg2);
                    return o1;
            }
        }
    }

    /** isDocumentUri(Landroid/content/Context;Landroid/net/Uri;)Z */
    public static int isDocumentUri(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.android.provider.DocumentsContract.isDocumentUri(arg1, arg2);
        return iA0;
    }

    /** findFile(Ljava/lang/String;)Landroidx/documentfile/provider/DocumentFile; */
    public static Object findFile(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.documentfile.provider.DocumentFile) self).listFiles();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.androidx.documentfile.provider.DocumentFile) o3).getName();
                    i4 = ((api.java.lang.String) arg1).$equals(o4);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getParentFile()Landroidx/documentfile/provider/DocumentFile; */
    public static Object getParentFile(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.documentfile.provider.DocumentFile) self).mParent;
        return o0;
    }
}
