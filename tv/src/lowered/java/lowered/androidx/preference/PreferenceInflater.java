package lowered.androidx.preference;

/** PreferenceInflater.java (androidx.preference.PreferenceInflater) */
public final class PreferenceInflater {
    /** Ljava/util/HashMap; */
    public static Object CONSTRUCTOR_MAP;
    /** [Ljava/lang/Class; */
    public static Object[] CONSTRUCTOR_SIGNATURE;
    public static final String EXTRA_TAG_NAME = "extra";
    public static final String INTENT_TAG_NAME = "intent";
    /** [Ljava/lang/Object; */
    public Object[] mConstructorArgs;
    /** Landroid/content/Context; */
    public Object mContext;
    /** [Ljava/lang/String; */
    public String[] mDefaultPackages;
    /** Landroidx/preference/PreferenceManager; */
    public Object mPreferenceManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Context.class;
        o1 = api.android.util.AttributeSet.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o1};
        api.androidx.preference.PreferenceInflater.CONSTRUCTOR_SIGNATURE = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.androidx.preference.PreferenceInflater.CONSTRUCTOR_MAP = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/preference/PreferenceManager;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 2;
        o0 = new api.java.lang.Object[i0];
        ((api.androidx.preference.PreferenceInflater) self).mConstructorArgs = o0;
        ((api.androidx.preference.PreferenceInflater) self).mContext = arg1;
        ((api.androidx.preference.PreferenceInflater) self).init(arg2);
        return;
    }

    /** createItem(Ljava/lang/String;[Ljava/lang/String;Landroid/util/AttributeSet;)Landroidx/preference/Preference; */
    public static Object createItem(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.preference.PreferenceInflater.CONSTRUCTOR_MAP;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
                    o1 = ": Error inflating class ";
                    i2 = 1;
                    if (o0 != null) { block = 18; continue; }
                case 1:
                    try {
                        o0 = ((api.androidx.preference.PreferenceInflater) self).mContext;
                        o0 = ((api.android.content.Context) o0).getClassLoader();
                        i3 = 0;
                        o3 = null;
                        if (arg2 == null) { block = 16; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        i4 = java.lang.reflect.Array.getLength(arg2);
                        if (i4 != 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        block = 16; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        i4 = java.lang.reflect.Array.getLength(arg2);
                        i5 = 0;
                        o5 = null;
                        i6 = i3;
                        o7 = o5;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        if (i6 >= i4) { block = 12; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        o8 = ((Object[]) arg2)[i6];
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o9 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o9).$init();
                        ((api.java.lang.StringBuilder) o9).append(o8);
                        ((api.java.lang.StringBuilder) o9).append(arg1);
                        o8 = ((api.java.lang.StringBuilder) o9).$toString();
                        o5 = api.java.lang.Class.forName(o8, i3, o0);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 12; continue;
                case 9:
                    arg2 = caughtError;
                    block = 20; continue;
                case 10:
                    o7 = caughtError;
                    i6 = i6 + 1;
                    block = 5; continue;
                case 11:
                    arg1 = caughtError;
                    block = 21; continue;
                case 12:
                    if (o5 != null) { block = 17; continue; }
                case 13:
                    if (o7 != null) { block = 15; continue; }
                case 14:
                    try {
                        arg2 = api.android.view.InflateException.$allocate();
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o2 = ((api.android.util.AttributeSet) arg3).getPositionDescription();
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.android.view.InflateException) arg2).$init(o0);
                        throw (Throwable) arg2;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        throw (Throwable) o7;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        o5 = api.java.lang.Class.forName(arg1, i3, o0);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        arg2 = api.androidx.preference.PreferenceInflater.CONSTRUCTOR_SIGNATURE;
                        o0 = ((api.java.lang.Class) o5).getConstructor(arg2);
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i2);
                        arg2 = api.androidx.preference.PreferenceInflater.CONSTRUCTOR_MAP;
                        ((api.java.util.HashMap) arg2).put(arg1, o0);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    try {
                        arg2 = ((api.androidx.preference.PreferenceInflater) self).mConstructorArgs;
                        ((Object[]) arg2)[i2] = arg3;
                        arg2 = ((api.java.lang.reflect.Constructor) o0).newInstance(arg2);
                        arg2 = bridge.Runtime.cast(arg2, api.androidx.preference.Preference.class);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    return arg2;
                case 20:
                    o0 = api.android.view.InflateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    arg3 = ((api.android.util.AttributeSet) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) o2).append(arg3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.android.view.InflateException) o0).$init(arg1);
                    ((api.java.lang.Throwable) o0).initCause(arg2);
                    throw (Throwable) o0;
                case 21:
                    throw (Throwable) arg1;
            }
        }
    }

    /** createItemFromTag(Ljava/lang/String;Landroid/util/AttributeSet;)Landroidx/preference/Preference; */
    public static Object createItemFromTag(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 46;
                case 1:
                    try {
                        i0 = ((api.java.lang.String) arg1).indexOf(i0);
                        i1 = -1;
                        if (i1 != i0) { block = 6; continue; }
                    } catch (caught.api.android.view.InflateException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.androidx.preference.PreferenceInflater) self).onCreateItem(arg1, arg2);
                        block = 7; continue;
                    } catch (caught.api.android.view.InflateException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.android.view.InflateException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.android.view.InflateException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.android.view.InflateException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        i0 = 0;
                        o0 = null;
                        arg1 = ((api.androidx.preference.PreferenceInflater) self).createItem(arg1, o0, arg2);
                    } catch (caught.api.android.view.InflateException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    return arg1;
                case 8:
                    o1 = api.android.view.InflateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    arg2 = ((api.android.util.AttributeSet) arg2).getPositionDescription();
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ": Error inflating class ";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.android.view.InflateException) o1).$init(arg1);
                    ((api.java.lang.Throwable) o1).initCause(o0);
                    throw (Throwable) o1;
                case 9:
                    o1 = api.android.view.InflateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    arg2 = ((api.android.util.AttributeSet) arg2).getPositionDescription();
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ": Error inflating class (not found)";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.android.view.InflateException) o1).$init(arg1);
                    ((api.java.lang.Throwable) o1).initCause(o0);
                    throw (Throwable) o1;
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** init(Landroidx/preference/PreferenceManager;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.androidx.preference.PreferenceInflater) self).mPreferenceManager = arg1;
        arg1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg1).$init();
        o0 = api.androidx.preference.Preference.class;
        o0 = ((api.java.lang.Class) o0).getPackage();
        o0 = ((api.java.lang.Package) o0).getName();
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = ".";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = api.androidx.preference.SwitchPreference.class;
        o2 = ((api.java.lang.Class) o2).getPackage();
        o2 = ((api.java.lang.Package) o2).getName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1, (api.java.lang.String) o0};
        ((api.androidx.preference.PreferenceInflater) self).setDefaultPackages(arg1);
        return;
    }

    /** onMergeRoots(Landroidx/preference/PreferenceGroup;Landroidx/preference/PreferenceGroup;)Landroidx/preference/PreferenceGroup; */
    public static Object onMergeRoots(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.preference.PreferenceInflater) self).mPreferenceManager;
                    ((api.androidx.preference.Preference) arg2).onAttachedToHierarchy(arg1);
                    return arg2;
                case 2:
                    return arg1;
            }
        }
    }

    /** rInflate(Lorg/xmlpull/v1/XmlPullParser;Landroidx/preference/Preference;Landroid/util/AttributeSet;)V */
    public static void rInflate(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                case 1:
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    i2 = 3;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                    if (i2 <= i0) { block = 16; continue; }
                case 3:
                    i2 = 1;
                    if (i1 == i2) { block = 16; continue; }
                case 4:
                    i2 = 2;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    o2 = "intent";
                    i2 = ((api.java.lang.String) o2).$equals(o1);
                    o3 = "Error parsing preference";
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    try {
                        o1 = ((api.androidx.preference.PreferenceInflater) self).getContext();
                        o1 = ((api.android.content.Context) o1).getResources();
                        o1 = api.android.content.Intent.parseIntent(o1, arg1, arg3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    ((api.androidx.preference.Preference) arg2).setIntent(o1);
                    block = 1; continue;
                case 9:
                    arg1 = caughtError;
                    arg2 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg2).$init(o3);
                    ((api.java.lang.Throwable) arg2).initCause(arg1);
                    throw (Throwable) arg2;
                case 10:
                    o2 = "extra";
                    i4 = ((api.java.lang.String) o2).$equals(o1);
                    if (i4 == 0) { block = 15; continue; }
                case 11:
                    o1 = ((api.androidx.preference.PreferenceInflater) self).getContext();
                    o1 = ((api.android.content.Context) o1).getResources();
                    o4 = ((api.androidx.preference.Preference) arg2).getExtras();
                    ((api.android.content.res.Resources) o1).parseBundleExtra(o2, arg3, o4);
                case 12:
                    try {
                        api.androidx.preference.PreferenceInflater.skipCurrentTag(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 1; continue;
                case 14:
                    arg1 = caughtError;
                    arg2 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg2).$init(o3);
                    ((api.java.lang.Throwable) arg2).initCause(arg1);
                    throw (Throwable) arg2;
                case 15:
                    o1 = ((api.androidx.preference.PreferenceInflater) self).createItemFromTag(o1, arg3);
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.androidx.preference.PreferenceGroup.class);
                    ((api.androidx.preference.PreferenceGroup) o2).addItemFromInflater(o1);
                    ((api.androidx.preference.PreferenceInflater) self).rInflate(arg1, o1, arg3);
                    block = 1; continue;
                case 16:
                    return;
            }
        }
    }

    /** skipCurrentTag(Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void skipCurrentTag(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                case 1:
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    i2 = 1;
                    if (i1 == i2) { block = 4; continue; }
                case 2:
                    i2 = 3;
                    if (i1 != i2) { block = 1; continue; }
                case 3:
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                    if (i1 > i0) { block = 1; continue; }
                case 4:
                    return;
            }
        }
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceInflater) self).mContext;
        return o0;
    }

    /** getDefaultPackages()[Ljava/lang/String; */
    public static Object getDefaultPackages(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceInflater) self).mDefaultPackages;
        return o0;
    }

    /** inflate(ILandroidx/preference/PreferenceGroup;)Landroidx/preference/Preference; */
    public static Object inflate(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceInflater) self).getContext();
                    o0 = ((api.android.content.Context) o0).getResources();
                    oA1 = ((api.android.content.res.Resources) o0).getXml(arg1);
                case 1:
                    try {
                        arg2 = ((api.androidx.preference.PreferenceInflater) self).inflate(oA1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.android.content.res.XmlResourceParser) oA1).close();
                    return arg2;
                case 3:
                    arg2 = caughtError;
                    ((api.android.content.res.XmlResourceParser) oA1).close();
                    throw (Throwable) arg2;
            }
        }
    }

    /** inflate(Lorg/xmlpull/v1/XmlPullParser;Landroidx/preference/PreferenceGroup;)Landroidx/preference/Preference; */
    public static Object inflate$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceInflater) self).mConstructorArgs;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.android.util.Xml.asAttributeSet(arg1);
                        o2 = ((api.androidx.preference.PreferenceInflater) self).mConstructorArgs;
                        o3 = ((api.androidx.preference.PreferenceInflater) self).mContext;
                        i4 = 0;
                        o4 = null;
                        ((Object[]) o2)[i4] = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                        i3 = 2;
                        if (i2 == i3) { block = 4; continue; }
                    } catch (caught.api.android.view.InflateException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i4 = 1;
                        if (i2 != i4) { block = 2; continue; }
                    } catch (caught.api.android.view.InflateException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        if (i2 != i3) { block = 12; continue; }
                    } catch (caught.api.android.view.InflateException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                        o2 = ((api.androidx.preference.PreferenceInflater) self).createItemFromTag(o2, o1);
                        o2 = bridge.Runtime.cast(o2, api.androidx.preference.PreferenceGroup.class);
                        arg2 = ((api.androidx.preference.PreferenceInflater) self).onMergeRoots(arg2, o2);
                        ((api.androidx.preference.PreferenceInflater) self).rInflate(arg1, arg2, o1);
                    } catch (caught.api.android.view.InflateException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return arg2;
                case 8:
                    arg1 = caughtError;
                    block = 16; continue;
                case 9:
                    arg2 = caughtError;
                    block = 13; continue;
                case 10:
                    arg1 = caughtError;
                    block = 14; continue;
                case 11:
                    arg1 = caughtError;
                    block = 15; continue;
                case 12:
                    try {
                        arg2 = api.android.view.InflateException.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getPositionDescription();
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o2 = ": No start tag found!";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.android.view.InflateException) arg2).$init(o1);
                        throw (Throwable) arg2;
                    } catch (caught.api.android.view.InflateException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        o1 = api.android.view.InflateException.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        arg1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getPositionDescription();
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = ": ";
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = ((api.java.lang.Throwable) arg2).getMessage();
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.android.view.InflateException) o1).$init(arg1);
                        ((api.java.lang.Throwable) o1).initCause(arg2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        arg2 = api.android.view.InflateException.$allocate();
                        o1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.android.view.InflateException) arg2).$init(o1);
                        ((api.java.lang.Throwable) arg2).initCause(arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    throw (Throwable) arg1;
            }
        }
    }

    /** onCreateItem(Ljava/lang/String;Landroid/util/AttributeSet;)Landroidx/preference/Preference; */
    public static Object onCreateItem(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceInflater) self).mDefaultPackages;
        arg1 = ((api.androidx.preference.PreferenceInflater) self).createItem(arg1, o0, arg2);
        return arg1;
    }

    /** setDefaultPackages([Ljava/lang/String;)V */
    public static void setDefaultPackages(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.PreferenceInflater) self).mDefaultPackages = arg1;
        return;
    }
}
