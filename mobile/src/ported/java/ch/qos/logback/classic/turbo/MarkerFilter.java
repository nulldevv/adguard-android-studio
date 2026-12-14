package ch.qos.logback.classic.turbo;

public class MarkerFilter extends ch.qos.logback.classic.turbo.MatchingFilter {
    o9.f markerToMatch;

    public MarkerFilter() {
        super();
    }

    public ch.qos.logback.core.spi.FilterReply decide(o9.f item, ch.qos.logback.classic.Logger logger, ch.qos.logback.classic.Level level, String text, Object[] array, Throwable throwable) {
        boolean flag = this.isStarted();
        if (flag) {
            if (item != null) {
                o9.f item2 = this.markerToMatch;
                boolean flag2 = item.s(item2);
                if (!flag2) {
                    return this.onMismatch;
                }
                return this.onMatch;
            }
            return this.onMismatch;
        }
        return ch.qos.logback.core.spi.FilterReply.NEUTRAL;
    }

    public void setMarker(String text) {
        if (text == null) {
            return;
        }
        o9.f item = o9.g.b(text);
        this.markerToMatch = item;
    }

    public void start() {
        o9.f item = this.markerToMatch;
        if (item == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The marker property must be set for [");
            String text = this.getName();
            stringBuilder.append(text);
            stringBuilder.append("]");
            String text2 = stringBuilder.toString();
            this.addError(text2);
            return;
        }
        super.start();
    }
}
