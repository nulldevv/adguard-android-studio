package lowered.androidx.core.text;

/** ICUCompat.java (androidx.core.text.ICUCompat) */
public final class ICUCompat {
    public static final String TAG = "ICUCompat";
    /** Ljava/lang/reflect/Method; */
    public static Object sAddLikelySubtagsMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sGetScriptMethod;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addLikelySubtagsBelowApi21(Ljava/util/Locale;)Ljava/lang/String; */
    public static Object addLikelySubtagsBelowApi21(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ICUCompat";
                    arg1 = ((api.java.util.Locale) arg1).$toString();
                case 1:
                    try {
                        o1 = api.androidx.core.text.ICUCompat.sAddLikelySubtagsMethod;
                        if (o1 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        i3 = 0;
                        o3 = null;
                        o1 = ((api.java.lang.reflect.Method) o1).invoke(o3, o2);
                        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o1;
                case 4:
                    o1 = caughtError;
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    block = 7; continue;
                case 6:
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o0, o1);
                    block = 8; continue;
                case 7:
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o0, o1);
                case 8:
                    return arg1;
            }
        }
    }

    /** getScriptBelowApi21(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getScriptBelowApi21(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ICUCompat";
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = api.androidx.core.text.ICUCompat.sGetScriptMethod;
                        if (o2 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        arg1 = ((api.java.lang.reflect.Method) o2).invoke(o1, arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o0, arg1);
                    block = 8; continue;
                case 7:
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o0, arg1);
                case 8:
                    return o1;
            }
        }
    }

    /** maximizeAndGetScript(Ljava/util/Locale;)Ljava/lang/String; */
    public static Object maximizeAndGetScript(Object arg1) throws Throwable {
        arg1 = api.androidx.core.text.ICUCompat$Api24Impl.forLocale(arg1);
        arg1 = api.androidx.core.text.ICUCompat$Api24Impl.addLikelySubtags(arg1);
        arg1 = api.androidx.core.text.ICUCompat$Api24Impl.getScript(arg1);
        return arg1;
    }
}
