package lowered.K;

/** K.a */
public final class a {
    /** LK/a$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;
    /** Landroid/content/Context; */
    public Object a;
    /** Lx5/n; */
    public Object b;
    /** LQ3/a; */
    public Object c;
    /** Lm3/N; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K.a$a) o0).$init(o1);
        api.K.a.e = o0;
        o0 = api.C3.q.a;
        o1 = api.K.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.K.a.f = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lx5/n;LQ3/a;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "iconCache";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.K.a) self).a = arg1;
        ((api.K.a) self).b = arg2;
        ((api.K.a) self).c = arg3;
        ((api.K.a) self).d = arg4;
        return;
    }

    /** a(LK/a;Ljava/lang/String;)Lk5/e; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.K.a) arg1).e(arg2);
        return arg1;
    }

    /** b(LK/a;)Lx5/n; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.K.a) arg1).b;
        return arg1;
    }

    /** c(LK/a;)Lm3/N; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.K.a) arg1).d;
        return arg1;
    }

    /** d(LK/a;Ljava/lang/String;)Landroid/graphics/drawable/Drawable; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.K.a) arg1).g(arg2);
        return arg1;
    }

    /** e(Ljava/lang/String;)Lk5/e; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        o0 = api.k5.e.$allocate();
        iA1 = api.N8.o.j1(arg1);
        iA1 = api.java.lang.Character.toUpperCase(iA1);
        o1 = ((api.K.a) self).a;
        o1 = ((api.android.content.Context) o1).getApplicationContext();
        o2 = "getApplicationContext(...)";
        api.kotlin.jvm.internal.p.f(o1, o2);
        i3 = api.e.b.z;
        i1 = api.y3.c.a(o1, i3);
        o3 = ((api.K.a) self).a;
        o3 = ((api.android.content.Context) o3).getApplicationContext();
        api.kotlin.jvm.internal.p.f(o3, o2);
        i4 = api.e.b.B;
        i3 = api.y3.c.a(o3, i4);
        o4 = ((api.K.a) self).a;
        o4 = ((api.android.content.Context) o4).getApplicationContext();
        api.kotlin.jvm.internal.p.f(o4, o2);
        i2 = api.e.b.u;
        i2 = Float.floatToRawIntBits(api.y3.f.b(o4, i2));
        ((api.k5.e) o0).$init(iA1, i1, i3, Float.intBitsToFloat(i2));
        return o0;
    }

    /** f(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        o0 = "companyName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.K.a$d.$allocate();
        ((api.K.a$d) o0).$init(self, arg1, arg3);
        o1 = ((api.K.a) self).b;
        arg3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg3).$init();
        o2 = "statistics-company-";
        ((api.java.lang.StringBuilder) arg3).append(o2);
        ((api.java.lang.StringBuilder) arg3).append(arg1);
        o2 = ((api.java.lang.StringBuilder) arg3).$toString();
        o3 = api.K.a$b.$allocate();
        ((api.K.a$b) o3).$init(self, arg2);
        o4 = api.K.a$c.$allocate();
        ((api.K.a$c) o4).$init(o0);
        i6 = 8;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        api.x5.n.m(o1, o2, o3, o4, i5, i6, o7);
        return;
    }

    /** g(Ljava/lang/String;)Landroid/graphics/drawable/Drawable; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o1).$init();
                    o2 = ((api.K.a) self).c;
                    o4 = api.Q3.s.$allocate();
                    ((api.Q3.s) o4).$init(o1);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o3 = arg1;
                    o2 = api.Q3.a$a.d(o2, o3, o4, o5, i6, o7);
                    i3 = ((api.Q3.l) o2).e();
                    if (i3 == 0) { block = 7; continue; }
                case 3:
                    o3 = ((api.Q3.l) o2).b();
                    if (o3 != null) { block = 7; continue; }
                case 4:
                    i3 = ((api.Q3.l) o2).c();
                    i4 = 204;
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    o0 = ((api.K.a) self).a;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o2 = ((api.java.io.ByteArrayOutputStream) o1).toByteArray();
                    i3 = 0;
                    o3 = null;
                    i1 = ((api.java.io.ByteArrayOutputStream) o1).size();
                    o1 = api.android.graphics.BitmapFactory.decodeByteArray(o2, i3, i1);
                    ((api.android.graphics.drawable.BitmapDrawable) arg1).$init(o0, o1);
                    return arg1;
                case 7:
                    o1 = api.K.a.f;
                    o3 = api.K.a$e.$allocate();
                    ((api.K.a$e) o3).$init(arg1, o2);
                    ((api.C3.n) o1).e(o3);
                    return o0;
            }
        }
    }
}
