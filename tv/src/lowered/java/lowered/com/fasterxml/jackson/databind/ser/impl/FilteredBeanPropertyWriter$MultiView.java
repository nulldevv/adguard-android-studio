package lowered.com.fasterxml.jackson.databind.ser.impl;

/** com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView */
public final class FilteredBeanPropertyWriter$MultiView {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public Object _delegate;
    /** [Ljava/lang/Class; */
    public Object[] _views;

    /** <init>(Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;[Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._delegate = arg1;
        ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._views = arg2;
        return;
    }

    /** _inView(Ljava/lang/Class;)Z */
    public static int _inView(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._views;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i3 >= i1) { block = 7; continue; }
                case 4:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._views;
                    o4 = ((Object[]) o4)[i3];
                    i4 = ((api.java.lang.Class) o4).isAssignableFrom(arg1);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 7:
                    return i2;
            }
        }
    }

    /** assignNullSerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void assignNullSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._delegate;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).assignNullSerializer(arg1);
        return;
    }

    /** assignSerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void assignSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._delegate;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).assignSerializer(arg1);
        return;
    }

    /** depositSchemaProperty(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonObjectFormatVisitor;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void depositSchemaProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).getActiveView();
                    i0 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._inView(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).$parent$depositSchemaProperty(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** rename(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object rename(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self).rename(arg1);
        return arg1;
    }

    /** rename(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/ser/impl/FilteredBeanPropertyWriter$MultiView; */
    public static Object rename$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._delegate;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o1).rename(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._views;
        ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) o0).$init(arg1, o1);
        return o0;
    }

    /** serializeAsElement(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsElement(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getActiveView();
                    i0 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._inView(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._delegate;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).serializeAsElement(arg1, arg2, arg3);
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._delegate;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).serializeAsPlaceholder(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** serializeAsField(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsField(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getActiveView();
                    i0 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._inView(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._delegate;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).serializeAsField(arg1, arg2, arg3);
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView) self)._delegate;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).serializeAsOmittedField(arg1, arg2, arg3);
                    return;
            }
        }
    }
}
