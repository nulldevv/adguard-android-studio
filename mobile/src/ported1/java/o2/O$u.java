package o2;

/** LowLevelSettingActions.kt */
public final class O$u extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final boolean i;
    public final kotlin.jvm.functions.Function1 j;
    public final t7.a k;
    public final String l;
    public final android.app.Activity m;

    public O$u(boolean flag, boolean flag2, kotlin.jvm.functions.Function1 function1, t7.a item, String text, android.app.Activity activity) {
        super(1);
        this.e = flag;
        this.i = flag2;
        this.j = function1;
        this.k = item;
        this.l = text;
        this.m = activity;
    }

    public static void a(kotlin.jvm.functions.Function1 function1, kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, int value, t7.a item4, int value2, int value3, y4.p item5) {
        o2.O$u.c(function1, item, item2, item3, value, item4, value2, value3, item5);
    }

    public static final void c(kotlin.jvm.functions.Function1 function1, kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, int value, t7.a item4, int value2, int value3, y4.p item5) {
        kotlin.jvm.internal.p.g((Object) function1, "$readPermissions");
        kotlin.jvm.internal.p.g((Object) item, "$hasUsageStatsPermission");
        kotlin.jvm.internal.p.g((Object) item2, "$hasScheduleExactAlarmsPermission");
        kotlin.jvm.internal.p.g((Object) item3, "$started");
        kotlin.jvm.internal.p.g((Object) item4, "$enableDetection");
        kotlin.jvm.internal.p.g((Object) item5, "it");
        o2.O$u$a item6 = new o2.O$u$a(item, item2, item3, item5, value, item4, value2, value3);
        function1.invoke((Object) item6);
    }

    public final void b(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        int value3 = item.e();
        int value4 = item.e();
        int value5 = item.e();
        kotlin.jvm.internal.D item2 = new kotlin.jvm.internal.D();
        kotlin.jvm.internal.D item3 = new kotlin.jvm.internal.D();
        boolean flag = this.e;
        item3.e = flag;
        kotlin.jvm.internal.D item4 = new kotlin.jvm.internal.D();
        boolean flag2 = this.i;
        item4.e = flag2;
        kotlin.jvm.functions.Function1 function1 = this.j;
        t7.a item5 = this.k;
        o2.S item6 = new o2.S(function1, item3, item4, item2, value, item5, value3, value2);
        item.i((y4.d$f) item6);
        String text = this.l;
        o2.O$u$b item7 = new o2.O$u$b(text, item3, item4, item2, value3, value2);
        item.a(value, "Give us permission to detect Samsung Pay", (kotlin.jvm.functions.Function1) item7);
        android.app.Activity activity = this.m;
        o2.O$u$c item8 = new o2.O$u$c(activity, value4);
        item.a(value2, "Allow AdGuard access to app usage stats", (kotlin.jvm.functions.Function1) item8);
        android.app.Activity activity2 = this.m;
        o2.O$u$d item9 = new o2.O$u$d(activity2, value5);
        item.a(value3, "Allow AdGuard access to set alarms and reminders", (kotlin.jvm.functions.Function1) item9);
        o2.O$u$e item10 = o2.O$u$e.e;
        item.a(value4, "Failed to access app usage settings", (kotlin.jvm.functions.Function1) item10);
        o2.O$u$f item11 = o2.O$u$f.e;
        item.a(value5, "Failed to access schedule exact alarms settings", (kotlin.jvm.functions.Function1) item11);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
