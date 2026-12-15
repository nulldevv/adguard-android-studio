package lowered.androidx.work;

/** ArrayCreatingInputMerger.kt (androidx.work.ArrayCreatingInputMerger) */
public final class ArrayCreatingInputMerger {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.work.InputMerger) self).$init();
        return;
    }

    /** concatenateArrayAndNonArray(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object concatenateArrayAndNonArray(Object self, Object array, Object obj, Object valueClass) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.java.lang.reflect.Array.getLength(array);
        i1 = i0 + 1;
        valueClass = api.java.lang.reflect.Array.newInstance(valueClass, i1);
        i1 = 0;
        o1 = null;
        api.java.lang.System.arraycopy(array, i1, valueClass, i1, i0);
        api.java.lang.reflect.Array.set(valueClass, i0, obj);
        array = "newArray";
        api.kotlin.jvm.internal.Intrinsics.f(valueClass, array);
        return valueClass;
    }

    /** concatenateArrays(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object concatenateArrays(Object self, Object array1, Object array2) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        i0 = api.java.lang.reflect.Array.getLength(array1);
        i1 = api.java.lang.reflect.Array.getLength(array2);
        o2 = ((api.java.lang.Object) array1).$getClass();
        o2 = ((api.java.lang.Class) o2).getComponentType();
        api.kotlin.jvm.internal.Intrinsics.d(o2);
        i3 = i0 + i1;
        o2 = api.java.lang.reflect.Array.newInstance(o2, i3);
        i3 = 0;
        o3 = null;
        api.java.lang.System.arraycopy(array1, i3, o2, i3, i0);
        api.java.lang.System.arraycopy(array2, i3, o2, i0, i1);
        array1 = "newArray";
        api.kotlin.jvm.internal.Intrinsics.f(o2, array1);
        return o2;
    }

    /** createArrayFor(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object createArrayFor(Object self, Object obj, Object valueClass) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        valueClass = api.java.lang.reflect.Array.newInstance(valueClass, i0);
        i0 = 0;
        o0 = null;
        api.java.lang.reflect.Array.set(valueClass, i0, obj);
        obj = "newArray";
        api.kotlin.jvm.internal.Intrinsics.f(valueClass, obj);
        return valueClass;
    }

    /** merge(Ljava/util/List;)Landroidx/work/Data; */
    public static Object merge(Object self, Object inputs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "inputs";
                    api.kotlin.jvm.internal.Intrinsics.g(inputs, o0);
                    o0 = api.androidx.work.Data$Builder.$allocate();
                    ((api.androidx.work.Data$Builder) o0).$init();
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    inputs = ((api.java.util.List) inputs).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) inputs).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) inputs).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.work.Data.class);
                    o2 = ((api.androidx.work.Data) o2).getKeyValueMap();
                    o3 = "input.keyValueMap";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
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
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o7);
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
                    i8 = api.kotlin.jvm.internal.Intrinsics.b(o7, o5);
                    if (i8 == 0) { block = 13; continue; }
                case 12:
                    o5 = "value";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o5);
                    o3 = ((api.androidx.work.ArrayCreatingInputMerger) self).concatenateArrays(o6, o3);
                    block = 15; continue;
                case 13:
                    o7 = ((api.java.lang.Class) o7).getComponentType();
                    i7 = api.kotlin.jvm.internal.Intrinsics.b(o7, o5);
                    if (i7 == 0) { block = 16; continue; }
                case 14:
                    o3 = ((api.androidx.work.ArrayCreatingInputMerger) self).concatenateArrayAndNonArray(o6, o3, o5);
                case 15:
                    o5 = "if (existingValue == nul\u2026      }\n                }";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o5);
                    ((api.java.util.Map) o1).put(o4, o3);
                    block = 3; continue;
                case 16:
                    inputs = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) inputs).$init();
                    throw (Throwable) inputs;
                case 17:
                    ((api.androidx.work.Data$Builder) o0).putAll(o1);
                    inputs = ((api.androidx.work.Data$Builder) o0).build();
                    o0 = "output.build()";
                    api.kotlin.jvm.internal.Intrinsics.f(inputs, o0);
                    return inputs;
            }
        }
    }
}
