package lowered.T7;

/** JavaAnnotationMapper.kt (T7.d) */
public final class JavaAnnotationMapper$d {
    /** LT7/d; */
    public static Object a;
    /** Ljava/util/Map; */
    public static Object b;
    /** Ljava/util/Map; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        o0 = api.T7.JavaAnnotationMapper$d.$allocate();
        ((api.T7.JavaAnnotationMapper$d) o0).$init();
        api.T7.JavaAnnotationMapper$d.a = o0;
        o0 = api.K7.KotlinTarget.class;
        o0 = api.java.util.EnumSet.noneOf(o0);
        o1 = "PACKAGE";
        o2 = api.e7.Tuples$t.a(o1, o0);
        o0 = api.K7.KotlinTarget.CLASS;
        o1 = api.K7.KotlinTarget.FILE;
        o0 = api.java.util.EnumSet.of(o0, o1);
        o1 = "TYPE";
        o3 = api.e7.Tuples$t.a(o1, o0);
        o0 = api.K7.KotlinTarget.ANNOTATION_CLASS;
        o0 = api.java.util.EnumSet.of(o0);
        o1 = "ANNOTATION_TYPE";
        o4 = api.e7.Tuples$t.a(o1, o0);
        o0 = api.K7.KotlinTarget.TYPE_PARAMETER;
        o0 = api.java.util.EnumSet.of(o0);
        o1 = "TYPE_PARAMETER";
        o5 = api.e7.Tuples$t.a(o1, o0);
        o0 = api.K7.KotlinTarget.FIELD;
        o0 = api.java.util.EnumSet.of(o0);
        o1 = "FIELD";
        o6 = api.e7.Tuples$t.a(o1, o0);
        o0 = api.K7.KotlinTarget.LOCAL_VARIABLE;
        o0 = api.java.util.EnumSet.of(o0);
        o1 = "LOCAL_VARIABLE";
        o7 = api.e7.Tuples$t.a(o1, o0);
        o0 = api.K7.KotlinTarget.VALUE_PARAMETER;
        o0 = api.java.util.EnumSet.of(o0);
        o1 = "PARAMETER";
        o8 = api.e7.Tuples$t.a(o1, o0);
        o0 = api.K7.KotlinTarget.CONSTRUCTOR;
        o0 = api.java.util.EnumSet.of(o0);
        o1 = "CONSTRUCTOR";
        o9 = api.e7.Tuples$t.a(o1, o0);
        o0 = api.K7.KotlinTarget.FUNCTION;
        o1 = api.K7.KotlinTarget.PROPERTY_GETTER;
        o10 = api.K7.KotlinTarget.PROPERTY_SETTER;
        o0 = api.java.util.EnumSet.of(o0, o1, o10);
        o1 = "METHOD";
        o10 = api.e7.Tuples$t.a(o1, o0);
        o0 = api.K7.KotlinTarget.TYPE;
        o0 = api.java.util.EnumSet.of(o0);
        o1 = "TYPE_USE";
        o11 = api.e7.Tuples$t.a(o1, o0);
        o0 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o2, (api.e7.Tuples$n) o3, (api.e7.Tuples$n) o4, (api.e7.Tuples$n) o5, (api.e7.Tuples$n) o6, (api.e7.Tuples$n) o7, (api.e7.Tuples$n) o8, (api.e7.Tuples$n) o9, (api.e7.Tuples$n) o10, (api.e7.Tuples$n) o11};
        o0 = api.f7.L.k(o0);
        api.T7.JavaAnnotationMapper$d.b = o0;
        o0 = "RUNTIME";
        o1 = api.K7.KotlinRetention.RUNTIME;
        o0 = api.e7.Tuples$t.a(o0, o1);
        o1 = "CLASS";
        o2 = api.K7.KotlinRetention.BINARY;
        o1 = api.e7.Tuples$t.a(o1, o2);
        o2 = "SOURCE";
        o3 = api.K7.KotlinRetention.SOURCE;
        o2 = api.e7.Tuples$t.a(o2, o3);
        o0 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0, (api.e7.Tuples$n) o1, (api.e7.Tuples$n) o2};
        o0 = api.f7.L.k(o0);
        api.T7.JavaAnnotationMapper$d.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LZ7/b;)Lo8/g; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z7.m ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.m.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 9; continue; }
                case 4:
                    o0 = api.T7.JavaAnnotationMapper$d.c;
                    arg1 = ((api.Z7.m) arg1).d();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.i8.Name) arg1).d();
                    block = 7; continue;
                case 6:
                    arg1 = o1;
                case 7:
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.K7.KotlinRetention.class);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    o1 = api.o8.j.$allocate();
                    o0 = api.G7.StandardNames$a.K;
                    o0 = api.i8.ClassId.m(o0);
                    o2 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    arg1 = ((api.java.lang.Enum) arg1).name();
                    arg1 = api.i8.Name.j(arg1);
                    o2 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    ((api.o8.j) o1).$init(o0, arg1);
                case 9:
                    return o1;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/util/Set; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T7.JavaAnnotationMapper$d.b;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumSet.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.f7.V.d();
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Ljava/util/List;)Lo8/g; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = (o1 instanceof api.Z7.m ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.Z7.m.class);
                    o2 = api.T7.JavaAnnotationMapper$d.a;
                    o1 = ((api.Z7.m) o1).d();
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.i8.Name) o1).d();
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    o1 = ((api.T7.JavaAnnotationMapper$d) o2).b(o1);
                    api.f7.q.C(arg1, o1);
                    block = 5; continue;
                case 10:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.K7.KotlinTarget.class);
                    o2 = api.o8.j.$allocate();
                    o3 = api.G7.StandardNames$a.J;
                    o3 = api.i8.ClassId.m(o3);
                    o4 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o1 = ((api.java.lang.Enum) o1).name();
                    o1 = api.i8.Name.j(o1);
                    o4 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    ((api.o8.j) o2).$init(o3, o1);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 11; continue;
                case 13:
                    arg1 = api.o8.b.$allocate();
                    o1 = api.T7.JavaAnnotationMapper$a$d$a.e;
                    ((api.o8.b) arg1).$init(o0, o1);
                    return arg1;
            }
        }
    }
}
