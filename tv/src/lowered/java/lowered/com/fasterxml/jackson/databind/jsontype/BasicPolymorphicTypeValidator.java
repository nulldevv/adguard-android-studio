package lowered.com.fasterxml.jackson.databind.jsontype;

/** com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator */
public final class BasicPolymorphicTypeValidator {
    public static final long serialVersionUID = 1L;
    /** [Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$TypeMatcher; */
    public Object[] _baseTypeMatchers;
    /** Ljava/util/Set; */
    public Object _invalidBaseTypes;
    /** [Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$TypeMatcher; */
    public Object[] _subClassMatchers;
    /** [Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$NameMatcher; */
    public Object[] _subTypeNameMatchers;

    /** <init>(Ljava/util/Set;[Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$TypeMatcher;[Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$NameMatcher;[Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$TypeMatcher;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Base) self).$init();
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator) self)._invalidBaseTypes = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator) self)._baseTypeMatchers = arg2;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator) self)._subTypeNameMatchers = arg3;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator) self)._subClassMatchers = arg4;
        return;
    }

    /** builder()Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$Builder; */
    public static Object builder() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder.$allocate();
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder) o0).$init();
        return o0;
    }

    /** validateBaseType(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator$Validity; */
    public static Object validateBaseType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator) self)._invalidBaseTypes;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Set) o0).contains(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.DENIED;
                    return arg1;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator) self)._baseTypeMatchers;
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (i2 >= i1) { block = 9; continue; }
                case 6:
                    o3 = ((Object[]) o0)[i2];
                    i3 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher) o3).match(arg1, arg2);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.ALLOWED;
                    return arg1;
                case 8:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.INDETERMINATE;
                    return arg1;
            }
        }
    }

    /** validateSubClassName(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator$Validity; */
    public static Object validateSubClassName(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator) self)._subTypeNameMatchers;
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 6; continue; }
                case 3:
                    o2 = ((Object[]) arg2)[i1];
                    i2 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher) o2).match(arg1, arg3);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.ALLOWED;
                    return arg1;
                case 5:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.INDETERMINATE;
                    return arg1;
            }
        }
    }

    /** validateSubType(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator$Validity; */
    public static Object validateSubType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator) self)._subClassMatchers;
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator) self)._subClassMatchers;
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 6; continue; }
                case 3:
                    o2 = ((Object[]) arg3)[i1];
                    i2 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher) o2).match(arg1, arg2);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.ALLOWED;
                    return arg1;
                case 5:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.INDETERMINATE;
                    return arg1;
            }
        }
    }
}
