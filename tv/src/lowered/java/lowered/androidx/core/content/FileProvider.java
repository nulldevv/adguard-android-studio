package lowered.androidx.core.content;

/** FileProvider.java (androidx.core.content.FileProvider) */
public final class FileProvider {
    public static final String ATTR_NAME = "name";
    public static final String ATTR_PATH = "path";
    /** [Ljava/lang/String; */
    public static String[] COLUMNS;
    /** Ljava/io/File; */
    public static Object DEVICE_ROOT;
    public static final String DISPLAYNAME_FIELD = "displayName";
    public static final String META_DATA_FILE_PROVIDER_PATHS = "android.support.FILE_PROVIDER_PATHS";
    public static final String TAG_CACHE_PATH = "cache-path";
    public static final String TAG_EXTERNAL = "external-path";
    public static final String TAG_EXTERNAL_CACHE = "external-cache-path";
    public static final String TAG_EXTERNAL_FILES = "external-files-path";
    public static final String TAG_EXTERNAL_MEDIA = "external-media-path";
    public static final String TAG_FILES_PATH = "files-path";
    public static final String TAG_ROOT_PATH = "root-path";
    /** Ljava/util/HashMap; */
    public static Object sCache;
    public String mAuthority;
    /** Landroidx/core/content/FileProvider$PathStrategy; */
    public Object mLocalPathStrategy;
    /** Ljava/lang/Object; */
    public Object mLock;
    public int mResourceId;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "_display_name";
        o1 = "_size";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        api.androidx.core.content.FileProvider.COLUMNS = o0;
        o0 = api.java.io.File.$allocate();
        o1 = "/";
        ((api.java.io.File) o0).$init(o1);
        api.androidx.core.content.FileProvider.DEVICE_ROOT = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.androidx.core.content.FileProvider.sCache = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.content.FileProvider) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.android.content.ContentProvider) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.core.content.FileProvider) self).mLock = o0;
        ((api.androidx.core.content.FileProvider) self).mResourceId = arg1;
        return;
    }

    /** access$000(Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = api.androidx.core.content.FileProvider.removeTrailingSlash(arg1);
        return arg1;
    }

    /** buildPath(Ljava/io/File;[Ljava/lang/String;)Ljava/io/File; */
    public static Object buildPath(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o3 = api.java.io.File.$allocate();
                    ((api.java.io.File) o3).$init(arg1, o2);
                    arg1 = o3;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return arg1;
            }
        }
    }

    /** copyOf([Ljava/lang/Object;I)[Ljava/lang/Object; */
    public static Object copyOf(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = new api.java.lang.Object[arg2];
        i1 = 0;
        o1 = null;
        api.java.lang.System.arraycopy(arg1, i1, o0, i1, arg2);
        return o0;
    }

    /** copyOf([Ljava/lang/String;I)[Ljava/lang/String; */
    public static Object copyOf$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = new api.java.lang.String[arg2];
        i1 = 0;
        o1 = null;
        api.java.lang.System.arraycopy(arg1, i1, o0, i1, arg2);
        return o0;
    }

    /** getFileProviderPathsMetaData(Landroid/content/Context;Ljava/lang/String;Landroid/content/pm/ProviderInfo;I)Landroid/content/res/XmlResourceParser; */
    public static Object getFileProviderPathsMetaData(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 7; continue; }
                case 1:
                    arg2 = ((api.android.content.pm.ProviderInfo) arg3).metaData;
                    o0 = "android.support.FILE_PROVIDER_PATHS";
                    if (arg2 != null) { block = 4; continue; }
                case 2:
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.android.os.Bundle.$allocate();
                    i1 = 1;
                    ((api.android.os.Bundle) arg2).$init(i1);
                    ((api.android.content.pm.ProviderInfo) arg3).metaData = arg2;
                    ((api.android.os.BaseBundle) arg2).putInt(o0, arg4);
                case 4:
                    arg1 = ((api.android.content.Context) arg1).getPackageManager();
                    arg1 = ((api.android.content.pm.PackageItemInfo) arg3).loadXmlMetaData(arg1, o0);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Missing android.support.FILE_PROVIDER_PATHS meta-data";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    oA3 = "Couldn\'t find meta-data for provider with authority ";
                    ((api.java.lang.StringBuilder) arg3).append(oA3);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getLocalPathStrategy()Landroidx/core/content/FileProvider$PathStrategy; */
    public static Object getLocalPathStrategy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.content.FileProvider) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.core.content.FileProvider) self).mAuthority;
                        o2 = "mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?";
                        api.androidx.core.util.ObjectsCompat.requireNonNull(o1, o2);
                        o1 = ((api.androidx.core.content.FileProvider) self).mLocalPathStrategy;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.android.content.ContentProvider) self).getContext();
                        o2 = ((api.androidx.core.content.FileProvider) self).mAuthority;
                        i3 = ((api.androidx.core.content.FileProvider) self).mResourceId;
                        o1 = api.androidx.core.content.FileProvider.getPathStrategy(o1, o2, i3);
                        ((api.androidx.core.content.FileProvider) self).mLocalPathStrategy = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.androidx.core.content.FileProvider) self).mLocalPathStrategy;
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** getPathStrategy(Landroid/content/Context;Ljava/lang/String;I)Landroidx/core/content/FileProvider$PathStrategy; */
    public static Object getPathStrategy(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.FileProvider.sCache;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.java.util.HashMap) o0).get(arg2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.core.content.FileProvider$PathStrategy.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (o1 != null) { block = 8; continue; }
                case 3:
                    try {
                        o1 = api.androidx.core.content.FileProvider.parsePathStrategy(arg1, arg2, arg3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.java.util.HashMap) o0).put(arg2, o1);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        arg2 = api.java.lang.IllegalArgumentException.$allocate();
                        oA2 = "Failed to parse android.support.FILE_PROVIDER_PATHS meta-data";
                        ((api.java.lang.IllegalArgumentException) arg2).$init(oA2, arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        arg2 = api.java.lang.IllegalArgumentException.$allocate();
                        oA2 = "Failed to parse android.support.FILE_PROVIDER_PATHS meta-data";
                        ((api.java.lang.IllegalArgumentException) arg2).$init(oA2, arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getUriForFile(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;)Landroid/net/Uri; */
    public static Object getUriForFile(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.androidx.core.content.FileProvider.getPathStrategy(arg1, arg2, i0);
        arg1 = ((api.androidx.core.content.FileProvider$PathStrategy) arg1).getUriForFile(arg3);
        return arg1;
    }

    /** getUriForFile(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)Landroid/net/Uri; */
    public static Object getUriForFile$2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.androidx.core.content.FileProvider.getUriForFile(arg1, arg2, arg3);
        arg1 = ((api.android.net.Uri) arg1).buildUpon();
        arg2 = "displayName";
        arg1 = ((api.android.net.Uri$Builder) arg1).appendQueryParameter(arg2, arg4);
        arg1 = ((api.android.net.Uri$Builder) arg1).build();
        return arg1;
    }

    /** modeToMode(Ljava/lang/String;)I */
    public static int modeToMode(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "r";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0x10000000;
                    block = 13; continue;
                case 2:
                    o0 = "w";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 != 0) { block = 12; continue; }
                case 3:
                    o0 = "wt";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    o0 = "wa";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    iA0 = 0x2a000000;
                    block = 13; continue;
                case 7:
                    o0 = "rw";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    iA0 = 0x38000000;
                    block = 13; continue;
                case 9:
                    o0 = "rwt";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    iA0 = 0x3c000000;
                    block = 13; continue;
                case 11:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid mode: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 12:
                    iA0 = 0x2c000000;
                case 13:
                    return iA0;
            }
        }
    }

    /** parsePathStrategy(Landroid/content/Context;Ljava/lang/String;I)Landroidx/core/content/FileProvider$PathStrategy; */
    public static Object parsePathStrategy(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.FileProvider$SimplePathStrategy.$allocate();
                    ((api.androidx.core.content.FileProvider$SimplePathStrategy) o0).$init(arg2);
                    o1 = ((api.android.content.Context) arg1).getPackageManager();
                    i2 = 128;
                    o1 = ((api.android.content.pm.PackageManager) o1).resolveContentProvider(arg2, i2);
                    arg2 = api.androidx.core.content.FileProvider.getFileProviderPathsMetaData(arg1, arg2, o1, arg3);
                case 1:
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    i1 = 1;
                    if (arg3 == i1) { block = 22; continue; }
                case 2:
                    i1 = 2;
                    if (arg3 != i1) { block = 1; continue; }
                case 3:
                    oA2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    o1 = "name";
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.android.util.AttributeSet) arg2).getAttributeValue(o2, o1);
                    o3 = "path";
                    o3 = ((api.android.util.AttributeSet) arg2).getAttributeValue(o2, o3);
                    o4 = "root-path";
                    i4 = ((api.java.lang.String) o4).$equals(oA2);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o2 = api.androidx.core.content.FileProvider.DEVICE_ROOT;
                    block = 20; continue;
                case 5:
                    o4 = "files-path";
                    i4 = ((api.java.lang.String) o4).$equals(oA2);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.android.content.Context) arg1).getFilesDir();
                    block = 20; continue;
                case 7:
                    o4 = "cache-path";
                    i4 = ((api.java.lang.String) o4).$equals(oA2);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.android.content.Context) arg1).getCacheDir();
                    block = 20; continue;
                case 9:
                    o4 = "external-path";
                    i4 = ((api.java.lang.String) o4).$equals(oA2);
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    o2 = api.android.os.Environment.getExternalStorageDirectory();
                    block = 20; continue;
                case 11:
                    o4 = "external-files-path";
                    i4 = ((api.java.lang.String) o4).$equals(oA2);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 14; continue; }
                case 12:
                    oA2 = api.androidx.core.content.ContextCompat.getExternalFilesDirs(arg1, o2);
                    i4 = java.lang.reflect.Array.getLength(oA2);
                    if (i4 <= 0) { block = 20; continue; }
                case 13:
                    o2 = ((Object[]) oA2)[i5];
                    block = 20; continue;
                case 14:
                    o4 = "external-cache-path";
                    i4 = ((api.java.lang.String) o4).$equals(oA2);
                    if (i4 == 0) { block = 17; continue; }
                case 15:
                    oA2 = api.androidx.core.content.ContextCompat.getExternalCacheDirs(arg1);
                    i4 = java.lang.reflect.Array.getLength(oA2);
                    if (i4 <= 0) { block = 20; continue; }
                case 16:
                    o2 = ((Object[]) oA2)[i5];
                    block = 20; continue;
                case 17:
                    o4 = "external-media-path";
                    arg3 = ((api.java.lang.String) o4).$equals(oA2);
                    if (arg3 == 0) { block = 20; continue; }
                case 18:
                    oA2 = api.androidx.core.content.FileProvider$Api21Impl.getExternalMediaDirs(arg1);
                    i4 = java.lang.reflect.Array.getLength(oA2);
                    if (i4 <= 0) { block = 20; continue; }
                case 19:
                    o2 = ((Object[]) oA2)[i5];
                case 20:
                    if (o2 == null) { block = 1; continue; }
                case 21:
                    oA2 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    oA2 = api.androidx.core.content.FileProvider.buildPath(o2, oA2);
                    ((api.androidx.core.content.FileProvider$SimplePathStrategy) o0).addRoot(o1, oA2);
                    block = 1; continue;
                case 22:
                    return o0;
            }
        }
    }

    /** removeTrailingSlash(Ljava/lang/String;)Ljava/lang/String; */
    public static Object removeTrailingSlash(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + -1;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    i1 = 47;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + -1;
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.java.lang.String) arg1).substring(i1, i0);
                case 3:
                    return arg1;
            }
        }
    }

    /** attachInfo(Landroid/content/Context;Landroid/content/pm/ProviderInfo;)V */
    public static void attachInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.content.ContentProvider) self).$parent$attachInfo(arg1, arg2);
                    iA1 = ((api.android.content.pm.ProviderInfo) arg2).exported;
                    if (iA1 != 0) { block = 12; continue; }
                case 1:
                    iA1 = ((api.android.content.pm.ProviderInfo) arg2).grantUriPermissions;
                    if (iA1 == 0) { block = 11; continue; }
                case 2:
                    arg1 = ((api.android.content.pm.ProviderInfo) arg2).authority;
                    arg2 = ";";
                    arg1 = ((api.java.lang.String) arg1).split(arg2);
                    iA2 = 0;
                    arg2 = null;
                    arg1 = ((Object[]) arg1)[iA2];
                    arg2 = ((api.androidx.core.content.FileProvider) self).mLock;
                    bridge.Runtime.lock(arg2);
                case 3:
                    try {
                        ((api.androidx.core.content.FileProvider) self).mAuthority = arg1;
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    o0 = api.androidx.core.content.FileProvider.sCache;
                    bridge.Runtime.lock(o0);
                case 5:
                    try {
                        ((api.java.util.HashMap) o0).remove(arg1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    arg1 = caughtError;
                case 9:
                    try {
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.java.lang.SecurityException.$allocate();
                    arg2 = "Provider must grant uri permissions";
                    ((api.java.lang.SecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.java.lang.SecurityException.$allocate();
                    arg2 = "Provider must not be exported";
                    ((api.java.lang.SecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I */
    public static int delete(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        arg2 = ((api.androidx.core.content.FileProvider) self).getLocalPathStrategy();
        arg1 = ((api.androidx.core.content.FileProvider$PathStrategy) arg2).getFileForUri(arg1);
        iA1 = ((api.java.io.File) arg1).delete();
        return iA1;
    }

    /** getType(Landroid/net/Uri;)Ljava/lang/String; */
    public static Object getType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.content.FileProvider) self).getLocalPathStrategy();
                    arg1 = ((api.androidx.core.content.FileProvider$PathStrategy) o0).getFileForUri(arg1);
                    o0 = ((api.java.io.File) arg1).getName();
                    i1 = 46;
                    i0 = ((api.java.lang.String) o0).lastIndexOf(i1);
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.io.File) arg1).getName();
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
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

    /** getTypeAnonymous(Landroid/net/Uri;)Ljava/lang/String; */
    public static Object getTypeAnonymous(Object self, Object arg1) throws Throwable {
        arg1 = "application/octet-stream";
        return arg1;
    }

    /** insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri; */
    public static Object insert(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "No external inserts";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** onCreate()Z */
    public static int onCreate(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** openFile(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor; */
    public static Object openFile(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = ((api.androidx.core.content.FileProvider) self).getLocalPathStrategy();
        arg1 = ((api.androidx.core.content.FileProvider$PathStrategy) o0).getFileForUri(arg1);
        iA2 = api.androidx.core.content.FileProvider.modeToMode(arg2);
        arg1 = api.android.os.ParcelFileDescriptor.open(arg1, iA2);
        return arg1;
    }

    /** query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor; */
    public static Object query(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA4 = 0, iA5 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.androidx.core.content.FileProvider) self).getLocalPathStrategy();
                    arg3 = ((api.androidx.core.content.FileProvider$PathStrategy) arg3).getFileForUri(arg1);
                    arg4 = "displayName";
                    arg1 = ((api.android.net.Uri) arg1).getQueryParameter(arg4);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.core.content.FileProvider.COLUMNS;
                case 2:
                    iA4 = java.lang.reflect.Array.getLength(arg2);
                    arg4 = new api.java.lang.String[iA4];
                    iA5 = java.lang.reflect.Array.getLength(arg2);
                    arg5 = new api.java.lang.Object[iA5];
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    if (i1 >= i0) { block = 13; continue; }
                case 4:
                    o3 = ((Object[]) arg2)[i1];
                    o4 = "_display_name";
                    i5 = ((api.java.lang.String) o4).$equals(o3);
                    if (i5 == 0) { block = 10; continue; }
                case 5:
                    ((Object[]) arg4)[i2] = o4;
                    i3 = i2 + 1;
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    o4 = ((api.java.io.File) arg3).getName();
                    block = 8; continue;
                case 7:
                    o4 = arg1;
                case 8:
                    ((Object[]) arg5)[i2] = o4;
                case 9:
                    i2 = i3;
                    block = 12; continue;
                case 10:
                    o4 = "_size";
                    i3 = ((api.java.lang.String) o4).$equals(o3);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    ((Object[]) arg4)[i2] = o4;
                    i3 = i2 + 1;
                    l4 = ((api.java.io.File) arg3).length();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((Object[]) arg5)[i2] = o4;
                    block = 9; continue;
                case 12:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 13:
                    arg1 = api.androidx.core.content.FileProvider.copyOf(arg4, i2);
                    arg2 = api.androidx.core.content.FileProvider.copyOf$2(arg5, i2);
                    arg3 = api.android.database.MatrixCursor.$allocate();
                    iA4 = 1;
                    ((api.android.database.MatrixCursor) arg3).$init(arg1, iA4);
                    ((api.android.database.MatrixCursor) arg3).addRow(arg2);
                    return arg3;
            }
        }
    }

    /** update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I */
    public static int update(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "No external updates";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }
}
