package lowered.com.fasterxml.jackson.databind.deser.impl;

/** com.fasterxml.jackson.databind.deser.impl.CreatorCandidate */
public final class CreatorCandidate {
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _creator;
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public Object _intr;
    public int _paramCount;
    /** [Lcom/fasterxml/jackson/databind/deser/impl/CreatorCandidate$Param; */
    public Object[] _params;

    /** <init>(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;[Lcom/fasterxml/jackson/databind/deser/impl/CreatorCandidate$Param;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._intr = arg1;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._creator = arg2;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._params = arg3;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._paramCount = arg4;
        return;
    }

    /** construct(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;[Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;)Lcom/fasterxml/jackson/databind/deser/impl/CreatorCandidate; */
    public static Object construct(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) arg2).getParameterCount();
                    o1 = new api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate$Param[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) arg2).getParameter(i2);
                    o4 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg1).findInjectableValue(o3);
                    o5 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate$Param.$allocate();
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i6 = 0;
                    o6 = null;
                    block = 5; continue;
                case 4:
                    o6 = ((Object[]) arg3)[i2];
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate$Param) o5).$init(o3, o6, o4);
                    ((Object[]) o1)[i2] = o5;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    arg3 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg3).$init(arg1, arg2, o1, i0);
                    return arg3;
            }
        }
    }

    /** creator()Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public static Object creator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._creator;
        return o0;
    }

    /** explicitParamName(I)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object explicitParamName(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._params;
                    oA1 = ((Object[]) o0)[arg1];
                    oA1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate$Param) oA1).propDef;
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) oA1).isExplicitlyNamed();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) oA1).getFullName();
                    return oA1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** findImplicitParamName(I)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object findImplicitParamName(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._intr;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._params;
                    oA1 = ((Object[]) o1)[arg1];
                    oA1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate$Param) oA1).annotated;
                    oA1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findImplicitPropertyName(oA1);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) oA1).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    oA1 = api.com.fasterxml.jackson.databind.PropertyName.construct(oA1);
                    return oA1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** findOnlyParamWithoutInjection()I */
    public static int findOnlyParamWithoutInjection(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    i2 = i0;
                case 1:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._paramCount;
                    if (i1 >= i3) { block = 7; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._params;
                    o3 = ((Object[]) o3)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate$Param) o3).injection;
                    if (o3 != null) { block = 6; continue; }
                case 3:
                    if (i2 < 0) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i2 = i1;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return i2;
            }
        }
    }

    /** injection(I)Lcom/fasterxml/jackson/annotation/JacksonInject$Value; */
    public static Object injection(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._params;
        oA1 = ((Object[]) o0)[arg1];
        oA1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate$Param) oA1).injection;
        return oA1;
    }

    /** paramCount()I */
    public static int paramCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._paramCount;
        return i0;
    }

    /** paramName(I)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object paramName(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._params;
                    oA1 = ((Object[]) o0)[arg1];
                    oA1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate$Param) oA1).propDef;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) oA1).getFullName();
                    return oA1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** parameter(I)Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter; */
    public static Object parameter(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._params;
        oA1 = ((Object[]) o0)[arg1];
        oA1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate$Param) oA1).annotated;
        return oA1;
    }

    /** propertyDef(I)Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition; */
    public static Object propertyDef(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._params;
        oA1 = ((Object[]) o0)[arg1];
        oA1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate$Param) oA1).propDef;
        return oA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) self)._creator;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).$toString();
        return o0;
    }
}
