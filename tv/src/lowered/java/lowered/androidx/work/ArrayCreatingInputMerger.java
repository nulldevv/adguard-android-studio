package lowered.androidx.work;

/** androidx.work.ArrayCreatingInputMerger */
public final class ArrayCreatingInputMerger {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.work.InputMerger) self).$init();
        return;
    }

    /** concatenateArrayAndNonArray(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object concatenateArrayAndNonArray(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.java.lang.reflect.Array.getLength(arg1);
        i1 = i0 + 1;
        arg3 = api.java.lang.reflect.Array.newInstance(arg3, i1);
        i1 = 0;
        o1 = null;
        api.java.lang.System.arraycopy(arg1, i1, arg3, i1, i0);
        api.java.lang.reflect.Array.set(arg3, i0, arg2);
        arg1 = "newArray";
        api.kotlin.jvm.internal.p.e(arg3, arg1);
        return arg3;
    }

    /** concatenateArrays(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object concatenateArrays(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        i0 = api.java.lang.reflect.Array.getLength(arg1);
        i1 = api.java.lang.reflect.Array.getLength(arg2);
        o2 = ((api.java.lang.Object) arg1).$getClass();
        o2 = ((api.java.lang.Class) o2).getComponentType();
        api.kotlin.jvm.internal.p.c(o2);
        i3 = i0 + i1;
        o2 = api.java.lang.reflect.Array.newInstance(o2, i3);
        i3 = 0;
        o3 = null;
        api.java.lang.System.arraycopy(arg1, i3, o2, i3, i0);
        api.java.lang.System.arraycopy(arg2, i3, o2, i0, i1);
        arg1 = "newArray";
        api.kotlin.jvm.internal.p.e(o2, arg1);
        return o2;
    }

    /** createArrayFor(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object createArrayFor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        arg2 = api.java.lang.reflect.Array.newInstance(arg2, i0);
        i0 = 0;
        o0 = null;
        api.java.lang.reflect.Array.set(arg2, i0, arg1);
        arg1 = "newArray";
        api.kotlin.jvm.internal.p.e(arg2, arg1);
        return arg2;
    }

    /** merge(Ljava/util/List;)Landroidx/work/Data; */
    public static Object merge(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "inputs";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.androidx.work.Data$Builder.$allocate();
                    ((api.androidx.work.Data$Builder) o0).$init();
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.work.Data.class);
                    o2 = ((api.androidx.work.Data) o2).getKeyValueMap();
                    o3 = "input.keyValueMap";
                    api.kotlin.jvm.internal.p.e(o2, o3);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o5 = ((api.java.lang.Object) o3).$getClass();
                    block = 7; continue;
                case 6:
                    o5 = api.java.lang.String.class;
                case 7:
                    o6 = ((api.java.util.Map) o1).get(o4);
                    o7 = "key";
                    api.kotlin.jvm.internal.p.e(o4, o7);
                    if (o6 != null) { block = 11; continue; }
                case 8:
                    i6 = ((api.java.lang.Class) o5).isArray();
                    if (i6 == 0) { block = 10; continue; }
                case 9:
                    block = 15; continue;
                case 10:
                    o3 = ((api.androidx.work.ArrayCreatingInputMerger) self).createArrayFor(o3, o5);
                    block = 15; continue;
                case 11:
                    o7 = ((api.java.lang.Object) o6).$getClass();
                    i8 = api.kotlin.jvm.internal.p.a(o7, o5);
                    if (i8 == 0) { block = 13; continue; }
                case 12:
                    o5 = "value";
                    api.kotlin.jvm.internal.p.e(o3, o5);
                    o3 = ((api.androidx.work.ArrayCreatingInputMerger) self).concatenateArrays(o6, o3);
                    block = 15; continue;
                case 13:
                    o7 = ((api.java.lang.Class) o7).getComponentType();
                    i7 = api.kotlin.jvm.internal.p.a(o7, o5);
                    if (i7 == 0) { block = 16; continue; }
                case 14:
                    o3 = ((api.androidx.work.ArrayCreatingInputMerger) self).concatenateArrayAndNonArray(o6, o3, o5);
                case 15:
                    o5 = "if (existingValue == nul\u2026      }\n                }";
                    api.kotlin.jvm.internal.p.e(o3, o5);
                    ((api.java.util.Map) o1).put(o4, o3);
                    block = 3; continue;
                case 16:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
                case 17:
                    ((api.androidx.work.Data$Builder) o0).putAll(o1);
                    arg1 = ((api.androidx.work.Data$Builder) o0).build();
                    o0 = "output.build()";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    return arg1;
            }
        }
    }
}
