package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter;
import java.util.Collections;
import java.util.List;

public class BeanSerializerBuilder {
    private static final BeanPropertyWriter[] NO_PROPERTIES = new BeanPropertyWriter[0];
    protected AnyGetterWriter _anyGetter;
    protected final BeanDescription _beanDesc;
    protected SerializationConfig _config;
    protected Object _filterId;
    protected BeanPropertyWriter[] _filteredProperties;
    protected ObjectIdWriter _objectIdWriter;
    protected List _properties = Collections.emptyList();
    protected AnnotatedMember _typeId;

    public BeanSerializerBuilder(BeanDescription beanDescription) {
        this._beanDesc = beanDescription;
    }

    public BeanSerializerBuilder(BeanSerializerBuilder beanSerializerBuilder) {
        this._beanDesc = beanSerializerBuilder._beanDesc;
        this._properties = beanSerializerBuilder._properties;
        this._filteredProperties = beanSerializerBuilder._filteredProperties;
        this._anyGetter = beanSerializerBuilder._anyGetter;
        this._filterId = beanSerializerBuilder._filterId;
    }

    public JsonSerializer build() {
        if (this._typeId != null && this._config.isEnabled(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            this._typeId.fixAccess(this._config.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }

        AnyGetterWriter anyGetterWriter = this._anyGetter;
        if (anyGetterWriter != null) {
            anyGetterWriter.fixAccess(this._config);
        }

        List list = this._properties;
        BeanPropertyWriter[] values;
        if (list != null && !list.isEmpty()) {
            List list2 = this._properties;
            BeanPropertyWriter[] values2 = (BeanPropertyWriter[])list2.toArray(new BeanPropertyWriter[list2.size()]);
            values = values2;
            if (this._config.isEnabled(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                int number = values2.length;
                int number2 = 0;

                while (true) {
                    values = values2;
                    if (number2 >= number) {
                        break;
                    }

                    values2[number2].fixAccess(this._config);
                    number2++;
                }
            }
        } else {
            if (this._anyGetter == null && this._objectIdWriter == null) {
                return null;
            }

            values = NO_PROPERTIES;
        }

        BeanPropertyWriter[] values3 = this._filteredProperties;
        if (values3 != null && values3.length != this._properties.size()) {
            throw new IllegalStateException(
                String.format(
                    "Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)",
                    this._properties.size(),
                    this._filteredProperties.length
                )
            );
        } else {
            return new BeanSerializer(this._beanDesc.getType(), this, values, this._filteredProperties);
        }
    }

    public BeanSerializer createDummy() {
        return BeanSerializer.createDummy(this._beanDesc.getType(), this);
    }

    public AnyGetterWriter getAnyGetter() {
        return this._anyGetter;
    }

    public BeanDescription getBeanDescription() {
        return this._beanDesc;
    }

    public AnnotatedClass getClassInfo() {
        return this._beanDesc.getClassInfo();
    }

    public Object getFilterId() {
        return this._filterId;
    }

    public BeanPropertyWriter[] getFilteredProperties() {
        return this._filteredProperties;
    }

    public ObjectIdWriter getObjectIdWriter() {
        return this._objectIdWriter;
    }

    public List getProperties() {
        return this._properties;
    }

    public AnnotatedMember getTypeId() {
        return this._typeId;
    }

    public boolean hasProperties() {
        List list = this._properties;
        boolean flag = list != null && list.size() > 0;

        return flag;
    }

    public void setAnyGetter(AnyGetterWriter anyGetterWriter) {
        this._anyGetter = anyGetterWriter;
    }

    public void setConfig(SerializationConfig serializationConfig) {
        this._config = serializationConfig;
    }

    public void setFilterId(Object value) {
        this._filterId = value;
    }

    public void setFilteredProperties(BeanPropertyWriter[] values) {
        if (values != null && values.length != this._properties.size()) {
            throw new IllegalArgumentException(
                String.format("Trying to set %d filtered properties; must match length of non-filtered `properties` (%d)", values.length, this._properties.size())
            );
        } else {
            this._filteredProperties = values;
        }
    }

    public void setObjectIdWriter(ObjectIdWriter objectIdWriter) {
        this._objectIdWriter = objectIdWriter;
    }

    public void setProperties(List list) {
        this._properties = list;
    }

    public void setTypeId(AnnotatedMember annotatedMember) {
        if (this._typeId == null) {
            this._typeId = annotatedMember;
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("Multiple type ids specified with ");
            builder.append(this._typeId);
            builder.append(" and ");
            builder.append(annotatedMember);
            throw new IllegalArgumentException(builder.toString());
        }
    }
}
