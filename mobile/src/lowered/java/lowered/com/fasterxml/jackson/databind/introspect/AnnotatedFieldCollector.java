package lowered.com.fasterxml.jackson.databind.introspect;

/** AnnotatedFieldCollector.java (com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) */
public final class AnnotatedFieldCollector {
    public boolean _collectAnnotations;
    /** Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver; */
    public Object _mixInResolver;
    /** Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public Object _typeFactory;

    /** <init>(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/type/TypeFactory;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).$init(arg1);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) self)._typeFactory = arg2;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg3 = null;
                case 2:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) self)._mixInResolver = arg3;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) self)._collectAnnotations = arg4;
                    return;
            }
        }
    }

    /** _addFieldMixIns(Ljava/lang/Class;Ljava/lang/Class;Ljava/util/Map;)V */
    public static void _addFieldMixIns(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.findSuperClasses(arg1, arg2, i0);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 9; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Class.class);
                    arg2 = ((api.java.lang.Class) arg2).getDeclaredFields();
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 1; continue; }
                case 4:
                    o2 = ((Object[]) arg2)[i1];
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) self)._isIncludableField(o2);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    o3 = ((api.java.lang.reflect.Field) o2).getName();
                    o3 = ((api.java.util.Map) arg3).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector$FieldBuilder.class);
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector$FieldBuilder) o3).annotations;
                    o2 = ((api.java.lang.reflect.Field) o2).getDeclaredAnnotations();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectAnnotations(o4, o2);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector$FieldBuilder) o3).annotations = o2;
                case 8:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 9:
                    return;
            }
        }
    }

    /** _findFields(Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/Map;)Ljava/util/Map; */
    public static Object _findFields(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getSuperClass();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o1 = api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext$Basic.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) self)._typeFactory;
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getBindings();
                    ((api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext$Basic) o1).$init(o2, o3);
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) self)._findFields(o1, o0, arg3);
                    o0 = ((api.java.lang.Class) arg2).getDeclaredFields();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 12; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i2];
                    i4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) self)._isIncludableField(o3);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    if (arg3 != null) { block = 8; continue; }
                case 7:
                    arg3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg3).$init();
                case 8:
                    o4 = api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector$FieldBuilder.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector$FieldBuilder) o4).$init(arg1, o3);
                    i5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) self)._collectAnnotations;
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector$FieldBuilder) o4).annotations;
                    o6 = ((api.java.lang.reflect.Field) o3).getDeclaredAnnotations();
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectAnnotations(o5, o6);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector$FieldBuilder) o4).annotations = o5;
                case 10:
                    o3 = ((api.java.lang.reflect.Field) o3).getName();
                    ((api.java.util.Map) arg3).put(o3, o4);
                case 11:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 12:
                    if (arg3 == null) { block = 16; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) self)._mixInResolver;
                    if (arg1 == null) { block = 16; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) arg1).findMixInClassFor(arg2);
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) self)._addFieldMixIns(arg1, arg2, arg3);
                case 16:
                    return arg3;
            }
        }
    }

    /** _isIncludableField(Ljava/lang/reflect/Field;)Z */
    public static int _isIncludableField(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.reflect.Field) arg1).isSynthetic();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    iA1 = ((api.java.lang.reflect.Field) arg1).getModifiers();
                    iA1 = api.java.lang.reflect.Modifier.isStatic(iA1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** collectFields(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;Lcom/fasterxml/jackson/databind/type/TypeFactory;Lcom/fasterxml/jackson/databind/JavaType;Z)Ljava/util/List; */
    public static Object collectFields(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) o0).$init(arg1, arg4, arg3, arg6);
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) o0).collect(arg2, arg5);
        return arg1;
    }

    /** collect(Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/util/List; */
    public static Object collect(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector) self)._findFields(arg1, arg2, o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
                case 2:
                    arg2 = api.java.util.ArrayList.$allocate();
                    i0 = ((api.java.util.Map) arg1).size();
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    arg1 = ((api.java.util.Map) arg1).values();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector$FieldBuilder.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector$FieldBuilder) o0).build();
                    ((api.java.util.List) arg2).add(o0);
                    block = 3; continue;
                case 5:
                    return arg2;
            }
        }
    }
}
