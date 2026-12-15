package lowered.com.fasterxml.jackson.databind.deser;

/** BeanDeserializerBuilder.java (com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) */
public final class BeanDeserializerBuilder {
    /** Lcom/fasterxml/jackson/databind/deser/SettableAnyProperty; */
    public Object _anySetter;
    /** Ljava/util/HashMap; */
    public Object _backRefProperties;
    /** Lcom/fasterxml/jackson/databind/BeanDescription; */
    public Object _beanDesc;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public Object _buildMethod;
    /** Lcom/fasterxml/jackson/databind/annotation/JsonPOJOBuilder$Value; */
    public Object _builderConfig;
    /** Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public Object _config;
    /** Lcom/fasterxml/jackson/databind/DeserializationContext; */
    public Object _context;
    /** Ljava/util/HashSet; */
    public Object _ignorableProps;
    public boolean _ignoreAllUnknown;
    /** Ljava/util/HashSet; */
    public Object _includableProps;
    /** Ljava/util/List; */
    public Object _injectables;
    /** Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader; */
    public Object _objectIdReader;
    /** Ljava/util/Map; */
    public Object _properties;
    /** Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public Object _valueInstantiator;

    /** <init>(Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._properties = o0;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._beanDesc = arg1;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._context = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getConfig();
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._properties = o0;
        o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._beanDesc;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._beanDesc = o1;
        o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._context;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._context = o1;
        o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._config;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config = o1;
        o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._properties;
        ((api.java.util.Map) o0).putAll(o1);
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._injectables;
        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder._copy(o0);
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._injectables = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._backRefProperties;
        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder._copy$2(o0);
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._backRefProperties = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._ignorableProps;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._ignorableProps = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._includableProps;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._includableProps = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._valueInstantiator;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._valueInstantiator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._objectIdReader;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._objectIdReader = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._anySetter;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._anySetter = o0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._ignoreAllUnknown;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._ignoreAllUnknown = i0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._buildMethod;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._buildMethod = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1)._builderConfig;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._builderConfig = arg1;
        return;
    }

    /** _copy(Ljava/util/HashMap;)Ljava/util/HashMap; */
    public static Object _copy(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** _copy(Ljava/util/List;)Ljava/util/List; */
    public static Object _copy$2(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** _collectAliases(Ljava/util/Collection;)Ljava/util/Map; */
    public static Object _collectAliases(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getAnnotationIntrospector();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getMember();
                    o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPropertyAliases(o3);
                    if (o3 == null) { block = 2; continue; }
                case 4:
                    i4 = ((api.java.util.List) o3).isEmpty();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    block = 2; continue;
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getName();
                    ((api.java.util.Map) o1).put(o2, o3);
                    block = 2; continue;
                case 9:
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    arg1 = api.java.util.Collections.emptyMap();
                    return arg1;
                case 11:
                    return o1;
            }
        }
    }

    /** _findCaseInsensitivity()Z */
    public static int _findCaseInsensitivity(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._beanDesc;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).findExpectedFormat(o1);
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).getFeature(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o1);
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                case 3:
                    return i0;
            }
        }
    }

    /** _fixAccess(Ljava/util/Collection;)V */
    public static void _fixAccess(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).canOverrideAccessModifiers();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).fixAccess(o1);
                    block = 2; continue;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._anySetter;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) arg1).fixAccess(o0);
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._buildMethod;
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o1);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg1).fixAccess(i0);
                case 8:
                    return;
            }
        }
    }

    /** addBackReferenceProperty(Ljava/lang/String;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void addBackReferenceProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._backRefProperties;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    i1 = 4;
                    ((api.java.util.HashMap) o0).$init(i1);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._backRefProperties = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).canOverrideAccessModifiers();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).fixAccess(o0);
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._backRefProperties;
                    ((api.java.util.HashMap) o0).put(arg1, arg2);
                    return;
            }
        }
    }

    /** addCreatorProperty(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void addCreatorProperty(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self).addProperty(arg1);
        return;
    }

    /** addIgnorable(Ljava/lang/String;)V */
    public static void addIgnorable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._ignorableProps;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._ignorableProps = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._ignorableProps;
                    ((api.java.util.HashSet) o0).add(arg1);
                    return;
            }
        }
    }

    /** addIncludable(Ljava/lang/String;)V */
    public static void addIncludable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._includableProps;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._includableProps = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._includableProps;
                    ((api.java.util.HashSet) o0).add(arg1);
                    return;
            }
        }
    }

    /** addInjectable(Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Ljava/lang/Object;)V */
    public static void addInjectable(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._injectables;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg3).$init();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._injectables = arg3;
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    iA3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg3).canOverrideAccessModifiers();
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    iA3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg3).isEnabled(o0);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg4).fixAccess(iA3);
                case 4:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._injectables;
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.ValueInjector.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ValueInjector) o0).$init(arg1, arg2, arg4, arg5);
                    ((api.java.util.List) arg3).add(o0);
                    return;
            }
        }
    }

    /** addOrReplaceProperty(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Z)V */
    public static void addOrReplaceProperty(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._properties;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
        ((api.java.util.Map) oA2).put(o0, arg1);
        return;
    }

    /** addProperty(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void addProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._properties;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    o0 = ((api.java.util.Map) o0).put(o1, arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != arg1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Duplicate property \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\' for ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._beanDesc;
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg1).getType();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** build()Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i2 = 0, i3 = 0, i4 = 0, i11 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._properties;
                    o0 = ((api.java.util.Map) o0).values();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._fixAccess(o0);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._collectAliases(o0);
                    i3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._findCaseInsensitivity();
                    o1 = api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.construct(o1, o0, o2, i3);
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o1).assignIndexes();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    o3 = api.com.fasterxml.jackson.databind.MapperFeature.DEFAULT_VIEW_INCLUSION;
                    i2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o2).isEnabled(o3);
                    i3 = 1;
                    i2 = i2 ^ i3;
                    if (i2 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    i4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).hasViews();
                    if (i4 == 0) { block = 2; continue; }
                case 4:
                    i13 = i3;
                    block = 6; continue;
                case 5:
                    i13 = i2;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._objectIdReader;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._objectIdReader;
                    o3 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED;
                    ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) o0).$init(o2, o3);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o1).withProperty(o0);
                case 8:
                    o8 = o1;
                    o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer.$allocate();
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._beanDesc;
                    o9 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._backRefProperties;
                    o10 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._ignorableProps;
                    i11 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._ignoreAllUnknown;
                    o12 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._includableProps;
                    o5 = o0;
                    o6 = self;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) o5).$init(o6, o7, o8, o9, o10, i11, o12, i13);
                    return o0;
            }
        }
    }

    /** buildAbstract()Lcom/fasterxml/jackson/databind/deser/AbstractDeserializer; */
    public static Object buildAbstract(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.AbstractDeserializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._beanDesc;
        o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._backRefProperties;
        o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._properties;
        ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) o0).$init(self, o1, o2, o3);
        return o0;
    }

    /** buildBuilderBased(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object buildBuilderBased(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._buildMethod;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg2).isEmpty();
                    if (i0 != 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._context;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._beanDesc;
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).getType();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._beanDesc;
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o2).getType();
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(o2);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) arg2};
                    o2 = "Builder class %s does not have build method (name: \'%s\')";
                    arg2 = api.java.lang.String.format(o2, arg2);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).reportBadDefinition(o1, arg2);
                    block = 7; continue;
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getRawReturnType();
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    if (arg2 == o0) { block = 7; continue; }
                case 4:
                    i1 = ((api.java.lang.Class) arg2).isAssignableFrom(o0);
                    if (i1 != 0) { block = 7; continue; }
                case 5:
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg2);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._context;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._beanDesc;
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).getType();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._buildMethod;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o2).getFullName();
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(arg2);
                    o3 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg1);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) arg2, (api.java.lang.Object) o3};
                    o2 = "Build method `%s` has wrong return type (%s), not compatible with POJO type (%s)";
                    arg2 = api.java.lang.String.format(o2, arg2);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).reportBadDefinition(o1, arg2);
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._properties;
                    arg2 = ((api.java.util.Map) arg2).values();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._fixAccess(arg2);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._collectAliases(arg2);
                    i2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._findCaseInsensitivity();
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.construct(o0, arg2, o1, i2);
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).assignIndexes();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._config;
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.DEFAULT_VIEW_INCLUSION;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).isEnabled(o2);
                    i2 = 1;
                    i1 = i1 ^ i2;
                    if (i1 != 0) { block = 12; continue; }
                case 8:
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) arg2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    i3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o3).hasViews();
                    if (i3 == 0) { block = 9; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i2 = i1;
                case 13:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._objectIdReader;
                    if (arg2 == null) { block = 15; continue; }
                case 14:
                    arg2 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._objectIdReader;
                    o3 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED;
                    ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) arg2).$init(o1, o3);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).withProperty(arg2);
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self).createBuilderBasedDeserializer(arg1, o0, i2);
                    return arg1;
            }
        }
    }

    /** createBuilderBasedDeserializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;Z)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createBuilderBasedDeserializer(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null;
        int i7 = 0, i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._beanDesc;
        o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._backRefProperties;
        o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._ignorableProps;
        i7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._ignoreAllUnknown;
        o8 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._includableProps;
        o0 = o10;
        o1 = self;
        o3 = arg1;
        o4 = arg2;
        i9 = arg3;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) o0).$init(o1, o2, o3, o4, o5, o6, i7, o8, i9);
        return o10;
    }

    /** findProperty(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object findProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._properties;
        arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1).getSimpleName();
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
        return arg1;
    }

    /** getAnySetter()Lcom/fasterxml/jackson/databind/deser/SettableAnyProperty; */
    public static Object getAnySetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._anySetter;
        return o0;
    }

    /** getBuildMethod()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object getBuildMethod(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._buildMethod;
        return o0;
    }

    /** getBuilderConfig()Lcom/fasterxml/jackson/databind/annotation/JsonPOJOBuilder$Value; */
    public static Object getBuilderConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._builderConfig;
        return o0;
    }

    /** getInjectables()Ljava/util/List; */
    public static Object getInjectables(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._injectables;
        return o0;
    }

    /** getObjectIdReader()Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader; */
    public static Object getObjectIdReader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._objectIdReader;
        return o0;
    }

    /** getProperties()Ljava/util/Iterator; */
    public static Object getProperties(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._properties;
        o0 = ((api.java.util.Map) o0).values();
        o0 = ((api.java.util.Collection) o0).iterator();
        return o0;
    }

    /** getValueInstantiator()Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object getValueInstantiator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._valueInstantiator;
        return o0;
    }

    /** hasIgnorable(Ljava/lang/String;)Z */
    public static int hasIgnorable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._ignorableProps;
        o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._includableProps;
        iA1 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(arg1, o0, o1);
        return iA1;
    }

    /** hasProperty(Lcom/fasterxml/jackson/databind/PropertyName;)Z */
    public static int hasProperty(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self).findProperty(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** removeProperty(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object removeProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._properties;
        arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1).getSimpleName();
        arg1 = ((api.java.util.Map) o0).remove(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
        return arg1;
    }

    /** setAnySetter(Lcom/fasterxml/jackson/databind/deser/SettableAnyProperty;)V */
    public static void setAnySetter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._anySetter;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "_anySetter already set to non-null";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._anySetter = arg1;
                    return;
            }
        }
    }

    /** setIgnoreUnknownProperties(Z)V */
    public static void setIgnoreUnknownProperties(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._ignoreAllUnknown = arg1;
        return;
    }

    /** setObjectIdReader(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;)V */
    public static void setObjectIdReader(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._objectIdReader = arg1;
        return;
    }

    /** setPOJOBuilder(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Lcom/fasterxml/jackson/databind/annotation/JsonPOJOBuilder$Value;)V */
    public static void setPOJOBuilder(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._buildMethod = arg1;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._builderConfig = arg2;
        return;
    }

    /** setValueInstantiator(Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;)V */
    public static void setValueInstantiator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) self)._valueInstantiator = arg1;
        return;
    }
}
