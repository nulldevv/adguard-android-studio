package lowered.com.fasterxml.jackson.databind.introspect;

/** POJOPropertyBuilder.java (com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) */
public final class POJOPropertyBuilder {
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector$ReferenceProperty; */
    public static Object NOT_REFEFERENCE_PROP;
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public Object _annotationIntrospector;
    /** Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public Object _config;
    /** Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked; */
    public Object _ctorParameters;
    /** Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked; */
    public Object _fields;
    public boolean _forSerialization;
    /** Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked; */
    public Object _getters;
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public Object _internalName;
    /** Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public transient Object _metadata;
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public Object _name;
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector$ReferenceProperty; */
    public transient Object _referenceInfo;
    /** Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked; */
    public Object _setters;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "";
        o0 = api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty.managed(o0);
        api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.NOT_REFEFERENCE_PROP = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;ZLcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        o4 = arg4;
        o5 = arg4;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).$init(o1, o2, i3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;ZLcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) self).$init();
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._config = arg1;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector = arg2;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._internalName = arg4;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._name = arg5;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._forSerialization = arg3;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._config;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._config = o0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._annotationIntrospector;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector = o0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._internalName;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._internalName = o0;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._name = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._fields;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._ctorParameters;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._getters;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._setters;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters = arg2;
        iA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._forSerialization;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._forSerialization = iA1;
        return;
    }

    /** _anyExplicitNames(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;)Z */
    public static int _anyExplicitNames(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).name;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).isNameExplicit;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).next;
                    block = 0; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** _anyExplicits(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;)Z */
    public static int _anyExplicits(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).name;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).hasSimpleName();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).next;
                    block = 0; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** _anyIgnorals(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;)Z */
    public static int _anyIgnorals(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).isMarkedIgnored;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    return iA1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).next;
                    block = 0; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** _anyVisible(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;)Z */
    public static int _anyVisible(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).isVisible;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    return iA1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).next;
                    block = 0; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** _applyAnnotations(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;)Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked; */
    public static Object _applyAnnotations(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).withAnnotations(arg2);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).next;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._applyAnnotations(o1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).withNext(arg2);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).withValue(o0);
                    return arg1;
            }
        }
    }

    /** _explode(Ljava/util/Collection;Ljava/util/Map;Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;)V */
    public static void _explode(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg3;
                case 1:
                    if (o0 == null) { block = 19; continue; }
                case 2:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).name;
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).isNameExplicit;
                    if (i1 == 0) { block = 16; continue; }
                case 3:
                    if (o7 != null) { block = 5; continue; }
                case 4:
                    block = 16; continue;
                case 5:
                    o1 = ((api.java.util.Map) arg2).get(o7);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o8 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._config;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    i4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._forSerialization;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._internalName;
                    o1 = o8;
                    o6 = o7;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1).$init(o2, o3, i4, o5, o6);
                    ((api.java.util.Map) arg2).put(o7, o8);
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (arg3 != o2) { block = 9; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1)._fields;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).withNext(o2);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1)._fields = o2;
                    block = 17; continue;
                case 9:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    if (arg3 != o2) { block = 11; continue; }
                case 10:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1)._getters;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).withNext(o2);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1)._getters = o2;
                    block = 17; continue;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    if (arg3 != o2) { block = 13; continue; }
                case 12:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1)._setters;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).withNext(o2);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1)._setters = o2;
                    block = 17; continue;
                case 13:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    if (arg3 != o2) { block = 15; continue; }
                case 14:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1)._ctorParameters;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).withNext(o2);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1)._ctorParameters = o2;
                    block = 17; continue;
                case 15:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Internal error: mismatched accessors, property: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append$2(self);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 16:
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).isVisible;
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).next;
                    block = 1; continue;
                case 18:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o1 = "Conflicting/ambiguous property name definitions (implicit name ";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._name;
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.name(o1);
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    o1 = "): found multiple explicit names: ";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                    arg1 = ", but also implicit accessor: ";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    ((api.java.lang.StringBuilder) arg3).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 19:
                    return;
            }
        }
    }

    /** _findExplicitNames(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;Ljava/util/Set;)Ljava/util/Set; */
    public static Object _findExplicitNames(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).isNameExplicit;
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).name;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg2 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) arg2).$init();
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).name;
                    ((api.java.util.Set) arg2).add(o0);
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).next;
                    block = 0; continue;
                case 8:
                    return arg2;
            }
        }
    }

    /** _getAllAnnotations(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;)Lcom/fasterxml/jackson/databind/introspect/AnnotationMap; */
    public static Object _getAllAnnotations(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getAllAnnotations();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).next;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getAllAnnotations(arg1);
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotationMap.merge(o0, arg1);
                case 2:
                    return o0;
            }
        }
    }

    /** _mergeAnnotations(I[Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;)Lcom/fasterxml/jackson/databind/introspect/AnnotationMap; */
    public static Object _mergeAnnotations(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((Object[]) arg2)[arg1];
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getAllAnnotations(o0);
                case 1:
                    arg1 = arg1 + 1;
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    if (arg1 >= i1) { block = 4; continue; }
                case 2:
                    o1 = ((Object[]) arg2)[arg1];
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._mergeAnnotations(arg1, arg2);
                    oA1 = api.com.fasterxml.jackson.databind.introspect.AnnotationMap.merge(o0, oA1);
                    return oA1;
                case 4:
                    return o0;
            }
        }
    }

    /** _removeIgnored(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;)Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked; */
    public static Object _removeIgnored(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).withoutIgnored();
                    return arg1;
            }
        }
    }

    /** _removeNonVisible(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;)Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked; */
    public static Object _removeNonVisible(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).withoutNonVisible();
                    return arg1;
            }
        }
    }

    /** _trimByVisibility(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;)Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked; */
    public static Object _trimByVisibility(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).trimByVisibility();
                    return arg1;
            }
        }
    }

    /** merge(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked;)Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$Linked; */
    public static Object merge(Object arg1, Object arg2) throws Throwable {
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
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) arg1).append(arg2);
                    return arg1;
            }
        }
    }

    /** _getSetterInfo(Lcom/fasterxml/jackson/databind/PropertyMetadata;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object _getSetterInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) self).getAccessor();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg2 == null) { block = 24; continue; }
                case 1:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 9; continue; }
                case 2:
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).findMergeInfo(arg2);
                    if (o3 == null) { block = 7; continue; }
                case 4:
                    i1 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo.createForPropertyOverride(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) arg1).withMergeInfo(o1);
                case 6:
                    i1 = i4;
                case 7:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).findSetterInfo(arg2);
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) o3).nonDefaultValueNulls();
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) o3).nonDefaultContentNulls();
                    block = 10; continue;
                case 9:
                    o3 = o2;
                case 10:
                    if (i1 != 0) { block = 13; continue; }
                case 11:
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    if (o3 != null) { block = 25; continue; }
                case 13:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._rawTypeOf(arg2);
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._config;
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o5).getConfigOverride(arg2);
                    o5 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg2).getSetterInfo();
                    if (o5 == null) { block = 18; continue; }
                case 14:
                    if (o2 != null) { block = 16; continue; }
                case 15:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) o5).nonDefaultValueNulls();
                case 16:
                    if (o3 != null) { block = 18; continue; }
                case 17:
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) o5).nonDefaultContentNulls();
                case 18:
                    if (i1 == 0) { block = 25; continue; }
                case 19:
                    if (o0 == null) { block = 25; continue; }
                case 20:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg2).getMergeable();
                    if (arg2 == null) { block = 25; continue; }
                case 21:
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    if (iA2 == 0) { block = 23; continue; }
                case 22:
                    arg2 = api.com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo.createForTypeOverride(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) arg1).withMergeInfo(arg2);
                case 23:
                    i1 = i4;
                    block = 25; continue;
                case 24:
                    o3 = o2;
                case 25:
                    if (i1 != 0) { block = 28; continue; }
                case 26:
                    if (o2 == null) { block = 28; continue; }
                case 27:
                    if (o3 != null) { block = 36; continue; }
                case 28:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._config;
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).getDefaultSetterInfo();
                    if (o2 != null) { block = 30; continue; }
                case 29:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) arg2).nonDefaultValueNulls();
                case 30:
                    if (o3 != null) { block = 32; continue; }
                case 31:
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) arg2).nonDefaultContentNulls();
                case 32:
                    if (i1 == 0) { block = 36; continue; }
                case 33:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._config;
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).getDefaultMergeable();
                    o1 = api.java.lang.Boolean.TRUE;
                    iA2 = ((api.java.lang.Boolean) o1).$equals(arg2);
                    if (iA2 == 0) { block = 36; continue; }
                case 34:
                    if (o0 == null) { block = 36; continue; }
                case 35:
                    arg2 = api.com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo.createForDefaults(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) arg1).withMergeInfo(arg2);
                case 36:
                    if (o2 != null) { block = 38; continue; }
                case 37:
                    if (o3 == null) { block = 39; continue; }
                case 38:
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) arg1).withNulls(o2, o3);
                case 39:
                    return arg1;
            }
        }
    }

    /** _getterPriority(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)I */
    public static int _getterPriority(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getName();
                    o0 = "get";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    i1 = 3;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 <= i1) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    return iA1;
                case 3:
                    o0 = "is";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    iA1 = ((api.java.lang.String) arg1).length();
                    i0 = 2;
                    if (iA1 <= i0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    return i1;
            }
        }
    }

    /** _rawTypeOf(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Class; */
    public static Object _rawTypeOf(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getParameterCount();
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getParameterType(iA1);
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getType();
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    return arg1;
            }
        }
    }

    /** _setterPriority(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)I */
    public static int _setterPriority(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getName();
                    o0 = "set";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.java.lang.String) arg1).length();
                    i0 = 3;
                    if (iA1 <= i0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    return iA1;
                case 3:
                    iA1 = 2;
                    return iA1;
            }
        }
    }

    /** addAll(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder;)V */
    public static void addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._fields;
        o0 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.merge(o0, o1);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields = o0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._ctorParameters;
        o0 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.merge(o0, o1);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters = o0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._getters;
        o0 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.merge(o0, o1);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters = o0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._setters;
        arg1 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.merge(o0, arg1);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters = arg1;
        return;
    }

    /** addCtor(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;Lcom/fasterxml/jackson/databind/PropertyName;ZZZ)V */
    public static void addCtor(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o7 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
        o0 = o7;
        o1 = arg1;
        o3 = arg2;
        i4 = arg3;
        i5 = arg4;
        i6 = arg5;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).$init(o1, o2, o3, i4, i5, i6);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters = o7;
        return;
    }

    /** addField(Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;Lcom/fasterxml/jackson/databind/PropertyName;ZZZ)V */
    public static void addField(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o7 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
        o0 = o7;
        o1 = arg1;
        o3 = arg2;
        i4 = arg3;
        i5 = arg4;
        i6 = arg5;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).$init(o1, o2, o3, i4, i5, i6);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields = o7;
        return;
    }

    /** addGetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Lcom/fasterxml/jackson/databind/PropertyName;ZZZ)V */
    public static void addGetter(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o7 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
        o0 = o7;
        o1 = arg1;
        o3 = arg2;
        i4 = arg3;
        i5 = arg4;
        i6 = arg5;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).$init(o1, o2, o3, i4, i5, i6);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters = o7;
        return;
    }

    /** addSetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Lcom/fasterxml/jackson/databind/PropertyName;ZZZ)V */
    public static void addSetter(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o7 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
        o0 = o7;
        o1 = arg1;
        o3 = arg2;
        i4 = arg3;
        i5 = arg4;
        i6 = arg5;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).$init(o1, o2, o3, i4, i5, i6);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters = o7;
        return;
    }

    /** anyIgnorals()Z */
    public static int anyIgnorals(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyIgnorals(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyIgnorals(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyIgnorals(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyIgnorals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** anyVisible()Z */
    public static int anyVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyVisible(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyVisible(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyVisible(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyVisible(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** compareTo(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._ctorParameters;
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    iA1 = -1;
                    return iA1;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1)._ctorParameters;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getName();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1).getName();
                    iA1 = ((api.java.lang.String) o0).compareTo(arg1);
                    return iA1;
            }
        }
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
        iA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).compareTo(arg1);
        return iA1;
    }

    /** couldDeserialize()Z */
    public static int couldDeserialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** couldSerialize()Z */
    public static int couldSerialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** explode(Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object explode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._explode(arg1, o0, o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._explode(arg1, o0, o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._explode(arg1, o0, o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._explode(arg1, o0, o1);
        arg1 = ((api.java.util.HashMap) o0).values();
        return arg1;
    }

    /** findAccess()Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public static Object findAccess(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$5.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$5) o0).$init(self);
        o1 = api.com.fasterxml.jackson.annotation.JsonProperty$Access.AUTO;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).fromMemberAnnotationsExcept(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonProperty$Access.class);
        return o0;
    }

    /** findExplicitNames()Ljava/util/Set; */
    public static Object findExplicitNames(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._findExplicitNames(o1, o0);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._findExplicitNames(o1, o0);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._findExplicitNames(o1, o0);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._findExplicitNames(o1, o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptySet();
                case 2:
                    return o0;
            }
        }
    }

    /** findInclusion()Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object findInclusion(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) self).getAccessor();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findPropertyInclusion(o0);
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.empty();
                case 5:
                    return o0;
            }
        }
    }

    /** findObjectIdInfo()Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo; */
    public static Object findObjectIdInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$4.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$4) o0).$init(self);
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).fromMemberAnnotations(o0);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo.class);
        return o0;
    }

    /** findReferenceType()Lcom/fasterxml/jackson/databind/AnnotationIntrospector$ReferenceProperty; */
    public static Object findReferenceType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._referenceInfo;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.NOT_REFEFERENCE_PROP;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$2.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$2) o0).$init(self);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).fromMemberAnnotations(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty.class);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o1 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.NOT_REFEFERENCE_PROP;
                    block = 7; continue;
                case 6:
                    o1 = o0;
                case 7:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._referenceInfo = o1;
                    return o0;
            }
        }
    }

    /** findViews()[Ljava/lang/Class; */
    public static Object findViews(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$1.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$1) o0).$init(self);
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).fromMemberAnnotations(o0);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Class[].class);
        return o0;
    }

    /** fromMemberAnnotations(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$WithMember;)Ljava/lang/Object; */
    public static Object fromMemberAnnotations(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._forSerialization;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    if (o0 == null) { block = 9; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                    block = 9; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                case 6:
                    if (o1 != null) { block = 9; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                case 9:
                    if (o1 != null) { block = 12; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                case 12:
                    return o1;
            }
        }
    }

    /** fromMemberAnnotationsExcept(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder$WithMember;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object fromMemberAnnotationsExcept(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._forSerialization;
                    if (i0 == 0) { block = 20; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    if (o0 == arg2) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    if (o0 == arg2) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    if (o0 == null) { block = 15; continue; }
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    if (o0 == arg2) { block = 15; continue; }
                case 14:
                    return o0;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    if (o0 == null) { block = 19; continue; }
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                    if (arg1 == null) { block = 19; continue; }
                case 17:
                    if (arg1 == arg2) { block = 19; continue; }
                case 18:
                    return arg1;
                case 19:
                    return o1;
                case 20:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    if (o0 == null) { block = 24; continue; }
                case 21:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    if (o0 == arg2) { block = 24; continue; }
                case 23:
                    return o0;
                case 24:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    if (o0 == null) { block = 28; continue; }
                case 25:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                    if (o0 == null) { block = 28; continue; }
                case 26:
                    if (o0 == arg2) { block = 28; continue; }
                case 27:
                    return o0;
                case 28:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (o0 == null) { block = 32; continue; }
                case 29:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                    if (o0 == null) { block = 32; continue; }
                case 30:
                    if (o0 == arg2) { block = 32; continue; }
                case 31:
                    return o0;
                case 32:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    if (o0 == null) { block = 36; continue; }
                case 33:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember) arg1).withMember(o0);
                    if (arg1 == null) { block = 36; continue; }
                case 34:
                    if (arg1 == arg2) { block = 36; continue; }
                case 35:
                    return arg1;
                case 36:
                    return o1;
            }
        }
    }

    /** getConstructorParameter()Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter; */
    public static Object getConstructorParameter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) o1).getOwner();
                    i1 = (o1 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter.class);
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).next;
                    if (o0 != null) { block = 2; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter.class);
                    return o0;
            }
        }
    }

    /** getConstructorParameters()Ljava/util/Iterator; */
    public static Object getConstructorParameters(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.emptyIterator();
                    return o0;
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$MemberIterator.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$MemberIterator) o1).$init(o0);
                    return o1;
            }
        }
    }

    /** getField()Lcom/fasterxml/jackson/databind/introspect/AnnotatedField; */
    public static Object getField(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).next;
                case 3:
                    if (o0 == null) { block = 10; continue; }
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) o1).getDeclaringClass();
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) o2).getDeclaringClass();
                    if (o3 == o4) { block = 9; continue; }
                case 5:
                    i5 = ((api.java.lang.Class) o3).isAssignableFrom(o4);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o1 = o2;
                    block = 8; continue;
                case 7:
                    i3 = ((api.java.lang.Class) o4).isAssignableFrom(o3);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).next;
                    block = 3; continue;
                case 9:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Multiple fields representing property \"";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getName();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = "\": ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o1).getFullName();
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = " vs ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o2).getFullName();
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 10:
                    return o1;
            }
        }
    }

    /** getFullName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getFullName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._name;
        return o0;
    }

    /** getGetter()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object getGetter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).next;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    return o0;
                case 4:
                    if (o1 == null) { block = 15; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o2).getDeclaringClass();
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1).value;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o3).getDeclaringClass();
                    if (o2 == o3) { block = 10; continue; }
                case 6:
                    i4 = ((api.java.lang.Class) o2).isAssignableFrom(o3);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    i2 = ((api.java.lang.Class) o3).isAssignableFrom(o2);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1).value;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getterPriority(o2);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getterPriority(o3);
                    if (i2 == i3) { block = 14; continue; }
                case 11:
                    if (i2 >= i3) { block = 13; continue; }
                case 12:
                    o0 = o1;
                case 13:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1).next;
                    block = 4; continue;
                case 14:
                    o2 = api.java.lang.IllegalArgumentException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Conflicting getter definitions for property \"";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getName();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = "\": ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getFullName();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = " vs ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getFullName();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.IllegalArgumentException) o2).$init(o0);
                    throw (Throwable) o2;
                case 15:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).withoutNext();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters = o1;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    return o0;
            }
        }
    }

    /** getInternalName()Ljava/lang/String; */
    public static Object getInternalName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._internalName;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).getSimpleName();
        return o0;
    }

    /** getMetadata()Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object getMetadata(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._metadata;
                    if (o0 != null) { block = 13; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getPrimaryMemberUnchecked();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._metadata = o0;
                    block = 13; continue;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).hasRequiredMarker(o0);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    o2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findPropertyDescription(o0);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).findPropertyIndex(o0);
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    o4 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o4).findPropertyDefaultValue(o0);
                    if (o1 != null) { block = 10; continue; }
                case 4:
                    if (o3 != null) { block = 10; continue; }
                case 5:
                    if (o4 != null) { block = 10; continue; }
                case 6:
                    o1 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) o1).withDescription(o2);
                case 9:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._metadata = o1;
                    block = 11; continue;
                case 10:
                    o1 = api.com.fasterxml.jackson.databind.PropertyMetadata.construct(o1, o2, o3, o4);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._metadata = o1;
                case 11:
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._forSerialization;
                    if (i1 != 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._metadata;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getSetterInfo(o1, o0);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._metadata = o0;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._metadata;
                    return o0;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._name;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).getSimpleName();
                case 3:
                    return o0;
            }
        }
    }

    /** getPrimaryMember()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getPrimaryMember(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._forSerialization;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) self).getAccessor();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) self).getMutator();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) self).getAccessor();
                case 4:
                    return o0;
            }
        }
    }

    /** getPrimaryMemberUnchecked()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getPrimaryMemberUnchecked(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._forSerialization;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    return o0;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    return o0;
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    return o0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    return o0;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    return o0;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    return o0;
                case 14:
                    return o1;
            }
        }
    }

    /** getPrimaryType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getPrimaryType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._forSerialization;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getGetter();
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getField();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getType();
                    return o0;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getConstructorParameter();
                    if (o0 != null) { block = 9; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getSetter();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getParameterType(i1);
                    return o0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getField();
                case 9:
                    if (o0 != null) { block = 12; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getGetter();
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                    return o0;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getType();
                    return o0;
            }
        }
    }

    /** getRawPrimaryType()Ljava/lang/Class; */
    public static Object getRawPrimaryType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getPrimaryType();
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
        return o0;
    }

    /** getSetter()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object getSetter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).next;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    return o0;
                case 4:
                    if (o1 == null) { block = 20; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o2).getDeclaringClass();
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1).value;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o3).getDeclaringClass();
                    if (o2 == o3) { block = 10; continue; }
                case 6:
                    i4 = ((api.java.lang.Class) o2).isAssignableFrom(o3);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 17; continue;
                case 8:
                    i2 = ((api.java.lang.Class) o3).isAssignableFrom(o2);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1).value;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setterPriority(o2);
                    i5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setterPriority(o3);
                    if (i4 == i5) { block = 13; continue; }
                case 11:
                    if (i4 >= i5) { block = 18; continue; }
                case 12:
                    block = 17; continue;
                case 13:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    if (o4 == null) { block = 19; continue; }
                case 14:
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._config;
                    o4 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o4).resolveSetterConflict(o5, o3, o2);
                    if (o4 != o3) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    if (o4 != o2) { block = 19; continue; }
                case 17:
                    o0 = o1;
                case 18:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1).next;
                    block = 4; continue;
                case 19:
                    o2 = api.java.lang.IllegalArgumentException.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getName();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getFullName();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1).value;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getFullName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "Conflicting setter definitions for property \"%s\": %s vs %s";
                    o0 = api.java.lang.String.format(o1, o0);
                    ((api.java.lang.IllegalArgumentException) o2).$init(o0);
                    throw (Throwable) o2;
                case 20:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).withoutNext();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters = o1;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o0).value;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    return o0;
            }
        }
    }

    /** getWrapperName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getWrapperName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getPrimaryMember();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._annotationIntrospector;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findWrapperName(o0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** hasConstructorParameter()Z */
    public static int hasConstructorParameter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    if (o0 == null) { block = 2; continue; }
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

    /** hasField()Z */
    public static int hasField(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (o0 == null) { block = 2; continue; }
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

    /** hasGetter()Z */
    public static int hasGetter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    if (o0 == null) { block = 2; continue; }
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

    /** hasName(Lcom/fasterxml/jackson/databind/PropertyName;)Z */
    public static int hasName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._name;
        iA1 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).$equals(arg1);
        return iA1;
    }

    /** hasSetter()Z */
    public static int hasSetter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    if (o0 == null) { block = 2; continue; }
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

    /** isExplicitlyIncluded()Z */
    public static int isExplicitlyIncluded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyExplicits(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyExplicits(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyExplicits(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyExplicitNames(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** isExplicitlyNamed()Z */
    public static int isExplicitlyNamed(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyExplicitNames(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyExplicitNames(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyExplicitNames(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._anyExplicitNames(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** isTypeId()Z */
    public static int isTypeId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$3.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$3) o0).$init(self);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).fromMemberAnnotations(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** mergeAnnotations(Z)V */
    public static void mergeAnnotations(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == 0) { block = 5; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    oA1 = new api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked[] {(api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) oA1, (api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1, (api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o2, (api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o3};
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._mergeAnnotations(i0, oA1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._applyAnnotations(o0, oA1);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters = oA1;
                    block = 11; continue;
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (oA1 == null) { block = 11; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    oA1 = new api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked[] {(api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) oA1, (api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1, (api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o2};
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._mergeAnnotations(i0, oA1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._applyAnnotations(o0, oA1);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields = oA1;
                    block = 11; continue;
                case 5:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    if (oA1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    oA1 = new api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked[] {(api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) oA1, (api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1, (api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o2, (api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o3};
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._mergeAnnotations(i0, oA1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._applyAnnotations(o0, oA1);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters = oA1;
                    block = 11; continue;
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    if (oA1 == null) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    oA1 = new api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked[] {(api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) oA1, (api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1, (api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o2};
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._mergeAnnotations(i0, oA1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._applyAnnotations(o0, oA1);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters = oA1;
                    block = 11; continue;
                case 9:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    if (oA1 == null) { block = 11; continue; }
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    oA1 = new api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked[] {(api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) oA1, (api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) o1};
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._mergeAnnotations(i0, oA1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._applyAnnotations(o0, oA1);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields = oA1;
                case 11:
                    return;
            }
        }
    }

    /** removeConstructors()V */
    public static void removeConstructors(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters = o0;
        return;
    }

    /** removeIgnored()V */
    public static void removeIgnored(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._removeIgnored(o0);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields = o0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._removeIgnored(o0);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters = o0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._removeIgnored(o0);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters = o0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._removeIgnored(o0);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters = o0;
        return;
    }

    /** removeNonVisible(Z)Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public static Object removeNonVisible(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).removeNonVisible(arg1, o0);
        return oA1;
    }

    /** removeNonVisible(ZLcom/fasterxml/jackson/databind/introspect/POJOPropertiesCollector;)Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public static Object removeNonVisible$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).findAccess();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonProperty$Access.AUTO;
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$6.$SwitchMap$com$fasterxml$jackson$annotation$JsonProperty$Access;
                    i2 = ((api.java.lang.Enum) o0).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 10; continue; }
                case 3:
                    iA2 = 2;
                    if (i1 == iA2) { block = 16; continue; }
                case 4:
                    iA2 = 3;
                    if (i1 == iA2) { block = 8; continue; }
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._removeNonVisible(arg2);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._removeNonVisible(arg2);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters = arg2;
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
                    if (oA1 != null) { block = 16; continue; }
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._removeNonVisible(oA1);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields = oA1;
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._removeNonVisible(oA1);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters = oA1;
                    block = 16; continue;
                case 8:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters = o3;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._forSerialization;
                    if (arg1 == 0) { block = 16; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields = o3;
                    block = 16; continue;
                case 10:
                    if (arg2 == null) { block = 14; continue; }
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).getName();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) arg2)._collectIgnorals(oA1);
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).findExplicitNames();
                    oA1 = ((api.java.util.Set) oA1).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) oA1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.PropertyName.class);
                    o1 = ((api.com.fasterxml.jackson.databind.PropertyName) o1).getSimpleName();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) arg2)._collectIgnorals(o1);
                    block = 12; continue;
                case 14:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters = o3;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters = o3;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._forSerialization;
                    if (arg1 != 0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields = o3;
                case 16:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[Property \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._name;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "\'; ctors: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", field(s): ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", getter(s): ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", setter(s): ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** trimByVisibility()V */
    public static void trimByVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._trimByVisibility(o0);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._fields = o0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._trimByVisibility(o0);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._getters = o0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._trimByVisibility(o0);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._setters = o0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._trimByVisibility(o0);
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._ctorParameters = o0;
        return;
    }

    /** withName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition; */
    public static Object withName(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).withName(arg1);
        return arg1;
    }

    /** withName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder; */
    public static Object withName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).$init(self, arg1);
        return o0;
    }

    /** withSimpleName(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition; */
    public static Object withSimpleName(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self).withSimpleName(arg1);
        return arg1;
    }

    /** withSimpleName(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder; */
    public static Object withSimpleName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._name;
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).withSimpleName(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) self)._name;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).$init(self, arg1);
                case 3:
                    return o0;
            }
        }
    }
}
