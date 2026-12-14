package lowered.androidx.core.os;

/** androidx.core.os.LocaleListCompat$Api21Impl */
public final class LocaleListCompat$Api21Impl {
    /** [Ljava/util/Locale; */
    public static Object[] PSEUDO_LOCALE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.java.util.Locale.$allocate();
        o1 = "en";
        o2 = "XA";
        ((api.java.util.Locale) o0).$init(o1, o2);
        o1 = api.java.util.Locale.$allocate();
        o2 = "ar";
        o3 = "XB";
        ((api.java.util.Locale) o1).$init(o2, o3);
        o0 = new api.java.util.Locale[] {(api.java.util.Locale) o0, (api.java.util.Locale) o1};
        api.androidx.core.os.LocaleListCompat$Api21Impl.PSEUDO_LOCALE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; */
    public static Object forLanguageTag(Object arg1) throws Throwable {
        arg1 = api.java.util.Locale.forLanguageTag(arg1);
        return arg1;
    }

    /** isPseudoLocale(Ljava/util/Locale;)Z */
    public static int isPseudoLocale(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.os.LocaleListCompat$Api21Impl.PSEUDO_LOCALE;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    i4 = ((api.java.util.Locale) o4).$equals(arg1);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** matchesLanguageAndScript(Ljava/util/Locale;Ljava/util/Locale;)Z */
    public static int matchesLanguageAndScript(Object arg1, Object arg2) throws Throwable {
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
                    i0 = api.androidx.core.os.LocaleListCompat$Api21Impl.isPseudoLocale(arg1);
                    if (i0 != 0) { block = 14; continue; }
                case 5:
                    i0 = api.androidx.core.os.LocaleListCompat$Api21Impl.isPseudoLocale(arg2);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 14; continue;
                case 7:
                    o0 = api.androidx.core.text.ICUCompat.maximizeAndGetScript(arg1);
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
                    arg1 = api.androidx.core.text.ICUCompat.maximizeAndGetScript(arg2);
                    iA0 = ((api.java.lang.String) o0).$equals(arg1);
                    return iA0;
                case 14:
                    return i2;
            }
        }
    }
}
