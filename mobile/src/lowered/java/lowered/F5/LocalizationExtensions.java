package lowered.F5;

/** LocalizationExtensions.kt (F5.g) */
public final class LocalizationExtensions {

    /** a(LF5/f;Landroid/content/Context;LC3/n;)Ljava/util/Collection; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "LOG";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = "Request \'get all input languages\' received";
                    ((api.C3.Logger) arg3).info(arg1);
                    arg1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) arg1).$init();
                case 1:
                    try {
                        o0 = "input_method";
                        arg2 = ((api.android.content.Context) arg2).getSystemService(o0);
                        i0 = (arg2 instanceof api.android.view.inputmethod.InputMethodManager ? 1 : 0);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = bridge.Runtime.cast(arg2, api.android.view.inputmethod.InputMethodManager.class);
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA1 = 0;
                        arg2 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (arg2 != null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        arg1 = api.f7.q.m();
                        return arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.android.view.inputmethod.InputMethodManager) arg2).getEnabledInputMethodList();
                        o1 = "getEnabledInputMethodList(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                        o1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o1).$init();
                        o0 = ((api.java.lang.Iterable) o0).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        i2 = ((api.java.util.Iterator) o0).hasNext();
                        i3 = 1;
                        if (i2 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o2 = ((api.java.util.Iterator) o0).next();
                        o2 = bridge.Runtime.cast(o2, api.android.view.inputmethod.InputMethodInfo.class);
                        o2 = ((api.android.view.inputmethod.InputMethodManager) arg2).getEnabledInputMethodSubtypeList(o2, i3);
                        o3 = "getEnabledInputMethodSubtypeList(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                        api.f7.q.C(o1, o2);
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        arg2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) arg2).$init();
                        o0 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.android.view.inputmethod.InputMethodSubtype.class);
                        o4 = "keyboard";
                        o2 = ((api.android.view.inputmethod.InputMethodSubtype) o2).getMode();
                        i2 = api.kotlin.jvm.internal.Intrinsics.b(o4, o2);
                        if (i2 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        ((api.java.util.Collection) arg2).add(o1);
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        i0 = ((api.java.util.List) arg2).size();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Input subtypes size: ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(i0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.C3.Logger) arg3).debug(o0);
                        arg2 = ((api.java.lang.Iterable) arg2).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        i0 = ((api.java.util.Iterator) arg2).hasNext();
                        if (i0 == 0) { block = 20; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        o0 = ((api.java.util.Iterator) arg2).next();
                        o0 = bridge.Runtime.cast(o0, api.android.view.inputmethod.InputMethodSubtype.class);
                        o1 = ((api.android.view.inputmethod.InputMethodSubtype) o0).getLanguageTag();
                        o2 = "getLanguageTag(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                        o0 = ((api.android.view.inputmethod.InputMethodSubtype) o0).getMode();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o4 = "Input subtype: mode=";
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o0 = ", locale=";
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o0 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) arg3).debug(o0);
                        o0 = api.java.util.Locale.$allocate();
                        ((api.java.util.Locale) o0).$init(o1);
                        o0 = api.F5.LocalizationExtensions.c(o0);
                        i1 = api.N8.o.y(o0);
                        i1 = i1 ^ i3;
                        if (i1 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        ((api.java.util.HashSet) arg1).add(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    block = 15; continue;
                case 19:
                    o0 = "The error occurred while getting input languages";
                    ((api.C3.Logger) arg3).error(o0, arg2);
                case 20:
                    arg2 = api.java.util.Locale.getDefault();
                    arg3 = "getDefault(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
                    arg2 = api.F5.LocalizationExtensions.c(arg2);
                    ((api.java.util.HashSet) arg1).add(arg2);
                    return arg1;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object getAsianLocales() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o5 = "zh";
        o6 = "ja";
        o0 = "ko-KO";
        o1 = "ko";
        o2 = "zh-rCN";
        o3 = "zh-rTW";
        o4 = "zh-rHK";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6};
        o0 = api.f7.q.p(o0);
        return o0;
    }

    /** c(Ljava/util/Locale;)Ljava/lang/String; */
    public static Object c(Object locale) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.java.util.Locale) locale).getLanguage();
        o1 = "getLanguage(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        i1 = 45;
        i2 = 0;
        o2 = null;
        i3 = 2;
        o0 = api.N8.o.X0(o0, i1, o2, i3, o2);
        i1 = 95;
        o0 = api.N8.o.X0(o0, i1, o2, i3, o2);
        locale = ((api.java.lang.String) o0).toLowerCase(locale);
        o0 = "toLowerCase(...)";
        api.kotlin.jvm.internal.Intrinsics.f(locale, o0);
        return locale;
    }

    /** d(LF5/f;Ljava/lang/String;)Z */
    public static int d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "languageCode";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        iA0 = 2;
        i0 = 0;
        o0 = null;
        o1 = "zh";
        i2 = 0;
        o2 = null;
        iA0 = api.N8.o.P(arg2, o1, i2, iA0, o0);
        return iA0;
    }
}
