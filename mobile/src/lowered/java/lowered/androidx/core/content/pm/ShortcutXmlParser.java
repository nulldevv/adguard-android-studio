package lowered.androidx.core.content.pm;

/** ShortcutXmlParser.java (androidx.core.content.pm.ShortcutXmlParser) */
public final class ShortcutXmlParser {
    public static final String ATTR_SHORTCUT_ID = "shortcutId";
    /** Ljava/lang/Object; */
    public static Object GET_INSTANCE_LOCK;
    public static final String META_DATA_APP_SHORTCUTS = "android.app.shortcuts";
    public static final String TAG = "ShortcutXmlParser";
    public static final String TAG_SHORTCUT = "shortcut";
    /** Ljava/util/ArrayList; */
    public static volatile Object sShortcutIds;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.content.pm.ShortcutXmlParser.GET_INSTANCE_LOCK = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getAttributeValue(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String; */
    public static Object getAttributeValue(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "http://schemas.android.com/apk/res/android";
                    o0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getAttributeValue(o0, arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getAttributeValue(o0, arg2);
                case 2:
                    return o0;
            }
        }
    }

    /** getShortcutIds(Landroid/content/Context;)Ljava/util/List; */
    public static Object getShortcutIds(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.pm.ShortcutXmlParser.sShortcutIds;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = api.androidx.core.content.pm.ShortcutXmlParser.GET_INSTANCE_LOCK;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.androidx.core.content.pm.ShortcutXmlParser.sShortcutIds;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o1).$init();
                        api.androidx.core.content.pm.ShortcutXmlParser.sShortcutIds = o1;
                        o1 = api.androidx.core.content.pm.ShortcutXmlParser.sShortcutIds;
                        arg1 = api.androidx.core.content.pm.ShortcutXmlParser.parseShortcutIds(arg1);
                        ((api.java.util.ArrayList) o1).addAll(arg1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.androidx.core.content.pm.ShortcutXmlParser.sShortcutIds;
                    return arg1;
            }
        }
    }

    /** getXmlResourceParser(Landroid/content/Context;Landroid/content/pm/ActivityInfo;)Landroid/content/res/XmlResourceParser; */
    public static Object getXmlResourceParser(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getPackageManager();
                    o0 = "android.app.shortcuts";
                    arg1 = ((api.android.content.pm.PackageItemInfo) arg2).loadXmlMetaData(arg1, o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to open android.app.shortcuts meta-data resource of ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.android.content.pm.ActivityInfo) arg2).name;
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** parseShortcutIds(Lorg/xmlpull/v1/XmlPullParser;)Ljava/util/List; */
    public static Object parseShortcutIds(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 1;
                    ((api.java.util.ArrayList) o0).$init(i1);
                case 1:
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    if (i2 == i1) { block = 10; continue; }
                case 2:
                    i3 = 3;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                    if (i3 <= 0) { block = 10; continue; }
                case 4:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                    o4 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    i5 = 2;
                    if (i2 != i5) { block = 1; continue; }
                case 5:
                    if (i3 != i5) { block = 1; continue; }
                case 6:
                    o2 = "shortcut";
                    i2 = ((api.java.lang.String) o2).$equals(o4);
                    if (i2 == 0) { block = 1; continue; }
                case 7:
                    o2 = "shortcutId";
                    o2 = api.androidx.core.content.pm.ShortcutXmlParser.getAttributeValue(arg1, o2);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    block = 1; continue;
                case 9:
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 10:
                    return o0;
            }
        }
    }

    /** parseShortcutIds(Landroid/content/Context;)Ljava/util/Set; */
    public static Object parseShortcutIds$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = api.android.content.Intent.$allocate();
                    o2 = "android.intent.action.MAIN";
                    ((api.android.content.Intent) o1).$init(o2);
                    o2 = "android.intent.category.LAUNCHER";
                    ((api.android.content.Intent) o1).addCategory(o2);
                    o2 = ((api.android.content.Context) arg1).getPackageName();
                    ((api.android.content.Intent) o1).setPackage(o2);
                    o2 = ((api.android.content.Context) arg1).getPackageManager();
                    i3 = 128;
                    o1 = ((api.android.content.pm.PackageManager) o2).queryIntentActivities(o1, i3);
                    if (o1 == null) { block = 20; continue; }
                case 1:
                    i2 = ((api.java.util.List) o1).size();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    try {
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 20; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.android.content.pm.ResolveInfo.class);
                        o2 = ((api.android.content.pm.ResolveInfo) o2).activityInfo;
                        o3 = ((api.android.content.pm.ActivityInfo) o2).metaData;
                        if (o3 == null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    try {
                        o4 = "android.app.shortcuts";
                        i3 = ((api.android.os.BaseBundle) o3).containsKey(o4);
                        if (i3 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        o2 = api.androidx.core.content.pm.ShortcutXmlParser.getXmlResourceParser(arg1, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        o3 = api.androidx.core.content.pm.ShortcutXmlParser.parseShortcutIds$2(o2);
                        ((api.java.util.Set) o0).addAll(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    if (o2 == null) { block = 4; continue; }
                case 10:
                    try {
                        ((api.android.content.res.XmlResourceParser) o2).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 4; continue;
                case 12:
                    arg1 = caughtError;
                    block = 19; continue;
                case 13:
                    arg1 = caughtError;
                    if (o2 == null) { block = 18; continue; }
                case 14:
                    try {
                        ((api.android.content.res.XmlResourceParser) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 18; continue;
                case 16:
                    o1 = caughtError;
                case 17:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    o1 = "ShortcutXmlParser";
                    o2 = "Failed to parse the Xml resource: ";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o2, arg1);
                case 20:
                    return o0;
            }
        }
    }
}
