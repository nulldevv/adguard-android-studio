package lowered.o2;

/** EntityAdapter.kt (o2.q) */
public final class EntityAdapter {

    /** a(Lo2/y0;Lo2/z0;Lo2/s0;)LN4/S; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "host";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "snapshot";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.o2.SettingDescriptor) arg1).getBehavior();
                    i1 = (o0 instanceof api.o2.SettingBehavior$d ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.o2.GenericRows$F.$allocate();
                    o0 = bridge.Runtime.cast(o0, api.o2.SettingBehavior$d.class);
                    o0 = ((api.o2.SettingBehavior$d) o0).a();
                    ((api.o2.GenericRows$F) o1).$init(arg1, arg2, o0, arg3);
                    block = 10; continue;
                case 2:
                    i1 = (o0 instanceof api.o2.SettingBehavior$g ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.o2.GenericRows$J.$allocate();
                    o0 = bridge.Runtime.cast(o0, api.o2.SettingBehavior$g.class);
                    o5 = ((api.o2.SettingBehavior$g) o0).a();
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = o1;
                    o3 = arg1;
                    o4 = arg2;
                    o6 = arg3;
                    ((api.o2.GenericRows$J) o2).$init(o3, o4, o5, o6, o7, i8, o9);
                    block = 10; continue;
                case 4:
                    i1 = (o0 instanceof api.o2.SettingBehavior$e ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.o2.GenericRows$H.$allocate();
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.o2.SettingBehavior$e.class);
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = o1;
                    o3 = arg1;
                    o4 = arg2;
                    o6 = arg3;
                    ((api.o2.GenericRows$H) o2).$init(o3, o4, o5, o6, o7, i8, o9);
                    block = 10; continue;
                case 6:
                    i1 = (o0 instanceof api.o2.SettingBehavior$a ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.o2.GenericRows$B.$allocate();
                    o0 = bridge.Runtime.cast(o0, api.o2.SettingBehavior$a.class);
                    o0 = ((api.o2.SettingBehavior$a) o0).a();
                    ((api.o2.GenericRows$B) o1).$init(arg1, arg2, o0, arg3);
                    block = 10; continue;
                case 8:
                    i1 = (o0 instanceof api.o2.SettingBehavior$b ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 9:
                    o1 = api.o2.GenericRows$D.$allocate();
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.o2.SettingBehavior$b.class);
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = o1;
                    o3 = arg1;
                    o4 = arg2;
                    o6 = arg3;
                    ((api.o2.GenericRows$D) o2).$init(o3, o4, o5, o6, o7, i8, o9);
                case 10:
                    arg2 = ((api.o2.SettingHost) arg2).h();
                    arg3 = ((api.o2.SettingDescriptor) arg1).getKey();
                    arg3 = ((api.java.util.Map) arg2).get(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerEntities$S.class);
                    if (arg3 == null) { block = 14; continue; }
                case 11:
                    o0 = ((api.java.lang.Object) arg3).$getClass();
                    o2 = ((api.java.lang.Object) o1).$getClass();
                    if (o0 != o2) { block = 14; continue; }
                case 12:
                    i0 = api.o2.EntityAdapter.b(arg3, o1);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    return arg3;
                case 14:
                    arg1 = ((api.o2.SettingDescriptor) arg1).getKey();
                    ((api.java.util.Map) arg2).put(arg1, o1);
                    return o1;
                case 15:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LN4/S;LN4/S;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.o2.SettingRow ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.SettingRow.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i2 = (arg2 instanceof api.o2.SettingRow ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.o2.SettingRow.class);
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    arg2 = ((api.o2.SettingRow) arg1).b();
                    o2 = ((api.o2.SettingRow) o1).b();
                    o3 = ((api.o2.SettingDescriptor) arg2).getKey();
                    o4 = ((api.o2.SettingDescriptor) o2).getKey();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 20; continue; }
                case 10:
                    o3 = ((api.o2.SettingDescriptor) arg2).getCategory();
                    o4 = ((api.o2.SettingDescriptor) o2).getCategory();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 20; continue; }
                case 11:
                    o3 = ((api.o2.SettingDescriptor) arg2).getTitle();
                    o4 = ((api.o2.SettingDescriptor) o2).getTitle();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 20; continue; }
                case 12:
                    o3 = ((api.o2.SettingDescriptor) arg2).getSummary();
                    o4 = ((api.o2.SettingDescriptor) o2).getSummary();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 20; continue; }
                case 13:
                    o3 = ((api.o2.SettingDescriptor) arg2).getNote();
                    o4 = ((api.o2.SettingDescriptor) o2).getNote();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 20; continue; }
                case 14:
                    o3 = ((api.o2.SettingDescriptor) arg2).getIcon();
                    o4 = ((api.o2.SettingDescriptor) o2).getIcon();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 20; continue; }
                case 15:
                    o3 = ((api.o2.SettingDescriptor) arg2).getNonActiveIcon();
                    o4 = ((api.o2.SettingDescriptor) o2).getNonActiveIcon();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 20; continue; }
                case 16:
                    i3 = ((api.o2.SettingDescriptor) arg2).getSearchable();
                    i4 = ((api.o2.SettingDescriptor) o2).getSearchable();
                    if (i3 != i4) { block = 20; continue; }
                case 17:
                    arg2 = ((api.o2.SettingDescriptor) arg2).getBehavior();
                    o2 = ((api.o2.SettingDescriptor) o2).getBehavior();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o2);
                    if (iA1 == 0) { block = 20; continue; }
                case 18:
                    arg1 = ((api.o2.SettingRow) arg1).a();
                    arg2 = ((api.o2.SettingRow) o1).a();
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
                    if (iA0 == 0) { block = 20; continue; }
                case 19:
                    i0 = 1;
                case 20:
                    return i0;
            }
        }
    }
}
