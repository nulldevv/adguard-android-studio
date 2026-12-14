package kotlinx.datetime;

/** R8$$SyntheticClass */
public final class a implements java.time.temporal.TemporalQuery {
    public a() {}

    public final Object queryFrom(java.time.temporal.TemporalAccessor temporalAccessor) {
        java.time.ZoneOffset zoneOffset = java.time.ZoneOffset.from(temporalAccessor);
        return zoneOffset;
    }
}
