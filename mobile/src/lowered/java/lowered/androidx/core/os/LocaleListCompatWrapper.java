package lowered.androidx.core.os;

/** LocaleListCompatWrapper.java (androidx.core.os.LocaleListCompatWrapper) */
public final class LocaleListCompatWrapper {
    /** Ljava/util/Locale; */
    public static Object EN_LATN;
    /** Ljava/util/Locale; */
    public static Object LOCALE_AR_XB;
    /** Ljava/util/Locale; */
    public static Object LOCALE_EN_XA;
    /** [Ljava/util/Locale; */
    public static Object[] sEmptyList;
    /** [Ljava/util/Locale; */
    public Object[] mList;
    public String mStringRepresentation;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.util.Locale[i0];
        api.androidx.core.os.LocaleListCompatWrapper.sEmptyList = o0;
        o0 = api.java.util.Locale.$allocate();
        o1 = "en";
        o2 = "XA";
        ((api.java.util.Locale) o0).$init(o1, o2);
        api.androidx.core.os.LocaleListCompatWrapper.LOCALE_EN_XA = o0;
        o0 = api.java.util.Locale.$allocate();
        o1 = "ar";
        o2 = "XB";
        ((api.java.util.Locale) o0).$init(o1, o2);
        api.androidx.core.os.LocaleListCompatWrapper.LOCALE_AR_XB = o0;
        o0 = "en-Latn";
        o0 = api.androidx.core.os.LocaleListCompat.forLanguageTagCompat(o0);
        api.androidx.core.os.LocaleListCompatWrapper.EN_LATN = o0;
        return;
    }

    /** <init>([Ljava/util/Locale;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.os.LocaleListCompatWrapper.sEmptyList;
                    ((api.androidx.core.os.LocaleListCompatWrapper) self).mList = arg1;
                    arg1 = "";
                    ((api.androidx.core.os.LocaleListCompatWrapper) self).mStringRepresentation = arg1;
                    block = 12; continue;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 3:
                    i5 = java.lang.reflect.Array.getLength(arg1);
                    if (i4 >= i5) { block = 11; continue; }
                case 4:
                    o5 = ((Object[]) arg1)[i4];
                    if (o5 == null) { block = 10; continue; }
                case 5:
                    i6 = ((api.java.util.HashSet) o1).contains(o5);
                    if (i6 != 0) { block = 9; continue; }
                case 6:
                    o5 = ((api.java.util.Locale) o5).$clone();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Locale.class);
                    ((api.java.util.List) o0).add(o5);
                    api.androidx.core.os.LocaleListCompatWrapper.toLanguageTag(o2, o5);
                    i6 = java.lang.reflect.Array.getLength(arg1);
                    i6 = i6 + -1;
                    if (i4 >= i6) { block = 8; continue; }
                case 7:
                    i6 = 44;
                    ((api.java.lang.StringBuilder) o2).append$3(i6);
                case 8:
                    ((api.java.util.HashSet) o1).add(o5);
                case 9:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 10:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "list[";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(i4);
                    o1 = "] is null";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 11:
                    arg1 = new api.java.util.Locale[i3];
                    arg1 = ((api.java.util.List) o0).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Locale[].class);
                    ((api.androidx.core.os.LocaleListCompatWrapper) self).mList = arg1;
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.core.os.LocaleListCompatWrapper) self).mStringRepresentation = arg1;
                case 12:
                    return;
            }
        }
    }

    /** computeFirstMatch(Ljava/util/Collection;Z)Ljava/util/Locale; */
    public static Object computeFirstMatch(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.core.os.LocaleListCompatWrapper) self).computeFirstMatchIndex(arg1, arg2);
                    arg2 = -1;
                    if (iA1 != arg2) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    oA2 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
                    arg1 = ((Object[]) oA2)[iA1];
                case 3:
                    return arg1;
            }
        }
    }

    /** computeFirstMatchIndex(Ljava/util/Collection;Z)I */
    public static int computeFirstMatchIndex(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    return i3;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    return iA1;
                case 4:
                    i0 = 0x7fffffff;
                    if (arg2 == 0) { block = 9; continue; }
                case 5:
                    oA2 = api.androidx.core.os.LocaleListCompatWrapper.EN_LATN;
                    arg2 = ((api.androidx.core.os.LocaleListCompatWrapper) self).findFirstMatchIndex(oA2);
                    if (arg2 != 0) { block = 7; continue; }
                case 6:
                    return i3;
                case 7:
                    if (arg2 >= i0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg2 = i0;
                case 10:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = api.androidx.core.os.LocaleListCompat.forLanguageTagCompat(o1);
                    i1 = ((api.androidx.core.os.LocaleListCompatWrapper) self).findFirstMatchIndex(o1);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i3;
                case 14:
                    if (i1 >= arg2) { block = 11; continue; }
                case 15:
                    arg2 = i1;
                    block = 11; continue;
                case 16:
                    if (arg2 != i0) { block = 18; continue; }
                case 17:
                    return i3;
                case 18:
                    return arg2;
            }
        }
    }

    /** findFirstMatchIndex(Ljava/util/Locale;)I */
    public static int findFirstMatchIndex(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 5; continue; }
                case 2:
                    o1 = ((Object[]) o1)[i0];
                    i1 = api.androidx.core.os.LocaleListCompatWrapper.matchScore(arg1, o1);
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 0x7fffffff;
                    return iA1;
            }
        }
    }

    /** getLikelyScript(Ljava/util/Locale;)Ljava/lang/String; */
    public static Object getLikelyScript(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.os.LocaleListCompatWrapper$Api21Impl.getScript(arg1);
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = "";
                    return arg1;
            }
        }
    }

    /** isPseudoLocale(Ljava/util/Locale;)Z */
    public static int isPseudoLocale(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.os.LocaleListCompatWrapper.LOCALE_EN_XA;
                    i0 = ((api.java.util.Locale) o0).$equals(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.androidx.core.os.LocaleListCompatWrapper.LOCALE_AR_XB;
                    iA0 = ((api.java.util.Locale) o0).$equals(arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** matchScore(Ljava/util/Locale;Ljava/util/Locale;)I */
    public static int matchScore(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Locale) arg1).$equals(arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.java.util.Locale) arg1).getLanguage();
                    o2 = ((api.java.util.Locale) arg2).getLanguage();
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i0 = api.androidx.core.os.LocaleListCompatWrapper.isPseudoLocale(arg1);
                    if (i0 != 0) { block = 14; continue; }
                case 5:
                    i0 = api.androidx.core.os.LocaleListCompatWrapper.isPseudoLocale(arg2);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 14; continue;
                case 7:
                    o0 = api.androidx.core.os.LocaleListCompatWrapper.getLikelyScript(arg1);
                    i3 = ((api.java.lang.String) o0).isEmpty();
                    if (i3 == 0) { block = 13; continue; }
                case 8:
                    arg1 = ((api.java.util.Locale) arg1).getCountry();
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 12; continue; }
                case 9:
                    arg2 = ((api.java.util.Locale) arg2).getCountry();
                    iA0 = ((api.java.lang.String) arg1).$equals(arg2);
                    if (iA0 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = i2;
                case 12:
                    return i1;
                case 13:
                    arg1 = api.androidx.core.os.LocaleListCompatWrapper.getLikelyScript(arg2);
                    iA0 = ((api.java.lang.String) o0).$equals(arg1);
                    return iA0;
                case 14:
                    return i2;
            }
        }
    }

    /** toLanguageTag(Ljava/lang/StringBuilder;Ljava/util/Locale;)V */
    public static void toLanguageTag(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Locale) arg2).getLanguage();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.java.util.Locale) arg2).getCountry();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 45;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    arg2 = ((api.java.util.Locale) arg2).getCountry();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 3:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.androidx.core.os.LocaleListCompatWrapper ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.os.LocaleListCompatWrapper.class);
                    arg1 = ((api.androidx.core.os.LocaleListCompatWrapper) arg1).mList;
                    o1 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = i2;
                case 7:
                    o3 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i1 >= i4) { block = 11; continue; }
                case 8:
                    o3 = ((Object[]) o3)[i1];
                    o4 = ((Object[]) arg1)[i1];
                    i3 = ((api.java.util.Locale) o3).$equals(o4);
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = i1 + 1;
                    block = 7; continue;
                case 11:
                    return i0;
            }
        }
    }

    /** get(I)Ljava/util/Locale; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 >= i1) { block = 3; continue; }
                case 2:
                    oA1 = ((Object[]) o0)[arg1];
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return oA1;
            }
        }
    }

    /** getFirstMatch([Ljava/lang/String;)Ljava/util/Locale; */
    public static Object getFirstMatch(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = api.java.util.Arrays.asList(arg1);
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.core.os.LocaleListCompatWrapper) self).computeFirstMatch(arg1, i0);
        return arg1;
    }

    /** getLocaleList()Ljava/lang/Object; */
    public static Object getLocaleList(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    i2 = i2 * 31;
                    i4 = ((api.java.util.Locale) o4).$hashCode();
                    i2 = i2 + i4;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return i2;
            }
        }
    }

    /** indexOf(Ljava/util/Locale;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 5; continue; }
                case 2:
                    o1 = ((Object[]) o1)[i0];
                    i1 = ((api.java.util.Locale) o1).$equals(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** toLanguageTags()Ljava/lang/String; */
    public static Object toLanguageTags(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mStringRepresentation;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) o2)[i1];
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o2 = ((api.androidx.core.os.LocaleListCompatWrapper) self).mList;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i2 = i2 + -1;
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    i2 = 44;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
