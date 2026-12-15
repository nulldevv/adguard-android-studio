package lowered.I6;

/** TypesJVM.kt (I6.s) */
public final class TypesJVM$s {
    /** Ljava/lang/Class; */
    public Object rawType;
    /** Ljava/lang/reflect/Type; */
    public Object ownerType;
    /** [Ljava/lang/reflect/Type; */
    public Object[] typeArguments;

    /** <init>(Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/util/List;)V */
    public static void initialize(Object self, Object rawType, Object ownerType, Object typeArguments) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "rawType";
        api.kotlin.jvm.internal.Intrinsics.f(rawType, o0);
        o0 = "typeArguments";
        api.kotlin.jvm.internal.Intrinsics.f(typeArguments, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I6.TypesJVM$s) self).rawType = rawType;
        ((api.I6.TypesJVM$s) self).ownerType = ownerType;
        iA1 = 0;
        rawType = null;
        rawType = new api.java.lang.reflect.Type[iA1];
        rawType = ((api.java.util.Collection) typeArguments).toArray(rawType);
        rawType = bridge.Runtime.cast(rawType, api.java.lang.reflect.Type[].class);
        ((api.I6.TypesJVM$s) self).typeArguments = rawType;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.java.lang.reflect.ParameterizedType ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.I6.TypesJVM$s) self).rawType;
                    other = bridge.Runtime.cast(other, api.java.lang.reflect.ParameterizedType.class);
                    o1 = ((api.java.lang.reflect.ParameterizedType) other).getRawType();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.I6.TypesJVM$s) self).ownerType;
                    o1 = ((api.java.lang.reflect.ParameterizedType) other).getOwnerType();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.I6.TypesJVM$s) self).getActualTypeArguments();
                    other = ((api.java.lang.reflect.ParameterizedType) other).getActualTypeArguments();
                    iA1 = api.java.util.Arrays.$equals$2(o0, other);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    other = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** getActualTypeArguments()[Ljava/lang/reflect/Type; */
    public static Object getActualTypeArguments(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I6.TypesJVM$s) self).typeArguments;
        return o0;
    }

    /** getOwnerType()Ljava/lang/reflect/Type; */
    public static Object getOwnerType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I6.TypesJVM$s) self).ownerType;
        return o0;
    }

    /** getRawType()Ljava/lang/reflect/Type; */
    public static Object getRawType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I6.TypesJVM$s) self).rawType;
        return o0;
    }

    /** getTypeName()Ljava/lang/String; */
    public static Object getTypeName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o10).$init();
                    o0 = ((api.I6.TypesJVM$s) self).ownerType;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.I6.TypesJVM$u.b(o0);
                    ((api.java.lang.StringBuilder) o10).append(o0);
                    o0 = "$";
                    ((api.java.lang.StringBuilder) o10).append(o0);
                    o0 = ((api.I6.TypesJVM$s) self).rawType;
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                    ((api.java.lang.StringBuilder) o10).append(o0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.I6.TypesJVM$s) self).rawType;
                    o0 = api.I6.TypesJVM$u.b(o0);
                    ((api.java.lang.StringBuilder) o10).append(o0);
                case 3:
                    o0 = ((api.I6.TypesJVM$s) self).typeArguments;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 1;
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    i1 = i1 ^ i2;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o7 = api.I6.TypesJVM$a$s$a.e;
                    i8 = 50;
                    i9 = 0;
                    o9 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = "<";
                    o4 = ">";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = o10;
                    api.n6.i.X(o0, o1, o2, o3, o4, i5, o6, o7, i8, o9);
                case 8:
                    o0 = ((api.java.lang.StringBuilder) o10).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I6.TypesJVM$s) self).rawType;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    o1 = ((api.I6.TypesJVM$s) self).ownerType;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 ^ i1;
                    o1 = ((api.I6.TypesJVM$s) self).getActualTypeArguments();
                    i1 = api.java.util.Arrays.$hashCode(o1);
                    i0 = i0 ^ i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I6.TypesJVM$s) self).getTypeName();
        return o0;
    }
}
