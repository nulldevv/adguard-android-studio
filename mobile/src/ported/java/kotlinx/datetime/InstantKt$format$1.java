package kotlinx.datetime;

/** Instant.kt */
final class InstantKt$format$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final kotlinx.datetime.Instant $instant;
    final kotlinx.datetime.UtcOffset $offset;

    public InstantKt$format$1(kotlinx.datetime.Instant instant, kotlinx.datetime.UtcOffset utcOffset) {
        super(1);
        this.$instant = instant;
        this.$offset = utcOffset;
    }

    public Object invoke(Object object) {
        kotlinx.datetime.format.DateTimeComponents dateTimeComponents = (kotlinx.datetime.format.DateTimeComponents) object;
        this.invoke(dateTimeComponents);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(kotlinx.datetime.format.DateTimeComponents dateTimeComponents) {
        kotlin.jvm.internal.p.g((Object) dateTimeComponents, "$this$format");
        kotlinx.datetime.Instant instant = this.$instant;
        kotlinx.datetime.UtcOffset utcOffset = this.$offset;
        dateTimeComponents.setDateTimeOffset(instant, utcOffset);
    }
}
