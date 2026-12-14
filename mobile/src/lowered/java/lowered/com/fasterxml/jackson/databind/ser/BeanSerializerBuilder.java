package lowered.com.fasterxml.jackson.databind.ser;

/** com.fasterxml.jackson.databind.ser.BeanSerializerBuilder */
public final class BeanSerializerBuilder {
    /** [Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object[] NO_PROPERTIES;
    /** Lcom/fasterxml/jackson/databind/ser/AnyGetterWriter; */
    public Object _anyGetter;
    /** Lcom/fasterxml/jackson/databind/BeanDescription; */
    public Object _beanDesc;
    /** Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public Object _config;
    /** Ljava/lang/Object; */
    public Object _filterId;
    /** [Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public Object[] _filteredProperties;
    /** Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter; */
    public Object _objectIdWriter;
    /** Ljava/util/List; */
    public Object _properties;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public Object _typeId;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[i0];
        api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder.NO_PROPERTIES = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/BeanDescription;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.Collections.emptyList();
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._beanDesc = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/BeanSerializerBuilder;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.Collections.emptyList();
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg1)._beanDesc;
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._beanDesc = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg1)._properties;
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg1)._filteredProperties;
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._filteredProperties = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg1)._anyGetter;
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._anyGetter = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg1)._filterId;
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._filterId = arg1;
        return;
    }

    /** build()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._typeId;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._config;
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._typeId;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._config;
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).isEnabled(o2);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).fixAccess(i1);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._anyGetter;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._config;
                    ((api.com.fasterxml.jackson.databind.ser.AnyGetterWriter) o0).fixAccess(o1);
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties;
                    if (o0 == null) { block = 12; continue; }
                case 6:
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties;
                    i1 = ((api.java.util.List) o0).size();
                    o1 = new api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[i1];
                    o0 = ((api.java.util.List) o0).toArray(o1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[].class);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._config;
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).isEnabled(o2);
                    if (i1 == 0) { block = 16; continue; }
                case 9:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 10:
                    if (i2 >= i1) { block = 16; continue; }
                case 11:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._config;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o3).fixAccess(o4);
                    i2 = i2 + 1;
                    block = 10; continue;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._anyGetter;
                    if (o0 != null) { block = 15; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._objectIdWriter;
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder.NO_PROPERTIES;
                case 16:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._filteredProperties;
                    if (o1 == null) { block = 20; continue; }
                case 17:
                    i1 = java.lang.reflect.Array.getLength(o1);
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 != i2) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties;
                    i1 = ((api.java.util.List) o1).size();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._filteredProperties;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 20:
                    o1 = api.com.fasterxml.jackson.databind.ser.BeanSerializer.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._beanDesc;
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o2).getType();
                    o3 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._filteredProperties;
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializer) o1).$init(o2, self, o0, o3);
                    return o1;
            }
        }
    }

    /** createDummy()Lcom/fasterxml/jackson/databind/ser/BeanSerializer; */
    public static Object createDummy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._beanDesc;
        o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).getType();
        o0 = api.com.fasterxml.jackson.databind.ser.BeanSerializer.createDummy(o0, self);
        return o0;
    }

    /** getAnyGetter()Lcom/fasterxml/jackson/databind/ser/AnyGetterWriter; */
    public static Object getAnyGetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._anyGetter;
        return o0;
    }

    /** getBeanDescription()Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object getBeanDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._beanDesc;
        return o0;
    }

    /** getClassInfo()Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object getClassInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._beanDesc;
        o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).getClassInfo();
        return o0;
    }

    /** getFilterId()Ljava/lang/Object; */
    public static Object getFilterId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._filterId;
        return o0;
    }

    /** getFilteredProperties()[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object getFilteredProperties(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._filteredProperties;
        return o0;
    }

    /** getObjectIdWriter()Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter; */
    public static Object getObjectIdWriter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._objectIdWriter;
        return o0;
    }

    /** getProperties()Ljava/util/List; */
    public static Object getProperties(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties;
        return o0;
    }

    /** getTypeId()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getTypeId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._typeId;
        return o0;
    }

    /** hasProperties()Z */
    public static int hasProperties(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 <= 0) { block = 3; continue; }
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

    /** setAnyGetter(Lcom/fasterxml/jackson/databind/ser/AnyGetterWriter;)V */
    public static void setAnyGetter(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._anyGetter = arg1;
        return;
    }

    /** setConfig(Lcom/fasterxml/jackson/databind/SerializationConfig;)V */
    public static void setConfig(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._config = arg1;
        return;
    }

    /** setFilterId(Ljava/lang/Object;)V */
    public static void setFilterId(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._filterId = arg1;
        return;
    }

    /** setFilteredProperties([Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)V */
    public static void setFilteredProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties;
                    i1 = ((api.java.util.List) o1).size();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o1};
                    o1 = "Trying to set %d filtered properties; must match length of non-filtered `properties` (%d)";
                    arg1 = api.java.lang.String.format(o1, arg1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._filteredProperties = arg1;
                    return;
            }
        }
    }

    /** setObjectIdWriter(Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;)V */
    public static void setObjectIdWriter(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._objectIdWriter = arg1;
        return;
    }

    /** setProperties(Ljava/util/List;)V */
    public static void setProperties(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._properties = arg1;
        return;
    }

    /** setTypeId(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)V */
    public static void setTypeId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._typeId;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._typeId = arg1;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Multiple type ids specified with ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) self)._typeId;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " and ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
