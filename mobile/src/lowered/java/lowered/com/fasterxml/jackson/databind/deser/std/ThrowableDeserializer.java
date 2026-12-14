package lowered.com.fasterxml.jackson.databind.deser.std;

/** com.fasterxml.jackson.databind.deser.std.ThrowableDeserializer */
public final class ThrowableDeserializer {
    public static final String PROP_NAME_MESSAGE = "message";
    public static final long serialVersionUID = 1L;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializer;Lcom/fasterxml/jackson/databind/util/NameTransformer;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).$init(arg1, arg2);
        return;
    }

    /** deserializeFromObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromObject(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._deserializeUsingPropertyBased(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isAbstract();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).getValueInstantiator();
                    o6 = "abstract type (need to add/enable type information?)";
                    o7 = new api.java.lang.Object[i1];
                    o2 = arg2;
                    o5 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o2).handleMissingInstantiator(o3, o4, o5, o6, o7);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateFromString();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i2 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o2).canCreateUsingDefault();
                    if (i0 != 0) { block = 9; continue; }
                case 7:
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).getValueInstantiator();
                    o7 = "Throwable needs a default constructor, a single-String-arg constructor; or explicit @JsonCreator";
                    o8 = new api.java.lang.Object[i1];
                    o3 = arg2;
                    o6 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o3).handleMissingInstantiator(o4, o5, o6, o7, o8);
                    return arg1;
                case 9:
                    i2 = 0;
                    o2 = null;
                    i5 = i1;
                    o3 = o2;
                    o4 = o3;
                case 10:
                    o6 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    i6 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o6);
                    if (i6 != 0) { block = 31; continue; }
                case 11:
                    o6 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o7 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o7).find(o6);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o7 == null) { block = 17; continue; }
                case 12:
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o7).deserializeAndSet(arg1, arg2, o3);
                    block = 30; continue;
                case 14:
                    if (o4 != null) { block = 16; continue; }
                case 15:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    i4 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o4).size();
                    i4 = i4 + i4;
                    o4 = new api.java.lang.Object[i4];
                case 16:
                    i6 = i5 + 1;
                    ((Object[]) o4)[i5] = o7;
                    i5 = i5 + 2;
                    o7 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o7).deserialize(arg1, arg2);
                    ((Object[]) o4)[i6] = o7;
                    block = 30; continue;
                case 17:
                    o7 = "message";
                    i7 = ((api.java.lang.String) o7).$equals(o6);
                    if (i7 == 0) { block = 24; continue; }
                case 18:
                    if (i0 == 0) { block = 24; continue; }
                case 19:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o6 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getValueAsString();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o3).createFromString(arg2, o6);
                    if (o4 == null) { block = 30; continue; }
                case 20:
                    i6 = i1;
                case 21:
                    if (i6 >= i5) { block = 23; continue; }
                case 22:
                    o7 = ((Object[]) o4)[i6];
                    o7 = bridge.Runtime.cast(o7, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    i8 = i6 + 1;
                    o8 = ((Object[]) o4)[i8];
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o7).set(o3, o8);
                    i6 = i6 + 2;
                    block = 21; continue;
                case 23:
                    o4 = o2;
                    block = 30; continue;
                case 24:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    if (o7 == null) { block = 27; continue; }
                case 25:
                    i7 = ((api.java.util.Set) o7).contains(o6);
                    if (i7 == 0) { block = 27; continue; }
                case 26:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 30; continue;
                case 27:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o7 == null) { block = 29; continue; }
                case 28:
                    ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o7).deserializeAndSet(arg1, arg2, o3, o6);
                    block = 30; continue;
                case 29:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownProperty(arg1, arg2, o3, o6);
                case 30:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 10; continue;
                case 31:
                    if (o3 != null) { block = 39; continue; }
                case 32:
                    if (i0 == 0) { block = 35; continue; }
                case 33:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) arg1).createFromString(arg2, o2);
                case 34:
                    o3 = arg1;
                    block = 36; continue;
                case 35:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) arg1).createUsingDefault(arg2);
                    block = 34; continue;
                case 36:
                    if (o4 == null) { block = 39; continue; }
                case 37:
                    if (i1 >= i5) { block = 39; continue; }
                case 38:
                    arg1 = ((Object[]) o4)[i1];
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    iA2 = i1 + 1;
                    arg2 = ((Object[]) o4)[iA2];
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).set(o3, arg2);
                    i1 = i1 + 2;
                    block = 37; continue;
                case 39:
                    return o3;
            }
        }
    }

    /** unwrappingDeserializer(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object unwrappingDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o1 = api.com.fasterxml.jackson.databind.deser.std.ThrowableDeserializer.class;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.ThrowableDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.ThrowableDeserializer) o0).$init(self, arg1);
                    return o0;
            }
        }
    }
}
