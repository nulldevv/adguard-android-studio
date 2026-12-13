package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.h, reason: use source file name */
/* JADX INFO: compiled from: MeasurementValue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MeasurementValue implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Number f15681e;

    /* JADX INFO: renamed from: i */
    public final String f15682i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f15683j;

    /* JADX INFO: renamed from: io.sentry.protocol.h$a */
    /* JADX INFO: compiled from: MeasurementValue.java */
    public static final class a implements JsonDeserializer2<MeasurementValue> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeasurementValue mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            Number number = null;
            String strMo16100P = null;
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("unit")) {
                    strMo16100P = objectReader2.mo16100P();
                } else if (strMo16104Z.equals("value")) {
                    number = (Number) objectReader2.mo16115w0();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                }
            }
            objectReader2.mo16109j();
            if (number != null) {
                MeasurementValue measurementValue = new MeasurementValue(number, strMo16100P);
                measurementValue.m17910a(concurrentHashMap);
                return measurementValue;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"value\"");
            iLogger.mo15856b(SentryLevel.ERROR, "Missing required field \"value\"", illegalStateException);
            throw illegalStateException;
        }
    }

    public MeasurementValue(Number number, String str) {
        this.f15681e = number;
        this.f15682i = str;
    }

    /* JADX INFO: renamed from: a */
    public void m17910a(Map<String, Object> map) {
        this.f15683j = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("value").mo16125f(this.f15681e);
        if (this.f15682i != null) {
            objectWriter2.mo16133n("unit").mo16122c(this.f15682i);
        }
        Map<String, Object> map = this.f15683j;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15683j.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }
}
