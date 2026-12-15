package lowered.androidx.core.content;

/** FileProvider.java (androidx.core.content.FileProvider$SimplePathStrategy) */
public final class FileProvider$SimplePathStrategy {
    public String mAuthority;
    /** Ljava/util/HashMap; */
    public Object mRoots;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.core.content.FileProvider$SimplePathStrategy) self).mRoots = o0;
        ((api.androidx.core.content.FileProvider$SimplePathStrategy) self).mAuthority = arg1;
        return;
    }

    /** belongsToRoot(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int belongsToRoot(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.content.FileProvider.access$000(arg1);
                    arg2 = api.androidx.core.content.FileProvider.access$000(arg2);
                    i0 = ((api.java.lang.String) arg1).$equals(arg2);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    iA2 = 47;
                    ((api.java.lang.StringBuilder) o0).append$3(iA2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    iA1 = ((api.java.lang.String) arg1).startsWith(arg2);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** addRoot(Ljava/lang/String;Ljava/io/File;)V */
    public static void addRoot(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    try {
                        arg2 = ((api.java.io.File) arg2).getCanonicalFile();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = ((api.androidx.core.content.FileProvider$SimplePathStrategy) self).mRoots;
                    ((api.java.util.HashMap) o0).put(arg1, arg2);
                    return;
                case 3:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to resolve canonical path for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg2, arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Name must not be empty";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getFileForUri(Landroid/net/Uri;)Ljava/io/File; */
    public static Object getFileForUri(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.net.Uri) arg1).getEncodedPath();
                    i1 = 47;
                    i2 = 1;
                    i1 = ((api.java.lang.String) o0).indexOf(i1, i2);
                    o3 = ((api.java.lang.String) o0).substring(i2, i1);
                    o3 = api.android.net.Uri.decode(o3);
                    i1 = i1 + i2;
                    o0 = ((api.java.lang.String) o0).substring(i1);
                    o0 = api.android.net.Uri.decode(o0);
                    o1 = ((api.androidx.core.content.FileProvider$SimplePathStrategy) self).mRoots;
                    o1 = ((api.java.util.HashMap) o1).get(o3);
                    o1 = bridge.Runtime.cast(o1, api.java.io.File.class);
                    if (o1 == null) { block = 7; continue; }
                case 1:
                    arg1 = api.java.io.File.$allocate();
                    ((api.java.io.File) arg1).$init(o1, o0);
                case 2:
                    try {
                        arg1 = ((api.java.io.File) arg1).getCanonicalFile();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    o0 = ((api.java.io.File) arg1).getPath();
                    o1 = ((api.java.io.File) o1).getPath();
                    i0 = ((api.androidx.core.content.FileProvider$SimplePathStrategy) self).belongsToRoot(o0, o1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.SecurityException.$allocate();
                    o0 = "Resolved path jumped beyond configured root";
                    ((api.java.lang.SecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to resolve canonical path for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 7:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unable to find configured root for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getUriForFile(Ljava/io/File;)Landroid/net/Uri; */
    public static Object getUriForFile(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.io.File) arg1).getCanonicalPath();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 1:
                    o0 = ((api.androidx.core.content.FileProvider$SimplePathStrategy) self).mRoots;
                    o0 = ((api.java.util.HashMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.io.File.class);
                    o3 = ((api.java.io.File) o3).getPath();
                    i4 = ((api.androidx.core.content.FileProvider$SimplePathStrategy) self).belongsToRoot(arg1, o3);
                    if (i4 == 0) { block = 2; continue; }
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    i3 = ((api.java.lang.String) o3).length();
                    o4 = ((api.java.util.Map$Entry) o1).getValue();
                    o4 = bridge.Runtime.cast(o4, api.java.io.File.class);
                    o4 = ((api.java.io.File) o4).getPath();
                    i4 = ((api.java.lang.String) o4).length();
                    if (i3 <= i4) { block = 2; continue; }
                case 6:
                    o1 = o2;
                    block = 2; continue;
                case 7:
                    if (o1 == null) { block = 12; continue; }
                case 8:
                    o0 = ((api.java.util.Map$Entry) o1).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.io.File.class);
                    o0 = ((api.java.io.File) o0).getPath();
                    o2 = "/";
                    i3 = ((api.java.lang.String) o0).endsWith(o2);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    i0 = ((api.java.lang.String) o0).length();
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    block = 11; continue;
                case 10:
                    i0 = ((api.java.lang.String) o0).length();
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                case 11:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = api.android.net.Uri.encode(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 47;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    arg1 = api.android.net.Uri.encode(arg1, o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.android.net.Uri$Builder.$allocate();
                    ((api.android.net.Uri$Builder) o0).$init();
                    o1 = "content";
                    o0 = ((api.android.net.Uri$Builder) o0).scheme(o1);
                    o1 = ((api.androidx.core.content.FileProvider$SimplePathStrategy) self).mAuthority;
                    o0 = ((api.android.net.Uri$Builder) o0).authority(o1);
                    arg1 = ((api.android.net.Uri$Builder) o0).encodedPath(arg1);
                    arg1 = ((api.android.net.Uri$Builder) arg1).build();
                    return arg1;
                case 12:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to find configured root that contains ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 13:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to resolve canonical path for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
