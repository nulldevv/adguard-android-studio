package lowered.p;

/** BatteryManager.kt (p.a$h) */
public final class BatteryManager$h {
    /** Ljava/util/Date; */
    public Object e;
    /** Lp/a; */
    public Object i;
    /** Ljava/util/Date; */
    public Object j;

    /** <init>(Ljava/util/Date;Lp/a;Ljava/util/Date;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.p.BatteryManager$h) self).e = arg1;
        ((api.p.BatteryManager$h) self).i = arg2;
        ((api.p.BatteryManager$h) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.p.BatteryManager$h) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o0).$init();
                    o7 = api.java.util.Calendar.getInstance();
                    o1 = ((api.p.BatteryManager$h) self).j;
                    ((api.java.util.Calendar) o7).setTime(o1);
                    i1 = 11;
                    i5 = ((api.java.util.Calendar) o7).get(i1);
                    i8 = 1;
                    i2 = ((api.java.util.Calendar) o7).get(i8);
                    i1 = 2;
                    i3 = ((api.java.util.Calendar) o7).get(i1);
                    i1 = 5;
                    i4 = ((api.java.util.Calendar) o7).get(i1);
                    i6 = 0;
                    o6 = null;
                    o1 = o7;
                    ((api.java.util.Calendar) o1).set(i2, i3, i4, i5, i6);
                case 1:
                    o1 = ((api.java.util.Calendar) o7).getTime();
                    o2 = ((api.p.BatteryManager$h) self).e;
                    i1 = ((api.java.util.Date) o1).before(o2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.java.util.Calendar.getInstance();
                    o2 = ((api.java.util.Calendar) o7).getTime();
                    ((api.java.util.Calendar) o1).setTime(o2);
                    i2 = 10;
                    ((api.java.util.Calendar) o1).add(i2, i8);
                    o2 = ((api.p.BatteryManager$h) self).i;
                    o3 = ((api.java.util.Calendar) o7).getTime();
                    o4 = "getTime(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o5 = ((api.java.util.Calendar) o1).getTime();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
                    o2 = api.p.BatteryManager.b(o2, o3, o5);
                    o3 = ((api.java.util.Calendar) o7).getTime();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    ((api.java.util.Map) o0).put(o3, o2);
                    o1 = ((api.java.util.Calendar) o1).getTime();
                    ((api.java.util.Calendar) o7).setTime(o1);
                    block = 1; continue;
                case 3:
                    o1 = ((api.p.BatteryManager$h) self).i;
                    o2 = ((api.p.BatteryManager$h) self).j;
                    o3 = ((api.p.BatteryManager$h) self).e;
                    o1 = api.p.BatteryManager.b(o1, o2, o3);
                    o2 = ((api.p.BatteryManager$h) self).i;
                    o2 = api.p.BatteryManager.c(o2);
                    o3 = api.p.BatteryManager$c.$allocate();
                    ((api.p.BatteryManager$c) o3).$init(o0, o1);
                    o0 = api.p.BatteryManager$c.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.m3.Bus$e) o2).a(o0, o3);
                    return;
            }
        }
    }
}
