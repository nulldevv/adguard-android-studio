package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.JsonFormat$Value;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.io.SerializedString;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.ClassIntrospector;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider;
import com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver;
import com.fasterxml.jackson.databind.jsontype.DefaultBaseTypeLimitingValidator;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;
import com.fasterxml.jackson.databind.jsontype.SubtypeResolver;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;

public abstract class MapperConfig implements ClassIntrospector$MixInResolver, Serializable {
    protected static final JsonFormat$Value EMPTY_FORMAT = JsonFormat$Value.empty();
    protected static final com.fasterxml.jackson.annotation.JsonInclude$Value EMPTY_INCLUDE = com.fasterxml.jackson.annotation.JsonInclude$Value.empty();
    private static final long serialVersionUID = 2L;
    protected final BaseSettings _base;
    protected final int _mapperFeatures;

    public MapperConfig(BaseSettings baseSettings, int number) {
        this._base = baseSettings;
        this._mapperFeatures = number;
    }

    public MapperConfig(MapperConfig mapperConfig) {
        this._base = mapperConfig._base;
        this._mapperFeatures = mapperConfig._mapperFeatures;
    }

    public MapperConfig(MapperConfig mapperConfig, int number) {
        this._base = mapperConfig._base;
        this._mapperFeatures = number;
    }

    public MapperConfig(MapperConfig mapperConfig, BaseSettings baseSettings) {
        this._base = baseSettings;
        this._mapperFeatures = mapperConfig._mapperFeatures;
    }

    public static int collectFeatureDefaults(Class type) {
        Enum[] values = (Enum[])type.getEnumConstants();
        int number = values.length;
        int number2 = 0;
        int number3 = 0;

        while (number2 < number) {
            ConfigFeature configFeature = (ConfigFeature)values[number2];
            int number4 = number3;
            if (configFeature.enabledByDefault()) {
                number4 = number3 | configFeature.getMask();
            }

            number2++;
            number3 = number4;
        }

        return number3;
    }

    public final boolean canOverrideAccessModifiers() {
        return this.isEnabled(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS);
    }

    public SerializableString compileString(String text) {
        return new SerializedString(text);
    }

    public JavaType constructSpecializedType(JavaType javaType, Class type) {
        return this.getTypeFactory().constructSpecializedType(javaType, type, true);
    }

    public final JavaType constructType(TypeReference typeReference) {
        return this.getTypeFactory().constructType(typeReference.getType());
    }

    public final JavaType constructType(Class type) {
        return this.getTypeFactory().constructType(type);
    }

    public abstract ConfigOverride findConfigOverride(Class type);

    public abstract PropertyName findRootName(JavaType javaType);

    public abstract PropertyName findRootName(Class type);

    public final AccessorNamingStrategy$Provider getAccessorNaming() {
        return this._base.getAccessorNaming();
    }

    public abstract Class getActiveView();

    public AnnotationIntrospector getAnnotationIntrospector() {
        return (AnnotationIntrospector)(this.isEnabled(MapperFeature.USE_ANNOTATIONS)
            ? this._base.getAnnotationIntrospector()
            : NopAnnotationIntrospector.instance);
    }

    public abstract ContextAttributes getAttributes();

    public Base64Variant getBase64Variant() {
        return this._base.getBase64Variant();
    }

    public ClassIntrospector getClassIntrospector() {
        return this._base.getClassIntrospector();
    }

    public abstract ConfigOverride getConfigOverride(Class type);

    public final DateFormat getDateFormat() {
        return this._base.getDateFormat();
    }

    public abstract com.fasterxml.jackson.annotation.JsonInclude$Value getDefaultInclusion(Class type, Class type2);

    public com.fasterxml.jackson.annotation.JsonInclude$Value getDefaultInclusion(
        Class var1, Class var2, com.fasterxml.jackson.annotation.JsonInclude$Value var3
    ) {
        return com.fasterxml.jackson.annotation.JsonInclude$Value.mergeAll(
            new com.fasterxml.jackson.annotation.JsonInclude$Value[]{
                var3, this.getConfigOverride(var1).getInclude(), this.getConfigOverride(var2).getIncludeAsProperty()
            }
        );
    }

    public abstract Boolean getDefaultMergeable();

    public abstract Boolean getDefaultMergeable(Class type);

    public abstract JsonFormat$Value getDefaultPropertyFormat(Class type);

    public abstract com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value getDefaultPropertyIgnorals(Class type);

    public abstract com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value getDefaultPropertyIgnorals(Class type, AnnotatedClass annotatedClass);

    public abstract com.fasterxml.jackson.annotation.JsonInclude$Value getDefaultPropertyInclusion();

    public abstract com.fasterxml.jackson.annotation.JsonInclude$Value getDefaultPropertyInclusion(Class type);

    public com.fasterxml.jackson.annotation.JsonInclude$Value getDefaultPropertyInclusion(Class type, com.fasterxml.jackson.annotation.JsonInclude$Value value) {
        com.fasterxml.jackson.annotation.JsonInclude$Value configOverride = this.getConfigOverride(type).getInclude();
        return configOverride != null ? configOverride : value;
    }

    public abstract com.fasterxml.jackson.annotation.JsonIncludeProperties$Value getDefaultPropertyInclusions(Class type, AnnotatedClass annotatedClass);

    public abstract com.fasterxml.jackson.annotation.JsonSetter$Value getDefaultSetterInfo();

    public final TypeResolverBuilder getDefaultTyper(JavaType javaType) {
        return this._base.getTypeResolverBuilder();
    }

    public abstract VisibilityChecker getDefaultVisibilityChecker();

    public abstract VisibilityChecker getDefaultVisibilityChecker(Class type, AnnotatedClass annotatedClass);

    public final HandlerInstantiator getHandlerInstantiator() {
        return this._base.getHandlerInstantiator();
    }

    public final Locale getLocale() {
        return this._base.getLocale();
    }

    public PolymorphicTypeValidator getPolymorphicTypeValidator() {
        PolymorphicTypeValidator polymorphicTypeValidator = this._base.getPolymorphicTypeValidator();
        Object value = polymorphicTypeValidator;
        if (polymorphicTypeValidator == LaissezFaireSubTypeValidator.instance) {
            value = polymorphicTypeValidator;
            if (this.isEnabled(MapperFeature.BLOCK_UNSAFE_POLYMORPHIC_BASE_TYPES)) {
                value = new DefaultBaseTypeLimitingValidator();
            }
        }

        return (PolymorphicTypeValidator)value;
    }

    public final PropertyNamingStrategy getPropertyNamingStrategy() {
        return this._base.getPropertyNamingStrategy();
    }

    public abstract SubtypeResolver getSubtypeResolver();

    public final TimeZone getTimeZone() {
        return this._base.getTimeZone();
    }

    public final TypeFactory getTypeFactory() {
        return this._base.getTypeFactory();
    }

    public boolean hasExplicitTimeZone() {
        return this._base.hasExplicitTimeZone();
    }

    public final boolean hasMapperFeatures(int number) {
        boolean flag = (this._mapperFeatures & number) == number;

        return flag;
    }

    public BeanDescription introspectClassAnnotations(JavaType javaType) {
        return this.getClassIntrospector().forClassAnnotations(this, javaType, this);
    }

    public BeanDescription introspectClassAnnotations(Class type) {
        return this.introspectClassAnnotations(this.constructType(type));
    }

    public final BeanDescription introspectDirectClassAnnotations(JavaType javaType) {
        return this.getClassIntrospector().forDirectClassAnnotations(this, javaType, this);
    }

    public BeanDescription introspectDirectClassAnnotations(Class type) {
        return this.introspectDirectClassAnnotations(this.constructType(type));
    }

    public final boolean isAnnotationProcessingEnabled() {
        return this.isEnabled(MapperFeature.USE_ANNOTATIONS);
    }

    public final boolean isEnabled(MapperFeature mapperFeature) {
        return mapperFeature.enabledIn(this._mapperFeatures);
    }

    public final boolean shouldSortPropertiesAlphabetically() {
        return this.isEnabled(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY);
    }

    public TypeIdResolver typeIdResolverInstance(Annotated annotated, Class type) {
        HandlerInstantiator handlerInstantiator = this.getHandlerInstantiator();
        if (handlerInstantiator != null) {
            TypeIdResolver typeIdResolver = handlerInstantiator.typeIdResolverInstance(this, annotated, type);
            if (typeIdResolver != null) {
                return typeIdResolver;
            }
        }

        return (TypeIdResolver)ClassUtil.createInstance(type, this.canOverrideAccessModifiers());
    }

    public TypeResolverBuilder typeResolverBuilderInstance(Annotated annotated, Class type) {
        HandlerInstantiator handlerInstantiator = this.getHandlerInstantiator();
        if (handlerInstantiator != null) {
            TypeResolverBuilder typeResolverBuilder = handlerInstantiator.typeResolverBuilderInstance(this, annotated, type);
            if (typeResolverBuilder != null) {
                return typeResolverBuilder;
            }
        }

        return (TypeResolverBuilder)ClassUtil.createInstance(type, this.canOverrideAccessModifiers());
    }

    public abstract boolean useRootWrapping();

    public abstract MapperConfig with(MapperFeature mapperFeature, boolean flag);

    public abstract MapperConfig with(MapperFeature... value);

    public abstract MapperConfig without(MapperFeature... value);
}
