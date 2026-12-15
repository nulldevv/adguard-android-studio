package lowered.com.fasterxml.jackson.databind.deser.impl;

/** ExternalTypeHandler.java (com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) */
public final class ExternalTypeHandler$Builder {
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _beanType;
    /** Ljava/util/Map; */
    public Object _nameToPropertyIndex;
    /** Ljava/util/List; */
    public Object _properties;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._properties = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._nameToPropertyIndex = o0;
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._beanType = arg1;
        return;
    }

    /** _addPropertyIndex(Ljava/lang/String;Ljava/lang/Integer;)V */
    public static void _addPropertyIndex(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._nameToPropertyIndex;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._nameToPropertyIndex;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 5; continue;
                case 2:
                    i1 = (o0 instanceof api.java.util.List ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    ((api.java.util.List) o0).add(arg2);
                    block = 5; continue;
                case 4:
                    o1 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o1).$init();
                    ((api.java.util.List) o1).add(o0);
                    ((api.java.util.List) o1).add(arg2);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._nameToPropertyIndex;
                    ((api.java.util.Map) arg2).put(arg1, o1);
                case 5:
                    return;
            }
        }
    }

    /** addExternal(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)V */
    public static void addExternal(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._properties;
        i0 = ((api.java.util.List) o0).size();
        o0 = api.java.lang.Integer.valueOf(i0);
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._properties;
        o2 = api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o2).$init(arg1, arg2);
        ((api.java.util.List) o1).add(o2);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._addPropertyIndex(arg1, o0);
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg2).getPropertyName();
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._addPropertyIndex(arg1, o0);
        return;
    }

    /** build(Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;)Lcom/fasterxml/jackson/databind/deser/impl/ExternalTypeHandler; */
    public static Object build(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._properties;
                    i0 = ((api.java.util.List) o0).size();
                    o3 = new api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._properties;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty.class);
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o2).getTypePropertyName();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1).find(o4);
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o2).linkTypeProperty(o4);
                case 4:
                    ((Object[]) o3)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._beanType;
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) self)._nameToPropertyIndex;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = arg1;
                    ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o1).$init(o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }
}
