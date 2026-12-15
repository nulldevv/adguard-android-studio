package lowered.com.fasterxml.jackson.databind.introspect;

/** ConcreteBeanPropertyBase.java (com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) */
public final class ConcreteBeanPropertyBase {
    public static final long serialVersionUID = 1L;
    /** Ljava/util/List; */
    public transient Object _aliases;
    /** Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public Object _metadata;

    /** <init>(Lcom/fasterxml/jackson/databind/PropertyMetadata;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
                case 2:
                    ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self)._metadata = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/ConcreteBeanPropertyBase;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) arg1)._metadata;
        ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self)._metadata = arg1;
        return;
    }

    /** findAliases(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;)Ljava/util/List; */
    public static Object findAliases(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self)._aliases;
                    if (o0 != null) { block = 7; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanProperty) self).getMember();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg1).findPropertyAliases(o1);
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.java.util.Collections.emptyList();
                    o0 = arg1;
                case 6:
                    ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self)._aliases = o0;
                case 7:
                    return o0;
            }
        }
    }

    /** findFormatOverrides(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object findFormatOverrides(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanProperty) self).getMember();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg1).findFormat(o0);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.BeanProperty.EMPTY_FORMAT;
                case 6:
                    return arg1;
            }
        }
    }

    /** findPropertyFormat(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object findPropertyFormat(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getDefaultPropertyFormat(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanProperty) self).getMember();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg1).findFormat(o0);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    if (arg2 != null) { block = 8; continue; }
                case 5:
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.BeanProperty.EMPTY_FORMAT;
                case 7:
                    return arg1;
                case 8:
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).withOverrides(arg1);
                case 11:
                    return arg2;
            }
        }
    }

    /** findPropertyInclusion(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object findPropertyInclusion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    o1 = ((api.com.fasterxml.jackson.databind.BeanProperty) self).getMember();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getDefaultPropertyInclusion(arg2);
                    return arg1;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o1).getRawType();
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getDefaultInclusion(arg2, o2);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPropertyInclusion(o1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return arg2;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1).withOverrides(arg2);
                    return arg1;
            }
        }
    }

    /** getMetadata()Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object getMetadata(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self)._metadata;
        return o0;
    }

    /** isRequired()Z */
    public static int isRequired(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self)._metadata;
        i0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) o0).isRequired();
        return i0;
    }

    /** isVirtual()Z */
    public static int isVirtual(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
