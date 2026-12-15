package lowered.com.fasterxml.jackson.databind.deser;

/** BeanDeserializerFactory.java (com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) */
public final class BeanDeserializerFactory {
    /** [Ljava/lang/Class; */
    public static Object[] INIT_CAUSE_PARAMS;
    /** Lcom/fasterxml/jackson/databind/deser/BeanDeserializerFactory; */
    public static Object instance;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.Throwable.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
        api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory.INIT_CAUSE_PARAMS = o0;
        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory.$allocate();
        o1 = api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.$allocate();
        ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).$init();
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) o0).$init(o1);
        api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory.instance = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/DeserializerFactoryConfig;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).$init(arg1);
        return;
    }

    /** _isSetterlessType(Ljava/lang/Class;)Z */
    public static int _isSetterlessType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collection.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.java.util.Map.class;
                    iA1 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** _findUnsupportedTypeDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findUnsupportedTypeDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.com.fasterxml.jackson.databind.util.BeanUtil.checkUnsupportedType(arg2);
                    if (arg3 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).findMixInClassFor(o0);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.UnsupportedTypeDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.UnsupportedTypeDeserializer) arg1).$init(arg2, arg3);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _validateSubType(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)V */
    public static void _validateSubType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator.instance();
        ((api.com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator) o0).validateSubType(arg1, arg2, arg3);
        return;
    }

    /** addBackReferenceProperties(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;)V */
    public static void addBackReferenceProperties(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findBackReferences();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.List) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).findReferenceName();
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getPrimaryType();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).constructSettableProperty(arg1, arg2, o1, o3);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg3).addBackReferenceProperty(o2, o1);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** addBeanProps(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;)V */
    public static void addBeanProps(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o8 = arg1;
                    o9 = arg2;
                    o10 = arg3;
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isAbstract();
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg3).getValueInstantiator();
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getFromObjectArguments(o2);
                    o12 = o0;
                    block = 3; continue;
                case 2:
                    i12 = 0;
                    o12 = null;
                case 3:
                    i13 = 0;
                    o13 = null;
                    if (o12 == null) { block = 5; continue; }
                case 4:
                    i14 = i1;
                    block = 6; continue;
                case 5:
                    i14 = i13;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getBeanClass();
                    o3 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).getDefaultPropertyIgnorals(o2, o3);
                    if (o0 == null) { block = 11; continue; }
                case 7:
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0).getIgnoreUnknown();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o10).setIgnoreUnknownProperties(i2);
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0).findIgnoredForDeserialization();
                    o2 = ((api.java.util.Set) o0).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o10).addIgnorable(o3);
                    block = 8; continue;
                case 10:
                    o5 = o0;
                    block = 12; continue;
                case 11:
                    o0 = api.java.util.Collections.emptySet();
                    block = 10; continue;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getBeanClass();
                    o3 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).getDefaultPropertyInclusions(o2, o3);
                    if (o0 == null) { block = 18; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) o0).getIncluded();
                    if (o0 == null) { block = 17; continue; }
                case 14:
                    o2 = ((api.java.util.Set) o0).iterator();
                case 15:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o10).addIncludable(o3);
                    block = 15; continue;
                case 17:
                    o6 = o0;
                    block = 19; continue;
                case 18:
                    i6 = 0;
                    o6 = null;
                case 19:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findAnySetterAccessor();
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) o7).constructAnySetter(o8, o9, o0);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o10).setAnySetter(o0);
                    block = 25; continue;
                case 21:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getIgnoredPropertyNames();
                    if (o0 == null) { block = 25; continue; }
                case 22:
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 23:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 25; continue; }
                case 24:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o10).addIgnorable(o2);
                    block = 23; continue;
                case 25:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.USE_GETTERS_AS_SETTERS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o8).isEnabled(o0);
                    if (i0 == 0) { block = 28; continue; }
                case 26:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_GETTERS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o8).isEnabled(o0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    i15 = i1;
                    block = 29; continue;
                case 28:
                    i15 = i13;
                case 29:
                    o4 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findProperties();
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) o0).filterBeanProps(o1, o2, o3, o4, o5, o6);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7)._factoryConfig;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).hasDeserializerModifiers();
                    if (i1 == 0) { block = 33; continue; }
                case 30:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7)._factoryConfig;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).deserializerModifiers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 31:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 33; continue; }
                case 32:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o2).updateProperties(o3, o9, o0);
                    block = 31; continue;
                case 33:
                    o0 = ((api.java.util.List) o0).iterator();
                case 34:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 73; continue; }
                case 35:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).hasSetter();
                    if (i2 == 0) { block = 37; continue; }
                case 36:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getSetter();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o2).getParameterType(i13);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) o7).constructSettableProperty(o8, o9, o1, o2);
                    block = 49; continue;
                case 37:
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).hasField();
                    if (i2 == 0) { block = 39; continue; }
                case 38:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getField();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) o2).getType();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) o7).constructSettableProperty(o8, o9, o1, o2);
                    block = 49; continue;
                case 39:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getGetter();
                    if (o2 == null) { block = 48; continue; }
                case 40:
                    if (i15 == 0) { block = 45; continue; }
                case 41:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o2).getRawType();
                    i2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) o7)._isSetterlessType(o2);
                    if (i2 == 0) { block = 45; continue; }
                case 42:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getName();
                    i2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o10).hasIgnorable(o2);
                    if (i2 == 0) { block = 44; continue; }
                case 43:
                    block = 48; continue;
                case 44:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) o7).constructSetterlessProperty(o8, o9, o1);
                    block = 49; continue;
                case 45:
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).hasConstructorParameter();
                    if (i2 != 0) { block = 48; continue; }
                case 46:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getMetadata();
                    o2 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) o2).getMergeInfo();
                    if (o2 == null) { block = 48; continue; }
                case 47:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) o7).constructSetterlessProperty(o8, o9, o1);
                    block = 49; continue;
                case 48:
                    i2 = 0;
                    o2 = null;
                case 49:
                    if (i14 == 0) { block = 69; continue; }
                case 50:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).hasConstructorParameter();
                    if (i3 == 0) { block = 69; continue; }
                case 51:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getName();
                    if (o12 == null) { block = 58; continue; }
                case 52:
                    i4 = java.lang.reflect.Array.getLength(o12);
                    i5 = i13;
                case 53:
                    if (i5 >= i4) { block = 58; continue; }
                case 54:
                    o6 = ((Object[]) o12)[i5];
                    o11 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).getName();
                    i11 = ((api.java.lang.String) o3).$equals(o11);
                    if (i11 == 0) { block = 57; continue; }
                case 55:
                    i11 = (o6 instanceof api.com.fasterxml.jackson.databind.deser.CreatorProperty ? 1 : 0);
                    if (i11 == 0) { block = 57; continue; }
                case 56:
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.deser.CreatorProperty.class);
                    block = 59; continue;
                case 57:
                    i5 = i5 + 1;
                    block = 53; continue;
                case 58:
                    i6 = 0;
                    o6 = null;
                case 59:
                    if (o6 != null) { block = 64; continue; }
                case 60:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    i4 = java.lang.reflect.Array.getLength(o12);
                    i5 = i13;
                case 61:
                    if (i5 >= i4) { block = 63; continue; }
                case 62:
                    o6 = ((Object[]) o12)[i5];
                    o6 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).getName();
                    ((api.java.util.List) o2).add(o6);
                    i5 = i5 + 1;
                    block = 61; continue;
                case 63:
                    o3 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o3);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o2};
                    o3 = "Could not find creator property with name %s (known Creator properties: %s)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) o8).reportBadPropertyDefinition(o9, o1, o3, o2);
                    block = 34; continue;
                case 64:
                    if (o2 == null) { block = 66; continue; }
                case 65:
                    ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) o6).setFallbackSetter(o2);
                case 66:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).findViews();
                    if (o1 != null) { block = 68; continue; }
                case 67:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findDefaultViews();
                case 68:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).setViews(o1);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o10).addCreatorProperty(o6);
                    block = 34; continue;
                case 69:
                    if (o2 == null) { block = 34; continue; }
                case 70:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).findViews();
                    if (o1 != null) { block = 72; continue; }
                case 71:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findDefaultViews();
                case 72:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).setViews(o1);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o10).addProperty(o2);
                    block = 34; continue;
                case 73:
                    return;
            }
        }
    }

    /** addInjectables(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;)V */
    public static void addInjectables(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findInjectables();
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getValue();
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o6).getName();
                    o3 = api.com.fasterxml.jackson.databind.PropertyName.construct(o1);
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o6).getType();
                    o5 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassAnnotations();
                    o7 = ((api.java.util.Map$Entry) o0).getKey();
                    o2 = arg3;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o2).addInjectable(o3, o4, o5, o6, o7);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** addObjectIdReader(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;)V */
    public static void addObjectIdReader(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getObjectIdInfo();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getGeneratorType();
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    o8 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).objectIdResolverInstance(o2, o0);
                    o2 = api.com.fasterxml.jackson.annotation.ObjectIdGenerators$PropertyGenerator.class;
                    if (o1 != o2) { block = 7; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getPropertyName();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg3).findProperty(o1);
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getType();
                    o1 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getScope();
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator) o1).$init(o3);
                    o3 = arg2;
                    o5 = o1;
                case 5:
                    o7 = o2;
                    block = 8; continue;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg2);
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.name(o1);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
                    arg3 = "Invalid Object Id definition for %s: cannot find property with name %s";
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(o1);
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTypeFactory();
                    o3 = api.com.fasterxml.jackson.annotation.ObjectIdGenerator.class;
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2).findTypeParameters(o1, o3);
                    i2 = 0;
                    o2 = null;
                    o1 = ((Object[]) o1)[i2];
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).objectIdGeneratorInstance(arg2, o0);
                    i2 = 0;
                    o2 = null;
                    o5 = arg2;
                    o3 = o1;
                    block = 5; continue;
                case 8:
                    o6 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findRootValueDeserializer(o3);
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getPropertyName();
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader.construct(o3, o4, o5, o6, o7, o8);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg3).setObjectIdReader(arg1);
                    return;
            }
        }
    }

    /** addReferenceProperties(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;)V */
    public static void addReferenceProperties(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).addBackReferenceProperties(arg1, arg2, arg3);
        return;
    }

    /** buildBeanDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object buildBeanDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findValueInstantiator(arg1, arg3);
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).constructBeanDeserializerBuilder(arg1, arg3);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o1).setValueInstantiator(o0);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).addBeanProps(arg1, arg3, o1);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).addObjectIdReader(arg1, arg3, o1);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).addBackReferenceProperties(arg1, arg3, o1);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).addInjectables(arg1, arg3, o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    i2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o2).hasDeserializerModifiers();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o2).deserializerModifiers();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o3).updateBuilder(arg1, arg3, o1);
                    block = 3; continue;
                case 5:
                    iA2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isAbstract();
                    if (iA2 == 0) { block = 8; continue; }
                case 6:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canInstantiate();
                    if (iA2 != 0) { block = 8; continue; }
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o1).buildAbstract();
                    block = 9; continue;
                case 8:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o1).build();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).hasDeserializerModifiers();
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializerModifiers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o1).modifyDeserializer(arg1, arg3, arg2);
                    block = 11; continue;
                case 13:
                    return arg2;
                case 14:
                    arg2 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getParser();
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg2);
                    i0 = 0;
                    o0 = null;
                    arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from(arg1, arg2, arg3, o0);
                    throw (Throwable) arg1;
                case 15:
                    arg1 = caughtError;
                    arg2 = api.com.fasterxml.jackson.databind.deser.impl.ErrorThrowingDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ErrorThrowingDeserializer) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** buildBuilderBasedDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object buildBuilderBasedDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findValueInstantiator(arg1, arg3);
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).constructBeanDeserializerBuilder(arg1, arg3);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o3).setValueInstantiator(o1);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).addBeanProps(arg1, arg3, o3);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).addObjectIdReader(arg1, arg3, o3);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).addBackReferenceProperties(arg1, arg3, o3);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).addInjectables(arg1, arg3, o3);
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).findPOJOBuilderConfig();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    o1 = "build";
                    block = 5; continue;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value) arg1).buildMethodName;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).findMethod(o1, o0);
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o2).canOverrideAccessModifiers();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getMember();
                    o5 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    i5 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o2).isEnabled(o5);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(o4, i5);
                case 8:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o3).setPOJOBuilder(o0, arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).hasDeserializerModifiers();
                    if (iA1 == 0) { block = 12; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).deserializerModifiers();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 10:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o0).updateBuilder(o2, arg3, o3);
                    block = 10; continue;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o3).buildBuilderBased(arg2, o1);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    iA2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg2).hasDeserializerModifiers();
                    if (iA2 == 0) { block = 16; continue; }
                case 13:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg2).deserializerModifiers();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 14:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o0).modifyDeserializer(o2, arg3, arg1);
                    block = 14; continue;
                case 16:
                    return arg1;
                case 17:
                    arg2 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getParser();
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg2);
                    arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from(arg1, arg2, arg3, o0);
                    throw (Throwable) arg1;
                case 18:
                    arg1 = caughtError;
                    arg2 = api.com.fasterxml.jackson.databind.deser.impl.ErrorThrowingDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ErrorThrowingDeserializer) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** buildThrowableDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object buildThrowableDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).constructBeanDeserializerBuilder(arg1, arg3);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findValueInstantiator(arg1, arg3);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o0).setValueInstantiator(o1);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).addBeanProps(arg1, arg3, o0);
                    o1 = "initCause";
                    o2 = api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory.INIT_CAUSE_PARAMS;
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).findMethod(o1, o2);
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o3 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
                    o4 = "cause";
                    ((api.com.fasterxml.jackson.databind.PropertyName) o3).$init(o4);
                    o2 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.construct(o2, o1, o3);
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getParameterType(i3);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).constructSettableProperty(arg1, arg3, o2, o1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    i1 = 1;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o0).addOrReplaceProperty(arg1, i1);
                case 3:
                    arg1 = "localizedMessage";
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o0).addIgnorable(arg1);
                    arg1 = "suppressed";
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o0).addIgnorable(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).hasDeserializerModifiers();
                    if (iA1 == 0) { block = 7; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).deserializerModifiers();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o1).updateBuilder(arg2, arg3, o0);
                    block = 5; continue;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o0).build();
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.deser.BeanDeserializer ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.ThrowableDeserializer.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.BeanDeserializer.class);
                    ((api.com.fasterxml.jackson.databind.deser.std.ThrowableDeserializer) o0).$init(arg1);
                    arg1 = o0;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).hasDeserializerModifiers();
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializerModifiers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o1).modifyDeserializer(arg2, arg3, arg1);
                    block = 11; continue;
                case 13:
                    return arg1;
            }
        }
    }

    /** constructAnySetter(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/deser/SettableAnyProperty; */
    public static Object constructAnySetter(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i1 = (arg3 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = arg3;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i2 = 0;
                    o2 = null;
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getParameterType(i2);
                    i2 = 1;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getParameterType(i2);
                    o8 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).resolveMemberAndTypeAnnotations(arg1, arg3, o1);
                    o9 = api.com.fasterxml.jackson.databind.BeanProperty$Std.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg3).getName();
                    o2 = api.com.fasterxml.jackson.databind.PropertyName.construct(o1);
                    i4 = 0;
                    o4 = null;
                    o6 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL;
                    o1 = o9;
                    o3 = o8;
                    o5 = arg3;
                    ((api.com.fasterxml.jackson.databind.BeanProperty$Std) o1).$init(o2, o3, o4, o5, o6);
                    block = 4; continue;
                case 2:
                    i1 = (arg3 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedField ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 3:
                    o1 = arg3;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) o1).getType();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).resolveMemberAndTypeAnnotations(arg1, arg3, o1);
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getKeyType();
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getContentType();
                    o9 = api.com.fasterxml.jackson.databind.BeanProperty$Std.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg3).getName();
                    o2 = api.com.fasterxml.jackson.databind.PropertyName.construct(o1);
                    i4 = 0;
                    o4 = null;
                    o6 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL;
                    o1 = o9;
                    o5 = arg3;
                    ((api.com.fasterxml.jackson.databind.BeanProperty$Std) o1).$init(o2, o3, o4, o5, o6);
                    o3 = o8;
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findKeyDeserializerFromAnnotation(arg1, arg3);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o7).getValueHandler();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.KeyDeserializer.class);
                case 6:
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findKeyDeserializer(o7, o1);
                case 8:
                    o4 = o2;
                    block = 11; continue;
                case 9:
                    i4 = (o2 instanceof api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 10:
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer.class);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer) o2).createContextual(arg1, o1);
                    block = 8; continue;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findContentDeserializerFromAnnotation(arg1, arg3);
                    if (o2 != null) { block = 13; continue; }
                case 12:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getValueHandler();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                case 13:
                    if (o2 == null) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handlePrimaryContextualization(o2, o1, o3);
                    o5 = o0;
                    block = 16; continue;
                case 15:
                    o5 = o2;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getTypeHandler();
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    o7 = api.com.fasterxml.jackson.databind.deser.SettableAnyProperty.$allocate();
                    o0 = o7;
                    o2 = arg3;
                    ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o0).$init(o1, o2, o3, o4, o5, o6);
                    return o7;
                case 17:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
                    o2 = ((api.java.lang.Object) arg3).$getClass();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "Unrecognized mutator type for any setter: %s";
                    o2 = api.java.lang.String.format(o3, o2);
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.SettableAnyProperty.class);
                    return o0;
            }
        }
    }

    /** constructBeanDeserializerBuilder(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder; */
    public static Object constructBeanDeserializerBuilder(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) o0).$init(arg2, arg1);
        return o0;
    }

    /** constructSettableProperty(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object constructSettableProperty(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg3).getNonConstructorMutator();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "No non-constructor mutator available";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadPropertyDefinition(arg2, arg3, o2, o1);
                case 2:
                    arg4 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).resolveMemberAndTypeAnnotations(arg1, o0, arg4);
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg4).getTypeHandler();
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.deser.impl.MethodProperty.$allocate();
                    o7 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassAnnotations();
                    o8 = o0;
                    o8 = bridge.Runtime.cast(o8, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o3 = o1;
                    o4 = arg3;
                    o5 = arg4;
                    ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) o3).$init(o4, o5, o6, o7, o8);
                    block = 5; continue;
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.deser.impl.FieldProperty.$allocate();
                    o7 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassAnnotations();
                    o8 = o0;
                    o8 = bridge.Runtime.cast(o8, api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class);
                    o3 = o1;
                    o4 = arg3;
                    o5 = arg4;
                    ((api.com.fasterxml.jackson.databind.deser.impl.FieldProperty) o3).$init(o4, o5, o6, o7, o8);
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findDeserializerFromAnnotation(arg1, o0);
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg4).getValueHandler();
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                case 7:
                    if (arg2 == null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handlePrimaryContextualization(arg2, o1, arg4);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).withValueDeserializer(arg1);
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg3).findReferenceType();
                    if (arg1 == null) { block = 12; continue; }
                case 10:
                    iA2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty) arg1).isManagedReference();
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty) arg1).getName();
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).setManagedReferenceName(arg1);
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg3).findObjectIdInfo();
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).setObjectIdInfo(arg1);
                case 14:
                    return o1;
            }
        }
    }

    /** constructSetterlessProperty(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object constructSetterlessProperty(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg3).getGetter();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o6).getType();
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).resolveMemberAndTypeAnnotations(arg1, o6, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o7).getTypeHandler();
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    o8 = api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty.$allocate();
                    o4 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassAnnotations();
                    o0 = o8;
                    o1 = arg3;
                    o2 = o7;
                    o5 = o6;
                    ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) o0).$init(o1, o2, o3, o4, o5);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findDeserializerFromAnnotation(arg1, o6);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) o7).getValueHandler();
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handlePrimaryContextualization(arg2, o8, o7);
                    o8 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o8).withValueDeserializer(arg1);
                case 4:
                    return o8;
            }
        }
    }

    /** createBeanDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createBeanDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._findCustomBeanDeserializer(arg2, o0, arg3);
                    if (o1 == null) { block = 6; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    iA2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg2).hasDeserializerModifiers();
                    if (iA2 == 0) { block = 5; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg2).deserializerModifiers();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o0).modifyDeserializer(o2, arg3, o1);
                    block = 3; continue;
                case 5:
                    return o1;
                case 6:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isThrowable();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).buildThrowableDeserializer(arg1, arg2, arg3);
                    return arg1;
                case 8:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isAbstract();
                    if (i1 == 0) { block = 13; continue; }
                case 9:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isPrimitive();
                    if (i1 != 0) { block = 13; continue; }
                case 10:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isEnumType();
                    if (i1 != 0) { block = 13; continue; }
                case 11:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).materializeAbstractType(arg1, arg2, arg3);
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).introspect(o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).buildBeanDeserializer(arg1, o1, arg2);
                    return arg1;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).findStdDeserializer(arg1, arg2, arg3);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    return o0;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).isPotentialBeanType(o0);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 17:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self)._validateSubType(arg1, arg2, arg3);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self)._findUnsupportedTypeDeserializer(arg1, arg2, arg3);
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    return o0;
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).buildBeanDeserializer(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** createBuilderBasedDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createBuilderBasedDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.INFER_BUILDER_TYPE_BINDINGS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTypeFactory();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getBindings();
                    arg4 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructParametricType(arg4, o1);
                    block = 3; continue;
                case 2:
                    arg4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(arg4);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg3 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).introspectForBuilder(arg4, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).buildBuilderBasedDeserializer(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** filterBeanProps(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;Ljava/util/List;Ljava/util/Set;)Ljava/util/List; */
    public static Object filterBeanProps(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) o0).filterBeanProps(o1, o2, o3, o4, o5, o6);
        return arg1;
    }

    /** filterBeanProps(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;Ljava/util/List;Ljava/util/Set;Ljava/util/Set;)Ljava/util/List; */
    public static Object filterBeanProps$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.java.util.ArrayList.$allocate();
                    i0 = ((api.java.util.List) arg4).size();
                    i1 = 4;
                    i0 = api.java.lang.Math.max(i1, i0);
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    arg4 = ((api.java.util.List) arg4).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg4).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg4).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getName();
                    i3 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o2, arg5, arg6);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).hasConstructorParameter();
                    if (i3 != 0) { block = 8; continue; }
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getRawPrimaryType();
                    if (o3 == null) { block = 8; continue; }
                case 6:
                    o4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    i3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) self).isIgnorableType(o4, o1, o3, o0);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg3).addIgnorable(o2);
                    block = 1; continue;
                case 8:
                    ((api.java.util.ArrayList) arg2).add(o1);
                    block = 1; continue;
                case 9:
                    return arg2;
            }
        }
    }

    /** findStdDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findStdDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findDefaultDeserializer(arg1, arg2, arg3);
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).hasDeserializerModifiers();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializerModifiers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o1).modifyDeserializer(o2, arg3, arg2);
                    block = 3; continue;
                case 5:
                    return arg2;
            }
        }
    }

    /** isIgnorableType(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Ljava/lang/Class;Ljava/util/Map;)Z */
    public static int isIgnorableType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.Map) arg4).get(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) arg2).booleanValue();
                    return iA1;
                case 2:
                    arg2 = api.java.lang.String.class;
                    if (arg3 == arg2) { block = 8; continue; }
                case 3:
                    iA2 = ((api.java.lang.Class) arg3).isPrimitive();
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getConfigOverride(arg3);
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg2).getIsIgnoredType();
                    if (arg2 != null) { block = 9; continue; }
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).introspectClassAnnotations(arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    arg2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg1).isIgnorableType(arg2);
                    if (arg2 != null) { block = 9; continue; }
                case 7:
                    arg2 = api.java.lang.Boolean.FALSE;
                    block = 9; continue;
                case 8:
                    arg2 = api.java.lang.Boolean.FALSE;
                case 9:
                    ((api.java.util.Map) arg4).put(arg3, arg2);
                    iA1 = ((api.java.lang.Boolean) arg2).booleanValue();
                    return iA1;
            }
        }
    }

    /** isPotentialBeanType(Ljava/lang/Class;)Z */
    public static int isPotentialBeanType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.canBeABeanType(arg1);
                    o1 = ") as a Bean";
                    o2 = " (of type ";
                    o3 = "Cannot deserialize Class ";
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isProxyType(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    i0 = 1;
                    o4 = api.com.fasterxml.jackson.databind.util.ClassUtil.isLocalType(arg1, i0);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o5).append(arg1);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot deserialize Proxy class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " as a Bean";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    o4 = api.java.lang.IllegalArgumentException.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o5).append(arg1);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.lang.IllegalArgumentException) o4).$init(arg1);
                    throw (Throwable) o4;
            }
        }
    }

    /** materializeAbstractType(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object materializeAbstractType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg2).abstractTypeResolvers();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.AbstractTypeResolver.class);
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.AbstractTypeResolver) o0).resolveAbstractType(o1, arg3);
                    if (o0 == null) { block = 1; continue; }
                case 3:
                    return o0;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** withConfig(Lcom/fasterxml/jackson/databind/cfg/DeserializerFactoryConfig;)Lcom/fasterxml/jackson/databind/deser/DeserializerFactory; */
    public static Object withConfig(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory.class;
                    o1 = "withConfig";
                    api.com.fasterxml.jackson.databind.util.ClassUtil.verifyMustOverride(o0, self, o1);
                    o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory) o0).$init(arg1);
                    return o0;
            }
        }
    }
}
