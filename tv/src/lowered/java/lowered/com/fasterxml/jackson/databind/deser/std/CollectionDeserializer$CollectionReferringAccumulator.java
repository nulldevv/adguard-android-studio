package lowered.com.fasterxml.jackson.databind.deser.std;

/** CollectionDeserializer.java (com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) */
public final class CollectionDeserializer$CollectionReferringAccumulator {
    /** Ljava/util/List; */
    public Object _accumulator;
    /** Ljava/lang/Class; */
    public Object _elementType;
    /** Ljava/util/Collection; */
    public Object _result;

    /** <init>(Ljava/lang/Class;Ljava/util/Collection;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) self)._accumulator = o0;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) self)._elementType = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) self)._result = arg2;
        return;
    }

    /** add(Ljava/lang/Object;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) self)._accumulator;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) self)._result;
                    ((api.java.util.Collection) o0).add(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) self)._accumulator;
                    i1 = ((api.java.util.List) o0).size();
                    i1 = i1 + -1;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferring.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferring) o0).next;
                    ((api.java.util.List) o0).add(arg1);
                case 3:
                    return;
            }
        }
    }

    /** handleUnresolvedReference(Lcom/fasterxml/jackson/databind/deser/UnresolvedForwardReference;)Lcom/fasterxml/jackson/databind/deser/impl/ReadableObjectId$Referring; */
    public static Object handleUnresolvedReference(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferring.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) self)._elementType;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferring) o0).$init(self, arg1, o1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) self)._accumulator;
        ((api.java.util.List) arg1).add(o0);
        return o0;
    }

    /** resolveForwardReference(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void resolveForwardReference(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) self)._accumulator;
                    o0 = ((api.java.util.List) o0).iterator();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) self)._result;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferring.class);
                    i3 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring) o2).hasId(arg1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.Iterator) o0).remove();
                    ((api.java.util.Collection) o1).add(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferring) o2).next;
                    ((api.java.util.Collection) o1).addAll(arg1);
                    return;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferring) o2).next;
                    block = 1; continue;
                case 5:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Trying to resolve a forward reference with id [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = "] that wasn\'t previously seen as unresolved.";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
