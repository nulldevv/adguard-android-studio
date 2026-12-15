package lowered.E6;

/** InternalJvm.kt (E6.e) */
public final class InternalJvm {

    /** a(Ljava/lang/Class;)Lcom/squareup/wire/z; */
    public static Object getIdentityOrNull(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.java.lang.Class) arg1).getEnumConstants();
                    o0 = "getEnumConstants(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.squareup.wire.WireEnum.class);
                    o4 = "null cannot be cast to non-null type com.squareup.wire.WireEnum";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    i3 = ((api.com.squareup.wire.WireEnum) o3).getValue();
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    o2 = bridge.Runtime.cast(o2, api.com.squareup.wire.WireEnum.class);
                    return o2;
            }
        }
    }
}
