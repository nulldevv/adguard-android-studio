package lowered.androidx.documentfile.provider;

/** androidx.documentfile.provider.RawDocumentFile */
public final class RawDocumentFile {
    /** Ljava/io/File; */
    public Object mFile;

    /** <init>(Landroidx/documentfile/provider/DocumentFile;Ljava/io/File;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.documentfile.provider.DocumentFile) self).$init(arg1);
        ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile = arg2;
        return;
    }

    /** deleteContents(Ljava/io/File;)Z */
    public static int deleteContents(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.io.File) arg1).listFiles();
                    i0 = 1;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 2:
                    if (i3 >= i1) { block = 8; continue; }
                case 3:
                    o4 = ((Object[]) arg1)[i3];
                    i5 = ((api.java.io.File) o4).isDirectory();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    i5 = api.androidx.documentfile.provider.RawDocumentFile.deleteContents(o4);
                    i0 = i0 & i5;
                case 5:
                    i5 = ((api.java.io.File) o4).delete();
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o5 = "Failed to delete ";
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    ((api.java.lang.StringBuilder) o0).append$2(o4);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o4 = "DocumentFile";
                    api.io.sentry.android.core.w0.f(o4, o0);
                    i0 = i2;
                case 7:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 8:
                    return i0;
            }
        }
    }

    /** getTypeForName(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getTypeForName(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 46;
                    i0 = ((api.java.lang.String) arg1).lastIndexOf(i0);
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    arg1 = ((api.java.lang.String) arg1).toLowerCase();
                    o0 = api.android.webkit.MimeTypeMap.getSingleton();
                    arg1 = ((api.android.webkit.MimeTypeMap) o0).getMimeTypeFromExtension(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    arg1 = "application/octet-stream";
                    return arg1;
            }
        }
    }

    /** canRead()Z */
    public static int canRead(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
        i0 = ((api.java.io.File) o0).canRead();
        return i0;
    }

    /** canWrite()Z */
    public static int canWrite(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
        i0 = ((api.java.io.File) o0).canWrite();
        return i0;
    }

    /** createDirectory(Ljava/lang/String;)Landroidx/documentfile/provider/DocumentFile; */
    public static Object createDirectory(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
                    ((api.java.io.File) o0).$init(o1, arg1);
                    iA1 = ((api.java.io.File) o0).isDirectory();
                    if (iA1 != 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.java.io.File) o0).mkdir();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    arg1 = api.androidx.documentfile.provider.RawDocumentFile.$allocate();
                    ((api.androidx.documentfile.provider.RawDocumentFile) arg1).$init(self, o0);
                    return arg1;
            }
        }
    }

    /** createFile(Ljava/lang/String;Ljava/lang/String;)Landroidx/documentfile/provider/DocumentFile; */
    public static Object createFile(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.webkit.MimeTypeMap.getSingleton();
                    arg1 = ((api.android.webkit.MimeTypeMap) o0).getExtensionFromMimeType(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ".";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                case 2:
                    arg1 = api.java.io.File.$allocate();
                    o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
                    ((api.java.io.File) arg1).$init(o0, arg2);
                case 3:
                    try {
                        ((api.java.io.File) arg1).createNewFile();
                        arg2 = api.androidx.documentfile.provider.RawDocumentFile.$allocate();
                        ((api.androidx.documentfile.provider.RawDocumentFile) arg2).$init(self, arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg2;
                case 5:
                    arg1 = caughtError;
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Failed to createFile: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = "DocumentFile";
                    api.io.sentry.android.core.w0.f(arg2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** delete()Z */
    public static int delete(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
        api.androidx.documentfile.provider.RawDocumentFile.deleteContents(o0);
        o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
        i0 = ((api.java.io.File) o0).delete();
        return i0;
    }

    /** exists()Z */
    public static int exists(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
        i0 = ((api.java.io.File) o0).exists();
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
        o0 = ((api.java.io.File) o0).getName();
        return o0;
    }

    /** getType()Ljava/lang/String; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
                    i0 = ((api.java.io.File) o0).isDirectory();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
                    o0 = ((api.java.io.File) o0).getName();
                    o0 = api.androidx.documentfile.provider.RawDocumentFile.getTypeForName(o0);
                    return o0;
            }
        }
    }

    /** getUri()Landroid/net/Uri; */
    public static Object getUri(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
        o0 = api.android.net.Uri.fromFile(o0);
        return o0;
    }

    /** isDirectory()Z */
    public static int isDirectory(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
        i0 = ((api.java.io.File) o0).isDirectory();
        return i0;
    }

    /** isFile()Z */
    public static int isFile(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
        i0 = ((api.java.io.File) o0).isFile();
        return i0;
    }

    /** isVirtual()Z */
    public static int isVirtual(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** lastModified()J */
    public static long lastModified(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
        l0 = ((api.java.io.File) o0).lastModified();
        return l0;
    }

    /** length()J */
    public static long length(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
        l0 = ((api.java.io.File) o0).length();
        return l0;
    }

    /** listFiles()[Landroidx/documentfile/provider/DocumentFile; */
    public static Object listFiles(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
                    o1 = ((api.java.io.File) o1).listFiles();
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 2:
                    if (i3 >= i2) { block = 4; continue; }
                case 3:
                    o4 = ((Object[]) o1)[i3];
                    o5 = api.androidx.documentfile.provider.RawDocumentFile.$allocate();
                    ((api.androidx.documentfile.provider.RawDocumentFile) o5).$init(self, o4);
                    ((api.java.util.ArrayList) o0).add(o5);
                    i3 = i3 + 1;
                    block = 2; continue;
                case 4:
                    i1 = ((api.java.util.ArrayList) o0).size();
                    o1 = new api.androidx.documentfile.provider.DocumentFile[i1];
                    o0 = ((api.java.util.ArrayList) o0).toArray(o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.documentfile.provider.DocumentFile[].class);
                    return o0;
            }
        }
    }

    /** renameTo(Ljava/lang/String;)Z */
    public static int renameTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
                    o1 = ((api.java.io.File) o1).getParentFile();
                    ((api.java.io.File) o0).$init(o1, arg1);
                    arg1 = ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile;
                    iA1 = ((api.java.io.File) arg1).renameTo(o0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.documentfile.provider.RawDocumentFile) self).mFile = o0;
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
