package lowered.com.fasterxml.jackson.databind.deser.impl;

/** com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler */
public final class UnwrappedPropertyHandler {
    /** Ljava/util/List; */
    public Object _properties;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) self)._properties = o0;
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) self)._properties = arg1;
        return;
    }

    /** addProperty(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void addProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) self)._properties;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** processUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/util/TokenBuffer;)Ljava/lang/Object; */
    public static Object processUnwrapped(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) self)._properties;
                    iA1 = ((api.java.util.List) arg1).size();
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) self)._properties;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    o2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg4).asParser();
                    ((api.com.fasterxml.jackson.core.JsonParser) o2).nextToken();
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).deserializeAndSet(o2, arg2, arg3);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return arg3;
            }
        }
    }

    /** renameAll(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/deser/impl/UnwrappedPropertyHandler; */
    public static Object renameAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) self)._properties;
                    i1 = ((api.java.util.List) o1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) self)._properties;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getName();
                    o3 = ((api.com.fasterxml.jackson.databind.util.NameTransformer) arg1).transform(o3);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).withSimpleName(o3);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getValueDeserializer();
                    if (o3 == null) { block = 5; continue; }
                case 3:
                    o4 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o3).unwrappingDeserializer(arg1);
                    if (o4 == o3) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).withValueDeserializer(o4);
                case 5:
                    ((api.java.util.ArrayList) o0).add(o2);
                    block = 1; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) arg1).$init(o0);
                    return arg1;
            }
        }
    }
}
