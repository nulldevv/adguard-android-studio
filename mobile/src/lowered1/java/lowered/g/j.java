package lowered.g;

/** g.j */
public final class j {

    /** a(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/util/Date;)Landroid/text/SpannableStringBuilder; */
    public static Object a(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o1 = new api.java.lang.Object[i0];
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    arg3 = 0;
                    oA2 = null;
                    block = 5; continue;
                case 4:
                    o0 = api.java.util.Arrays.copyOf(o1, i0);
                    oA2 = ((api.android.content.Context) arg2).getString(arg3, o0);
                    i0 = 63;
                    oA2 = api.androidx.core.text.HtmlCompat.fromHtml(oA2, i0);
                case 5:
                    oA2 = ((api.android.text.SpannableStringBuilder) arg1).append(oA2);
                    o0 = "append(...)";
                    api.kotlin.jvm.internal.p.f(oA2, o0);
                    oA2 = api.x3.u.a(oA2);
                    o1 = api.b2.p.a;
                    arg2 = ((api.b2.p) o1).a(arg2, arg4);
                    arg2 = ((api.android.text.SpannableStringBuilder) oA2).append(arg2);
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg2 = api.x3.u.a(arg2);
                    api.x3.u.a(arg2);
                    return arg1;
            }
        }
    }

    /** b(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/util/List;)Landroid/text/SpannableStringBuilder; */
    public static Object b(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 9; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg4).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    o1 = new api.java.lang.Object[i0];
                    if (arg3 != 0) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg2 = null;
                    block = 6; continue;
                case 5:
                    o0 = api.java.util.Arrays.copyOf(o1, i0);
                    arg2 = ((api.android.content.Context) arg2).getString(arg3, o0);
                    arg3 = 63;
                    arg2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, arg3);
                case 6:
                    arg2 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    oA2 = "append(...)";
                    api.kotlin.jvm.internal.p.f(arg2, oA2);
                    api.x3.u.a(arg2);
                    arg2 = ((api.java.lang.Iterable) arg4).iterator();
                case 7:
                    iA3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA3 == 0) { block = 9; continue; }
                case 8:
                    arg4 = ((api.java.util.Iterator) arg2).next();
                    arg4 = bridge.Runtime.cast(arg4, api.java.lang.String.class);
                    arg4 = ((api.android.text.SpannableStringBuilder) arg1).append(arg4);
                    api.kotlin.jvm.internal.p.f(arg4, oA2);
                    api.x3.u.a(arg4);
                    block = 7; continue;
                case 9:
                    return arg1;
            }
        }
    }

    /** c(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/String;)Landroid/text/SpannableStringBuilder; */
    public static Object c(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg4).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    o1 = new api.java.lang.Object[i0];
                    if (arg3 != 0) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg2 = null;
                    block = 6; continue;
                case 5:
                    o0 = api.java.util.Arrays.copyOf(o1, i0);
                    arg2 = ((api.android.content.Context) arg2).getString(arg3, o0);
                    arg3 = 63;
                    arg2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, arg3);
                case 6:
                    arg2 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    oA2 = "append(...)";
                    api.kotlin.jvm.internal.p.f(arg2, oA2);
                    arg2 = api.x3.u.a(arg2);
                    arg2 = ((api.android.text.SpannableStringBuilder) arg2).append(arg4);
                    api.kotlin.jvm.internal.p.f(arg2, oA2);
                    arg2 = api.x3.u.a(arg2);
                    api.x3.u.a(arg2);
                case 7:
                    return arg1;
            }
        }
    }

    /** d(Landroid/content/Context;LH0/a;)Landroid/text/SpannableStringBuilder; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "originalCertificateInfo";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.android.text.SpannableStringBuilder.$allocate();
        ((api.android.text.SpannableStringBuilder) o0).$init();
        i1 = api.e.l.Lx;
        o1 = ((api.android.content.Context) arg1).getString(i1);
        o0 = ((api.android.text.SpannableStringBuilder) o0).append(o1);
        o1 = "append(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = api.x3.u.a(o0);
        o0 = api.x3.u.a(o0);
        i2 = api.e.l.Ex;
        o3 = ((api.H0.a) arg2).e();
        o0 = api.g.j.c(o0, arg1, i2, o3);
        i2 = api.e.l.Mx;
        o3 = ((api.H0.a) arg2).f();
        o0 = api.g.j.c(o0, arg1, i2, o3);
        i2 = api.e.l.Kx;
        o3 = ((api.H0.a) arg2).g();
        o0 = api.g.j.c(o0, arg1, i2, o3);
        i2 = api.e.l.Ix;
        o2 = ((api.android.content.Context) arg1).getString(i2);
        o0 = ((api.android.text.SpannableStringBuilder) o0).append(o2);
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = api.x3.u.a(o0);
        o0 = api.x3.u.a(o0);
        i2 = api.e.l.Ex;
        o3 = ((api.H0.a) arg2).b();
        o0 = api.g.j.c(o0, arg1, i2, o3);
        i2 = api.e.l.Mx;
        o3 = ((api.H0.a) arg2).c();
        o0 = api.g.j.c(o0, arg1, i2, o3);
        i2 = api.e.l.Qx;
        o2 = ((api.android.content.Context) arg1).getString(i2);
        o0 = ((api.android.text.SpannableStringBuilder) o0).append(o2);
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = api.x3.u.a(o0);
        o0 = api.x3.u.a(o0);
        i2 = api.e.l.Jx;
        o3 = ((api.H0.a) arg2).d();
        o0 = api.g.j.a(o0, arg1, i2, o3);
        i2 = api.e.l.Fx;
        o3 = ((api.H0.a) arg2).a();
        o0 = api.g.j.a(o0, arg1, i2, o3);
        i2 = api.e.l.Hx;
        o2 = ((api.android.content.Context) arg1).getString(i2);
        o0 = ((api.android.text.SpannableStringBuilder) o0).append(o2);
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = api.x3.u.a(o0);
        o0 = api.x3.u.a(o0);
        i2 = api.e.l.Ox;
        o3 = ((api.H0.a) arg2).i();
        o0 = api.g.j.c(o0, arg1, i2, o3);
        i2 = api.e.l.Nx;
        o3 = ((api.H0.a) arg2).h();
        o0 = api.g.j.c(o0, arg1, i2, o3);
        i2 = api.e.l.Gx;
        o2 = ((api.android.content.Context) arg1).getString(i2);
        o0 = ((api.android.text.SpannableStringBuilder) o0).append(o2);
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = api.x3.u.a(o0);
        o0 = api.x3.u.a(o0);
        i1 = api.e.l.Px;
        arg2 = ((api.H0.a) arg2).j();
        arg1 = api.g.j.b(o0, arg1, i1, arg2);
        return arg1;
    }
}
