package lowered.com.fasterxml.jackson.databind;

/** com.fasterxml.jackson.databind.BeanProperty */
public abstract class BeanProperty {
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object EMPTY_FORMAT;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object EMPTY_INCLUDE;

    /** depositSchemaProperty(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonObjectFormatVisitor;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void depositSchemaProperty(Object arg1, Object arg2);

    /** findAliases(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;)Ljava/util/List; */
    public abstract Object findAliases(Object arg1);

    /** findFormatOverrides(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public abstract Object findFormatOverrides(Object arg1);

    /** findPropertyFormat(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public abstract Object findPropertyFormat(Object arg1, Object arg2);

    /** findPropertyInclusion(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public abstract Object findPropertyInclusion(Object arg1, Object arg2);

    /** getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public abstract Object getAnnotation(Object arg1);

    /** getContextAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public abstract Object getContextAnnotation(Object arg1);

    /** getFullName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public abstract Object getFullName();

    /** getMember()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public abstract Object getMember();

    /** getMetadata()Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public abstract Object getMetadata();

    /** getName()Ljava/lang/String; */
    public abstract String getName();

    /** getType()Lcom/fasterxml/jackson/databind/JavaType; */
    public abstract Object getType();

    /** getWrapperName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public abstract Object getWrapperName();

    /** isRequired()Z */
    public abstract boolean isRequired();

    /** isVirtual()Z */
    public abstract boolean isVirtual();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init();
        api.com.fasterxml.jackson.databind.BeanProperty.EMPTY_FORMAT = o0;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.empty();
        api.com.fasterxml.jackson.databind.BeanProperty.EMPTY_INCLUDE = o0;
        return;
    }
}
