package lowered.A7;

/** TypesJVM.kt (A7.t) */
public final class TypesJVM$t {
    /** LA7/o; */
    public Object typeParameter;

    /** <init>(LA7/o;)V */
    public static void initialize(Object self, Object typeParameter) throws Throwable {
        Object o0 = null;
        o0 = "typeParameter";
        api.kotlin.jvm.internal.Intrinsics.g(typeParameter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.A7.TypesJVM$t) self).typeParameter = typeParameter;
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
                    i0 = (other instanceof api.java.lang.reflect.TypeVariable ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.A7.TypesJVM$t) self).getName();
                    other = bridge.Runtime.cast(other, api.java.lang.reflect.TypeVariable.class);
                    o1 = ((api.java.lang.reflect.TypeVariable) other).getName();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.A7.TypesJVM$t) self).getGenericDeclaration();
                    other = ((api.java.lang.reflect.TypeVariable) other).getGenericDeclaration();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** getBounds()[Ljava/lang/reflect/Type; */
    public static Object getBounds(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A7.TypesJVM$t) self).typeParameter;
                    o0 = ((api.A7.KTypeParameter) o0).getUpperBounds();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.A7.KType.class);
                    i3 = 1;
                    o2 = api.A7.TypesJVM$u.a(o2, i3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.reflect.Type[i0];
                    o0 = ((api.java.util.Collection) o1).toArray(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Type[].class);
                    return o0;
            }
        }
    }

    /** getGenericDeclaration()Ljava/lang/reflect/GenericDeclaration; */
    public static Object getGenericDeclaration(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "getGenericDeclaration() is not yet supported for type variables created from KType: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.A7.TypesJVM$t) self).typeParameter;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        o1 = api.e7.Standard.$allocate();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "An operation is not implemented: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.e7.Standard) o1).$init(o0);
        throw (Throwable) o1;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A7.TypesJVM$t) self).typeParameter;
        o0 = ((api.A7.KTypeParameter) o0).getName();
        return o0;
    }

    /** getTypeName()Ljava/lang/String; */
    public static Object getTypeName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A7.TypesJVM$t) self).getName();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.A7.TypesJVM$t) self).getName();
        i0 = ((api.java.lang.String) o0).$hashCode();
        o1 = ((api.A7.TypesJVM$t) self).getGenericDeclaration();
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 ^ i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A7.TypesJVM$t) self).getTypeName();
        return o0;
    }
}
