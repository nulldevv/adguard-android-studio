package lowered.com.fasterxml.jackson.databind.deser.impl;

/** ManagedReferenceProperty.java (com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) */
public final class ManagedReferenceProperty {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object _backProperty;
    public boolean _isContainer;
    public String _referenceName;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Ljava/lang/String;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty$Delegating) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self)._referenceName = arg2;
        ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self)._backProperty = arg3;
        ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self)._isContainer = arg4;
        return;
    }

    /** deserializeAndSet(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)V */
    public static void deserializeAndSet(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty$Delegating) self).delegate;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).deserialize(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self).set(arg3, arg1);
        return;
    }

    /** deserializeSetAndReturn(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserializeSetAndReturn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).deserialize(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self).setAndReturn(arg3, arg1);
        return arg1;
    }

    /** fixAccess(Lcom/fasterxml/jackson/databind/DeserializationConfig;)V */
    public static void fixAccess(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty$Delegating) self).delegate;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).fixAccess(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self)._backProperty;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).fixAccess(arg1);
        return;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self).setAndReturn(arg1, arg2);
        return;
    }

    /** setAndReturn(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object setAndReturn(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 20; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self)._isContainer;
                    if (i0 == 0) { block = 19; continue; }
                case 2:
                    i0 = (arg2 instanceof api.java.lang.Object[] ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i1) { block = 20; continue; }
                case 5:
                    o3 = ((Object[]) o0)[i2];
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self)._backProperty;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).set(o3, arg1);
                case 7:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 8:
                    i0 = (arg2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 9:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    if (o1 == null) { block = 10; continue; }
                case 12:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self)._backProperty;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).set(o1, arg1);
                    block = 10; continue;
                case 13:
                    i0 = (arg2 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 14:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 15:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 16:
                    o1 = ((api.java.util.Iterator) o0).next();
                    if (o1 == null) { block = 15; continue; }
                case 17:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self)._backProperty;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).set(o1, arg1);
                    block = 15; continue;
                case 18:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unsupported container type (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ") when resolving reference \'";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self)._referenceName;
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "\'";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 19:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) self)._backProperty;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).set(arg2, arg1);
                case 20:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty$Delegating) self).delegate;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).setAndReturn(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** withDelegate(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.IllegalStateException.$allocate();
        o0 = "Should never try to reset delegate";
        ((api.java.lang.IllegalStateException) arg1).$init(o0);
        throw (Throwable) arg1;
    }
}
