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
/* JADX INFO: loaded from: classes3.dex */
public final class MeasurementValue implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Number f35533e;

    /* JADX INFO: renamed from: i */
    public final String f35534i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f35535j;

    /* JADX INFO: renamed from: io.sentry.protocol.h$a */
    /* JADX INFO: compiled from: MeasurementValue.java */
    public static final class a implements JsonDeserializer2<MeasurementValue> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeasurementValue mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            Number number = null;
            String strMo30282P = null;
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("unit")) {
                    strMo30282P = objectReader2.mo30282P();
                } else if (strMo30286a0.equals("value")) {
                    number = (Number) objectReader2.mo30297y0();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                }
            }
            objectReader2.mo30291k();
            if (number != null) {
                MeasurementValue measurementValue = new MeasurementValue(number, strMo30282P);
                measurementValue.m32090a(concurrentHashMap);
                return measurementValue;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"value\"");
            iLogger.mo30036b(SentryLevel.ERROR, "Missing required field \"value\"", illegalStateException);
            throw illegalStateException;
        }
    }

    public MeasurementValue(Number number, String str) {
        this.f35533e = number;
        this.f35534i = str;
    }

    /* JADX INFO: renamed from: a */
    public void m32090a(Map<String, Object> map) {
        this.f35535j = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("value").mo30305f(this.f35533e);
        if (this.f35534i != null) {
            objectWriter2.mo30313n("unit").mo30302c(this.f35534i);
        }
        Map<String, Object> map = this.f35535j;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35535j.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }
}
