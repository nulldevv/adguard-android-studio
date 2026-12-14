package lowered.com.adguard.android.service;

/** com.adguard.android.service.SamsungPayService$b */
public final class SamsungPayService$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.SamsungPayService.class;
        o0 = api.kotlin.jvm.internal.H.b(o0);
        ((api.d4.a) self).$init(o0);
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.service.SamsungPayService$b) self).$init();
        return;
    }

    /** l(Lcom/adguard/android/service/SamsungPayService$b;Landroid/content/Context;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.SamsungPayService$b) arg1).p(arg2);
        return;
    }

    /** m(Lcom/adguard/android/service/SamsungPayService$b;)Ljava/lang/String; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.d4.a) arg1).a();
        return arg1;
    }

    /** n(Lcom/adguard/android/service/SamsungPayService$b;)LC3/a; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.d4.a) arg1).d();
        return arg1;
    }

    /** o(Lcom/adguard/android/service/SamsungPayService$b;Landroid/content/Context;Ljava/lang/String;J)Z */
    public static int o(Object arg1, Object arg2, Object arg3, long arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.service.SamsungPayService$b) arg1).r(arg2, arg3, arg4);
        return iA0;
    }

    /** p(Landroid/content/Context;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.app.AlarmManager.class;
                    o0 = api.androidx.core.content.ContextCompat.getSystemService(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.AlarmManager.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d4.a) self).d();
                    o0 = "Cannot get AlarmManager";
                    ((api.C3.a) arg1).warn(o0);
                    return;
                case 2:
                    o1 = "Check Samsung Pay foreground state";
                    o1 = ((api.com.adguard.android.service.SamsungPayService$b) self).q(arg1, o1);
                    ((api.android.app.AlarmManager) o0).cancel$2(o1);
                    o1 = ((api.d4.a) self).a();
                    arg1 = ((api.com.adguard.android.service.SamsungPayService$b) self).q(arg1, o1);
                    ((api.android.app.AlarmManager) o0).cancel$2(arg1);
                    return;
            }
        }
    }

    /** q(Landroid/content/Context;Ljava/lang/String;)Landroid/app/PendingIntent; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.com.adguard.android.service.SamsungPayService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg2 = ((api.android.content.Intent) o0).setAction(arg2);
        i0 = 0;
        o0 = null;
        i1 = api.x3.t.a(i0);
        arg1 = api.android.app.PendingIntent.getService(arg1, i0, arg2, i1);
        arg2 = "getService(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** r(Landroid/content/Context;Ljava/lang/String;J)Z */
    public static int r(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d4.a) self).d();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'set alarm about \'Samsung Pay is working\' received, action=[";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o2 = "] interval=[";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    o2 = "]";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) o0).debug(o1);
                    o0 = api.android.app.AlarmManager.class;
                    o0 = api.androidx.core.content.ContextCompat.getSystemService(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.AlarmManager.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.android.service.SamsungPayService.m;
                    arg1 = ((api.d4.a) arg1).d();
                    arg2 = "Cannot get AlarmManager";
                    ((api.C3.a) arg1).warn(arg2);
                    return i1;
                case 2:
                    arg1 = ((api.com.adguard.android.service.SamsungPayService$b) self).q(arg1, arg2);
                    l2 = api.java.lang.System.currentTimeMillis();
                    l2 = l2 + arg3;
                    ((api.android.app.AlarmManager) o0).setExactAndAllowWhileIdle(i1, l2, arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }
}
