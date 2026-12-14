package com.fasterxml.jackson.databind.deser.std;

/** MapDeserializer.java */
class MapDeserializer$MapReferring extends com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring {
    private final com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator _parent;
    public final Object key;
    public final java.util.Map next;

    public MapDeserializer$MapReferring(com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator mapReferringAccumulator, com.fasterxml.jackson.databind.deser.UnresolvedForwardReference unresolvedForwardReference, Class type, Object object) {
        super(unresolvedForwardReference, type);
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        this.next = linkedHashMap;
        this._parent = mapReferringAccumulator;
        this.key = object;
    }

    public void handleResolvedForwardReference(Object object, Object object2) {
        com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator mapReferringAccumulator = this._parent;
        mapReferringAccumulator.resolveForwardReference(object, object2);
    }
}
