package lowered.androidx.core.os;

/** LocaleListCompat.java (androidx.core.os.LocaleListCompat) */
public final class LocaleListCompat {
    /** Landroidx/core/os/LocaleListCompat; */
    public static Object sEmptyLocaleList;
    /** Landroidx/core/os/LocaleListInterface; */
    public Object mImpl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.util.Locale[i0];
        o0 = api.androidx.core.os.LocaleListCompat.create(o0);
        api.androidx.core.os.LocaleListCompat.sEmptyLocaleList = o0;
        return;
    }

    /** <init>(Landroidx/core/os/LocaleListInterface;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.os.LocaleListCompat) self).mImpl = arg1;
        return;
    }

    /** create([Ljava/util/Locale;)Landroidx/core/os/LocaleListCompat; */
    public static Object create(Object arg1) throws Throwable {
        arg1 = api.androidx.core.os.LocaleListCompat$Api24Impl.createLocaleList(arg1);
        arg1 = api.androidx.core.os.LocaleListCompat.wrap(arg1);
        return arg1;
    }

    /** forLanguageTagCompat(Ljava/lang/String;)Ljava/util/Locale; */
    public static Object forLanguageTagCompat(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "-";
                    i1 = ((api.java.lang.String) arg1).contains(o0);
                    i2 = -1;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.java.lang.String) arg1).split(o0, i2);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= i3) { block = 3; continue; }
                case 2:
                    arg1 = api.java.util.Locale.$allocate();
                    o1 = ((Object[]) o0)[i4];
                    o2 = ((Object[]) o0)[i5];
                    o0 = ((Object[]) o0)[i3];
                    ((api.java.util.Locale) arg1).$init(o1, o2, o0);
                    return arg1;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= i5) { block = 5; continue; }
                case 4:
                    arg1 = api.java.util.Locale.$allocate();
                    o1 = ((Object[]) o0)[i4];
                    o0 = ((Object[]) o0)[i5];
                    ((api.java.util.Locale) arg1).$init(o1, o0);
                    return arg1;
                case 5:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 != i5) { block = 14; continue; }
                case 6:
                    arg1 = api.java.util.Locale.$allocate();
                    o0 = ((Object[]) o0)[i4];
                    ((api.java.util.Locale) arg1).$init(o0);
                    return arg1;
                case 7:
                    o0 = "_";
                    i1 = ((api.java.lang.String) arg1).contains(o0);
                    if (i1 == 0) { block = 15; continue; }
                case 8:
                    o0 = ((api.java.lang.String) arg1).split(o0, i2);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= i3) { block = 10; continue; }
                case 9:
                    arg1 = api.java.util.Locale.$allocate();
                    o1 = ((Object[]) o0)[i4];
                    o2 = ((Object[]) o0)[i5];
                    o0 = ((Object[]) o0)[i3];
                    ((api.java.util.Locale) arg1).$init(o1, o2, o0);
                    return arg1;
                case 10:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= i5) { block = 12; continue; }
                case 11:
                    arg1 = api.java.util.Locale.$allocate();
                    o1 = ((Object[]) o0)[i4];
                    o0 = ((Object[]) o0)[i5];
                    ((api.java.util.Locale) arg1).$init(o1, o0);
                    return arg1;
                case 12:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 != i5) { block = 14; continue; }
                case 13:
                    arg1 = api.java.util.Locale.$allocate();
                    o0 = ((Object[]) o0)[i4];
                    ((api.java.util.Locale) arg1).$init(o0);
                    return arg1;
                case 14:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Can not parse language tag: [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 15:
                    o0 = api.java.util.Locale.$allocate();
                    ((api.java.util.Locale) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** forLanguageTags(Ljava/lang/String;)Landroidx/core/os/LocaleListCompat; */
    public static Object forLanguageTags(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ",";
                    i1 = -1;
                    arg1 = ((api.java.lang.String) arg1).split(o0, i1);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = new api.java.util.Locale[i0];
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i0) { block = 6; continue; }
                case 5:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = api.androidx.core.os.LocaleListCompat$Api21Impl.forLanguageTag(o3);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    arg1 = api.androidx.core.os.LocaleListCompat.create(o1);
                    return arg1;
                case 7:
                    arg1 = api.androidx.core.os.LocaleListCompat.getEmptyLocaleList();
                    return arg1;
            }
        }
    }

    /** getAdjustedDefault()Landroidx/core/os/LocaleListCompat; */
    public static Object getAdjustedDefault() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.os.LocaleListCompat$Api24Impl.getAdjustedDefault();
        o0 = api.androidx.core.os.LocaleListCompat.wrap(o0);
        return o0;
    }

    /** getDefault()Landroidx/core/os/LocaleListCompat; */
    public static Object getDefault() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.os.LocaleListCompat$Api24Impl.getDefault();
        o0 = api.androidx.core.os.LocaleListCompat.wrap(o0);
        return o0;
    }

    /** getEmptyLocaleList()Landroidx/core/os/LocaleListCompat; */
    public static Object getEmptyLocaleList() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.os.LocaleListCompat.sEmptyLocaleList;
        return o0;
    }

    /** matchesLanguageAndScript(Ljava/util/Locale;Ljava/util/Locale;)Z */
    public static int matchesLanguageAndScript(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.os.a.a(arg1, arg2);
                    return iA0;
                case 2:
                    iA0 = api.androidx.core.os.LocaleListCompat$Api21Impl.matchesLanguageAndScript(arg1, arg2);
                    return iA0;
            }
        }
    }

    /** wrap(Landroid/os/LocaleList;)Landroidx/core/os/LocaleListCompat; */
    public static Object wrap(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.core.os.LocaleListCompat.$allocate();
        o1 = api.androidx.core.os.LocaleListPlatformWrapper.$allocate();
        ((api.androidx.core.os.LocaleListPlatformWrapper) o1).$init(arg1);
        ((api.androidx.core.os.LocaleListCompat) o0).$init(o1);
        return o0;
    }

    /** wrap(Ljava/lang/Object;)Landroidx/core/os/LocaleListCompat; */
    public static Object wrap$2(Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.os.LocaleList.class);
        arg1 = api.androidx.core.os.LocaleListCompat.wrap(arg1);
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.os.LocaleListCompat ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.os.LocaleListCompat) self).mImpl;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.os.LocaleListCompat.class);
                    arg1 = ((api.androidx.core.os.LocaleListCompat) arg1).mImpl;
                    iA1 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** get(I)Ljava/util/Locale; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.os.LocaleListCompat) self).mImpl;
        oA1 = ((api.androidx.core.os.LocaleListInterface) o0).get(arg1);
        return oA1;
    }

    /** getFirstMatch([Ljava/lang/String;)Ljava/util/Locale; */
    public static Object getFirstMatch(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.os.LocaleListCompat) self).mImpl;
        arg1 = ((api.androidx.core.os.LocaleListInterface) o0).getFirstMatch(arg1);
        return arg1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.os.LocaleListCompat) self).mImpl;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** indexOf(Ljava/util/Locale;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.os.LocaleListCompat) self).mImpl;
        iA1 = ((api.androidx.core.os.LocaleListInterface) o0).indexOf(arg1);
        return iA1;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.os.LocaleListCompat) self).mImpl;
        i0 = ((api.androidx.core.os.LocaleListInterface) o0).isEmpty();
        return i0;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.os.LocaleListCompat) self).mImpl;
        i0 = ((api.androidx.core.os.LocaleListInterface) o0).size();
        return i0;
    }

    /** toLanguageTags()Ljava/lang/String; */
    public static Object toLanguageTags(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.os.LocaleListCompat) self).mImpl;
        o0 = ((api.androidx.core.os.LocaleListInterface) o0).toLanguageTags();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.os.LocaleListCompat) self).mImpl;
        o0 = ((api.java.lang.Object) o0).$toString();
        return o0;
    }

    /** unwrap()Ljava/lang/Object; */
    public static Object unwrap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.os.LocaleListCompat) self).mImpl;
        o0 = ((api.androidx.core.os.LocaleListInterface) o0).getLocaleList();
        return o0;
    }
}
