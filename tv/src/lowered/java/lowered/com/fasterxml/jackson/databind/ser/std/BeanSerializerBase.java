package lowered.com.fasterxml.jackson.databind.ser.std;

/** BeanSerializerBase.java (com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) */
public abstract class BeanSerializerBase {
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object NAME_FOR_OBJECT_REF;
    /** [Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object[] NO_PROPS;
    /** Lcom/fasterxml/jackson/databind/ser/AnyGetterWriter; */
    public Object _anyGetterWriter;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _beanType;
    /** [Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public Object[] _filteredProps;
    /** Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter; */
    public Object _objectIdWriter;
    /** Ljava/lang/Object; */
    public Object _propertyFilterId;
    /** [Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public Object[] _props;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public Object _serializationShape;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public Object _typeId;

    /** asArraySerializer()Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public abstract Object asArraySerializer();

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void serialize(Object arg1, Object arg2, Object arg3);

    /** withByNameInclusion(Ljava/util/Set;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public abstract Object withByNameInclusion(Object arg1, Object arg2);

    /** withFilterId(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public abstract Object withFilterId$(Object arg1);

    /** withObjectIdWriter(Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public abstract Object withObjectIdWriter(Object arg1);

    /** withProperties([Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public abstract Object withProperties(Object[] arg1, Object[] arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
        o1 = "#object-ref";
        ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(o1);
        api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase.NAME_FOR_OBJECT_REF = o0;
        i0 = 0;
        o0 = null;
        o0 = new api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[i0];
        api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase.NO_PROPS = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/ser/BeanSerializerBuilder;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init$2(arg1);
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._beanType = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props = arg3;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps = arg4;
                    iA1 = 0;
                    arg1 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._typeId = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._anyGetterWriter = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._serializationShape = arg1;
                    block = 3; continue;
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg2).getTypeId();
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._typeId = arg3;
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg2).getAnyGetter();
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._anyGetterWriter = arg3;
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg2).getFilterId();
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId = arg3;
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg2).getObjectIdWriter();
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter = arg3;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg2).getBeanDescription();
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findExpectedFormat(arg1);
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getShape();
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._serializationShape = arg1;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._props;
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._filteredProps;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init$3(arg1, o0, o1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._propertyFilterId;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;Ljava/lang/Object;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) arg1)._handledType;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._beanType;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._beanType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._props;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._filteredProps;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._typeId;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._typeId = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._anyGetterWriter;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._anyGetterWriter = o0;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId = arg3;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._serializationShape;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._serializationShape = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Lcom/fasterxml/jackson/databind/util/NameTransformer;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._props;
        o0 = api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase.rename(o0, arg2);
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._filteredProps;
        arg2 = api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase.rename(o1, arg2);
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init$3(arg1, o0, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Ljava/util/Set;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init$2(arg1, arg2, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i4 = 0, i6 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) arg1)._handledType;
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._beanType;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._beanType = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._props;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._filteredProps;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init(i2);
                    i4 = 0;
                    o4 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o5 = o4;
                    block = 3; continue;
                case 2:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init(i2);
                case 3:
                    i6 = 0;
                    o6 = null;
                case 4:
                    if (i6 >= i2) { block = 10; continue; }
                case 5:
                    o7 = ((Object[]) o0)[i6];
                    o8 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o7).getName();
                    i8 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o8, arg2, arg3);
                    if (i8 == 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    ((api.java.util.ArrayList) o3).add(o7);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o7 = ((Object[]) o1)[i6];
                    ((api.java.util.ArrayList) o5).add(o7);
                case 9:
                    i6 = i6 + 1;
                    block = 4; continue;
                case 10:
                    iA2 = ((api.java.util.ArrayList) o3).size();
                    arg2 = new api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[iA2];
                    arg2 = ((api.java.util.ArrayList) o3).toArray(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[].class);
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props = arg2;
                    if (o5 != null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    iA2 = ((api.java.util.ArrayList) o5).size();
                    arg2 = new api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[iA2];
                    arg2 = ((api.java.util.ArrayList) o5).toArray(arg2);
                    o4 = arg2;
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[].class);
                case 13:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps = o4;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._typeId;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._typeId = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._anyGetterWriter;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._anyGetterWriter = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._objectIdWriter;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._propertyFilterId;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._serializationShape;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._serializationShape = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)V */
    public static void initialize$8(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) arg1)._handledType;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._beanType;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._beanType = o0;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps = arg3;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._typeId;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._typeId = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._anyGetterWriter;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._anyGetterWriter = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._objectIdWriter;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._propertyFilterId;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) arg1)._serializationShape;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._serializationShape = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;[Ljava/lang/String;)V */
    public static void initialize$9(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg2 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.arrayToSet(arg2);
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init$2(arg1, arg2, o0);
        return;
    }

    /** rename([Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;Lcom/fasterxml/jackson/databind/util/NameTransformer;)[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object rename(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 11; continue; }
                case 2:
                    if (arg2 == null) { block = 11; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.util.NameTransformer.NOP;
                    if (arg2 != o0) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = new api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[i0];
                    i2 = 0;
                    o2 = null;
                case 6:
                    if (i2 >= i0) { block = 10; continue; }
                case 7:
                    o3 = ((Object[]) arg1)[i2];
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).rename(arg2);
                    ((Object[]) o1)[i2] = o3;
                case 9:
                    i2 = i2 + 1;
                    block = 6; continue;
                case 10:
                    return o1;
                case 11:
                    return arg1;
            }
        }
    }

    /** _customTypeId(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object _customTypeId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._typeId;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getValue(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                case 5:
                    return arg1;
            }
        }
    }

    /** _serializeObjectId(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/ser/impl/WritableObjectId;)V */
    public static void _serializeObjectId(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._typeIdDef(arg4, arg1, o1);
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, o1);
                    ((api.com.fasterxml.jackson.databind.ser.impl.WritableObjectId) arg5).writeAsField(arg2, arg3, o0);
                    arg5 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
                    if (arg5 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFieldsFiltered(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFields(arg1, arg2, arg3);
                case 3:
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, o1);
                    return;
            }
        }
    }

    /** _serializeWithObjectId(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void _serializeWithObjectId(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o0).generator;
                    o7 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findObjectId(arg1, o1);
                    i1 = ((api.com.fasterxml.jackson.databind.ser.impl.WritableObjectId) o7).writeAsId(arg2, arg3, o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.WritableObjectId) o7).generateId(arg1);
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o0).alwaysAsId;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o0).serializer;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(o1, arg2, arg3);
                    return;
                case 4:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o2)._serializeObjectId(o3, o4, o5, o6, o7);
                    return;
            }
        }
    }

    /** _serializeWithObjectId(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Z)V */
    public static void _serializeWithObjectId$2(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o0).generator;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findObjectId(arg1, o1);
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.WritableObjectId) o1).writeAsId(arg2, arg3, o0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.impl.WritableObjectId) o1).generateId(arg1);
                    i3 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o0).alwaysAsId;
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o0).serializer;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(o2, arg2, arg3);
                    return;
                case 4:
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartObject(arg1);
                case 6:
                    ((api.com.fasterxml.jackson.databind.ser.impl.WritableObjectId) o1).writeAsField(arg2, arg3, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFieldsFiltered(arg1, arg2, arg3);
                    block = 9; continue;
                case 8:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFields(arg1, arg2, arg3);
                case 9:
                    if (arg4 == 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndObject();
                case 11:
                    return;
            }
        }
    }

    /** _typeIdDef(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonToken;)Lcom/fasterxml/jackson/core/type/WritableTypeId; */
    public static Object _typeIdDef(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._typeId;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg1).typeId(arg2, arg3);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getValue(arg2);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "";
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg1).typeId(arg2, arg3, o0);
                    return arg1;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectObjectFormat(arg2);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 8; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findPropertyFilter(arg1, o1, o3);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props;
                    i1 = java.lang.reflect.Array.getLength(o1);
                case 6:
                    if (i2 >= i1) { block = 20; continue; }
                case 7:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props;
                    o3 = ((Object[]) o3)[i2];
                    ((api.com.fasterxml.jackson.databind.ser.PropertyFilter) arg1).depositSchemaProperty(o3, arg2, o0);
                    i2 = i2 + 1;
                    block = 6; continue;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    if (arg1 == null) { block = 12; continue; }
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o0).getActiveView();
                case 12:
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    block = 15; continue;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props;
                case 15:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                case 16:
                    if (i2 >= i1) { block = 20; continue; }
                case 17:
                    o3 = ((Object[]) arg1)[i2];
                    if (o3 == null) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).depositSchemaProperty(arg2, o0);
                case 19:
                    i2 = i2 + 1;
                    block = 16; continue;
                case 20:
                    return;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o9 = arg2;
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    i3 = 0;
                    o3 = null;
                    if (o9 == null) { block = 4; continue; }
                case 1:
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o4 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    block = 5; continue;
                case 4:
                    o4 = o3;
                case 5:
                    o5 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) o0)._handledType;
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) o0).findFormatOverrides(o1, o9, o6);
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    if (o6 == null) { block = 21; continue; }
                case 6:
                    i10 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o6).hasShape();
                    if (i10 == 0) { block = 21; continue; }
                case 7:
                    o10 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o6).getShape();
                    o11 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ANY;
                    if (o10 == o11) { block = 22; continue; }
                case 8:
                    o11 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._serializationShape;
                    if (o10 == o11) { block = 22; continue; }
                case 9:
                    o11 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._beanType;
                    i11 = ((api.com.fasterxml.jackson.databind.JavaType) o11).isEnumType();
                    if (i11 == 0) { block = 15; continue; }
                case 10:
                    o11 = api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape;
                    i12 = ((api.java.lang.Enum) o10).ordinal();
                    i11 = ((int[]) o11)[i12];
                    if (i11 == i7) { block = 14; continue; }
                case 11:
                    i12 = 2;
                    if (i11 == i12) { block = 14; continue; }
                case 12:
                    i12 = 3;
                    if (i11 == i12) { block = 14; continue; }
                case 13:
                    block = 22; continue;
                case 14:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._beanType;
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o5).introspectClassAnnotations$2(o2);
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._beanType;
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getRawClass();
                    o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o2 = api.com.fasterxml.jackson.databind.ser.std.EnumSerializer.construct(o3, o4, o2, o6);
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o1).handlePrimaryContextualization(o2, o9);
                    return o1;
                case 15:
                    o6 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NATURAL;
                    if (o10 != o6) { block = 22; continue; }
                case 16:
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._beanType;
                    i6 = ((api.com.fasterxml.jackson.databind.JavaType) o6).isMapLikeType();
                    if (i6 == 0) { block = 19; continue; }
                case 17:
                    o6 = api.java.util.Map.class;
                    o11 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) o0)._handledType;
                    i6 = ((api.java.lang.Class) o6).isAssignableFrom(o11);
                    if (i6 == 0) { block = 19; continue; }
                case 18:
                    block = 22; continue;
                case 19:
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) o0)._handledType;
                    o11 = api.java.util.Map$Entry.class;
                    i6 = ((api.java.lang.Class) o11).isAssignableFrom(o6);
                    if (i6 == 0) { block = 22; continue; }
                case 20:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._beanType;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).findSuperType(o11);
                    o4 = ((api.com.fasterxml.jackson.databind.JavaType) o2).containedTypeOrUnknown(i8);
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) o2).containedTypeOrUnknown(i7);
                    o10 = api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._beanType;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = o10;
                    o8 = arg2;
                    ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) o2).$init(o3, o4, o5, i6, o7, o8);
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o1).handlePrimaryContextualization(o10, o9);
                    return o1;
                case 21:
                    o10 = o3;
                case 22:
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._objectIdWriter;
                    if (o4 == null) { block = 41; continue; }
                case 23:
                    o11 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findPropertyIgnoralByName(o5, o4);
                    o11 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o11).findIgnoredForSerialization();
                    o5 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findPropertyInclusionByName(o5, o4);
                    o5 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) o5).getIncluded();
                    o12 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findObjectIdInfo(o4);
                    if (o12 != null) { block = 28; continue; }
                case 24:
                    if (o6 == null) { block = 27; continue; }
                case 25:
                    o12 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findObjectReferenceInfo(o4, o3);
                    if (o12 == null) { block = 27; continue; }
                case 26:
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._objectIdWriter;
                    i12 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o12).getAlwaysAsId();
                    o6 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o6).withAlwaysAsId(i12);
                case 27:
                    i13 = i8;
                    block = 36; continue;
                case 28:
                    o6 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findObjectReferenceInfo(o4, o12);
                    o12 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o6).getGeneratorType();
                    o13 = ((api.com.fasterxml.jackson.databind.DatabindContext) o1).constructType(o12);
                    o14 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getTypeFactory();
                    o15 = api.com.fasterxml.jackson.annotation.ObjectIdGenerator.class;
                    o13 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o14).findTypeParameters(o13, o15);
                    o13 = ((Object[]) o13)[i8];
                    o14 = api.com.fasterxml.jackson.annotation.ObjectIdGenerators$PropertyGenerator.class;
                    if (o12 != o14) { block = 35; continue; }
                case 29:
                    o12 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o6).getPropertyName();
                    o12 = ((api.com.fasterxml.jackson.databind.PropertyName) o12).getSimpleName();
                    o13 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._props;
                    i14 = java.lang.reflect.Array.getLength(o13);
                    i13 = i8;
                case 30:
                    if (i13 != i14) { block = 32; continue; }
                case 31:
                    o15 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._beanType;
                    o16 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    o7 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(o16);
                    o8 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o12);
                    o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7, (api.java.lang.Object) o8};
                    o8 = "Invalid Object Id definition for %s: cannot find property with name %s";
                    o7 = api.java.lang.String.format(o8, o7);
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) o1).reportBadDefinition(o15, o7);
                case 32:
                    o7 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._props;
                    o7 = ((Object[]) o7)[i13];
                    o8 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o7).getName();
                    i8 = ((api.java.lang.String) o12).$equals(o8);
                    if (i8 == 0) { block = 34; continue; }
                case 33:
                    o8 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o7).getType();
                    o12 = api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) o12).$init(o6, o7);
                    i6 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o6).getAlwaysAsId();
                    o6 = api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter.construct(o8, o3, o12, i6);
                    block = 36; continue;
                case 34:
                    i13 = i13 + 1;
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    block = 30; continue;
                case 35:
                    o7 = ((api.com.fasterxml.jackson.databind.DatabindContext) o1).objectIdGeneratorInstance(o4, o6);
                    o8 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o6).getPropertyName();
                    i6 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o6).getAlwaysAsId();
                    o6 = api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter.construct(o13, o8, o7, i6);
                    i13 = 0;
                    o13 = null;
                case 36:
                    o2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findFilterId(o4);
                    if (o2 == null) { block = 40; continue; }
                case 37:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._propertyFilterId;
                    if (o4 == null) { block = 42; continue; }
                case 38:
                    i4 = ((api.java.lang.Object) o2).$equals(o4);
                    if (i4 != 0) { block = 40; continue; }
                case 39:
                    block = 42; continue;
                case 40:
                    o2 = o3;
                    block = 42; continue;
                case 41:
                    o2 = o3;
                    o5 = o2;
                    o11 = o5;
                    i13 = 0;
                    o13 = null;
                case 42:
                    if (i13 <= 0) { block = 47; continue; }
                case 43:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._props;
                    i7 = java.lang.reflect.Array.getLength(o4);
                    o4 = api.java.util.Arrays.copyOf$2(o4, i7);
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[].class);
                    o7 = ((Object[]) o4)[i13];
                    i8 = 1;
                    i12 = 0;
                    o12 = null;
                    api.java.lang.System.arraycopy(o4, i12, o4, i8, i13);
                    ((Object[]) o4)[i12] = o7;
                    o7 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._filteredProps;
                    if (o7 != null) { block = 45; continue; }
                case 44:
                    block = 46; continue;
                case 45:
                    i3 = java.lang.reflect.Array.getLength(o7);
                    o3 = api.java.util.Arrays.copyOf$2(o7, i3);
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[].class);
                    o7 = ((Object[]) o3)[i13];
                    api.java.lang.System.arraycopy(o3, i12, o3, i8, i13);
                    ((Object[]) o3)[i12] = o7;
                case 46:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0).withProperties(o4, o3);
                    block = 48; continue;
                case 47:
                    o3 = o0;
                case 48:
                    if (o6 == null) { block = 51; continue; }
                case 49:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o6).idType;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o1).findValueSerializer(o4, o9);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o6).withSerializer(o1);
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._objectIdWriter;
                    if (o1 == o4) { block = 51; continue; }
                case 50:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o3).withObjectIdWriter(o1);
                case 51:
                    if (o11 == null) { block = 53; continue; }
                case 52:
                    i1 = ((api.java.util.Set) o11).isEmpty();
                    if (i1 == 0) { block = 54; continue; }
                case 53:
                    if (o5 == null) { block = 55; continue; }
                case 54:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o3).withByNameInclusion(o11, o5);
                case 55:
                    if (o2 == null) { block = 57; continue; }
                case 56:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o3).withFilterId(o2);
                case 57:
                    if (o10 != null) { block = 59; continue; }
                case 58:
                    o10 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0)._serializationShape;
                case 59:
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ARRAY;
                    if (o10 != o1) { block = 61; continue; }
                case 60:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o3).asArraySerializer();
                    return o1;
                case 61:
                    return o3;
            }
        }
    }

    /** findConvertingSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findConvertingSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg2).getMember();
                    if (o2 == null) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSerializationConverter(o2);
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg2).getMember();
                    o0 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).converterInstance(o2, o0);
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getTypeFactory();
                    o2 = ((api.com.fasterxml.jackson.databind.util.Converter) o0).getOutputType(o2);
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o2).isJavaLangObject();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findValueSerializer(o2, arg2);
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) arg1).$init(o0, o2, o1);
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "object";
                    i0 = 1;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg2, i0);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self)._handledType;
                    o1 = api.com.fasterxml.jackson.databind.jsonschema.JsonSerializableSchema.class;
                    o0 = ((api.java.lang.Class) o0).getAnnotation(o1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.jsonschema.JsonSerializableSchema.class);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.jsonschema.JsonSerializableSchema) o0).id();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.java.lang.String) o0).isEmpty();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = "id";
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg2).put(o1, o0);
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) arg2).objectNode();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findPropertyFilter(arg1, o1, o2);
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i1 >= i4) { block = 12; continue; }
                case 8:
                    o3 = ((Object[]) o3)[i1];
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).depositSchemaProperty$2(o0, arg1);
                    block = 11; continue;
                case 10:
                    ((api.com.fasterxml.jackson.databind.ser.PropertyFilter) o2).depositSchemaProperty$2(o3, o0, arg1);
                case 11:
                    i1 = i1 + 1;
                    block = 7; continue;
                case 12:
                    arg1 = "properties";
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg2).set(arg1, o0);
                    return arg2;
            }
        }
    }

    /** properties()Ljava/util/Iterator; */
    public static Object properties(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props;
        o0 = api.java.util.Arrays.asList(o0);
        o0 = ((api.java.util.List) o0).iterator();
        return o0;
    }

    /** resolve(Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void resolve(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o0);
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props;
                    i2 = java.lang.reflect.Array.getLength(o2);
                case 4:
                    if (i1 >= i2) { block = 29; continue; }
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props;
                    o3 = ((Object[]) o3)[i1];
                    i4 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).willSuppressNulls();
                    if (i4 != 0) { block = 11; continue; }
                case 6:
                    i4 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).hasNullSerializer();
                    if (i4 != 0) { block = 11; continue; }
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findNullValueSerializer(o3);
                    if (o4 == null) { block = 11; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).assignNullSerializer(o4);
                    if (i1 >= i0) { block = 11; continue; }
                case 9:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    o5 = ((Object[]) o5)[i1];
                    if (o5 == null) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o5).assignNullSerializer(o4);
                case 11:
                    i4 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).hasSerializer();
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    block = 28; continue;
                case 13:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).findConvertingSerializer(arg1, o3);
                    if (o4 != null) { block = 24; continue; }
                case 14:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).getSerializationType();
                    if (o4 != null) { block = 19; continue; }
                case 15:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).getType();
                    i5 = ((api.com.fasterxml.jackson.databind.JavaType) o4).isFinal();
                    if (i5 != 0) { block = 19; continue; }
                case 16:
                    i5 = ((api.com.fasterxml.jackson.databind.JavaType) o4).isContainerType();
                    if (i5 != 0) { block = 18; continue; }
                case 17:
                    i5 = ((api.com.fasterxml.jackson.databind.JavaType) o4).containedTypeCount();
                    if (i5 <= 0) { block = 28; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).setNonTrivialBaseType(o4);
                    block = 28; continue;
                case 19:
                    o5 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findValueSerializer(o4, o3);
                    i6 = ((api.com.fasterxml.jackson.databind.JavaType) o4).isContainerType();
                    if (i6 == 0) { block = 23; continue; }
                case 20:
                    o4 = ((api.com.fasterxml.jackson.databind.JavaType) o4).getContentType();
                    o4 = ((api.com.fasterxml.jackson.databind.JavaType) o4).getTypeHandler();
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.jsontype.TypeSerializer.class);
                    if (o4 == null) { block = 23; continue; }
                case 21:
                    i6 = (o5 instanceof api.com.fasterxml.jackson.databind.ser.ContainerSerializer ? 1 : 0);
                    if (i6 == 0) { block = 23; continue; }
                case 22:
                    o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.databind.ser.ContainerSerializer.class);
                    o4 = ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) o5).withValueTypeSerializer(o4);
                    block = 24; continue;
                case 23:
                    o4 = o5;
                case 24:
                    if (i1 >= i0) { block = 27; continue; }
                case 25:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    o5 = ((Object[]) o5)[i1];
                    if (o5 == null) { block = 27; continue; }
                case 26:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o5).assignSerializer(o4);
                    block = 28; continue;
                case 27:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).assignSerializer(o4);
                case 28:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 29:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._anyGetterWriter;
                    if (o0 == null) { block = 31; continue; }
                case 30:
                    ((api.com.fasterxml.jackson.databind.ser.AnyGetterWriter) o0).resolve(arg1);
                case 31:
                    return;
            }
        }
    }

    /** serializeFields(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeFields(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "[anySetter]";
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getActiveView();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    block = 4; continue;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    try {
                        i3 = java.lang.reflect.Array.getLength(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        if (i2 >= i3) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o4 = ((Object[]) o1)[i2];
                        if (o4 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o4).serializeAsField(arg1, arg2, arg3);
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg3 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        arg2 = caughtError;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        i2 = i2 + 1;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._anyGetterWriter;
                        if (o3 == null) { block = 23; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        ((api.com.fasterxml.jackson.databind.ser.AnyGetterWriter) o3).getAndSerialize(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    block = 23; continue;
                case 15:
                    o3 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    o4 = "Infinite recursion (StackOverflowError)";
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o3).$init(arg2, o4, arg3);
                    iA2 = java.lang.reflect.Array.getLength(o1);
                    if (i2 != iA2) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    arg2 = ((Object[]) o1)[i2];
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg2).getName();
                case 18:
                    arg2 = api.com.fasterxml.jackson.databind.JsonMappingException$Reference.$allocate();
                    ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) arg2).$init(arg1, o0);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o3).prependPath(arg2);
                    throw (Throwable) o3;
                case 19:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    if (i2 != i3) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    o0 = ((Object[]) o1)[i2];
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).getName();
                case 22:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, arg2, arg1, o0);
                case 23:
                    return;
            }
        }
    }

    /** serializeFieldsFiltered(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeFieldsFiltered(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "[anySetter]";
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getActiveView();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    block = 4; continue;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props;
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findPropertyFilter(arg3, o2, arg1);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFields(arg1, arg2, arg3);
                    return;
                case 6:
                    i3 = 0;
                    o3 = null;
                case 7:
                    try {
                        i4 = java.lang.reflect.Array.getLength(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        if (i3 >= i4) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        o5 = ((Object[]) o1)[i3];
                        if (o5 == null) { block = 13; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        ((api.com.fasterxml.jackson.databind.ser.PropertyFilter) o2).serializeAsField(arg1, arg2, arg3, o5);
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        arg3 = caughtError;
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        arg2 = caughtError;
                        block = 21; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        i3 = i3 + 1;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._anyGetterWriter;
                        if (o4 == null) { block = 25; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    try {
                        ((api.com.fasterxml.jackson.databind.ser.AnyGetterWriter) o4).getAndFilter(arg1, arg2, arg3, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    block = 25; continue;
                case 17:
                    o2 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    o4 = "Infinite recursion (StackOverflowError)";
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o2).$init(arg2, o4, arg3);
                    iA2 = java.lang.reflect.Array.getLength(o1);
                    if (i3 != iA2) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    arg2 = ((Object[]) o1)[i3];
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg2).getName();
                case 20:
                    arg2 = api.com.fasterxml.jackson.databind.JsonMappingException$Reference.$allocate();
                    ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) arg2).$init(arg1, o0);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o2).prependPath(arg2);
                    throw (Throwable) o2;
                case 21:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i3 != i2) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    o0 = ((Object[]) o1)[i3];
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).getName();
                case 24:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, arg2, arg1, o0);
                case 25:
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._serializeWithObjectId(arg1, arg2, arg3, arg4);
                    return;
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._typeIdDef(arg4, arg1, o0);
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, o0);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFieldsFiltered(arg1, arg2, arg3);
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFields(arg1, arg2, arg3);
                case 5:
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, o0);
                    return;
            }
        }
    }

    /** usesObjectId()Z */
    public static int usesObjectId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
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

    /** withFilterId(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object withFilterId(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).withFilterId(arg1);
        return arg1;
    }

    /** withIgnorals(Ljava/util/Set;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withIgnorals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).withByNameInclusion(arg1, o0);
        return arg1;
    }

    /** withIgnorals([Ljava/lang/String;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withIgnorals$2(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.arrayToSet(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).withIgnorals(arg1);
        return arg1;
    }
}
