package lowered.com.fasterxml.jackson.$module.paramnames;

/** ParameterNamesAnnotationIntrospector.java (com.fasterxml.jackson.module.paramnames.ParameterNamesAnnotationIntrospector) */
public final class ParameterNamesAnnotationIntrospector {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public Object creatorBinding;
    /** Lcom/fasterxml/jackson/module/paramnames/ParameterExtractor; */
    public Object parameterExtractor;

    /** <init>(Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;Lcom/fasterxml/jackson/module/paramnames/ParameterExtractor;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector) self).$init();
        ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesAnnotationIntrospector) self).creatorBinding = arg1;
        ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesAnnotationIntrospector) self).parameterExtractor = arg2;
        return;
    }

    /** findParameterName(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)Ljava/lang/String; */
    public static Object findParameterName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg1).getOwner();
                        o1 = ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesAnnotationIntrospector) self).getParameters(o1);
                    } catch (caught.api.java.lang.reflect.MalformedParametersException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg1).getIndex();
                    arg1 = ((Object[]) o1)[iA1];
                    i1 = ((api.java.lang.reflect.Parameter) arg1).isNamePresent();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.reflect.Parameter) arg1).getName();
                case 4:
                    return o0;
            }
        }
    }

    /** getParameters(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)[Ljava/lang/reflect/Parameter; */
    public static Object getParameters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesAnnotationIntrospector) self).parameterExtractor;
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) arg1).getAnnotated();
                    arg1 = ((api.com.fasterxml.jackson.$module.paramnames.ParameterExtractor) o0).getParameters(arg1);
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesAnnotationIntrospector) self).parameterExtractor;
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getAnnotated();
                    arg1 = ((api.com.fasterxml.jackson.$module.paramnames.ParameterExtractor) o0).getParameters(arg1);
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findCreatorAnnotation(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object findCreatorAnnotation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonCreator.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonCreator.class);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonCreator) arg1).mode();
                    arg2 = ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesAnnotationIntrospector) self).creatorBinding;
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DEFAULT;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = arg2;
                case 4:
                    return arg1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findCreatorBinding(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object findCreatorBinding(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonCreator.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonCreator.class);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonCreator) arg1).mode();
                    o0 = ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesAnnotationIntrospector) self).creatorBinding;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DEFAULT;
                    if (arg1 != o1) { block = 4; continue; }
                case 3:
                    arg1 = o0;
                case 4:
                    return arg1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesAnnotationIntrospector) self).creatorBinding;
                    return arg1;
            }
        }
    }

    /** findImplicitPropertyName(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/String; */
    public static Object findImplicitPropertyName(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter.class);
                    arg1 = ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesAnnotationIntrospector) self).findParameterName(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** hasCreatorAnnotation(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Z */
    public static int hasCreatorAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonCreator.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonCreator.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonCreator) arg1).mode();
                    o1 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DISABLED;
                    if (arg1 == o1) { block = 3; continue; }
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }
}
