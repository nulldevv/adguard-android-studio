package kotlinx.datetime;

/** Clock.kt */
public final class ClockKt$asTimeSource$1 implements W7.h$a {
    final kotlinx.datetime.Clock $this_asTimeSource;

    public ClockKt$asTimeSource$1(kotlinx.datetime.Clock clock) {
        this.$this_asTimeSource = clock;
    }

    public W7.a markNowTyped() {
        kotlinx.datetime.Clock clock = this.$this_asTimeSource;
        kotlinx.datetime.Instant instant = clock.now();
        kotlinx.datetime.Clock clock2 = this.$this_asTimeSource;
        kotlinx.datetime.InstantTimeMark instantTimeMark = new kotlinx.datetime.InstantTimeMark(instant, clock2);
        return instantTimeMark;
    }

    public W7.g markNow() {
        W7.a item = this.markNowTyped();
        return item;
    }
}
