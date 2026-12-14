package com.fasterxml.jackson.databind;

/** ObjectMapper.java */
class ObjectMapper$1 implements com.fasterxml.jackson.databind.Module$SetupContext {
    final com.fasterxml.jackson.databind.ObjectMapper this$0;

    public ObjectMapper$1(com.fasterxml.jackson.databind.ObjectMapper objectMapper) {
        this.this$0 = objectMapper;
    }

    public void addAbstractTypeResolver(com.fasterxml.jackson.databind.AbstractTypeResolver abstractTypeResolver) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext = objectMapper._deserializationContext;
        com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory = ((com.fasterxml.jackson.databind.DeserializationContext) defaultDeserializationContext)._factory;
        com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory2 = deserializerFactory.withAbstractTypeResolver(abstractTypeResolver);
        com.fasterxml.jackson.databind.ObjectMapper objectMapper2 = this.this$0;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext2 = objectMapper2._deserializationContext;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext3 = defaultDeserializationContext2.with(deserializerFactory2);
        objectMapper2._deserializationContext = defaultDeserializationContext3;
    }

    public void addBeanDeserializerModifier(com.fasterxml.jackson.databind.deser.BeanDeserializerModifier beanDeserializerModifier) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext = objectMapper._deserializationContext;
        com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory = ((com.fasterxml.jackson.databind.DeserializationContext) defaultDeserializationContext)._factory;
        com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory2 = deserializerFactory.withDeserializerModifier(beanDeserializerModifier);
        com.fasterxml.jackson.databind.ObjectMapper objectMapper2 = this.this$0;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext2 = objectMapper2._deserializationContext;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext3 = defaultDeserializationContext2.with(deserializerFactory2);
        objectMapper2._deserializationContext = defaultDeserializationContext3;
    }

    public void addBeanSerializerModifier(com.fasterxml.jackson.databind.ser.BeanSerializerModifier beanSerializerModifier) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.ser.SerializerFactory serializerFactory = objectMapper._serializerFactory;
        com.fasterxml.jackson.databind.ser.SerializerFactory serializerFactory2 = serializerFactory.withSerializerModifier(beanSerializerModifier);
        objectMapper._serializerFactory = serializerFactory2;
    }

    public void addDeserializationProblemHandler(com.fasterxml.jackson.databind.deser.DeserializationProblemHandler deserializationProblemHandler) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        objectMapper.addHandler(deserializationProblemHandler);
    }

    public void addDeserializers(com.fasterxml.jackson.databind.deser.Deserializers deserializers) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext = objectMapper._deserializationContext;
        com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory = ((com.fasterxml.jackson.databind.DeserializationContext) defaultDeserializationContext)._factory;
        com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory2 = deserializerFactory.withAdditionalDeserializers(deserializers);
        com.fasterxml.jackson.databind.ObjectMapper objectMapper2 = this.this$0;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext2 = objectMapper2._deserializationContext;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext3 = defaultDeserializationContext2.with(deserializerFactory2);
        objectMapper2._deserializationContext = defaultDeserializationContext3;
    }

    public void addKeyDeserializers(com.fasterxml.jackson.databind.deser.KeyDeserializers keyDeserializers) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext = objectMapper._deserializationContext;
        com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory = ((com.fasterxml.jackson.databind.DeserializationContext) defaultDeserializationContext)._factory;
        com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory2 = deserializerFactory.withAdditionalKeyDeserializers(keyDeserializers);
        com.fasterxml.jackson.databind.ObjectMapper objectMapper2 = this.this$0;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext2 = objectMapper2._deserializationContext;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext3 = defaultDeserializationContext2.with(deserializerFactory2);
        objectMapper2._deserializationContext = defaultDeserializationContext3;
    }

    public void addKeySerializers(com.fasterxml.jackson.databind.ser.Serializers serializers) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.ser.SerializerFactory serializerFactory = objectMapper._serializerFactory;
        com.fasterxml.jackson.databind.ser.SerializerFactory serializerFactory2 = serializerFactory.withAdditionalKeySerializers(serializers);
        objectMapper._serializerFactory = serializerFactory2;
    }

    public void addSerializers(com.fasterxml.jackson.databind.ser.Serializers serializers) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.ser.SerializerFactory serializerFactory = objectMapper._serializerFactory;
        com.fasterxml.jackson.databind.ser.SerializerFactory serializerFactory2 = serializerFactory.withAdditionalSerializers(serializers);
        objectMapper._serializerFactory = serializerFactory2;
    }

    public void addTypeModifier(com.fasterxml.jackson.databind.type.TypeModifier typeModifier) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.type.TypeFactory typeFactory = objectMapper._typeFactory;
        com.fasterxml.jackson.databind.type.TypeFactory typeFactory2 = typeFactory.withModifier(typeModifier);
        com.fasterxml.jackson.databind.ObjectMapper objectMapper2 = this.this$0;
        objectMapper2.setTypeFactory(typeFactory2);
    }

    public void addValueInstantiators(com.fasterxml.jackson.databind.deser.ValueInstantiators valueInstantiators) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext = objectMapper._deserializationContext;
        com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory = ((com.fasterxml.jackson.databind.DeserializationContext) defaultDeserializationContext)._factory;
        com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory2 = deserializerFactory.withValueInstantiators(valueInstantiators);
        com.fasterxml.jackson.databind.ObjectMapper objectMapper2 = this.this$0;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext2 = objectMapper2._deserializationContext;
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext defaultDeserializationContext3 = defaultDeserializationContext2.with(deserializerFactory2);
        objectMapper2._deserializationContext = defaultDeserializationContext3;
    }

    public void appendAnnotationIntrospector(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig = objectMapper._deserializationConfig;
        com.fasterxml.jackson.databind.cfg.MapperConfigBase mapperConfigBase = ((com.fasterxml.jackson.databind.cfg.MapperConfigBase) deserializationConfig).withAppendedAnnotationIntrospector(annotationIntrospector);
        com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig2 = (com.fasterxml.jackson.databind.DeserializationConfig) mapperConfigBase;
        objectMapper._deserializationConfig = deserializationConfig2;
        com.fasterxml.jackson.databind.ObjectMapper objectMapper2 = this.this$0;
        com.fasterxml.jackson.databind.SerializationConfig serializationConfig = objectMapper2._serializationConfig;
        com.fasterxml.jackson.databind.cfg.MapperConfigBase mapperConfigBase2 = ((com.fasterxml.jackson.databind.cfg.MapperConfigBase) serializationConfig).withAppendedAnnotationIntrospector(annotationIntrospector);
        com.fasterxml.jackson.databind.SerializationConfig serializationConfig2 = (com.fasterxml.jackson.databind.SerializationConfig) mapperConfigBase2;
        objectMapper2._serializationConfig = serializationConfig2;
    }

    public com.fasterxml.jackson.databind.cfg.MutableConfigOverride configOverride(Class type) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        return objectMapper.configOverride(type);
    }

    public com.fasterxml.jackson.core.Version getMapperVersion() {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        return objectMapper.version();
    }

    public com.fasterxml.jackson.core.ObjectCodec getOwner() {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        return objectMapper;
    }

    public com.fasterxml.jackson.databind.type.TypeFactory getTypeFactory() {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        return objectMapper._typeFactory;
    }

    public void insertAnnotationIntrospector(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig = objectMapper._deserializationConfig;
        com.fasterxml.jackson.databind.cfg.MapperConfigBase mapperConfigBase = ((com.fasterxml.jackson.databind.cfg.MapperConfigBase) deserializationConfig).withInsertedAnnotationIntrospector(annotationIntrospector);
        com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig2 = (com.fasterxml.jackson.databind.DeserializationConfig) mapperConfigBase;
        objectMapper._deserializationConfig = deserializationConfig2;
        com.fasterxml.jackson.databind.ObjectMapper objectMapper2 = this.this$0;
        com.fasterxml.jackson.databind.SerializationConfig serializationConfig = objectMapper2._serializationConfig;
        com.fasterxml.jackson.databind.cfg.MapperConfigBase mapperConfigBase2 = ((com.fasterxml.jackson.databind.cfg.MapperConfigBase) serializationConfig).withInsertedAnnotationIntrospector(annotationIntrospector);
        com.fasterxml.jackson.databind.SerializationConfig serializationConfig2 = (com.fasterxml.jackson.databind.SerializationConfig) mapperConfigBase2;
        objectMapper2._serializationConfig = serializationConfig2;
    }

    public boolean isEnabled(com.fasterxml.jackson.core.JsonFactory$Feature feature) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        return objectMapper.isEnabled(feature);
    }

    public boolean isEnabled(com.fasterxml.jackson.core.JsonGenerator$Feature feature) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        return objectMapper.isEnabled(feature);
    }

    public boolean isEnabled(com.fasterxml.jackson.core.JsonParser$Feature feature) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        return objectMapper.isEnabled(feature);
    }

    public boolean isEnabled(com.fasterxml.jackson.databind.DeserializationFeature deserializationFeature) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        return objectMapper.isEnabled(deserializationFeature);
    }

    public boolean isEnabled(com.fasterxml.jackson.databind.MapperFeature mapperFeature) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        return objectMapper.isEnabled(mapperFeature);
    }

    public boolean isEnabled(com.fasterxml.jackson.databind.SerializationFeature serializationFeature) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        return objectMapper.isEnabled(serializationFeature);
    }

    public void registerSubtypes(java.util.Collection collection) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        objectMapper.registerSubtypes(collection);
    }

    public void registerSubtypes(com.fasterxml.jackson.databind.jsontype.NamedType[] array) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        objectMapper.registerSubtypes(array);
    }

    public void registerSubtypes(Class[] array) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        objectMapper.registerSubtypes(array);
    }

    public void setClassIntrospector(com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig = objectMapper._deserializationConfig;
        com.fasterxml.jackson.databind.cfg.MapperConfigBase mapperConfigBase = ((com.fasterxml.jackson.databind.cfg.MapperConfigBase) deserializationConfig).with(classIntrospector);
        com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig2 = (com.fasterxml.jackson.databind.DeserializationConfig) mapperConfigBase;
        objectMapper._deserializationConfig = deserializationConfig2;
        com.fasterxml.jackson.databind.ObjectMapper objectMapper2 = this.this$0;
        com.fasterxml.jackson.databind.SerializationConfig serializationConfig = objectMapper2._serializationConfig;
        com.fasterxml.jackson.databind.cfg.MapperConfigBase mapperConfigBase2 = ((com.fasterxml.jackson.databind.cfg.MapperConfigBase) serializationConfig).with(classIntrospector);
        com.fasterxml.jackson.databind.SerializationConfig serializationConfig2 = (com.fasterxml.jackson.databind.SerializationConfig) mapperConfigBase2;
        objectMapper2._serializationConfig = serializationConfig2;
    }

    public void setMixInAnnotations(Class type, Class type2) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        objectMapper.addMixIn(type, type2);
    }

    public void setNamingStrategy(com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy) {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.this$0;
        objectMapper.setPropertyNamingStrategy(propertyNamingStrategy);
    }
}
