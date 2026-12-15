package lowered.com.fasterxml.jackson.databind.deser.std;

/** MapDeserializer.java (com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) */
public final class MapDeserializer$MapReferringAccumulator {
    /** Ljava/util/List; */
    public Object _accumulator;
    /** Ljava/util/Map; */
    public Object _result;
    /** Ljava/lang/Class; */
    public Object _valueType;

    /** <init>(Ljava/lang/Class;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) self)._accumulator = o0;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) self)._valueType = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) self)._result = arg2;
        return;
    }

    /** handleUnresolvedReference(Lcom/fasterxml/jackson/databind/deser/UnresolvedForwardReference;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/deser/impl/ReadableObjectId$Referring; */
    public static Object handleUnresolvedReference(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferring.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) self)._valueType;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferring) o0).$init(self, arg1, o1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) self)._accumulator;
        ((api.java.util.List) arg1).add(o0);
        return o0;
    }

    /** put(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) self)._accumulator;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) self)._result;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) self)._accumulator;
                    i1 = ((api.java.util.List) o0).size();
                    i1 = i1 + -1;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferring.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferring) o0).next;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** resolveForwardReference(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void resolveForwardReference(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) self)._accumulator;
                    o0 = ((api.java.util.List) o0).iterator();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) self)._result;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferring.class);
                    i3 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring) o2).hasId(arg1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.Iterator) o0).remove();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferring) o2).key;
                    ((api.java.util.Map) o1).put(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferring) o2).next;
                    ((api.java.util.Map) o1).putAll(arg1);
                    return;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferring) o2).next;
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
