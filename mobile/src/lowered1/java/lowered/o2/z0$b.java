package lowered.o2;

/** o2.z0$b */
public final class z0$b {

    /** a(Lo2/z0;)Landroid/app/Activity; */
    public static Object a(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.o2.z0) arg1).c();
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).isAdded();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                case 5:
                    return o1;
            }
        }
    }

    /** b(Lo2/z0;)Landroid/view/View; */
    public static Object b(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.o2.z0) arg1).c();
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).isAdded();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getView();
                case 5:
                    return o1;
            }
        }
    }

    /** c(Lo2/z0;Lo2/w0;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "request";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.o2.z0) arg1).i();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.o2.z0$a.a();
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getSimpleName();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot present ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ": the user has left the screen";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.a) arg1).warn(arg2);
                    return;
                case 2:
                    ((api.o2.w0) arg2).a(arg1);
                    return;
            }
        }
    }
}
