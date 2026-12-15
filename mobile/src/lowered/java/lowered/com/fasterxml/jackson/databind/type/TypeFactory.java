package lowered.com.fasterxml.jackson.databind.type;

/** TypeFactory.java (com.fasterxml.jackson.databind.type.TypeFactory) */
public final class TypeFactory {
    /** Ljava/lang/Class; */
    public static Object CLS_BOOL;
    /** Ljava/lang/Class; */
    public static Object CLS_CLASS;
    /** Ljava/lang/Class; */
    public static Object CLS_COMPARABLE;
    /** Ljava/lang/Class; */
    public static Object CLS_ENUM;
    /** Ljava/lang/Class; */
    public static Object CLS_INT;
    /** Ljava/lang/Class; */
    public static Object CLS_JSON_NODE;
    /** Ljava/lang/Class; */
    public static Object CLS_LONG;
    /** Ljava/lang/Class; */
    public static Object CLS_OBJECT;
    /** Ljava/lang/Class; */
    public static Object CLS_STRING;
    /** Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object CORE_TYPE_BOOL;
    /** Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object CORE_TYPE_CLASS;
    /** Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object CORE_TYPE_COMPARABLE;
    /** Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object CORE_TYPE_ENUM;
    /** Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object CORE_TYPE_INT;
    /** Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object CORE_TYPE_JSON_NODE;
    /** Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object CORE_TYPE_LONG;
    /** Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object CORE_TYPE_OBJECT;
    /** Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object CORE_TYPE_STRING;
    /** Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object EMPTY_BINDINGS;
    /** [Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object[] NO_TYPES;
    /** Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object instance;
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/ClassLoader; */
    public Object _classLoader;
    /** [Lcom/fasterxml/jackson/databind/type/TypeModifier; */
    public Object[] _modifiers;
    /** Lcom/fasterxml/jackson/databind/type/TypeParser; */
    public Object _parser;
    /** Lcom/fasterxml/jackson/databind/util/LookupCache; */
    public Object _typeCache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.com.fasterxml.jackson.databind.JavaType[i0];
        api.com.fasterxml.jackson.databind.type.TypeFactory.NO_TYPES = o0;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.$allocate();
        ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).$init();
        api.com.fasterxml.jackson.databind.type.TypeFactory.instance = o0;
        o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.emptyBindings();
        api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS = o0;
        o0 = api.java.lang.String.class;
        api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_STRING = o0;
        o1 = api.java.lang.Object.class;
        api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_OBJECT = o1;
        o2 = api.java.lang.Comparable.class;
        api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_COMPARABLE = o2;
        o3 = api.java.lang.Class.class;
        api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_CLASS = o3;
        o4 = api.java.lang.Enum.class;
        api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_ENUM = o4;
        o5 = api.com.fasterxml.jackson.databind.JsonNode.class;
        api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_JSON_NODE = o5;
        o6 = api.java.lang.Boolean.TYPE;
        api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_BOOL = o6;
        o7 = api.java.lang.Integer.TYPE;
        api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_INT = o7;
        o8 = api.java.lang.Long.TYPE;
        api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_LONG = o8;
        o9 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o9).$init$2(o6);
        api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_BOOL = o9;
        o6 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o6).$init$2(o7);
        api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_INT = o6;
        o6 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o6).$init$2(o8);
        api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_LONG = o6;
        o6 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o6).$init$2(o0);
        api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_STRING = o6;
        o0 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init$2(o1);
        api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_OBJECT = o0;
        o0 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init$2(o2);
        api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_COMPARABLE = o0;
        o0 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init$2(o4);
        api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_ENUM = o0;
        o0 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init$2(o3);
        api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_CLASS = o0;
        o0 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init$2(o5);
        api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_JSON_NODE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/util/LRUMap;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).$init(arg1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/util/LRUMap;Lcom/fasterxml/jackson/databind/type/TypeParser;[Lcom/fasterxml/jackson/databind/type/TypeModifier;Ljava/lang/ClassLoader;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/util/LookupCache;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.util.LRUMap.$allocate();
                    i0 = 16;
                    i1 = 200;
                    ((api.com.fasterxml.jackson.databind.util.LRUMap) arg1).$init(i0, i1);
                case 2:
                    ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._typeCache = arg1;
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeParser.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.TypeParser) arg1).$init(self);
                    ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._parser = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._modifiers = arg1;
                    ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._classLoader = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/util/LookupCache;Lcom/fasterxml/jackson/databind/type/TypeParser;[Lcom/fasterxml/jackson/databind/type/TypeModifier;Ljava/lang/ClassLoader;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.util.LRUMap.$allocate();
                    i0 = 16;
                    i1 = 200;
                    ((api.com.fasterxml.jackson.databind.util.LRUMap) arg1).$init(i0, i1);
                case 2:
                    ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._typeCache = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) arg2).withFactory(self);
                    ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._parser = arg1;
                    ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._modifiers = arg3;
                    ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._classLoader = arg4;
                    return;
            }
        }
    }

    /** _bindingsForSubtype(Lcom/fasterxml/jackson/databind/JavaType;ILjava/lang/Class;Z)Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object _bindingsForSubtype(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null, oA4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = new api.com.fasterxml.jackson.databind.type.PlaceholderForType[arg2];
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= arg2) { block = 3; continue; }
                case 2:
                    o3 = api.com.fasterxml.jackson.databind.type.PlaceholderForType.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) o3).$init(i2);
                    ((Object[]) o0)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o2 = api.com.fasterxml.jackson.databind.type.TypeBindings.create$3(arg3, o0);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o3, arg3, o2);
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).findSuperType(o3);
                    if (o2 == null) { block = 14; continue; }
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._resolveTypePlaceholders(arg1, o2);
                    if (o2 == null) { block = 8; continue; }
                case 5:
                    if (arg4 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    o0 = "Failed to specialize base type ";
                    ((api.java.lang.StringBuilder) oA4).append(o0);
                    arg1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) arg1).toCanonical();
                    ((api.java.lang.StringBuilder) oA4).append(arg1);
                    arg1 = " as ";
                    ((api.java.lang.StringBuilder) oA4).append(arg1);
                    arg1 = ((api.java.lang.Class) arg3).getName();
                    ((api.java.lang.StringBuilder) oA4).append(arg1);
                    arg1 = ", problem: ";
                    ((api.java.lang.StringBuilder) oA4).append(arg1);
                    ((api.java.lang.StringBuilder) oA4).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 8:
                    arg1 = new api.com.fasterxml.jackson.databind.JavaType[arg2];
                case 9:
                    if (i1 >= arg2) { block = 13; continue; }
                case 10:
                    oA4 = ((Object[]) o0)[i1];
                    oA4 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) oA4).actualType();
                    if (oA4 != null) { block = 12; continue; }
                case 11:
                    oA4 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                case 12:
                    ((Object[]) arg1)[i1] = oA4;
                    i1 = i1 + 1;
                    block = 9; continue;
                case 13:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.create$3(arg3, arg1);
                    return arg1;
                case 14:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    arg3 = ((api.java.lang.Class) arg3).getName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg3};
                    arg3 = "Internal error: unable to locate supertype (%s) from resolved subtype %s";
                    arg1 = api.java.lang.String.format(arg3, arg1);
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** _collectionType(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _collectionType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg2).getTypeParameters();
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._unknownType();
                    block = 4; continue;
                case 2:
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 1;
                    if (i1 != i2) { block = 5; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JavaType.class);
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.type.CollectionType.construct(arg1, arg2, arg3, arg4, o0);
                    return arg1;
                case 5:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "Strange Collection type ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ": cannot determine type parameters";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** _mapType(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _mapType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Properties.class;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_STRING;
                case 2:
                    o5 = o0;
                    o6 = o5;
                    block = 11; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg2).getTypeParameters();
                    i1 = ((api.java.util.List) o0).size();
                    if (i1 == 0) { block = 10; continue; }
                case 4:
                    i2 = 2;
                    i3 = 1;
                    if (i1 == i2) { block = 9; continue; }
                case 5:
                    arg3 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    arg4 = api.java.lang.Integer.valueOf(i1);
                    if (i1 != i3) { block = 7; continue; }
                case 6:
                    o0 = "";
                    block = 8; continue;
                case 7:
                    o0 = "s";
                case 8:
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg4, (api.java.lang.Object) o0, (api.java.lang.Object) arg2};
                    arg2 = "Strange Map type %s with %d type parameter%s (%s), can not resolve";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalArgumentException) arg3).$init(arg1);
                    throw (Throwable) arg3;
                case 9:
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.java.util.List) o0).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JavaType.class);
                    o0 = ((api.java.util.List) o0).get(i3);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JavaType.class);
                    o6 = o0;
                    o5 = o1;
                    block = 11; continue;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._unknownType();
                    block = 2; continue;
                case 11:
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    arg1 = api.com.fasterxml.jackson.databind.type.MapType.construct(o1, o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** _referenceType(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _referenceType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg2).getTypeParameters();
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._unknownType();
                    block = 4; continue;
                case 2:
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 1;
                    if (i1 != i2) { block = 5; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JavaType.class);
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.type.ReferenceType.construct(arg1, arg2, arg3, arg4, o0);
                    return arg1;
                case 5:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "Strange Reference type ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ": cannot determine type parameters";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** _resolveTypePlaceholders(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/String; */
    public static Object _resolveTypePlaceholders(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getBindings();
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o0).getTypeParameters();
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getBindings();
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg2).getTypeParameters();
                    i1 = ((api.java.util.List) arg2).size();
                    i2 = ((api.java.util.List) o0).size();
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 17; continue; }
                case 2:
                    o4 = ((api.java.util.List) o0).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.JavaType.class);
                    if (i3 >= i1) { block = 4; continue; }
                case 3:
                    o5 = ((api.java.util.List) arg2).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.databind.JavaType.class);
                    block = 5; continue;
                case 4:
                    o5 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                case 5:
                    i6 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._verifyAndResolvePlaceholders(o4, o5);
                    if (i6 != 0) { block = 16; continue; }
                case 6:
                    o6 = api.java.lang.Object.class;
                    i7 = ((api.com.fasterxml.jackson.databind.JavaType) o4).hasRawClass(o6);
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    block = 16; continue;
                case 8:
                    if (i3 != 0) { block = 12; continue; }
                case 9:
                    i7 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isMapLikeType();
                    if (i7 == 0) { block = 12; continue; }
                case 10:
                    i6 = ((api.com.fasterxml.jackson.databind.JavaType) o5).hasRawClass(o6);
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    i6 = ((api.com.fasterxml.jackson.databind.JavaType) o4).isInterface();
                    if (i6 == 0) { block = 15; continue; }
                case 13:
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) o5).getRawClass();
                    i6 = ((api.com.fasterxml.jackson.databind.JavaType) o4).isTypeOrSuperTypeOf(o6);
                    if (i6 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i3 = i3 + 1;
                    arg1 = api.java.lang.Integer.valueOf(i3);
                    arg2 = api.java.lang.Integer.valueOf(i2);
                    o0 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o4).toCanonical();
                    o1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o5).toCanonical();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2, (api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    arg2 = "Type parameter #%d/%d differs; can not specialize %s with %s";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    return arg1;
                case 16:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 17:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _verifyAndResolvePlaceholders(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Z */
    public static int _verifyAndResolvePlaceholders(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.fasterxml.jackson.databind.type.PlaceholderForType ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.type.PlaceholderForType.class);
                    ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) arg2).actualType(arg1);
                    return i1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    i3 = 0;
                    o3 = null;
                    if (o0 == o2) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getBindings();
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg1).getTypeParameters();
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getBindings();
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg2).getTypeParameters();
                    i0 = ((api.java.util.List) arg1).size();
                    i2 = i3;
                case 5:
                    if (i2 >= i0) { block = 9; continue; }
                case 6:
                    o4 = ((api.java.util.List) arg1).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.JavaType.class);
                    o5 = ((api.java.util.List) arg2).get(i2);
                    o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.databind.JavaType.class);
                    i4 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._verifyAndResolvePlaceholders(o4, o5);
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    return i3;
                case 8:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 9:
                    return i1;
            }
        }
    }

    /** defaultInstance()Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object defaultInstance() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.instance;
        return o0;
    }

    /** rawClass(Ljava/lang/reflect/Type;)Ljava/lang/Class; */
    public static Object rawClass(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.defaultInstance();
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    return arg1;
            }
        }
    }

    /** unknownType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object unknownType() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.defaultInstance();
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0)._unknownType();
        return o0;
    }

    /** _applyModifiers(Ljava/lang/reflect/Type;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _applyModifiers(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._modifiers;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getBindings();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._modifiers;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 5:
                    if (i3 >= i2) { block = 9; continue; }
                case 6:
                    o4 = ((Object[]) o1)[i3];
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeModifier) o4).modifyType(arg2, arg1, o0, self);
                    if (o5 == null) { block = 8; continue; }
                case 7:
                    i3 = i3 + 1;
                    arg2 = o5;
                    block = 5; continue;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = ((api.java.lang.Object) o4).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) o4, (api.java.lang.Object) o0, (api.java.lang.Object) arg2};
                    o0 = "TypeModifier %s (of type %s) return null for type %s";
                    arg2 = api.java.lang.String.format(o0, arg2);
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    return arg2;
            }
        }
    }

    /** _constructSimple(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _constructSimple(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg2).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._findWellKnownSimple(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._newSimpleType(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** _findPrimitive(Ljava/lang/String;)Ljava/lang/Class; */
    public static Object _findPrimitive(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "int";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Integer.TYPE;
                    return arg1;
                case 2:
                    o0 = "long";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.Long.TYPE;
                    return arg1;
                case 4:
                    o0 = "float";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.Float.TYPE;
                    return arg1;
                case 6:
                    o0 = "double";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.java.lang.Double.TYPE;
                    return arg1;
                case 8:
                    o0 = "boolean";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.java.lang.Boolean.TYPE;
                    return arg1;
                case 10:
                    o0 = "byte";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.java.lang.Byte.TYPE;
                    return arg1;
                case 12:
                    o0 = "char";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.java.lang.Character.TYPE;
                    return arg1;
                case 14:
                    o0 = "short";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.java.lang.Short.TYPE;
                    return arg1;
                case 16:
                    o0 = "void";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    arg1 = api.java.lang.Void.TYPE;
                    return arg1;
                case 18:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findWellKnownSimple(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _findWellKnownSimple(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_BOOL;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_BOOL;
                    return arg1;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_INT;
                    if (arg1 != o0) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_INT;
                    return arg1;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_LONG;
                    if (arg1 != o0) { block = 13; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_LONG;
                    return arg1;
                case 7:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_STRING;
                    if (arg1 != o0) { block = 9; continue; }
                case 8:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_STRING;
                    return arg1;
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_OBJECT;
                    if (arg1 != o0) { block = 11; continue; }
                case 10:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_OBJECT;
                    return arg1;
                case 11:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_JSON_NODE;
                    if (arg1 != o0) { block = 13; continue; }
                case 12:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_JSON_NODE;
                    return arg1;
                case 13:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _fromAny(Lcom/fasterxml/jackson/databind/type/ClassStack;Ljava/lang/reflect/Type;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _fromAny(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg2;
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Class.class);
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(arg1, arg3, o0);
                    block = 12; continue;
                case 2:
                    i0 = (arg2 instanceof api.java.lang.reflect.ParameterizedType ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.ParameterizedType.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromParamType(arg1, o0, arg3);
                    block = 12; continue;
                case 4:
                    i0 = (arg2 instanceof api.com.fasterxml.jackson.databind.JavaType ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JavaType.class);
                    return arg2;
                case 6:
                    i0 = (arg2 instanceof api.java.lang.reflect.GenericArrayType ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.GenericArrayType.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromArrayType(arg1, o0, arg3);
                    block = 12; continue;
                case 8:
                    i0 = (arg2 instanceof api.java.lang.reflect.TypeVariable ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.TypeVariable.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromVariable(arg1, o0, arg3);
                    block = 12; continue;
                case 10:
                    i0 = (arg2 instanceof api.java.lang.reflect.WildcardType ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.WildcardType.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromWildcard(arg1, o0, arg3);
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._applyModifiers(arg2, arg1);
                    return arg1;
                case 13:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Unrecognized Type: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    if (arg2 != null) { block = 15; continue; }
                case 14:
                    arg2 = "[null]";
                    block = 16; continue;
                case 15:
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                case 16:
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _fromArrayType(Lcom/fasterxml/jackson/databind/type/ClassStack;Ljava/lang/reflect/GenericArrayType;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _fromArrayType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = ((api.java.lang.reflect.GenericArrayType) arg2).getGenericComponentType();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(arg1, arg2, arg3);
        arg1 = api.com.fasterxml.jackson.databind.type.ArrayType.construct(arg1, arg3);
        return arg1;
    }

    /** _fromClass(Lcom/fasterxml/jackson/databind/type/ClassStack;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _fromClass(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._findWellKnownSimple(arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    if (arg3 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg3).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg3).asKey(arg2);
                    block = 7; continue;
                case 6:
                    o0 = arg2;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._typeCache;
                    o1 = ((api.com.fasterxml.jackson.databind.util.LookupCache) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JavaType.class);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    return o1;
                case 9:
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    arg1 = api.com.fasterxml.jackson.databind.type.ClassStack.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.ClassStack) arg1).$init(arg2);
                    block = 14; continue;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.type.ClassStack) arg1).find(arg2);
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    arg1 = api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType.$allocate();
                    arg3 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
                    ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) arg1).$init(arg2, arg3);
                    ((api.com.fasterxml.jackson.databind.type.ClassStack) o2).addSelfReference(arg1);
                    return arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.ClassStack) arg1).child(arg2);
                case 14:
                    i2 = ((api.java.lang.Class) arg2).isArray();
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    arg2 = ((api.java.lang.Class) arg2).getComponentType();
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(arg1, arg2, arg3);
                    arg2 = api.com.fasterxml.jackson.databind.type.ArrayType.construct(arg2, arg3);
                    block = 29; continue;
                case 16:
                    i2 = ((api.java.lang.Class) arg2).isInterface();
                    if (i2 == 0) { block = 19; continue; }
                case 17:
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._resolveSuperInterfaces(arg1, arg2, arg3);
                    i3 = 0;
                    o3 = null;
                case 18:
                    o10 = o2;
                    o11 = o3;
                    block = 20; continue;
                case 19:
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._resolveSuperClass(arg1, arg2, arg3);
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._resolveSuperInterfaces(arg1, arg2, arg3);
                    block = 18; continue;
                case 20:
                    o2 = api.java.util.Properties.class;
                    if (arg2 != o2) { block = 22; continue; }
                case 21:
                    o9 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_STRING;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = o11;
                    o7 = o10;
                    o8 = o9;
                    o1 = api.com.fasterxml.jackson.databind.type.MapType.construct(o4, o5, o6, o7, o8, o9);
                    block = 24; continue;
                case 22:
                    if (o11 == null) { block = 24; continue; }
                case 23:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o11).refine(arg2, arg3, o11, o10);
                case 24:
                    if (o1 != null) { block = 28; continue; }
                case 25:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = o11;
                    o7 = o10;
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2)._fromWellKnownClass(o3, o4, o5, o6, o7);
                    if (o1 != null) { block = 28; continue; }
                case 26:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = o11;
                    o7 = o10;
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2)._fromWellKnownInterface(o3, o4, o5, o6, o7);
                    if (o1 != null) { block = 28; continue; }
                case 27:
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._newSimpleType(arg2, arg3, o11, o10);
                    block = 29; continue;
                case 28:
                    arg2 = o1;
                case 29:
                    ((api.com.fasterxml.jackson.databind.type.ClassStack) arg1).resolveSelfReferences(arg2);
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).hasHandlers();
                    if (iA1 != 0) { block = 31; continue; }
                case 30:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._typeCache;
                    ((api.com.fasterxml.jackson.databind.util.LookupCache) arg1).putIfAbsent(o0, arg2);
                case 31:
                    return arg2;
            }
        }
    }

    /** _fromParamType(Lcom/fasterxml/jackson/databind/type/ClassStack;Ljava/lang/reflect/ParameterizedType;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _fromParamType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.reflect.ParameterizedType) arg2).getRawType();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    o1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_ENUM;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_ENUM;
                    return arg1;
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_COMPARABLE;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_COMPARABLE;
                    return arg1;
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CLS_CLASS;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_CLASS;
                    return arg1;
                case 6:
                    arg2 = ((api.java.lang.reflect.ParameterizedType) arg2).getActualTypeArguments();
                    i1 = 0;
                    o1 = null;
                    if (arg2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                case 9:
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    arg2 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
                    block = 15; continue;
                case 11:
                    o3 = new api.com.fasterxml.jackson.databind.JavaType[i2];
                case 12:
                    if (i1 >= i2) { block = 14; continue; }
                case 13:
                    o4 = ((Object[]) arg2)[i1];
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(arg1, o4, arg3);
                    ((Object[]) o3)[i1] = o4;
                    i1 = i1 + 1;
                    block = 12; continue;
                case 14:
                    arg2 = api.com.fasterxml.jackson.databind.type.TypeBindings.create$3(o0, o3);
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(arg1, o0, arg2);
                    return arg1;
            }
        }
    }

    /** _fromVariable(Lcom/fasterxml/jackson/databind/type/ClassStack;Ljava/lang/reflect/TypeVariable;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _fromVariable(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.reflect.TypeVariable) arg2).getName();
                    if (arg3 == null) { block = 11; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg3).findBoundType(o0);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    i1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg3).hasUnbound(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_OBJECT;
                    return arg1;
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg3).withUnboundVariable(o0);
                    bridge.Runtime.lock(arg2);
                case 6:
                    try {
                        o0 = ((api.java.lang.reflect.TypeVariable) arg2).getBounds();
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    iA2 = 0;
                    arg2 = null;
                    arg2 = ((Object[]) o0)[iA2];
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(arg1, arg2, arg3);
                    return arg1;
                case 8:
                    arg1 = caughtError;
                case 9:
                    try {
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Null `bindings` passed (type variable \"";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg3 = "\")";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _fromWellKnownClass(Lcom/fasterxml/jackson/databind/type/ClassStack;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _fromWellKnownClass(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
                case 2:
                    arg1 = api.java.util.Map.class;
                    if (arg2 != arg1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._mapType(arg2, arg3, arg4, arg5);
                    return arg1;
                case 4:
                    arg1 = api.java.util.Collection.class;
                    if (arg2 != arg1) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._collectionType(arg2, arg3, arg4, arg5);
                    return arg1;
                case 6:
                    arg1 = api.java.util.concurrent.atomic.AtomicReference.class;
                    if (arg2 != arg1) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._referenceType(arg2, arg3, arg4, arg5);
                    return arg1;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _fromWellKnownInterface(Lcom/fasterxml/jackson/databind/type/ClassStack;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _fromWellKnownInterface(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = java.lang.reflect.Array.getLength(arg5);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA1) { block = 5; continue; }
                case 2:
                    o1 = ((Object[]) arg5)[i0];
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).refine(arg2, arg3, arg4, arg5);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _fromWildcard(Lcom/fasterxml/jackson/databind/type/ClassStack;Ljava/lang/reflect/WildcardType;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _fromWildcard(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg2 = ((api.java.lang.reflect.WildcardType) arg2).getUpperBounds();
        i0 = 0;
        o0 = null;
        arg2 = ((Object[]) arg2)[i0];
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(arg1, arg2, arg3);
        return arg1;
    }

    /** _newSimpleType(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _newSimpleType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init(arg1, arg2, arg3, arg4);
        return o0;
    }

    /** _resolveSuperClass(Lcom/fasterxml/jackson/databind/type/ClassStack;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _resolveSuperClass(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getGenericSuperclass(arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** _resolveSuperInterfaces(Lcom/fasterxml/jackson/databind/type/ClassStack;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;)[Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _resolveSuperInterfaces(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getGenericInterfaces(arg2);
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    o1 = new api.com.fasterxml.jackson.databind.JavaType[i0];
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i0) { block = 6; continue; }
                case 5:
                    o3 = ((Object[]) arg2)[i2];
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(arg1, o3, arg3);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    return o1;
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.NO_TYPES;
                    return arg1;
            }
        }
    }

    /** _unknownType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _unknownType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_OBJECT;
        return o0;
    }

    /** classForName(Ljava/lang/String;)Ljava/lang/Class; */
    public static Object classForName(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.Class.forName(arg1);
        return arg1;
    }

    /** classForName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class; */
    public static Object classForName$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        arg2 = 1;
        arg1 = api.java.lang.Class.forName(arg1, arg2, arg3);
        return arg1;
    }

    /** clearCache()V */
    public static void clearCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._typeCache;
        ((api.com.fasterxml.jackson.databind.util.LookupCache) o0).clear();
        return;
    }

    /** constructArrayType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/ArrayType; */
    public static Object constructArrayType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.type.ArrayType.construct(arg1, o0);
        return arg1;
    }

    /** constructArrayType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/ArrayType; */
    public static Object constructArrayType$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(o0, arg1, o0);
        arg1 = api.com.fasterxml.jackson.databind.type.ArrayType.construct(arg1, o0);
        return arg1;
    }

    /** constructCollectionLikeType(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/CollectionLikeType; */
    public static Object constructCollectionLikeType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = api.com.fasterxml.jackson.databind.type.TypeBindings.createIfNeeded(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o0, arg1, o1);
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.type.CollectionLikeType ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.CollectionLikeType.class);
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.upgradeFrom(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** constructCollectionLikeType(Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/CollectionLikeType; */
    public static Object constructCollectionLikeType$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o0, arg2, o1);
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructCollectionLikeType(arg1, arg2);
        return arg1;
    }

    /** constructCollectionType(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/CollectionType; */
    public static Object constructCollectionType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.createIfNeeded(arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o1, arg1, o0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.type.CollectionType.class);
                    i0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o0).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    o0 = api.java.util.Collection.class;
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) o1).findSuperType(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getContentType();
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) o0).$equals(arg2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2, (api.java.lang.Object) o0};
                    arg2 = "Non-generic Collection class %s did not resolve to something with element type %s but %s ";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalArgumentException) o1).$init(arg1);
                    throw (Throwable) o1;
                case 5:
                    return o1;
            }
        }
    }

    /** constructCollectionType(Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/CollectionType; */
    public static Object constructCollectionType$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o0, arg2, o1);
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructCollectionType$2(arg1, arg2);
        return arg1;
    }

    /** constructFromCanonical(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructFromCanonical(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._parser;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) o0).parse(arg1);
        return arg1;
    }

    /** constructGeneralizedType(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructGeneralizedType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    if (o0 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).findSuperType(arg2);
                    if (o1 != null) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.lang.Class) arg2).isAssignableFrom(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg1};
                    arg2 = "Class %s not a super-type of %s";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg1};
                    arg2 = "Internal error: class %s not included as super-type for %s";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    return o1;
            }
        }
    }

    /** constructMapLikeType(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object constructMapLikeType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = new api.com.fasterxml.jackson.databind.JavaType[] {(api.com.fasterxml.jackson.databind.JavaType) arg2, (api.com.fasterxml.jackson.databind.JavaType) arg3};
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.createIfNeeded$2(arg1, o0);
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o1, arg1, o0);
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.type.MapLikeType ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.MapLikeType.class);
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.type.MapLikeType.upgradeFrom(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** constructMapLikeType(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object constructMapLikeType$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
        i1 = 0;
        o1 = null;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o1, arg2, o0);
        arg3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o1, arg3, o0);
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructMapLikeType(arg1, arg2, arg3);
        return arg1;
    }

    /** constructMapType(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object constructMapType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = new api.com.fasterxml.jackson.databind.JavaType[] {(api.com.fasterxml.jackson.databind.JavaType) arg2, (api.com.fasterxml.jackson.databind.JavaType) arg3};
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.createIfNeeded$2(arg1, o0);
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o1, arg1, o0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.type.MapType.class);
                    i0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o0).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = api.java.util.Map.class;
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) o1).findSuperType(o0);
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getKeyType();
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o2).$equals(arg2);
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getContentType();
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).$equals(arg3);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg3, (api.java.lang.Object) arg2};
                    arg2 = "Non-generic Map class %s did not resolve to something with value type %s but %s ";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 5:
                    arg3 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2, (api.java.lang.Object) o2};
                    arg2 = "Non-generic Map class %s did not resolve to something with key type %s but %s ";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalArgumentException) arg3).$init(arg1);
                    throw (Throwable) arg3;
                case 6:
                    return o1;
            }
        }
    }

    /** constructMapType(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object constructMapType$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Properties.class;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.type.TypeFactory.CORE_TYPE_STRING;
                    arg3 = arg2;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
                    i1 = 0;
                    o1 = null;
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o1, arg2, o0);
                    arg3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o1, arg3, o0);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructMapType$2(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** constructParametricType(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructParametricType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o0, arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._applyModifiers(arg1, arg2);
        return arg1;
    }

    /** constructParametricType(Ljava/lang/Class;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructParametricType$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = api.com.fasterxml.jackson.databind.type.TypeBindings.create$3(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructParametricType(arg1, arg2);
        return arg1;
    }

    /** constructParametricType(Ljava/lang/Class;[Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructParametricType$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    o1 = new api.com.fasterxml.jackson.databind.JavaType[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg2)[i2];
                    o4 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
                    i5 = 0;
                    o5 = null;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o5, o3, o4);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructParametricType$2(arg1, o1);
                    return arg1;
            }
        }
    }

    /** constructParametrizedType(Ljava/lang/Class;Ljava/lang/Class;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructParametrizedType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructParametricType$2(arg1, arg3);
        return arg1;
    }

    /** constructParametrizedType(Ljava/lang/Class;Ljava/lang/Class;[Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructParametrizedType$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructParametricType$3(arg1, arg3);
        return arg1;
    }

    /** constructRawCollectionLikeType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/CollectionLikeType; */
    public static Object constructRawCollectionLikeType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructCollectionLikeType(arg1, o0);
        return arg1;
    }

    /** constructRawCollectionType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/CollectionType; */
    public static Object constructRawCollectionType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructCollectionType$2(arg1, o0);
        return arg1;
    }

    /** constructRawMapLikeType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object constructRawMapLikeType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
        o1 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructMapLikeType(arg1, o0, o1);
        return arg1;
    }

    /** constructRawMapType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object constructRawMapType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
        o1 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructMapType$2(arg1, o0, o1);
        return arg1;
    }

    /** constructReferenceType(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructReferenceType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.create$2(arg1, arg2);
        i1 = 0;
        o1 = null;
        arg1 = api.com.fasterxml.jackson.databind.type.ReferenceType.construct(arg1, o0, o1, o1, arg2);
        return arg1;
    }

    /** constructSimpleType(Ljava/lang/Class;Ljava/lang/Class;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructSimpleType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructSimpleType(arg1, arg3);
        return arg1;
    }

    /** constructSimpleType(Ljava/lang/Class;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructSimpleType$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg2 = api.com.fasterxml.jackson.databind.type.TypeBindings.create$3(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o0, arg1, arg2);
        return arg1;
    }

    /** constructSpecializedType(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructSpecializedType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructSpecializedType(arg1, arg2, i0);
        return arg1;
    }

    /** constructSpecializedType(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;Z)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructSpecializedType$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    if (o0 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = api.java.lang.Object.class;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    oA3 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o2, arg2, oA3);
                    block = 26; continue;
                case 4:
                    i1 = ((api.java.lang.Class) o0).isAssignableFrom(arg2);
                    if (i1 == 0) { block = 27; continue; }
                case 5:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isContainerType();
                    if (i1 == 0) { block = 21; continue; }
                case 6:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isMapLikeType();
                    if (i1 == 0) { block = 12; continue; }
                case 7:
                    o0 = api.java.util.HashMap.class;
                    if (arg2 == o0) { block = 11; continue; }
                case 8:
                    o0 = api.java.util.LinkedHashMap.class;
                    if (arg2 == o0) { block = 11; continue; }
                case 9:
                    o0 = api.java.util.EnumMap.class;
                    if (arg2 == o0) { block = 11; continue; }
                case 10:
                    o0 = api.java.util.TreeMap.class;
                    if (arg2 != o0) { block = 21; continue; }
                case 11:
                    oA3 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getKeyType();
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getContentType();
                    oA3 = api.com.fasterxml.jackson.databind.type.TypeBindings.create(arg2, oA3, o0);
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o2, arg2, oA3);
                    block = 26; continue;
                case 12:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isCollectionLikeType();
                    if (i1 == 0) { block = 21; continue; }
                case 13:
                    o1 = api.java.util.ArrayList.class;
                    if (arg2 == o1) { block = 20; continue; }
                case 14:
                    o1 = api.java.util.LinkedList.class;
                    if (arg2 == o1) { block = 20; continue; }
                case 15:
                    o1 = api.java.util.HashSet.class;
                    if (arg2 == o1) { block = 20; continue; }
                case 16:
                    o1 = api.java.util.TreeSet.class;
                    if (arg2 != o1) { block = 18; continue; }
                case 17:
                    block = 20; continue;
                case 18:
                    o1 = api.java.util.EnumSet.class;
                    if (o0 != o1) { block = 21; continue; }
                case 19:
                    return arg1;
                case 20:
                    oA3 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getContentType();
                    oA3 = api.com.fasterxml.jackson.databind.type.TypeBindings.create$2(arg2, oA3);
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o2, arg2, oA3);
                    block = 26; continue;
                case 21:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getBindings();
                    i0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o0).isEmpty();
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    oA3 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o2, arg2, oA3);
                    block = 26; continue;
                case 23:
                    o0 = ((api.java.lang.Class) arg2).getTypeParameters();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    oA3 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o2, arg2, oA3);
                    block = 26; continue;
                case 25:
                    oA3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._bindingsForSubtype(arg1, i0, arg2, arg3);
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o2, arg2, oA3);
                case 26:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).withHandlersFrom(arg1);
                    return arg1;
                case 27:
                    oA3 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg2);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg1};
                    arg2 = "Class %s not subtype of %s";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalArgumentException) oA3).$init(arg1);
                    throw (Throwable) oA3;
            }
        }
    }

    /** constructType(Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        arg1 = ((api.com.fasterxml.jackson.core.type.TypeReference) arg1).getType();
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(o1, arg1, o0);
        return arg1;
    }

    /** constructType(Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructType$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(o0, arg1, o1);
        return arg1;
    }

    /** constructType(Ljava/lang/reflect/Type;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructType$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
                    block = 9; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getBindings();
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o2 = api.java.lang.Class.class;
                    if (o1 == o2) { block = 8; continue; }
                case 3:
                    o3 = o0;
                    o0 = arg2;
                    arg2 = o3;
                case 4:
                    i1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg2).isEmpty();
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getSuperClass();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getBindings();
                    block = 4; continue;
                case 8:
                    arg2 = o0;
                case 9:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(o0, arg1, arg2);
                    return arg1;
            }
        }
    }

    /** constructType(Ljava/lang/reflect/Type;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructType$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromClass(o1, o0, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._applyModifiers(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(o1, arg1, arg2);
                    return arg1;
            }
        }
    }

    /** constructType(Ljava/lang/reflect/Type;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructType$5(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructType(arg2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructType(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** findClass(Ljava/lang/String;)Ljava/lang/Class; */
    public static Object findClass(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 46;
                    i0 = ((api.java.lang.String) arg1).indexOf(i0);
                    if (i0 >= 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._findPrimitive(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).getClassLoader();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.Thread.currentThread();
                    o0 = ((api.java.lang.Thread) o0).getContextClassLoader();
                case 5:
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).classForName(arg1, i1, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    o0 = caughtError;
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getRootCause(o0);
                    block = 11; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                case 11:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).classForName(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    return arg1;
                case 13:
                    arg1 = caughtError;
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getRootCause(arg1);
                case 15:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(o0);
                    arg1 = api.java.lang.ClassNotFoundException.$allocate();
                    o1 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.ClassNotFoundException) arg1).$init(o1, o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** findTypeParameters(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)[Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object findTypeParameters(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).findSuperType(arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.NO_TYPES;
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getBindings();
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg1).typeParameterArray();
                    return arg1;
            }
        }
    }

    /** findTypeParameters(Ljava/lang/Class;Ljava/lang/Class;)[Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object findTypeParameters$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).findTypeParameters(arg1, arg2);
        return arg1;
    }

    /** findTypeParameters(Ljava/lang/Class;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;)[Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object findTypeParameters$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).constructType$2(arg1, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self).findTypeParameters(arg1, arg2);
        return arg1;
    }

    /** getClassLoader()Ljava/lang/ClassLoader; */
    public static Object getClassLoader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._classLoader;
        return o0;
    }

    /** moreSpecificType(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object moreSpecificType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(o1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return arg2;
                case 8:
                    return arg1;
            }
        }
    }

    /** resolveMemberType(Ljava/lang/reflect/Type;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object resolveMemberType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._fromAny(o0, arg1, arg2);
        return arg1;
    }

    /** uncheckedSimpleType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object uncheckedSimpleType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.EMPTY_BINDINGS;
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._constructSimple(arg1, o0, o1, o1);
        return arg1;
    }

    /** withCache(Lcom/fasterxml/jackson/databind/util/LRUMap;)Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object withCache(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._parser;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._modifiers;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._classLoader;
        ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).$init$2(arg1, o1, o2, o3);
        return o0;
    }

    /** withCache(Lcom/fasterxml/jackson/databind/util/LookupCache;)Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object withCache$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._parser;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._modifiers;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._classLoader;
        ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).$init(arg1, o1, o2, o3);
        return o0;
    }

    /** withClassLoader(Ljava/lang/ClassLoader;)Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object withClassLoader(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._typeCache;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._parser;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._modifiers;
        ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).$init(o1, o2, o3, arg1);
        return o0;
    }

    /** withModifier(Lcom/fasterxml/jackson/databind/type/TypeModifier;)Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object withModifier(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._typeCache;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o0 = o1;
                    block = 5; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._modifiers;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    o0 = new api.com.fasterxml.jackson.databind.type.TypeModifier[i0];
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = arg1;
                    o4 = o1;
                    o1 = o0;
                    o0 = o4;
                    block = 5; continue;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.insertInListNoDup(o2, arg1);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.type.TypeModifier[].class);
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._parser;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) self)._classLoader;
                    ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).$init(o0, o2, o1, o3);
                    return arg1;
            }
        }
    }
}
