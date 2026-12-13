package ch.qos.logback.classic.pattern;

import ch.qos.logback.classic.spi.ILoggingEvent;
import p435o9.Marker2;

/* JADX INFO: loaded from: classes.dex */
public class MarkerConverter extends ClassicConverter {
    private static String EMPTY = "";

    @Override // ch.qos.logback.core.pattern.Converter
    public String convert(ILoggingEvent iLoggingEvent) {
        Marker2 marker = iLoggingEvent.getMarker();
        return marker == null ? EMPTY : marker.toString();
    }
}
