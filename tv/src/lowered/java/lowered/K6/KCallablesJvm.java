package lowered.K6;

/** KCallablesJvm.kt (K6.a) */
public final class KCallablesJvm {

    /** a(LI6/c;)Z */
    public static int isAccessible(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.I6.KProperty$g ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I6.KProperty$k.class);
                    o3 = api.K6.ReflectJvmMapping.getJavaField(o0);
                    if (o3 == null) { block = 3; continue; }
                case 2:
                    i3 = ((api.java.lang.reflect.AccessibleObject) o3).isAccessible();
                    if (i3 == 0) { block = 40; continue; }
                case 3:
                    o0 = api.K6.ReflectJvmMapping.getJavaGetter(o0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.reflect.AccessibleObject) o0).isAccessible();
                    if (i0 == 0) { block = 40; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.I6.KProperty$g.class);
                    arg1 = api.K6.ReflectJvmMapping.getJavaSetter(arg1);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    iA0 = ((api.java.lang.reflect.AccessibleObject) arg1).isAccessible();
                    if (iA0 == 0) { block = 40; continue; }
                case 7:
                    i1 = i2;
                    block = 40; continue;
                case 8:
                    i0 = (arg1 instanceof api.I6.KProperty$k ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.I6.KProperty$k.class);
                    o0 = api.K6.ReflectJvmMapping.getJavaField(arg1);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.java.lang.reflect.AccessibleObject) o0).isAccessible();
                    if (i0 == 0) { block = 40; continue; }
                case 11:
                    arg1 = api.K6.ReflectJvmMapping.getJavaGetter(arg1);
                    if (arg1 == null) { block = 7; continue; }
                case 12:
                    iA0 = ((api.java.lang.reflect.AccessibleObject) arg1).isAccessible();
                    if (iA0 == 0) { block = 40; continue; }
                case 13:
                    block = 7; continue;
                case 14:
                    i0 = (arg1 instanceof api.I6.KProperty$b ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 15:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I6.KProperty$b.class);
                    o0 = ((api.I6.KProperty$a$k$a) o0).getProperty();
                    o0 = api.K6.ReflectJvmMapping.getJavaField(o0);
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i0 = ((api.java.lang.reflect.AccessibleObject) o0).isAccessible();
                    if (i0 == 0) { block = 40; continue; }
                case 17:
                    arg1 = bridge.Runtime.cast(arg1, api.I6.KFunction.class);
                    arg1 = api.K6.ReflectJvmMapping.getJavaMethod(arg1);
                    if (arg1 == null) { block = 7; continue; }
                case 18:
                    iA0 = ((api.java.lang.reflect.AccessibleObject) arg1).isAccessible();
                    if (iA0 == 0) { block = 40; continue; }
                case 19:
                    block = 7; continue;
                case 20:
                    i0 = (arg1 instanceof api.I6.KProperty$a$g$a ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 21:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I6.KProperty$a$g$a.class);
                    o0 = ((api.I6.KProperty$a$k$a) o0).getProperty();
                    o0 = api.K6.ReflectJvmMapping.getJavaField(o0);
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    i0 = ((api.java.lang.reflect.AccessibleObject) o0).isAccessible();
                    if (i0 == 0) { block = 40; continue; }
                case 23:
                    arg1 = bridge.Runtime.cast(arg1, api.I6.KFunction.class);
                    arg1 = api.K6.ReflectJvmMapping.getJavaMethod(arg1);
                    if (arg1 == null) { block = 7; continue; }
                case 24:
                    iA0 = ((api.java.lang.reflect.AccessibleObject) arg1).isAccessible();
                    if (iA0 == 0) { block = 40; continue; }
                case 25:
                    block = 7; continue;
                case 26:
                    i0 = (arg1 instanceof api.I6.KFunction ? 1 : 0);
                    if (i0 == 0) { block = 41; continue; }
                case 27:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I6.KFunction.class);
                    o3 = api.K6.ReflectJvmMapping.getJavaMethod(o0);
                    if (o3 == null) { block = 29; continue; }
                case 28:
                    i3 = ((api.java.lang.reflect.AccessibleObject) o3).isAccessible();
                    if (i3 == 0) { block = 40; continue; }
                case 29:
                    arg1 = api.L6.N.b(arg1);
                    i3 = 0;
                    o3 = null;
                    if (arg1 == null) { block = 32; continue; }
                case 30:
                    arg1 = ((api.L6.KCallableImpl) arg1).getDefaultCaller();
                    if (arg1 == null) { block = 32; continue; }
                case 31:
                    arg1 = ((api.M6.Caller$e) arg1).getMember();
                    block = 33; continue;
                case 32:
                    arg1 = o3;
                case 33:
                    i4 = (arg1 instanceof api.java.lang.reflect.AccessibleObject ? 1 : 0);
                    if (i4 == 0) { block = 35; continue; }
                case 34:
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.reflect.AccessibleObject.class);
                case 35:
                    if (o3 == null) { block = 37; continue; }
                case 36:
                    iA0 = ((api.java.lang.reflect.AccessibleObject) o3).isAccessible();
                    if (iA0 == 0) { block = 40; continue; }
                case 37:
                    arg1 = api.K6.ReflectJvmMapping.getJavaConstructor(o0);
                    if (arg1 == null) { block = 7; continue; }
                case 38:
                    iA0 = ((api.java.lang.reflect.AccessibleObject) arg1).isAccessible();
                    if (iA0 == 0) { block = 40; continue; }
                case 39:
                    block = 7; continue;
                case 40:
                    return i1;
                case 41:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown callable: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o2 = " (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.UnsupportedOperationException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(LI6/c;Z)V */
    public static void setIsAccessible(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.I6.KProperty$g ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I6.KProperty$k.class);
                    o1 = api.K6.ReflectJvmMapping.getJavaField(o0);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(arg2);
                case 4:
                    o0 = api.K6.ReflectJvmMapping.getJavaGetter(o0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(arg2);
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.I6.KProperty$g.class);
                    arg1 = api.K6.ReflectJvmMapping.getJavaSetter(arg1);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    block = 47; continue;
                case 9:
                    ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(arg2);
                    block = 47; continue;
                case 10:
                    i0 = (arg1 instanceof api.I6.KProperty$k ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.I6.KProperty$k.class);
                    o0 = api.K6.ReflectJvmMapping.getJavaField(arg1);
                    if (o0 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(arg2);
                case 14:
                    arg1 = api.K6.ReflectJvmMapping.getJavaGetter(arg1);
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    block = 47; continue;
                case 16:
                    ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(arg2);
                    block = 47; continue;
                case 17:
                    i0 = (arg1 instanceof api.I6.KProperty$b ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 18:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I6.KProperty$b.class);
                    o0 = ((api.I6.KProperty$a$k$a) o0).getProperty();
                    o0 = api.K6.ReflectJvmMapping.getJavaField(o0);
                    if (o0 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(arg2);
                case 21:
                    arg1 = bridge.Runtime.cast(arg1, api.I6.KFunction.class);
                    arg1 = api.K6.ReflectJvmMapping.getJavaMethod(arg1);
                    if (arg1 != null) { block = 23; continue; }
                case 22:
                    block = 47; continue;
                case 23:
                    ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(arg2);
                    block = 47; continue;
                case 24:
                    i0 = (arg1 instanceof api.I6.KProperty$a$g$a ? 1 : 0);
                    if (i0 == 0) { block = 31; continue; }
                case 25:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I6.KProperty$a$g$a.class);
                    o0 = ((api.I6.KProperty$a$k$a) o0).getProperty();
                    o0 = api.K6.ReflectJvmMapping.getJavaField(o0);
                    if (o0 != null) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(arg2);
                case 28:
                    arg1 = bridge.Runtime.cast(arg1, api.I6.KFunction.class);
                    arg1 = api.K6.ReflectJvmMapping.getJavaMethod(arg1);
                    if (arg1 != null) { block = 30; continue; }
                case 29:
                    block = 47; continue;
                case 30:
                    ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(arg2);
                    block = 47; continue;
                case 31:
                    i0 = (arg1 instanceof api.I6.KFunction ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 32:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I6.KFunction.class);
                    o1 = api.K6.ReflectJvmMapping.getJavaMethod(o0);
                    if (o1 != null) { block = 34; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(arg2);
                case 35:
                    arg1 = api.L6.N.b(arg1);
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 38; continue; }
                case 36:
                    arg1 = ((api.L6.KCallableImpl) arg1).getDefaultCaller();
                    if (arg1 == null) { block = 38; continue; }
                case 37:
                    arg1 = ((api.M6.Caller$e) arg1).getMember();
                    block = 39; continue;
                case 38:
                    arg1 = o1;
                case 39:
                    i2 = (arg1 instanceof api.java.lang.reflect.AccessibleObject ? 1 : 0);
                    if (i2 == 0) { block = 41; continue; }
                case 40:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.reflect.AccessibleObject.class);
                case 41:
                    if (o1 != null) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    iA0 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(iA0);
                case 44:
                    arg1 = api.K6.ReflectJvmMapping.getJavaConstructor(o0);
                    if (arg1 != null) { block = 46; continue; }
                case 45:
                    block = 47; continue;
                case 46:
                    ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(arg2);
                case 47:
                    return;
                case 48:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown callable: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o1 = " (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }
}
