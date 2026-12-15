package lowered.u7;

/** VisibilityUtil.kt (u7.t) */
public final class VisibilityUtil {

    /** a(Ljava/util/Collection;)LR6/b; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptors";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.java.util.Collection) arg1).isEmpty();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.CallableMemberDescriptor.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o2 = ((api.R6.MemberDescriptor) o0).getVisibility();
                    o3 = ((api.R6.MemberDescriptor) o1).getVisibility();
                    o2 = api.R6.DescriptorVisibilities.d(o2, o3);
                    if (o2 == null) { block = 1; continue; }
                case 5:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    if (i2 >= 0) { block = 1; continue; }
                case 6:
                    o0 = o1;
                    block = 1; continue;
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    return o0;
            }
        }
    }
}
