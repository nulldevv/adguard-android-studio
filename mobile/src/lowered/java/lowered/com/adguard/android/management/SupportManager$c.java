package lowered.com.adguard.android.management;

/** SupportManager.kt (com.adguard.android.management.SupportManager$c) */
public final class SupportManager$c {
    /** Lcom/adguard/android/management/SupportManager; */
    public Object e;
    public boolean i;
    /** Ljava/util/Set; */
    public Object j;
    public String k;
    /** Lcom/adguard/android/management/SupportManager$FeedbackType; */
    public Object l;
    public String m;

    /** <init>(Lcom/adguard/android/management/SupportManager;ZLjava/util/Set;Ljava/lang/String;Lcom/adguard/android/management/SupportManager$FeedbackType;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.management.SupportManager$c) self).e = arg1;
        ((api.com.adguard.android.management.SupportManager$c) self).i = arg2;
        ((api.com.adguard.android.management.SupportManager$c) self).j = arg3;
        ((api.com.adguard.android.management.SupportManager$c) self).k = arg4;
        ((api.com.adguard.android.management.SupportManager$c) self).l = arg5;
        ((api.com.adguard.android.management.SupportManager$c) self).m = arg6;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.management.SupportManager$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.SupportManager$c) self).e;
                    o0 = api.com.adguard.android.management.SupportManager.g(o0);
                    o1 = ((api.com.adguard.android.management.SupportManager$c) self).e;
                    o1 = ((api.com.adguard.android.management.SupportManager) o1).getContext();
                    i2 = ((api.com.adguard.android.management.SupportManager$c) self).i;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = "logs_and_settings";
                    block = 3; continue;
                case 2:
                    o2 = "settings";
                case 3:
                    o3 = ((api.com.adguard.android.management.SupportManager$c) self).j;
                    o0 = ((api.q0.LogDataManager) o0).i(o1, o2, o3);
                case 4:
                    try {
                        o1 = api.com.adguard.android.management.SupportManager.d();
                        o2 = "Sending support message";
                        ((api.C3.Logger) o1).info(o2);
                        o1 = ((api.com.adguard.android.management.SupportManager$c) self).e;
                        o1 = api.com.adguard.android.management.SupportManager.c(o1);
                        o2 = ((api.com.adguard.android.management.SupportManager$c) self).e;
                        o2 = api.com.adguard.android.management.SupportManager.e(o2);
                        o2 = ((api.D1.Links) o2).k();
                        o3 = api.com.adguard.android.management.SupportManager$c$a.$allocate();
                        o5 = ((api.com.adguard.android.management.SupportManager$c) self).e;
                        o6 = ((api.com.adguard.android.management.SupportManager$c) self).k;
                        o7 = ((api.com.adguard.android.management.SupportManager$c) self).l;
                        o8 = ((api.com.adguard.android.management.SupportManager$c) self).m;
                        o4 = o3;
                        o9 = o0;
                        ((api.com.adguard.android.management.SupportManager$c$a) o4).$init(o5, o6, o7, o8, o9);
                        o1 = ((api.Q3.HttpClient) o1).b(o2, o3);
                        o2 = ((api.com.adguard.android.management.SupportManager$c) self).l;
                        o3 = ((api.com.adguard.android.management.SupportManager$c) self).e;
                        o4 = api.com.adguard.android.management.SupportManager$c$b.a;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        i2 = ((int[]) o4)[i2];
                        i4 = 1;
                        i5 = 0;
                        o5 = null;
                        if (i2 == i4) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i4 = 2;
                        if (i2 == i4) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        ((api.com.adguard.android.management.SupportManager) o3).setBugReport(o5);
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o1 = caughtError;
                        block = 23; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o1 = caughtError;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        ((api.com.adguard.android.management.SupportManager) o3).setFeatureRequest(o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o2 = api.com.adguard.android.management.SupportManager.d();
                        i4 = ((api.Q3.HttpResponse) o1).c();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "Response code of sending support message is: ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(i4);
                        o4 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.C3.Logger) o2).debug(o4);
                        i1 = ((api.Q3.HttpResponse) o1).c();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    i2 = 200;
                    o4 = api.com.adguard.android.management.SupportManager$b.class;
                    if (i1 == i2) { block = 16; continue; }
                case 13:
                    i2 = 413;
                    if (i1 == i2) { block = 15; continue; }
                case 14:
                    try {
                        o1 = api.com.adguard.android.management.SupportManager.a(o3);
                        o2 = api.kotlin.jvm.internal.Reflection.b(o4);
                        o3 = api.com.adguard.android.management.SupportManager$b$b.a;
                        ((api.m3.Bus$e) o1).a(o2, o3);
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        o1 = api.com.adguard.android.management.SupportManager.a(o3);
                        o2 = api.kotlin.jvm.internal.Reflection.b(o4);
                        o3 = api.com.adguard.android.management.SupportManager$b$a.a;
                        ((api.m3.Bus$e) o1).a(o2, o3);
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        o1 = api.com.adguard.android.management.SupportManager.a(o3);
                        o2 = api.kotlin.jvm.internal.Reflection.b(o4);
                        o3 = api.com.adguard.android.management.SupportManager$b$c.a;
                        ((api.m3.Bus$e) o1).a(o2, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    if (o0 == null) { block = 22; continue; }
                case 18:
                    ((api.java.io.File) o0).delete();
                    block = 22; continue;
                case 19:
                    try {
                        o2 = api.com.adguard.android.management.SupportManager.d();
                        o3 = "Error requesting login";
                        ((api.C3.Logger) o2).error(o3, o1);
                        o1 = ((api.com.adguard.android.management.SupportManager$c) self).e;
                        o1 = api.com.adguard.android.management.SupportManager.a(o1);
                        o2 = api.com.adguard.android.management.SupportManager$b$b.a;
                        o3 = api.com.adguard.android.management.SupportManager$b$b.class;
                        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                        ((api.m3.Bus$e) o1).a(o3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    block = 18; continue;
                case 22:
                    return;
                case 23:
                    if (o0 == null) { block = 25; continue; }
                case 24:
                    ((api.java.io.File) o0).delete();
                case 25:
                    throw (Throwable) o1;
            }
        }
    }
}
