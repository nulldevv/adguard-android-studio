package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** com.fasterxml.jackson.databind.jsontype.impl.AsExistingPropertyTypeSerializer */
public final class AsExistingPropertyTypeSerializer {

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver;Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeSerializer) self).$init(arg1, arg2, arg3);
        return;
    }

    /** forProperty(Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public static Object forProperty(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsExistingPropertyTypeSerializer) self).forProperty(arg1);
        return arg1;
    }

    /** forProperty(Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/jsontype/impl/AsArrayTypeSerializer; */
    public static Object forProperty$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsExistingPropertyTypeSerializer) self).forProperty(arg1);
        return arg1;
    }

    /** forProperty(Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/jsontype/impl/AsExistingPropertyTypeSerializer; */
    public static Object forProperty$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeSerializerBase) self)._property;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.jsontype.impl.AsExistingPropertyTypeSerializer.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeSerializerBase) self)._idResolver;
                    o2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeSerializer) self)._typePropertyName;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsExistingPropertyTypeSerializer) o0).$init(o1, arg1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** forProperty(Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/jsontype/impl/AsPropertyTypeSerializer; */
    public static Object forProperty$4(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsExistingPropertyTypeSerializer) self).forProperty(arg1);
        return arg1;
    }

    /** getTypeInclusion()Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object getTypeInclusion(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.EXISTING_PROPERTY;
        return o0;
    }
}
