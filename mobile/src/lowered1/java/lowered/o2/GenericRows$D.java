package lowered.o2;

/** GenericRows.kt (o2.D) */
public final class GenericRows$D {
    /** Lo2/y0; */
    public Object descriptor;
    /** Lo2/z0; */
    public Object host;
    /** Lo2/t0$b; */
    public Object behavior;
    /** Lo2/s0; */
    public Object snapshot;
    /** LC5/a; */
    public Object stateHolder;

    /** <init>(Lo2/y0;Lo2/z0;Lo2/t0$b;Lo2/s0;LC5/a;)V */
    public static void initialize(Object self, Object descriptor, Object host, Object behavior, Object snapshot, Object stateHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "descriptor";
        api.kotlin.jvm.internal.Intrinsics.g(descriptor, o0);
        o0 = "host";
        api.kotlin.jvm.internal.Intrinsics.g(host, o0);
        o0 = "behavior";
        api.kotlin.jvm.internal.Intrinsics.g(behavior, o0);
        o0 = "snapshot";
        api.kotlin.jvm.internal.Intrinsics.g(snapshot, o0);
        o0 = "stateHolder";
        api.kotlin.jvm.internal.Intrinsics.g(stateHolder, o0);
        o0 = api.o2.GenericRows$a$D$a.$allocate();
        o1 = o0;
        o2 = host;
        o3 = descriptor;
        o4 = snapshot;
        o5 = behavior;
        o6 = stateHolder;
        ((api.o2.GenericRows$a$D$a) o1).$init(o2, o3, o4, o5, o6);
        o1 = ((api.o2.SettingDescriptor) descriptor).getKey();
        o4 = api.o2.GenericRows$I.f(o1);
        o5 = api.o2.GenericRows$b$D$b.$allocate();
        ((api.o2.GenericRows$b$D$b) o5).$init(host, descriptor, stateHolder);
        i7 = 18;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        o2 = o0;
        ((api.N4.RecyclerEntities$q) o1).$init(o2, o3, o4, o5, i6, i7, o8);
        ((api.o2.GenericRows$D) self).descriptor = descriptor;
        ((api.o2.GenericRows$D) self).host = host;
        ((api.o2.GenericRows$D) self).behavior = behavior;
        ((api.o2.GenericRows$D) self).snapshot = snapshot;
        ((api.o2.GenericRows$D) self).stateHolder = stateHolder;
        return;
    }

    /** <init>(Lo2/y0;Lo2/z0;Lo2/t0$b;Lo2/s0;LC5/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 16;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = api.C5.Holder.$allocate();
                    oA6 = ((api.o2.RowSnapshot) arg4).getState();
                    arg7 = api.java.lang.Boolean.TRUE;
                    arg6 = api.kotlin.jvm.internal.Intrinsics.b(oA6, arg7);
                    oA6 = api.java.lang.Boolean.valueOf(arg6);
                    ((api.C5.Holder) arg5).$init(oA6);
                case 2:
                    o5 = arg5;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    ((api.o2.GenericRows$D) o0).$init(o1, o2, o3, o4, o5);
                    return;
            }
        }
    }

    /** i(Lo2/D;)LC5/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.o2.GenericRows$D) arg1).stateHolder;
        return arg1;
    }

    /** a()Lo2/s0; */
    public static Object getSnapshot(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.GenericRows$D) self).snapshot;
        return o0;
    }

    /** b()Lo2/y0; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.GenericRows$D) self).descriptor;
        return o0;
    }
}
