package lowered.com.fasterxml.jackson.databind.util;

/** ArrayBuilders.java (com.fasterxml.jackson.databind.util.ArrayBuilders) */
public final class ArrayBuilders {
    /** Lcom/fasterxml/jackson/databind/util/ArrayBuilders$BooleanBuilder; */
    public Object _booleanBuilder;
    /** Lcom/fasterxml/jackson/databind/util/ArrayBuilders$ByteBuilder; */
    public Object _byteBuilder;
    /** Lcom/fasterxml/jackson/databind/util/ArrayBuilders$DoubleBuilder; */
    public Object _doubleBuilder;
    /** Lcom/fasterxml/jackson/databind/util/ArrayBuilders$FloatBuilder; */
    public Object _floatBuilder;
    /** Lcom/fasterxml/jackson/databind/util/ArrayBuilders$IntBuilder; */
    public Object _intBuilder;
    /** Lcom/fasterxml/jackson/databind/util/ArrayBuilders$LongBuilder; */
    public Object _longBuilder;
    /** Lcom/fasterxml/jackson/databind/util/ArrayBuilders$ShortBuilder; */
    public Object _shortBuilder;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._booleanBuilder = o0;
        ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._byteBuilder = o0;
        ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._shortBuilder = o0;
        ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._intBuilder = o0;
        ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._longBuilder = o0;
        ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._floatBuilder = o0;
        ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._doubleBuilder = o0;
        return;
    }

    /** arrayToSet([Ljava/lang/Object;)Ljava/util/HashSet; */
    public static Object arrayToSet(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init(i0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i0) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) arg1)[i2];
                    ((api.java.util.HashSet) o1).add(o3);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return o1;
                case 5:
                    arg1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) arg1).$init();
                    return arg1;
            }
        }
    }

    /** getArrayComparator(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getArrayComparator(Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0;
        i0 = api.java.lang.reflect.Array.getLength(arg1);
        o1 = ((api.java.lang.Object) arg1).$getClass();
        o2 = api.com.fasterxml.jackson.databind.util.ArrayBuilders$1.$allocate();
        ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$1) o2).$init(o1, i0, arg1);
        return o2;
    }

    /** insertInListNoDup([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object insertInListNoDup(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = 1;
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i2];
                    if (o4 != arg2) { block = 8; continue; }
                case 3:
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    o4 = ((api.java.lang.Object) arg1).$getClass();
                    o4 = ((api.java.lang.Class) o4).getComponentType();
                    o4 = api.java.lang.reflect.Array.newInstance(o4, i0);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Object[].class);
                    api.java.lang.System.arraycopy(arg1, i1, o4, i3, i2);
                    ((Object[]) o4)[i1] = arg2;
                    i2 = i2 + i3;
                    i0 = i0 - i2;
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    api.java.lang.System.arraycopy(arg1, i2, o4, i2, i0);
                case 7:
                    return o4;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o2 = ((api.java.lang.Class) o2).getComponentType();
                    i4 = i0 + 1;
                    o2 = api.java.lang.reflect.Array.newInstance(o2, i4);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Object[].class);
                    if (i0 <= 0) { block = 11; continue; }
                case 10:
                    api.java.lang.System.arraycopy(arg1, i1, o2, i3, i0);
                case 11:
                    ((Object[]) o2)[i1] = arg2;
                    return o2;
            }
        }
    }

    /** getBooleanBuilder()Lcom/fasterxml/jackson/databind/util/ArrayBuilders$BooleanBuilder; */
    public static Object getBooleanBuilder(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._booleanBuilder;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ArrayBuilders$BooleanBuilder.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$BooleanBuilder) o0).$init();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._booleanBuilder = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._booleanBuilder;
                    return o0;
            }
        }
    }

    /** getByteBuilder()Lcom/fasterxml/jackson/databind/util/ArrayBuilders$ByteBuilder; */
    public static Object getByteBuilder(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._byteBuilder;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ArrayBuilders$ByteBuilder.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$ByteBuilder) o0).$init();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._byteBuilder = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._byteBuilder;
                    return o0;
            }
        }
    }

    /** getDoubleBuilder()Lcom/fasterxml/jackson/databind/util/ArrayBuilders$DoubleBuilder; */
    public static Object getDoubleBuilder(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._doubleBuilder;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ArrayBuilders$DoubleBuilder.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$DoubleBuilder) o0).$init();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._doubleBuilder = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._doubleBuilder;
                    return o0;
            }
        }
    }

    /** getFloatBuilder()Lcom/fasterxml/jackson/databind/util/ArrayBuilders$FloatBuilder; */
    public static Object getFloatBuilder(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._floatBuilder;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ArrayBuilders$FloatBuilder.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$FloatBuilder) o0).$init();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._floatBuilder = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._floatBuilder;
                    return o0;
            }
        }
    }

    /** getIntBuilder()Lcom/fasterxml/jackson/databind/util/ArrayBuilders$IntBuilder; */
    public static Object getIntBuilder(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._intBuilder;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ArrayBuilders$IntBuilder.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$IntBuilder) o0).$init();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._intBuilder = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._intBuilder;
                    return o0;
            }
        }
    }

    /** getLongBuilder()Lcom/fasterxml/jackson/databind/util/ArrayBuilders$LongBuilder; */
    public static Object getLongBuilder(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._longBuilder;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ArrayBuilders$LongBuilder.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$LongBuilder) o0).$init();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._longBuilder = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._longBuilder;
                    return o0;
            }
        }
    }

    /** getShortBuilder()Lcom/fasterxml/jackson/databind/util/ArrayBuilders$ShortBuilder; */
    public static Object getShortBuilder(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._shortBuilder;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ArrayBuilders$ShortBuilder.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$ShortBuilder) o0).$init();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._shortBuilder = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) self)._shortBuilder;
                    return o0;
            }
        }
    }
}
