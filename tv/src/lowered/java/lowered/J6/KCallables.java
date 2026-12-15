package lowered.J6;

/** KCallables.kt (J6.c) */
public final class KCallables {

    /** a(LI6/c;)LI6/j; */
    public static Object getExtensionReceiverParameter(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I6.KCallable) arg1).getParameters();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o2 = o0;
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.I6.KParameter.class);
                    o4 = ((api.I6.KParameter) o4).j();
                    o5 = api.I6.KParameter$a.EXTENSION_RECEIVER;
                    if (o4 != o5) { block = 1; continue; }
                case 3:
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    i1 = 1;
                    o2 = o3;
                    block = 1; continue;
                case 6:
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = o2;
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.I6.KParameter.class);
                    return o0;
            }
        }
    }

    /** b(LI6/c;)LI6/j; */
    public static Object getInstanceParameter(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I6.KCallable) arg1).getParameters();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o2 = o0;
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.I6.KParameter.class);
                    o4 = ((api.I6.KParameter) o4).j();
                    o5 = api.I6.KParameter$a.INSTANCE;
                    if (o4 != o5) { block = 1; continue; }
                case 3:
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    i1 = 1;
                    o2 = o3;
                    block = 1; continue;
                case 6:
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = o2;
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.I6.KParameter.class);
                    return o0;
            }
        }
    }

    /** c(LI6/c;)Ljava/util/List; */
    public static Object getValueParameters(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I6.KCallable) arg1).getParameters();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I6.KParameter.class);
                    o2 = ((api.I6.KParameter) o2).j();
                    o3 = api.I6.KParameter$a.VALUE;
                    if (o2 != o3) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }
}
