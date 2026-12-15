package lowered.com.fasterxml.jackson.databind.deser.impl;

/** JavaUtilCollectionsDeserializers.java (com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers) */
public final class JavaUtilCollectionsDeserializers {
    /** Ljava/lang/Class; */
    public static Object CLASS_AS_ARRAYS_LIST;
    /** Ljava/lang/Class; */
    public static Object CLASS_SINGLETON_LIST;
    /** Ljava/lang/Class; */
    public static Object CLASS_SINGLETON_MAP;
    /** Ljava/lang/Class; */
    public static Object CLASS_SINGLETON_SET;
    /** Ljava/lang/Class; */
    public static Object CLASS_UNMODIFIABLE_LIST;
    /** Ljava/lang/Class; */
    public static Object CLASS_UNMODIFIABLE_LIST_ALIAS;
    /** Ljava/lang/Class; */
    public static Object CLASS_UNMODIFIABLE_MAP;
    /** Ljava/lang/Class; */
    public static Object CLASS_UNMODIFIABLE_SET;
    public static final int TYPE_AS_LIST = 7;
    public static final int TYPE_SINGLETON_LIST = 2;
    public static final int TYPE_SINGLETON_MAP = 3;
    public static final int TYPE_SINGLETON_SET = 1;
    public static final int TYPE_UNMODIFIABLE_LIST = 5;
    public static final int TYPE_UNMODIFIABLE_MAP = 6;
    public static final int TYPE_UNMODIFIABLE_SET = 4;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o0};
        o0 = api.java.util.Arrays.asList(o0);
        o0 = ((api.java.lang.Object) o0).$getClass();
        api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_AS_ARRAYS_LIST = o0;
        o0 = api.java.lang.Boolean.TRUE;
        o1 = api.java.util.Collections.singleton(o0);
        o2 = ((api.java.lang.Object) o1).$getClass();
        api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_SINGLETON_SET = o2;
        o1 = api.java.util.Collections.unmodifiableSet(o1);
        o1 = ((api.java.lang.Object) o1).$getClass();
        api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_UNMODIFIABLE_SET = o1;
        o0 = api.java.util.Collections.singletonList(o0);
        o1 = ((api.java.lang.Object) o0).$getClass();
        api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_SINGLETON_LIST = o1;
        o0 = api.java.util.Collections.unmodifiableList(o0);
        o0 = ((api.java.lang.Object) o0).$getClass();
        api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_UNMODIFIABLE_LIST = o0;
        o0 = api.java.util.LinkedList.$allocate();
        ((api.java.util.LinkedList) o0).$init();
        o0 = api.java.util.Collections.unmodifiableList(o0);
        o0 = ((api.java.lang.Object) o0).$getClass();
        api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_UNMODIFIABLE_LIST_ALIAS = o0;
        o0 = "a";
        o1 = "b";
        o0 = api.java.util.Collections.singletonMap(o0, o1);
        o1 = ((api.java.lang.Object) o0).$getClass();
        api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_SINGLETON_MAP = o1;
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        o0 = ((api.java.lang.Object) o0).$getClass();
        api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_UNMODIFIABLE_MAP = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** converter(ILcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/deser/impl/JavaUtilCollectionsDeserializers$JavaUtilCollectionsConverter; */
    public static Object converter(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers$JavaUtilCollectionsConverter.$allocate();
        arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).findSuperType(arg3);
        ((api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers$JavaUtilCollectionsConverter) o0).$init(arg1, arg2);
        return o0;
    }

    /** findForCollection(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findForCollection(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_AS_ARRAYS_LIST;
                    iA0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).hasRawClass(arg1);
                    o0 = api.java.util.List.class;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 7;
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.converter(iA0, arg2, o0);
                    block = 13; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_SINGLETON_LIST;
                    iA0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).hasRawClass(arg1);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 2;
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.converter(iA0, arg2, o0);
                    block = 13; continue;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_SINGLETON_SET;
                    iA0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).hasRawClass(arg1);
                    o1 = api.java.util.Set.class;
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    iA0 = 1;
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.converter(iA0, arg2, o1);
                    block = 13; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_UNMODIFIABLE_LIST;
                    iA0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).hasRawClass(arg1);
                    if (iA0 != 0) { block = 12; continue; }
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_UNMODIFIABLE_LIST_ALIAS;
                    iA0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).hasRawClass(arg1);
                    if (iA0 == 0) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_UNMODIFIABLE_SET;
                    iA0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).hasRawClass(arg1);
                    if (iA0 == 0) { block = 11; continue; }
                case 10:
                    iA0 = 4;
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.converter(iA0, arg2, o1);
                    block = 13; continue;
                case 11:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 12:
                    iA0 = 5;
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.converter(iA0, arg2, o0);
                case 13:
                    arg2 = api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** findForMap(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findForMap(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_SINGLETON_MAP;
                    iA0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).hasRawClass(arg1);
                    o0 = api.java.util.Map.class;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 3;
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.converter(iA0, arg2, o0);
                    block = 4; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.CLASS_UNMODIFIABLE_MAP;
                    iA0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).hasRawClass(arg1);
                    if (iA0 == 0) { block = 5; continue; }
                case 3:
                    iA0 = 6;
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.converter(iA0, arg2, o0);
                case 4:
                    arg2 = api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer) arg2).$init(arg1);
                    return arg2;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
