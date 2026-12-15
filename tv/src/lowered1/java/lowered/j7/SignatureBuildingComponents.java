package lowered.j7;

/** SignatureBuildingComponents.kt (j7.A) */
public final class SignatureBuildingComponents {
    /** Lj7/A; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.j7.SignatureBuildingComponents.$allocate();
        ((api.j7.SignatureBuildingComponents) o0).$init();
        api.j7.SignatureBuildingComponents.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lj7/A;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.j7.SignatureBuildingComponents) arg1).c(arg2);
        return arg1;
    }

    /** b([Ljava/lang/String;)[Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "signatures";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "<init>(";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ")V";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.util.Collection) o0).add(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = new api.java.lang.String[i2];
                    arg1 = ((api.java.util.Collection) o0).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 1;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 76;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    iA1 = 59;
                    ((api.java.lang.StringBuilder) o0).append$2(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 2:
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/Set; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "internalName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "signatures";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg2)[i2];
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    i5 = 46;
                    ((api.java.lang.StringBuilder) o4).append$2(i5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.util.Collection) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** e(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/Set; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "signatures";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.j7.SignatureBuildingComponents) self).h(arg1);
        i0 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf$2(arg2, i0);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String[].class);
        arg1 = ((api.j7.SignatureBuildingComponents) self).d(arg1, arg2);
        return arg1;
    }

    /** f(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/Set; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "signatures";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.j7.SignatureBuildingComponents) self).i(arg1);
        i0 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf$2(arg2, i0);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String[].class);
        arg1 = ((api.j7.SignatureBuildingComponents) self).d(arg1, arg2);
        return arg1;
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "java/util/function/";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "java/lang/";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** i(Ljava/lang/String;)Ljava/lang/String; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "java/util/";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** j(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "parameters";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "ret";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        iA1 = 40;
        ((api.java.lang.StringBuilder) o0).append$2(iA1);
        o7 = api.j7.SignatureBuildingComponents$a.e;
        i8 = 30;
        i9 = 0;
        o9 = null;
        o2 = "";
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = arg2;
        arg1 = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        iA1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(iA1);
        arg1 = ((api.j7.SignatureBuildingComponents) self).c(arg3);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "internalName";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "jvmDescriptor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        iA1 = 46;
        ((api.java.lang.StringBuilder) o0).append$2(iA1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }
}
