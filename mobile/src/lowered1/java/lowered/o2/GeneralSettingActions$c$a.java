package lowered.o2;

/** GeneralSettingActions.kt (o2.v$c$a) */
public final class GeneralSettingActions$c$a {
    /** Lcom/adguard/android/storage/Theme; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;

    /** <init>(Lcom/adguard/android/storage/Theme;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.o2.GeneralSettingActions$c$a) self).e = arg1;
        ((api.o2.GeneralSettingActions$c$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.o2.GeneralSettingActions$c$a.c(arg1, arg2, arg3);
        return iA0;
    }

    /** c(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA0 = ((api.java.lang.Number) arg1).intValue();
        return iA0;
    }

    /** b(LD4/q;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$recycler";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.com.adguard.android.storage.Theme.getEntries();
                    o0 = api.f7.q.Z0(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.storage.Theme.class);
                    o4 = api.com.adguard.android.storage.Theme.SystemDynamic;
                    if (o3 != o4) { block = 4; continue; }
                case 3:
                    i3 = api.com.google.android.material.color.DynamicColors.isDynamicColorAvailable();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 5:
                    o0 = api.o2.GeneralSettingActions$c$a$a.e;
                    o2 = api.o2.y.$allocate();
                    ((api.o2.y) o2).$init(o0);
                    o0 = api.f7.q.S0(o1, o2);
                    ((api.D4.Recycler$q) arg1).setValues(o0);
                    o0 = ((api.o2.GeneralSettingActions$c$a) self).e;
                    ((api.D4.Recycler$q) arg1).setSelected(o0);
                    o0 = api.o2.GeneralSettingActions$c$a$b.e;
                    ((api.D4.Recycler$q) arg1).c(o0);
                    o0 = api.o2.GeneralSettingActions$c$a$c.$allocate();
                    o1 = ((api.o2.GeneralSettingActions$c$a) self).i;
                    ((api.o2.GeneralSettingActions$c$a$c) o0).$init(o1);
                    ((api.D4.Recycler$q) arg1).d(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.Recycler$q.class);
        ((api.o2.GeneralSettingActions$c$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
