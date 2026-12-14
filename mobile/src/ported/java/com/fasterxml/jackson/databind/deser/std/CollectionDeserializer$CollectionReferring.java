package com.fasterxml.jackson.databind.deser.std;

/** CollectionDeserializer.java */
final class CollectionDeserializer$CollectionReferring extends com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring {
    private final com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator _parent;
    public final java.util.List next;

    public CollectionDeserializer$CollectionReferring(com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator collectionReferringAccumulator, com.fasterxml.jackson.databind.deser.UnresolvedForwardReference unresolvedForwardReference, Class type) {
        super(unresolvedForwardReference, type);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.next = arrayList;
        this._parent = collectionReferringAccumulator;
    }

    public void handleResolvedForwardReference(Object object, Object object2) {
        com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator collectionReferringAccumulator = this._parent;
        collectionReferringAccumulator.resolveForwardReference(object, object2);
    }
}
