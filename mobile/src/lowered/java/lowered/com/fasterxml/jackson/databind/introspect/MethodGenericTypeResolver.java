package lowered.com.fasterxml.jackson.databind.introspect;

/** com.fasterxml.jackson.databind.introspect.MethodGenericTypeResolver */
public final class MethodGenericTypeResolver {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** bindMethodTypeParameters(Ljava/lang/reflect/Method;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;)Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object bindMethodTypeParameters(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.reflect.Method) arg1).getTypeParameters();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 31; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getBindings();
                    i1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o1).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 31; continue;
                case 3:
                    arg1 = ((api.java.lang.reflect.Method) arg1).getGenericReturnType();
                    i1 = (arg1 instanceof api.java.lang.reflect.ParameterizedType ? 1 : 0);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.ParameterizedType.class);
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o3 = ((api.java.lang.reflect.ParameterizedType) arg1).getRawType();
                    i1 = api.java.util.Objects.$equals(o1, o3);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return o2;
                case 7:
                    arg1 = ((api.java.lang.reflect.ParameterizedType) arg1).getActualTypeArguments();
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    i4 = 0;
                    o4 = null;
                case 8:
                    i5 = java.lang.reflect.Array.getLength(arg1);
                    if (i4 >= i5) { block = 28; continue; }
                case 9:
                    o5 = ((Object[]) arg1)[i4];
                    o5 = api.com.fasterxml.jackson.databind.introspect.MethodGenericTypeResolver.maybeGetTypeVariable(o5);
                    if (o5 == null) { block = 27; continue; }
                case 10:
                    o5 = ((api.java.lang.reflect.TypeVariable) o5).getName();
                    if (o5 != null) { block = 12; continue; }
                case 11:
                    return o2;
                case 12:
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getBindings();
                    o6 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o6).getBoundType(i4);
                    if (o6 != null) { block = 14; continue; }
                case 13:
                    return o2;
                case 14:
                    o7 = api.com.fasterxml.jackson.databind.introspect.MethodGenericTypeResolver.findByName(o0, o5);
                    if (o7 != null) { block = 16; continue; }
                case 15:
                    return o2;
                case 16:
                    o7 = ((api.java.lang.reflect.TypeVariable) o7).getBounds();
                    i7 = api.com.fasterxml.jackson.databind.introspect.MethodGenericTypeResolver.pessimisticallyValidateBounds(arg3, o6, o7);
                    if (i7 == 0) { block = 27; continue; }
                case 17:
                    i7 = ((api.java.util.ArrayList) o1).indexOf(o5);
                    i8 = -1;
                    if (i7 == i8) { block = 26; continue; }
                case 18:
                    o5 = ((api.java.util.ArrayList) o3).get(i7);
                    o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.databind.JavaType.class);
                    i8 = ((api.com.fasterxml.jackson.databind.JavaType) o6).$equals(o5);
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    block = 27; continue;
                case 20:
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) o6).getRawClass();
                    i8 = ((api.com.fasterxml.jackson.databind.JavaType) o5).isTypeOrSubTypeOf(o8);
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) o5).getRawClass();
                    i5 = ((api.com.fasterxml.jackson.databind.JavaType) o6).isTypeOrSubTypeOf(o5);
                    if (i8 != 0) { block = 23; continue; }
                case 21:
                    if (i5 != 0) { block = 23; continue; }
                case 22:
                    return o2;
                case 23:
                    i8 = i8 ^ i5;
                    if (i8 == 0) { block = 27; continue; }
                case 24:
                    if (i5 == 0) { block = 27; continue; }
                case 25:
                    ((api.java.util.ArrayList) o3).set(i7, o6);
                    block = 27; continue;
                case 26:
                    ((api.java.util.ArrayList) o1).add(o5);
                    ((api.java.util.ArrayList) o3).add(o6);
                case 27:
                    i4 = i4 + 1;
                    block = 8; continue;
                case 28:
                    iA0 = ((api.java.util.ArrayList) o1).isEmpty();
                    if (iA0 == 0) { block = 30; continue; }
                case 29:
                    return o2;
                case 30:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.create(o1, o3);
                    return arg1;
                case 31:
                    return o2;
            }
        }
    }

    /** findByName([Ljava/lang/reflect/TypeVariable;Ljava/lang/String;)Ljava/lang/reflect/TypeVariable; */
    public static Object findByName(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i1) { block = 8; continue; }
                case 5:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.java.lang.reflect.TypeVariable) o3).getName();
                    i4 = ((api.java.lang.String) arg2).$equals(o4);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    return o3;
                case 7:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** maybeGetParameterizedType(Ljava/lang/reflect/Type;)Ljava/lang/reflect/ParameterizedType; */
    public static Object maybeGetParameterizedType(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.reflect.ParameterizedType ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.ParameterizedType.class);
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.reflect.WildcardType ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.WildcardType.class);
                    o0 = ((api.java.lang.reflect.WildcardType) arg1).getLowerBounds();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    arg1 = ((api.java.lang.reflect.WildcardType) arg1).getUpperBounds();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 1;
                    if (i0 != i2) { block = 7; continue; }
                case 6:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((Object[]) arg1)[i0];
                    arg1 = api.com.fasterxml.jackson.databind.introspect.MethodGenericTypeResolver.maybeGetParameterizedType(arg1);
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** maybeGetTypeVariable(Ljava/lang/reflect/Type;)Ljava/lang/reflect/TypeVariable; */
    public static Object maybeGetTypeVariable(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.reflect.TypeVariable ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.TypeVariable.class);
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.reflect.WildcardType ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.WildcardType.class);
                    o0 = ((api.java.lang.reflect.WildcardType) arg1).getLowerBounds();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    arg1 = ((api.java.lang.reflect.WildcardType) arg1).getUpperBounds();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 1;
                    if (i0 != i2) { block = 7; continue; }
                case 6:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((Object[]) arg1)[i0];
                    arg1 = api.com.fasterxml.jackson.databind.introspect.MethodGenericTypeResolver.maybeGetTypeVariable(arg1);
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** narrowMethodTypeParameters(Ljava/lang/reflect/Method;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/type/TypeFactory;Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;)Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext; */
    public static Object narrowMethodTypeParameters(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.MethodGenericTypeResolver.bindMethodTypeParameters(arg1, arg2, arg4);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg4 = api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext$Basic.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext$Basic) arg4).$init(arg3, arg1);
                case 3:
                    return arg4;
            }
        }
    }

    /** pessimisticallyValidateBound(Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/reflect/Type;)Z */
    public static int pessimisticallyValidateBound(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext) arg1).resolveType(arg3);
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isTypeOrSubTypeOf(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg3 = api.com.fasterxml.jackson.databind.introspect.MethodGenericTypeResolver.maybeGetParameterizedType(arg3);
                    if (arg3 == null) { block = 11; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o2 = ((api.java.lang.reflect.ParameterizedType) arg3).getRawType();
                    i0 = api.java.util.Objects.$equals(o0, o2);
                    if (i0 == 0) { block = 11; continue; }
                case 4:
                    arg3 = ((api.java.lang.reflect.ParameterizedType) arg3).getActualTypeArguments();
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getBindings();
                    i0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg2).size();
                    i2 = java.lang.reflect.Array.getLength(arg3);
                    if (i0 == i2) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i0 = i1;
                case 7:
                    i2 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg2).size();
                    if (i0 >= i2) { block = 11; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg2).getBoundType(i0);
                    o3 = ((Object[]) arg3)[i0];
                    i2 = api.com.fasterxml.jackson.databind.introspect.MethodGenericTypeResolver.pessimisticallyValidateBound(arg1, o2, o3);
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    i0 = i0 + 1;
                    block = 7; continue;
                case 11:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** pessimisticallyValidateBounds(Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Lcom/fasterxml/jackson/databind/JavaType;[Ljava/lang/reflect/Type;)Z */
    public static int pessimisticallyValidateBounds(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg3)[i2];
                    i3 = api.com.fasterxml.jackson.databind.introspect.MethodGenericTypeResolver.pessimisticallyValidateBound(arg1, arg2, o3);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = 1;
                    return iA0;
            }
        }
    }
}
