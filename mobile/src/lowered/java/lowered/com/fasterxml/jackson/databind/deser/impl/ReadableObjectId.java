package lowered.com.fasterxml.jackson.databind.deser.impl;

/** ReadableObjectId.java (com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) */
public final class ReadableObjectId {
    /** Ljava/lang/Object; */
    public Object _item;
    /** Lcom/fasterxml/jackson/annotation/ObjectIdGenerator$IdKey; */
    public Object _key;
    /** Ljava/util/LinkedList; */
    public Object _referringProperties;
    /** Lcom/fasterxml/jackson/annotation/ObjectIdResolver; */
    public Object _resolver;

    /** <init>(Lcom/fasterxml/jackson/annotation/ObjectIdGenerator$IdKey;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._key = arg1;
        return;
    }

    /** appendReferring(Lcom/fasterxml/jackson/databind/deser/impl/ReadableObjectId$Referring;)V */
    public static void appendReferring(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._referringProperties;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._referringProperties = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._referringProperties;
                    ((api.java.util.LinkedList) o0).add(arg1);
                    return;
            }
        }
    }

    /** bindItem(Ljava/lang/Object;)V */
    public static void bindItem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._resolver;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._key;
                    ((api.com.fasterxml.jackson.annotation.ObjectIdResolver) o0).bindItem(o1, arg1);
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._item = arg1;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._key;
                    o0 = ((api.com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey) o0).key;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._referringProperties;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.java.util.AbstractCollection) o1).iterator();
                    i2 = 0;
                    o2 = null;
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._referringProperties = o2;
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring.class);
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring) o2).handleResolvedForwardReference(o0, arg1);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** getKey()Lcom/fasterxml/jackson/annotation/ObjectIdGenerator$IdKey; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._key;
        return o0;
    }

    /** getResolver()Lcom/fasterxml/jackson/annotation/ObjectIdResolver; */
    public static Object getResolver(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._resolver;
        return o0;
    }

    /** hasReferringProperties()Z */
    public static int hasReferringProperties(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._referringProperties;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.AbstractCollection) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** referringProperties()Ljava/util/Iterator; */
    public static Object referringProperties(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._referringProperties;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptyList();
                    o0 = ((api.java.util.List) o0).iterator();
                    return o0;
                case 2:
                    o0 = ((api.java.util.AbstractCollection) o0).iterator();
                    return o0;
            }
        }
    }

    /** resolve()Ljava/lang/Object; */
    public static Object resolve(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._resolver;
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._key;
        o0 = ((api.com.fasterxml.jackson.annotation.ObjectIdResolver) o0).resolveId(o1);
        ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._item = o0;
        return o0;
    }

    /** setResolver(Lcom/fasterxml/jackson/annotation/ObjectIdResolver;)V */
    public static void setResolver(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._resolver = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) self)._key;
        o0 = api.java.lang.String.valueOf(o0);
        return o0;
    }

    /** tryToResolveUnresolved(Lcom/fasterxml/jackson/databind/DeserializationContext;)Z */
    public static int tryToResolveUnresolved(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }
}
