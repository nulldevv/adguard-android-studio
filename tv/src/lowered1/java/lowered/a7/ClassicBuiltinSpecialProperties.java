package lowered.a7;

/** ClassicBuiltinSpecialProperties.kt (a7.i) */
public final class ClassicBuiltinSpecialProperties {
    /** La7/i; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.a7.ClassicBuiltinSpecialProperties.$allocate();
        ((api.a7.ClassicBuiltinSpecialProperties) o0).$init();
        api.a7.ClassicBuiltinSpecialProperties.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LR6/b;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    api.O6.KotlinBuiltIns.g0(arg1);
                    arg1 = api.y7.DescriptorUtils.t(arg1);
                    o0 = api.a7.ClassicBuiltinSpecialProperties$a.e;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.y7.DescriptorUtils.f(arg1, i2, o0, i1, o3);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o3;
                case 2:
                    o0 = api.a7.BuiltinSpecialProperties$g.a;
                    o0 = ((api.a7.BuiltinSpecialProperties$g) o0).a();
                    arg1 = api.y7.DescriptorUtils.l(arg1);
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.q7.Name.class);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o3 = ((api.q7.Name) arg1).e();
                case 4:
                    return o3;
            }
        }
    }

    /** b(LR6/b;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "callableMemberDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.a7.BuiltinSpecialProperties$g.a;
                    o0 = ((api.a7.BuiltinSpecialProperties$g) o0).d();
                    o1 = ((api.R6.Named) arg1).getName();
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.a7.ClassicBuiltinSpecialProperties) self).c(arg1);
                    return iA1;
            }
        }
    }

    /** c(LR6/b;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a7.BuiltinSpecialProperties$g.a;
                    o0 = ((api.a7.BuiltinSpecialProperties$g) o0).c();
                    o1 = api.y7.DescriptorUtils.h(arg1);
                    i0 = api.n6.q.b0(o0, o1);
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.R6.CallableDescriptor) arg1).i();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i0 = api.O6.KotlinBuiltIns.g0(arg1);
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    arg1 = ((api.R6.CallableMemberDescriptor) arg1).e();
                    o0 = "getOverriddenDescriptors(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i1 = i2;
                    block = 10; continue;
                case 7:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.R6.CallableMemberDescriptor.class);
                    o3 = api.a7.ClassicBuiltinSpecialProperties.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    i0 = ((api.a7.ClassicBuiltinSpecialProperties) o3).b(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 10:
                    return i1;
            }
        }
    }
}
