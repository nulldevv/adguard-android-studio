package lowered.com.fasterxml.jackson.databind.type;

/** TypeBindings.java (com.fasterxml.jackson.databind.type.TypeBindings) */
public final class TypeBindings {
    /** Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object EMPTY;
    /** [Ljava/lang/String; */
    public static String[] NO_STRINGS;
    /** [Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object[] NO_TYPES;
    public static final long serialVersionUID = 1L;
    public int _hashCode;
    /** [Ljava/lang/String; */
    public String[] _names;
    /** [Lcom/fasterxml/jackson/databind/JavaType; */
    public Object[] _types;
    /** [Ljava/lang/String; */
    public String[] _unboundVariables;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        i0 = 0;
        o0 = null;
        o1 = new api.java.lang.String[i0];
        api.com.fasterxml.jackson.databind.type.TypeBindings.NO_STRINGS = o1;
        o0 = new api.com.fasterxml.jackson.databind.JavaType[i0];
        api.com.fasterxml.jackson.databind.type.TypeBindings.NO_TYPES = o0;
        o2 = api.com.fasterxml.jackson.databind.type.TypeBindings.$allocate();
        i3 = 0;
        o3 = null;
        ((api.com.fasterxml.jackson.databind.type.TypeBindings) o2).$init(o1, o0, o3);
        api.com.fasterxml.jackson.databind.type.TypeBindings.EMPTY = o2;
        return;
    }

    /** <init>([Ljava/lang/String;[Lcom/fasterxml/jackson/databind/JavaType;[Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.NO_STRINGS;
                case 2:
                    ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._names = arg1;
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.com.fasterxml.jackson.databind.type.TypeBindings.NO_TYPES;
                case 4:
                    ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types = arg2;
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 != i1) { block = 9; continue; }
                case 5:
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (i0 >= iA1) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
                    o1 = ((Object[]) o1)[i0];
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).$hashCode();
                    iA2 = iA2 + i1;
                    i0 = i0 + 1;
                    block = 6; continue;
                case 8:
                    ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._unboundVariables = arg3;
                    ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._hashCode = iA2;
                    return;
                case 9:
                    arg3 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Mismatching names (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg1 = "), types (";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg3).$init(arg1);
                    throw (Throwable) arg3;
            }
        }
    }

    /** create(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object create(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings$TypeParamStash.paramsFor1(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o0);
                case 3:
                    i3 = 1;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.$allocate();
                    o0 = ((Object[]) o0)[i1];
                    o0 = ((api.java.lang.reflect.TypeVariable) o0).getName();
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
                    arg2 = new api.com.fasterxml.jackson.databind.JavaType[] {(api.com.fasterxml.jackson.databind.JavaType) arg2};
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg1).$init(o0, arg2, o1);
                    return arg1;
                case 5:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot create TypeBindings for class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " with 1 type parameter: class expects ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** create(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object create$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings$TypeParamStash.paramsFor2(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o0);
                case 3:
                    i3 = 2;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.$allocate();
                    o1 = ((Object[]) o0)[i1];
                    o1 = ((api.java.lang.reflect.TypeVariable) o1).getName();
                    i2 = 1;
                    o0 = ((Object[]) o0)[i2];
                    o0 = ((api.java.lang.reflect.TypeVariable) o0).getName();
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o0};
                    arg2 = new api.com.fasterxml.jackson.databind.JavaType[] {(api.com.fasterxml.jackson.databind.JavaType) arg2, (api.com.fasterxml.jackson.databind.JavaType) arg3};
                    iA2 = 0;
                    arg3 = null;
                    ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg1).$init(o0, arg2, arg3);
                    return arg1;
                case 5:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Cannot create TypeBindings for class ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = " with 2 type parameters: class expects ";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    ((api.java.lang.StringBuilder) arg3).append(i2);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** create(Ljava/lang/Class;Ljava/util/List;)Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object create$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.NO_TYPES;
                    arg2 = ((api.java.util.List) arg2).toArray(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JavaType[].class);
                    block = 5; continue;
                case 4:
                    arg2 = api.com.fasterxml.jackson.databind.type.TypeBindings.NO_TYPES;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.create$3(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** create(Ljava/lang/Class;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object create$4(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.type.TypeBindings.NO_TYPES;
                    block = 4; continue;
                case 2:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i2 == i1) { block = 18; continue; }
                case 3:
                    i3 = 2;
                    if (i2 == i3) { block = 17; continue; }
                case 4:
                    o2 = ((api.java.lang.Class) arg1).getTypeParameters();
                    if (o2 == null) { block = 10; continue; }
                case 5:
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    i3 = java.lang.reflect.Array.getLength(o2);
                    o4 = new api.java.lang.String[i3];
                case 8:
                    if (i0 >= i3) { block = 11; continue; }
                case 9:
                    o5 = ((Object[]) o2)[i0];
                    o5 = ((api.java.lang.reflect.TypeVariable) o5).getName();
                    ((Object[]) o4)[i0] = o5;
                    i0 = i0 + 1;
                    block = 8; continue;
                case 10:
                    o4 = api.com.fasterxml.jackson.databind.type.TypeBindings.NO_STRINGS;
                case 11:
                    i0 = java.lang.reflect.Array.getLength(o4);
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 == i2) { block = 16; continue; }
                case 12:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot create TypeBindings for class ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = " with ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    iA0 = java.lang.reflect.Array.getLength(arg2);
                    ((api.java.lang.StringBuilder) o2).append(iA0);
                    arg1 = " type parameter";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    iA0 = java.lang.reflect.Array.getLength(arg2);
                    if (iA0 != i1) { block = 14; continue; }
                case 13:
                    arg1 = "";
                    block = 15; continue;
                case 14:
                    arg1 = "s";
                case 15:
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ": class expects ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    iA0 = java.lang.reflect.Array.getLength(o4);
                    ((api.java.lang.StringBuilder) o2).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 16:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg1).$init(o4, arg2, o0);
                    return arg1;
                case 17:
                    o0 = ((Object[]) arg2)[i0];
                    arg2 = ((Object[]) arg2)[i1];
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.create(arg1, o0, arg2);
                    return arg1;
                case 18:
                    arg2 = ((Object[]) arg2)[i0];
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.create$2(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** create(Ljava/util/List;Ljava/util/List;)Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object create$5(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    if (arg2 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.$allocate();
                    o1 = api.com.fasterxml.jackson.databind.type.TypeBindings.NO_STRINGS;
                    arg1 = ((api.java.util.List) arg1).toArray(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    o1 = api.com.fasterxml.jackson.databind.type.TypeBindings.NO_TYPES;
                    arg2 = ((api.java.util.List) arg2).toArray(o1);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JavaType[].class);
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.type.TypeBindings) o0).$init(arg1, arg2, o1);
                    return o0;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.EMPTY;
                    return arg1;
            }
        }
    }

    /** createIfNeeded(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object createIfNeeded(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getTypeParameters();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o0);
                case 3:
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.EMPTY;
                    return arg1;
                case 5:
                    i3 = 1;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.$allocate();
                    o0 = ((Object[]) o0)[i1];
                    o0 = ((api.java.lang.reflect.TypeVariable) o0).getName();
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
                    arg2 = new api.com.fasterxml.jackson.databind.JavaType[] {(api.com.fasterxml.jackson.databind.JavaType) arg2};
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg1).$init(o0, arg2, o1);
                    return arg1;
                case 7:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot create TypeBindings for class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " with 1 type parameter: class expects ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** createIfNeeded(Ljava/lang/Class;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object createIfNeeded$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getTypeParameters();
                    if (o0 == null) { block = 14; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.com.fasterxml.jackson.databind.type.TypeBindings.NO_TYPES;
                case 5:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o2 = new api.java.lang.String[i1];
                    i3 = 0;
                    o3 = null;
                case 6:
                    if (i3 >= i1) { block = 8; continue; }
                case 7:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.java.lang.reflect.TypeVariable) o4).getName();
                    ((Object[]) o2)[i3] = o4;
                    i3 = i3 + 1;
                    block = 6; continue;
                case 8:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 == i0) { block = 13; continue; }
                case 9:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot create TypeBindings for class ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = " with ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    iA0 = java.lang.reflect.Array.getLength(arg2);
                    ((api.java.lang.StringBuilder) o2).append(iA0);
                    arg1 = " type parameter";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    iA0 = java.lang.reflect.Array.getLength(arg2);
                    iA1 = 1;
                    if (iA0 != iA1) { block = 11; continue; }
                case 10:
                    arg1 = "";
                    block = 12; continue;
                case 11:
                    arg1 = "s";
                case 12:
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ": class expects ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 13:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg1).$init(o2, arg2, o0);
                    return arg1;
                case 14:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.EMPTY;
                    return arg1;
            }
        }
    }

    /** emptyBindings()Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object emptyBindings() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.EMPTY;
        return o0;
    }

    /** asKey(Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object asKey(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
        i2 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._hashCode;
        ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) o0).$init(arg1, o1, i2);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.java.lang.Object) self).$getClass();
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.hasClass(arg1, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.TypeBindings.class);
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i3 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg1).size();
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg1)._types;
                    i3 = i2;
                case 7:
                    if (i3 >= i1) { block = 11; continue; }
                case 8:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
                    o5 = ((Object[]) o5)[i3];
                    i4 = ((api.com.fasterxml.jackson.databind.JavaType) o4).$equals(o5);
                    if (i4 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i3 = i3 + 1;
                    block = 7; continue;
                case 11:
                    return i0;
            }
        }
    }

    /** findBoundType(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object findBoundType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._names;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._names;
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.java.lang.String) arg1).$equals(o2);
                    if (i2 == 0) { block = 7; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
                    arg1 = ((Object[]) arg1)[i1];
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType.class);
                    o0 = ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) o0).getSelfReferencedType();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    arg1 = o0;
                case 6:
                    return arg1;
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getBoundName(I)Ljava/lang/String; */
    public static Object getBoundName(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._names;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = ((Object[]) o0)[arg1];
                    return oA1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getBoundType(I)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getBoundType(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = ((Object[]) o0)[arg1];
                    return oA1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getTypeParameters()Ljava/util/List; */
    public static Object getTypeParameters(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptyList();
                    return o0;
                case 2:
                    o0 = api.java.util.Arrays.asList(o0);
                    return o0;
            }
        }
    }

    /** hasUnbound(Ljava/lang/String;)Z */
    public static int hasUnbound(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._unboundVariables;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                case 2:
                    i0 = i0 + -1;
                    if (i0 < 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._unboundVariables;
                    o1 = ((Object[]) o1)[i0];
                    i1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._hashCode;
        return i0;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._names;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    return self;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.EMPTY;
                    return o0;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "<>";
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 60;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 7; continue; }
                case 4:
                    if (i2 <= 0) { block = 6; continue; }
                case 5:
                    i3 = 44;
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                case 6:
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
                    o3 = ((Object[]) o3)[i2];
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getGenericSignature();
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    i1 = 62;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** typeParameterArray()[Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object typeParameterArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
        return o0;
    }

    /** withUnboundVariable(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object withUnboundVariable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._unboundVariables;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                case 3:
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    o0 = new api.java.lang.String[i0];
                    block = 6; continue;
                case 5:
                    i2 = i1 + 1;
                    o0 = api.java.util.Arrays.copyOf$2(o0, i2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                case 6:
                    ((Object[]) o0)[i1] = arg1;
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._names;
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) self)._types;
                    ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg1).$init(o1, o2, o0);
                    return arg1;
            }
        }
    }
}
