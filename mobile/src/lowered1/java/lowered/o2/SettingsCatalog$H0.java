package lowered.o2;

/** SettingsCatalog.kt (o2.H0) */
public final class SettingsCatalog$H0 {

    /** a(Lo2/y0;Lo2/l;)Lo2/s0; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "store";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.o2.CatalogStore) arg2).a();
                    o1 = ((api.o2.SettingDescriptor) arg1).getKey();
                    o0 = ((api.o2.CatalogChoices) o0).c(o1);
                    o1 = ((api.o2.SettingDescriptor) arg1).getBehavior();
                    i2 = (o1 instanceof api.o2.SettingBehavior$b ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.o2.SettingBehavior$b.class);
                    o1 = ((api.o2.SettingBehavior$b) o1).b();
                    block = 10; continue;
                case 2:
                    i2 = (o1 instanceof api.o2.SettingBehavior$e ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.o2.SettingBehavior$e.class);
                    o1 = ((api.o2.SettingBehavior$e) o1).b();
                    block = 10; continue;
                case 4:
                    i2 = (o1 instanceof api.o2.SettingBehavior$g ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.o2.SettingBehavior$g.class);
                    o1 = ((api.o2.SettingBehavior$g) o1).a();
                    block = 10; continue;
                case 6:
                    i2 = (o1 instanceof api.o2.SettingBehavior$a ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o1 = o3;
                    block = 10; continue;
                case 8:
                    i1 = (o1 instanceof api.o2.SettingBehavior$d ? 1 : 0);
                    if (i1 == 0) { block = 37; continue; }
                case 9:
                    block = 7; continue;
                case 10:
                    if (o1 == null) { block = 13; continue; }
                case 11:
                    o1 = ((api.o2.SettingBehavior$f) o1).b();
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    block = 14; continue;
                case 13:
                    o1 = o3;
                case 14:
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    o5 = o1;
                    block = 17; continue;
                case 16:
                    o5 = o0;
                case 17:
                    o0 = api.o2.RowSnapshot.$allocate();
                    o1 = ((api.o2.SettingDescriptor) arg1).getDynamic();
                    if (o1 == null) { block = 20; continue; }
                case 18:
                    o1 = ((api.o2.RowDynamic) o1).getSummary();
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.o2.SettingText.class);
                    o6 = o1;
                    block = 21; continue;
                case 20:
                    o6 = o3;
                case 21:
                    o1 = ((api.o2.SettingDescriptor) arg1).getDynamic();
                    if (o1 == null) { block = 24; continue; }
                case 22:
                    o1 = ((api.o2.RowDynamic) o1).getNote();
                    if (o1 == null) { block = 24; continue; }
                case 23:
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.o2.SettingText.class);
                    o7 = o1;
                    block = 25; continue;
                case 24:
                    o7 = o3;
                case 25:
                    o1 = ((api.o2.SettingDescriptor) arg1).getDynamic();
                    if (o1 == null) { block = 28; continue; }
                case 26:
                    o1 = ((api.o2.RowDynamic) o1).getColorStrategy();
                    if (o1 == null) { block = 28; continue; }
                case 27:
                    o2 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o5, o2);
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = bridge.Runtime.cast(o1, api.X4.ColorStrategy.class);
                    o8 = o1;
                    block = 29; continue;
                case 28:
                    o8 = o3;
                case 29:
                    o1 = ((api.o2.SettingDescriptor) arg1).getDynamic();
                    if (o1 == null) { block = 32; continue; }
                case 30:
                    o1 = ((api.o2.RowDynamic) o1).getSnack();
                    if (o1 == null) { block = 32; continue; }
                case 31:
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.o2.RowSnack.class);
                    o9 = o1;
                    block = 33; continue;
                case 32:
                    o9 = o3;
                case 33:
                    o1 = ((api.o2.SettingDescriptor) arg1).getDynamic();
                    if (o1 == null) { block = 36; continue; }
                case 34:
                    o1 = ((api.o2.RowDynamic) o1).getCustomContent();
                    if (o1 == null) { block = 36; continue; }
                case 35:
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.o2.RowCustomContent.class);
                case 36:
                    o10 = o3;
                    arg2 = ((api.o2.CatalogStore) arg2).b();
                    arg1 = ((api.o2.SettingDescriptor) arg1).getKey();
                    l11 = ((api.o2.CatalogGenerations) arg2).d(arg1);
                    o4 = o0;
                    ((api.o2.RowSnapshot) o4).$init(o5, o6, o7, o8, o9, o10, l11);
                    return o0;
                case 37:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
