package lowered.com.fasterxml.jackson.databind.deser.impl;

/** PropertyBasedCreator.java (com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) */
public final class PropertyBasedCreator {
    /** [Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object[] _allProperties;
    public int _propertyCount;
    /** Ljava/util/HashMap; */
    public Object _propertyLookup;
    /** Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public Object _valueInstantiator;

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;ZZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA4 = null, oA5 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._valueInstantiator = arg2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).getLocale();
                    arg2 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator$CaseInsensitiveMap.construct(arg2);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._propertyLookup = arg2;
                    block = 3; continue;
                case 2:
                    arg2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg2).$init();
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._propertyLookup = arg2;
                case 3:
                    iA2 = java.lang.reflect.Array.getLength(arg3);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._propertyCount = iA2;
                    oA4 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[iA2];
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._allProperties = oA4;
                    arg4 = 0;
                    oA4 = null;
                    if (arg5 == 0) { block = 12; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg5 = java.lang.reflect.Array.getLength(arg3);
                    i0 = arg4;
                case 5:
                    if (i0 >= arg5) { block = 12; continue; }
                case 6:
                    o1 = ((Object[]) arg3)[i0];
                    i2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).isIgnorable();
                    if (i2 != 0) { block = 11; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) o1).findAliases(arg1);
                    i3 = ((api.java.util.List) o2).isEmpty();
                    if (i3 != 0) { block = 11; continue; }
                case 8:
                    o2 = ((api.java.util.List) o2).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.PropertyName.class);
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._propertyLookup;
                    o3 = ((api.com.fasterxml.jackson.databind.PropertyName) o3).getSimpleName();
                    ((api.java.util.HashMap) o4).put(o3, o1);
                    block = 9; continue;
                case 11:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 12:
                    if (arg4 >= iA2) { block = 16; continue; }
                case 13:
                    arg1 = ((Object[]) arg3)[arg4];
                    oA5 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._allProperties;
                    ((Object[]) oA5)[arg4] = arg1;
                    arg5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).isIgnorable();
                    if (arg5 != 0) { block = 15; continue; }
                case 14:
                    oA5 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._propertyLookup;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    ((api.java.util.HashMap) oA5).put(o0, arg1);
                case 15:
                    arg4 = arg4 + 1;
                    block = 12; continue;
                case 16:
                    return;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/deser/impl/PropertyBasedCreator; */
    public static Object construct(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o0);
        arg1 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator.construct(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** construct(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;)Lcom/fasterxml/jackson/databind/deser/impl/PropertyBasedCreator; */
    public static Object construct$2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    o4 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((Object[]) arg3)[i1];
                    i3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).hasValueDeserializer();
                    if (i3 != 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).isInjectionOnly();
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getType();
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o3, o2);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).withValueDeserializer(o3);
                case 5:
                    ((Object[]) o4)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    arg3 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator.$allocate();
                    i5 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg4).isCaseInsensitive();
                    i6 = 1;
                    o1 = arg3;
                    o2 = arg1;
                    o3 = arg2;
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o1).$init(o2, o3, o4, i5, i6);
                    return arg3;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Z)Lcom/fasterxml/jackson/databind/deser/impl/PropertyBasedCreator; */
    public static Object construct$3(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    o4 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg3)[i1];
                    i3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).hasValueDeserializer();
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getType();
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o3, o2);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).withValueDeserializer(o3);
                case 4:
                    ((Object[]) o4)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    arg3 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator.$allocate();
                    i6 = 0;
                    o6 = null;
                    o1 = arg3;
                    o2 = arg1;
                    o3 = arg2;
                    i5 = arg4;
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o1).$init(o2, o3, o4, i5, i6);
                    return arg3;
            }
        }
    }

    /** build(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/impl/PropertyValueBuffer;)Ljava/lang/Object; */
    public static Object build(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._valueInstantiator;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._allProperties;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createFromObjectWith(arg1, o1, arg2);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) arg2).handleIdValue(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) arg2).buffered();
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValue) arg1).assign(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValue) arg1).next;
                    block = 2; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** findCreatorProperty(I)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object findCreatorProperty(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._propertyLookup;
                    o0 = ((api.java.util.HashMap) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    i2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).getPropertyIndex();
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** findCreatorProperty(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object findCreatorProperty$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._propertyLookup;
        arg1 = ((api.java.util.HashMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
        return arg1;
    }

    /** properties()Ljava/util/Collection; */
    public static Object properties(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._propertyLookup;
        o0 = ((api.java.util.HashMap) o0).values();
        return o0;
    }

    /** startBuilding(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;)Lcom/fasterxml/jackson/databind/deser/impl/PropertyValueBuffer; */
    public static Object startBuilding(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer.$allocate();
        i1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) self)._propertyCount;
        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o0).$init(arg1, arg2, i1, arg3);
        return o0;
    }
}
