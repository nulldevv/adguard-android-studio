package lowered.F7;

/** F7.a */
public final class a {
    /** LF7/a; */
    public static Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.F7.a.$allocate();
        ((api.F7.a) o0).$init();
        api.F7.a.r = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i6 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = self;
        o2 = api.s7.g.d();
        o1 = o2;
        api.m7.b.a(o2);
        o3 = "apply(...)";
        api.kotlin.jvm.internal.p.e(o2, o3);
        o3 = api.m7.b.a;
        o2 = o3;
        o4 = "packageFqName";
        api.kotlin.jvm.internal.p.e(o3, o4);
        o4 = api.m7.b.c;
        o3 = o4;
        o5 = "constructorAnnotation";
        api.kotlin.jvm.internal.p.e(o4, o5);
        o5 = api.m7.b.b;
        o4 = o5;
        o6 = "classAnnotation";
        api.kotlin.jvm.internal.p.e(o5, o6);
        o6 = api.m7.b.d;
        o5 = o6;
        o7 = "functionAnnotation";
        api.kotlin.jvm.internal.p.e(o6, o7);
        o6 = api.m7.b.e;
        o7 = o6;
        o8 = "propertyAnnotation";
        api.kotlin.jvm.internal.p.e(o6, o8);
        o6 = api.m7.b.f;
        o8 = o6;
        o9 = "propertyGetterAnnotation";
        api.kotlin.jvm.internal.p.e(o6, o9);
        o6 = api.m7.b.g;
        o9 = o6;
        o10 = "propertySetterAnnotation";
        api.kotlin.jvm.internal.p.e(o6, o10);
        o6 = api.m7.b.i;
        o13 = o6;
        o10 = "enumEntryAnnotation";
        api.kotlin.jvm.internal.p.e(o6, o10);
        o6 = api.m7.b.h;
        o14 = o6;
        o10 = "compileTimeValue";
        api.kotlin.jvm.internal.p.e(o6, o10);
        o6 = api.m7.b.j;
        o15 = o6;
        o10 = "parameterAnnotation";
        api.kotlin.jvm.internal.p.e(o6, o10);
        o6 = api.m7.b.k;
        o16 = o6;
        o10 = "typeAnnotation";
        api.kotlin.jvm.internal.p.e(o6, o10);
        o6 = api.m7.b.l;
        o17 = o6;
        o10 = "typeParameterAnnotation";
        api.kotlin.jvm.internal.p.e(o6, o10);
        i6 = 0;
        o6 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        ((api.D7.a) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17);
        return;
    }

    /** q(Lq7/c;)Ljava/lang/String; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "fqName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        arg1 = ((api.F7.a) self).s(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ".kotlin_builtins";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** r(Lq7/c;)Ljava/lang/String; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "fqName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.q7.c) arg1).b();
        o2 = "asString(...)";
        api.kotlin.jvm.internal.p.e(o1, o2);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i2 = 46;
        i3 = 47;
        i4 = 0;
        o4 = null;
        o1 = api.V7.o.D(o1, i2, i3, i4, i5, o6);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 47;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        arg1 = ((api.F7.a) self).q(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** s(Lq7/c;)Ljava/lang/String; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q7.c) arg1).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "default-package";
                    block = 3; continue;
                case 2:
                    arg1 = ((api.q7.c) arg1).g();
                    arg1 = ((api.q7.f) arg1).e();
                    o0 = "asString(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                case 3:
                    return arg1;
            }
        }
    }
}
