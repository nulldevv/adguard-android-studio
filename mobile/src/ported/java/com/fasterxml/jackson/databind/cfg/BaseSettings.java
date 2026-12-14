package com.fasterxml.jackson.databind.cfg;

/** BaseSettings.java */
public final class BaseSettings implements java.io.Serializable {
    private static final java.util.TimeZone DEFAULT_TIMEZONE;
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider _accessorNaming;
    protected final com.fasterxml.jackson.databind.AnnotationIntrospector _annotationIntrospector;
    protected final com.fasterxml.jackson.databind.introspect.ClassIntrospector _classIntrospector;
    protected final java.text.DateFormat _dateFormat;
    protected final com.fasterxml.jackson.core.Base64Variant _defaultBase64;
    protected final com.fasterxml.jackson.databind.cfg.HandlerInstantiator _handlerInstantiator;
    protected final java.util.Locale _locale;
    protected final com.fasterxml.jackson.databind.PropertyNamingStrategy _propertyNamingStrategy;
    protected final java.util.TimeZone _timeZone;
    protected final com.fasterxml.jackson.databind.type.TypeFactory _typeFactory;
    protected final com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder _typeResolverBuilder;
    protected final com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator _typeValidator;

    static {
        java.util.TimeZone timeZone = java.util.TimeZone.getTimeZone("UTC");
        DEFAULT_TIMEZONE = timeZone;
    }

    public BaseSettings(com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector, com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector, com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy, com.fasterxml.jackson.databind.type.TypeFactory typeFactory, com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder, java.text.DateFormat dateFormat, com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator, java.util.Locale locale, java.util.TimeZone timeZone, com.fasterxml.jackson.core.Base64Variant base64Variant, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator) {
        this(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, (com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider) new com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider());
    }

    public BaseSettings(com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector, com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector, com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy, com.fasterxml.jackson.databind.type.TypeFactory typeFactory, com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder, java.text.DateFormat dateFormat, com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator, java.util.Locale locale, java.util.TimeZone timeZone, com.fasterxml.jackson.core.Base64Variant base64Variant, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator, com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider) {
        this._classIntrospector = classIntrospector;
        this._annotationIntrospector = annotationIntrospector;
        this._propertyNamingStrategy = propertyNamingStrategy;
        this._typeFactory = typeFactory;
        this._typeResolverBuilder = typeResolverBuilder;
        this._dateFormat = dateFormat;
        this._handlerInstantiator = handlerInstantiator;
        this._locale = locale;
        this._timeZone = timeZone;
        this._defaultBase64 = base64Variant;
        this._typeValidator = polymorphicTypeValidator;
        this._accessorNaming = provider;
    }

    private java.text.DateFormat _force(java.text.DateFormat dateFormat, java.util.TimeZone timeZone) {
        boolean flag = dateFormat instanceof com.fasterxml.jackson.databind.util.StdDateFormat;
        if (!flag) {
            Object object = dateFormat.clone();
            java.text.DateFormat dateFormat2 = (java.text.DateFormat) object;
            dateFormat2.setTimeZone(timeZone);
            return dateFormat2;
        }
        com.fasterxml.jackson.databind.util.StdDateFormat stdDateFormat = (com.fasterxml.jackson.databind.util.StdDateFormat) dateFormat;
        com.fasterxml.jackson.databind.util.StdDateFormat stdDateFormat2 = stdDateFormat.withTimeZone(timeZone);
        return stdDateFormat2;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings copy() {
        com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
        com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector2 = classIntrospector.copy();
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
        com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
        com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
        com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
        java.text.DateFormat dateFormat = this._dateFormat;
        com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
        java.util.Locale locale = this._locale;
        java.util.TimeZone timeZone = this._timeZone;
        com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
        com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
        com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
        com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector2, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
        return baseSettings;
    }

    public com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider getAccessorNaming() {
        return this._accessorNaming;
    }

    public com.fasterxml.jackson.databind.AnnotationIntrospector getAnnotationIntrospector() {
        return this._annotationIntrospector;
    }

    public com.fasterxml.jackson.core.Base64Variant getBase64Variant() {
        return this._defaultBase64;
    }

    public com.fasterxml.jackson.databind.introspect.ClassIntrospector getClassIntrospector() {
        return this._classIntrospector;
    }

    public java.text.DateFormat getDateFormat() {
        return this._dateFormat;
    }

    public com.fasterxml.jackson.databind.cfg.HandlerInstantiator getHandlerInstantiator() {
        return this._handlerInstantiator;
    }

    public java.util.Locale getLocale() {
        return this._locale;
    }

    public com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator getPolymorphicTypeValidator() {
        return this._typeValidator;
    }

    public com.fasterxml.jackson.databind.PropertyNamingStrategy getPropertyNamingStrategy() {
        return this._propertyNamingStrategy;
    }

    public java.util.TimeZone getTimeZone() {
        java.util.TimeZone timeZone = this._timeZone;
        if (timeZone != null) {
            return timeZone;
        }
        return com.fasterxml.jackson.databind.cfg.BaseSettings.DEFAULT_TIMEZONE;
    }

    public com.fasterxml.jackson.databind.type.TypeFactory getTypeFactory() {
        return this._typeFactory;
    }

    public com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder getTypeResolverBuilder() {
        return this._typeResolverBuilder;
    }

    public boolean hasExplicitTimeZone() {
        java.util.TimeZone timeZone = this._timeZone;
        if (timeZone == null) {
            return false;
        }
        return true;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings with(com.fasterxml.jackson.core.Base64Variant base64Variant) {
        com.fasterxml.jackson.core.Base64Variant base64Variant2 = this._defaultBase64;
        if (base64Variant != base64Variant2) {
            com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
            java.text.DateFormat dateFormat = this._dateFormat;
            com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
            java.util.Locale locale = this._locale;
            java.util.TimeZone timeZone = this._timeZone;
            com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
            com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
            return baseSettings;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings with(com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator) {
        com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator2 = this._typeValidator;
        if (polymorphicTypeValidator != polymorphicTypeValidator2) {
            com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
            java.text.DateFormat dateFormat = this._dateFormat;
            com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
            java.util.Locale locale = this._locale;
            java.util.TimeZone timeZone = this._timeZone;
            com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
            com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
            return baseSettings;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings with(java.util.Locale locale) {
        java.util.Locale locale2 = this._locale;
        if (locale2 != locale) {
            com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
            java.text.DateFormat dateFormat = this._dateFormat;
            com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
            java.util.TimeZone timeZone = this._timeZone;
            com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
            com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
            com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
            return baseSettings;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings with(java.util.TimeZone timeZone) {
        java.util.TimeZone timeZone2 = this._timeZone;
        if (timeZone != timeZone2) {
            java.text.DateFormat dateFormat = this._dateFormat;
            if (timeZone != null) {
                java.text.DateFormat dateFormat2 = this._force(dateFormat, timeZone);
                com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
                com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
                com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
                com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
                com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
                com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
                java.util.Locale locale = this._locale;
                com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
                com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
                com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
                com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat2, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
                return baseSettings;
            }
            java.util.TimeZone timeZone3 = com.fasterxml.jackson.databind.cfg.BaseSettings.DEFAULT_TIMEZONE;
            java.text.DateFormat dateFormat3 = this._force(dateFormat, timeZone3);
            com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector2 = this._classIntrospector;
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._annotationIntrospector;
            com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy2 = this._propertyNamingStrategy;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory2 = this._typeFactory;
            com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder2 = this._typeResolverBuilder;
            com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator2 = this._handlerInstantiator;
            java.util.Locale locale2 = this._locale;
            com.fasterxml.jackson.core.Base64Variant base64Variant2 = this._defaultBase64;
            com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator2 = this._typeValidator;
            com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider2 = this._accessorNaming;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings2 = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector2, annotationIntrospector2, propertyNamingStrategy2, typeFactory2, typeResolverBuilder2, dateFormat3, handlerInstantiator2, locale2, timeZone, base64Variant2, polymorphicTypeValidator2, provider2);
            return baseSettings2;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings withAccessorNaming(com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider) {
        com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider2 = this._accessorNaming;
        if (provider2 != provider) {
            com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
            java.text.DateFormat dateFormat = this._dateFormat;
            com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
            java.util.Locale locale = this._locale;
            java.util.TimeZone timeZone = this._timeZone;
            com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
            com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
            return baseSettings;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings withAnnotationIntrospector(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._annotationIntrospector;
        if (annotationIntrospector2 != annotationIntrospector) {
            com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
            com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
            java.text.DateFormat dateFormat = this._dateFormat;
            com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
            java.util.Locale locale = this._locale;
            java.util.TimeZone timeZone = this._timeZone;
            com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
            com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
            com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
            return baseSettings;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings withAppendedAnnotationIntrospector(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._annotationIntrospector;
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector3 = com.fasterxml.jackson.databind.introspect.AnnotationIntrospectorPair.create(annotationIntrospector2, annotationIntrospector);
        return this.withAnnotationIntrospector(annotationIntrospector3);
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings withClassIntrospector(com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector) {
        com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector2 = this._classIntrospector;
        if (classIntrospector2 != classIntrospector) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
            java.text.DateFormat dateFormat = this._dateFormat;
            com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
            java.util.Locale locale = this._locale;
            java.util.TimeZone timeZone = this._timeZone;
            com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
            com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
            com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
            return baseSettings;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings withDateFormat(java.text.DateFormat dateFormat) {
        java.text.DateFormat dateFormat2 = this._dateFormat;
        if (dateFormat2 != dateFormat) {
            if (dateFormat == null) {
                com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
                com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
                com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
                com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
                com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
                com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
                java.util.Locale locale = this._locale;
                java.util.TimeZone timeZone = this._timeZone;
                com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
                com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
                com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
                com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
                return baseSettings;
            }
            boolean flag = this.hasExplicitTimeZone();
            if (!flag) {
                com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector2 = this._classIntrospector;
                com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._annotationIntrospector;
                com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy2 = this._propertyNamingStrategy;
                com.fasterxml.jackson.databind.type.TypeFactory typeFactory2 = this._typeFactory;
                com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder2 = this._typeResolverBuilder;
                com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator2 = this._handlerInstantiator;
                java.util.Locale locale2 = this._locale;
                java.util.TimeZone timeZone2 = this._timeZone;
                com.fasterxml.jackson.core.Base64Variant base64Variant2 = this._defaultBase64;
                com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator2 = this._typeValidator;
                com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider2 = this._accessorNaming;
                com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings2 = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector2, annotationIntrospector2, propertyNamingStrategy2, typeFactory2, typeResolverBuilder2, dateFormat, handlerInstantiator2, locale2, timeZone2, base64Variant2, polymorphicTypeValidator2, provider2);
                return baseSettings2;
            }
            java.util.TimeZone timeZone3 = this._timeZone;
            java.text.DateFormat dateFormat3 = this._force(dateFormat, timeZone3);
            com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector3 = this._classIntrospector;
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector3 = this._annotationIntrospector;
            com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy3 = this._propertyNamingStrategy;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory3 = this._typeFactory;
            com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder3 = this._typeResolverBuilder;
            com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator3 = this._handlerInstantiator;
            java.util.Locale locale3 = this._locale;
            java.util.TimeZone timeZone4 = this._timeZone;
            com.fasterxml.jackson.core.Base64Variant base64Variant3 = this._defaultBase64;
            com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator3 = this._typeValidator;
            com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider3 = this._accessorNaming;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings3 = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector3, annotationIntrospector3, propertyNamingStrategy3, typeFactory3, typeResolverBuilder3, dateFormat3, handlerInstantiator3, locale3, timeZone4, base64Variant3, polymorphicTypeValidator3, provider3);
            return baseSettings3;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings withHandlerInstantiator(com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator) {
        com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator2 = this._handlerInstantiator;
        if (handlerInstantiator2 != handlerInstantiator) {
            com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
            java.text.DateFormat dateFormat = this._dateFormat;
            java.util.Locale locale = this._locale;
            java.util.TimeZone timeZone = this._timeZone;
            com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
            com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
            com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
            return baseSettings;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings withInsertedAnnotationIntrospector(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._annotationIntrospector;
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector3 = com.fasterxml.jackson.databind.introspect.AnnotationIntrospectorPair.create(annotationIntrospector, annotationIntrospector2);
        return this.withAnnotationIntrospector(annotationIntrospector3);
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings withPropertyNamingStrategy(com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy) {
        com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy2 = this._propertyNamingStrategy;
        if (propertyNamingStrategy2 != propertyNamingStrategy) {
            com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
            java.text.DateFormat dateFormat = this._dateFormat;
            com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
            java.util.Locale locale = this._locale;
            java.util.TimeZone timeZone = this._timeZone;
            com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
            com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
            com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
            return baseSettings;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings withTypeFactory(com.fasterxml.jackson.databind.type.TypeFactory typeFactory) {
        com.fasterxml.jackson.databind.type.TypeFactory typeFactory2 = this._typeFactory;
        if (typeFactory2 != typeFactory) {
            com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
            com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = this._typeResolverBuilder;
            java.text.DateFormat dateFormat = this._dateFormat;
            com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
            java.util.Locale locale = this._locale;
            java.util.TimeZone timeZone = this._timeZone;
            com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
            com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
            com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
            return baseSettings;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.BaseSettings withTypeResolverBuilder(com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder) {
        com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder2 = this._typeResolverBuilder;
        if (typeResolverBuilder2 != typeResolverBuilder) {
            com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector = this._classIntrospector;
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = this._propertyNamingStrategy;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            java.text.DateFormat dateFormat = this._dateFormat;
            com.fasterxml.jackson.databind.cfg.HandlerInstantiator handlerInstantiator = this._handlerInstantiator;
            java.util.Locale locale = this._locale;
            java.util.TimeZone timeZone = this._timeZone;
            com.fasterxml.jackson.core.Base64Variant base64Variant = this._defaultBase64;
            com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator = this._typeValidator;
            com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider provider = this._accessorNaming;
            com.fasterxml.jackson.databind.cfg.BaseSettings baseSettings = new com.fasterxml.jackson.databind.cfg.BaseSettings(classIntrospector, annotationIntrospector, propertyNamingStrategy, typeFactory, typeResolverBuilder, dateFormat, handlerInstantiator, locale, timeZone, base64Variant, polymorphicTypeValidator, provider);
            return baseSettings;
        }
        return this;
    }
}
