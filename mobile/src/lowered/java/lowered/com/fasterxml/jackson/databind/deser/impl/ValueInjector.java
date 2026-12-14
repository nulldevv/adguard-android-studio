package lowered.com.fasterxml.jackson.databind.deser.impl;

/** com.fasterxml.jackson.databind.deser.impl.ValueInjector */
public final class ValueInjector {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Object; */
    public Object _valueId;

    /** <init>(Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0;
        i3 = 0;
        o3 = null;
        o5 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o4 = arg3;
        ((api.com.fasterxml.jackson.databind.BeanProperty$Std) o0).$init(o1, o2, o3, o4, o5);
        ((api.com.fasterxml.jackson.databind.deser.impl.ValueInjector) self)._valueId = arg4;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.impl.ValueInjector) self).$init(arg1, arg2, arg4, arg5);
        return;
    }

    /** findValue(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object findValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ValueInjector) self)._valueId;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findInjectableValue(o0, self, arg2);
        return arg1;
    }

    /** inject(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)V */
    public static void inject(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.BeanProperty$Std) self)._member;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ValueInjector) self).findValue(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).setValue(arg2, arg1);
        return;
    }
}
