package lowered.androidx.core.app;

/** AppLocalesStorageHelper.java (androidx.core.app.AppLocalesStorageHelper) */
public final class AppLocalesStorageHelper {
    public static final String APPLICATION_LOCALES_RECORD_FILE = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
    public static final boolean DEBUG = false;
    public static final String LOCALE_RECORD_ATTRIBUTE_TAG = "application_locales";
    public static final String LOCALE_RECORD_FILE_TAG = "locales";
    public static final String TAG = "AppLocalesStorageHelper";
    /** Ljava/lang/Object; */
    public static Object sAppLocaleStorageSync;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.app.AppLocalesStorageHelper.sAppLocaleStorageSync = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** persistLocales(Landroid/content/Context;Ljava/lang/String;)V */
    public static void persistLocales(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.AppLocalesStorageHelper.sAppLocaleStorageSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = "";
                        i1 = ((api.java.lang.String) arg2).$equals(o1);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
                        ((api.android.content.Context) arg1).deleteFile(arg2);
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 23; continue;
                case 5:
                    try {
                        o1 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
                        i2 = 0;
                        o2 = null;
                        arg1 = ((api.android.content.Context) arg1).openFileOutput(o1, i2);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o1 = api.android.util.Xml.newSerializer();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    i2 = 0;
                    o2 = null;
                case 8:
                    try {
                        ((api.org.xmlpull.v1.XmlSerializer) o1).setOutput(arg1, o2);
                        o3 = "UTF-8";
                        o4 = api.java.lang.Boolean.TRUE;
                        ((api.org.xmlpull.v1.XmlSerializer) o1).startDocument(o3, o4);
                        o3 = "locales";
                        ((api.org.xmlpull.v1.XmlSerializer) o1).startTag(o2, o3);
                        o3 = "application_locales";
                        ((api.org.xmlpull.v1.XmlSerializer) o1).attribute(o2, o3, arg2);
                        arg2 = "locales";
                        ((api.org.xmlpull.v1.XmlSerializer) o1).endTag(o2, arg2);
                        ((api.org.xmlpull.v1.XmlSerializer) o1).endDocument();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    if (arg1 == null) { block = 17; continue; }
                case 10:
                    try {
                        ((api.java.io.FileOutputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    block = 17; continue;
                case 12:
                    arg2 = caughtError;
                    block = 19; continue;
                case 13:
                    arg2 = caughtError;
                case 14:
                    try {
                        o1 = "AppLocalesStorageHelper";
                        o2 = "Storing App Locales : Failed to persist app-locales in storage ";
                        api.io.sentry.android.core.SentryLogcatAdapter.g(o1, o2, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    block = 10; continue;
                case 17:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 18:
                    return;
                case 19:
                    if (arg1 == null) { block = 21; continue; }
                case 20:
                    try {
                        ((api.java.io.FileOutputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 21:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 22:
                    try {
                        arg1 = "AppLocalesStorageHelper";
                        arg2 = "Storing App Locales : FileNotFoundException: Cannot open file %s for writing ";
                        o1 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                        arg2 = api.java.lang.String.format(arg2, o1);
                        api.io.sentry.android.core.SentryLogcatAdapter.f(arg1, arg2);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 23:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 24:
                    throw (Throwable) arg1;
            }
        }
    }

    /** readLocales(Landroid/content/Context;)Ljava/lang/String; */
    public static Object readLocales(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.AppLocalesStorageHelper.sAppLocaleStorageSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = "";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 2:
                    try {
                        o2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
                        o2 = ((api.android.content.Context) arg1).openFileInput(o2);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 3:
                    try {
                        o3 = api.android.util.Xml.newPullParser();
                        o4 = "UTF-8";
                        ((api.org.xmlpull.v1.XmlPullParser) o3).setInput(o2, o4);
                        i4 = ((api.org.xmlpull.v1.XmlPullParser) o3).getDepth();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i5 = ((api.org.xmlpull.v1.XmlPullParser) o3).next();
                        i6 = 1;
                        if (i5 == i6) { block = 14; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i6 = 3;
                        if (i5 != i6) { block = 9; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i7 = ((api.org.xmlpull.v1.XmlPullParser) o3).getDepth();
                        if (i7 <= i4) { block = 14; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        block = 9; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 26; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        if (i5 == i6) { block = 4; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i6 = 4;
                        if (i5 != i6) { block = 12; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        block = 4; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o5 = ((api.org.xmlpull.v1.XmlPullParser) o3).getName();
                        o6 = "locales";
                        i5 = ((api.java.lang.String) o5).$equals(o6);
                        if (i5 == 0) { block = 4; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        o4 = "application_locales";
                        i5 = 0;
                        o5 = null;
                        o1 = ((api.org.xmlpull.v1.XmlPullParser) o3).getAttributeValue(o5, o4);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    if (o2 == null) { block = 21; continue; }
                case 15:
                    try {
                        ((api.java.io.FileInputStream) o2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    block = 21; continue;
                case 17:
                    arg1 = caughtError;
                    block = 30; continue;
                case 18:
                    try {
                        o3 = "AppLocalesStorageHelper";
                        o4 = "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
                        api.io.sentry.android.core.SentryLogcatAdapter.f(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    block = 15; continue;
                case 21:
                    try {
                        i2 = ((api.java.lang.String) o1).isEmpty();
                        if (i2 != 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 22:
                    try {
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 23:
                    try {
                        o2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
                        ((api.android.content.Context) arg1).deleteFile(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 24:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 25:
                    return o1;
                case 26:
                    if (o2 == null) { block = 28; continue; }
                case 27:
                    try {
                        ((api.java.io.FileInputStream) o2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 28:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 29:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 30:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 31:
                    throw (Throwable) arg1;
            }
        }
    }
}
