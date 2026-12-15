package lowered.F7;

/** SpecialJvmAnnotations.kt (F7.a) */
public final class SpecialJvmAnnotations {
    /** LF7/a; */
    public static Object a;
    /** Ljava/util/Set; */
    public static Object b;
    /** Li8/b; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.F7.SpecialJvmAnnotations.$allocate();
                    ((api.F7.SpecialJvmAnnotations) o0).$init();
                    api.F7.SpecialJvmAnnotations.a = o0;
                    o1 = api.S7.JvmAnnotationNames$B.a;
                    o2 = api.S7.JvmAnnotationNames$B.l;
                    o3 = api.S7.JvmAnnotationNames$B.m;
                    o4 = api.S7.JvmAnnotationNames$B.d;
                    o5 = api.S7.JvmAnnotationNames$B.f;
                    o6 = api.S7.JvmAnnotationNames$B.i;
                    o0 = new api.i8.FqName[] {(api.i8.FqName) o1, (api.i8.FqName) o2, (api.i8.FqName) o3, (api.i8.FqName) o4, (api.i8.FqName) o5, (api.i8.FqName) o6};
                    o0 = api.f7.q.p(o0);
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.i8.FqName.class);
                    o2 = api.i8.ClassId.m(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    api.F7.SpecialJvmAnnotations.b = o1;
                    o0 = api.S7.JvmAnnotationNames$B.j;
                    o0 = api.i8.ClassId.m(o0);
                    o1 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    api.F7.SpecialJvmAnnotations.c = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Li8/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.F7.SpecialJvmAnnotations.c;
        return o0;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.F7.SpecialJvmAnnotations.b;
        return o0;
    }

    /** c(Lb8/t;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        o0 = "klass";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.kotlin.jvm.internal.Ref$D.$allocate();
        ((api.kotlin.jvm.internal.Ref$D) o0).$init();
        o1 = api.F7.SpecialJvmAnnotations$a.$allocate();
        ((api.F7.SpecialJvmAnnotations$a) o1).$init(o0);
        i2 = 0;
        o2 = null;
        ((api.b8.KotlinJvmBinaryClass) arg1).c(o1, o2);
        iA1 = ((api.kotlin.jvm.internal.Ref$D) o0).e;
        return iA1;
    }
}
