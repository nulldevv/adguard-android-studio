package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class b implements java.util.function.BiFunction {
    public b() {}

    public final Object apply(Object object, Object object2) {
        java.time.temporal.Temporal temporal = (java.time.temporal.Temporal) object;
        java.time.ZoneId zoneId = (java.time.ZoneId) object2;
        java.time.temporal.Temporal temporal2 = com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.g(temporal, zoneId);
        return temporal2;
    }
}
