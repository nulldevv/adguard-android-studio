package io.sentry;

import java.util.Locale;

/* JADX INFO: renamed from: io.sentry.u0, reason: use source file name */
/* JADX INFO: compiled from: MeasurementUnit.java */
/* JADX INFO: loaded from: classes2.dex */
public interface MeasurementUnit {

    /* JADX INFO: renamed from: io.sentry.u0$a */
    /* JADX INFO: compiled from: MeasurementUnit.java */
    public enum a implements MeasurementUnit {
        NANOSECOND,
        MICROSECOND,
        MILLISECOND,
        SECOND,
        MINUTE,
        HOUR,
        DAY,
        WEEK;

        @Override // io.sentry.MeasurementUnit
        public String apiName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    String apiName();
}
