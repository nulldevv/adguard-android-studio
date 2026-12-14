package lowered.B2;

/** B2.b */
public final class b {

    /** a(LB2/a;Landroid/app/Activity;Landroid/view/View;IIILt7/a;)Ly4/d; */
    public static Object a(Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "activity";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = "sourceView";
        api.kotlin.jvm.internal.p.g(arg3, arg1);
        arg1 = "onDismissAction";
        api.kotlin.jvm.internal.p.g(arg7, arg1);
        o4 = api.B2.b$b.$allocate();
        ((api.B2.b$b) o4).$init(arg4, arg5, arg6, arg7);
        i5 = 4;
        i6 = 0;
        o6 = null;
        o1 = "Failed to access app usage settings";
        i2 = 0;
        o2 = null;
        o0 = arg2;
        o3 = arg3;
        arg1 = api.C4.c.b(o0, o1, o2, o3, o4, i5, o6);
        return arg1;
    }

    /** b(LB2/a;Landroid/app/Activity;Landroid/view/View;IIILt7/a;ILjava/lang/Object;)Ly4/d; */
    public static Object b(Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 4;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.e.l.TE;
                case 2:
                    i3 = arg4;
                    arg4 = arg8 & 8;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg5 = api.e.l.SE;
                case 4:
                    i4 = arg5;
                    arg4 = arg8 & 16;
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    arg6 = api.e.l.RE;
                case 6:
                    i5 = arg6;
                    arg4 = arg8 & 32;
                    if (arg4 == 0) { block = 8; continue; }
                case 7:
                    arg7 = api.B2.b$a.e;
                case 8:
                    o6 = arg7;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    arg1 = api.B2.b.a(o0, o1, o2, i3, i4, i5, o6);
                    return arg1;
            }
        }
    }

    /** c(LB2/a;Landroid/app/Activity;Landroid/view/View;Ljava/lang/String;Lt7/a;Lt7/a;Lt7/a;)Ly4/d; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "activity";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = "sourceView";
        api.kotlin.jvm.internal.p.g(arg3, arg1);
        arg1 = "privacyUrl";
        api.kotlin.jvm.internal.p.g(arg4, arg1);
        arg1 = "navigationFallbackBehavior";
        api.kotlin.jvm.internal.p.g(arg5, arg1);
        arg1 = "onShow";
        api.kotlin.jvm.internal.p.g(arg6, arg1);
        arg1 = "onDismissAction";
        api.kotlin.jvm.internal.p.g(arg7, arg1);
        arg1 = api.B2.b$d.$allocate();
        o0 = arg1;
        o1 = arg4;
        o2 = arg2;
        o3 = arg5;
        o4 = arg6;
        o5 = arg7;
        ((api.B2.b$d) o0).$init(o1, o2, o3, o4, o5);
        i5 = 4;
        i6 = 0;
        o6 = null;
        o1 = "Usage access permission firewall dialog";
        i2 = 0;
        o2 = null;
        o0 = arg2;
        o3 = arg3;
        o4 = arg1;
        arg1 = api.C4.c.b(o0, o1, o2, o3, o4, i5, o6);
        return arg1;
    }

    /** d(LB2/a;Landroid/app/Activity;Landroid/view/View;Ljava/lang/String;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)Ly4/d; */
    public static Object d(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg8 = arg8 & 32;
                    if (arg8 == 0) { block = 2; continue; }
                case 1:
                    arg7 = api.B2.b$c.e;
                case 2:
                    o6 = arg7;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    o5 = arg6;
                    arg1 = api.B2.b.c(o0, o1, o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }
}
