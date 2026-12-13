package io.sentry.profilemeasurements;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.profilemeasurements.b, reason: use source file name */
/* JADX INFO: compiled from: ProfileMeasurementValue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfileMeasurementValue implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public Map<String, Object> f15586e;

    /* JADX INFO: renamed from: i */
    public String f15587i;

    /* JADX INFO: renamed from: j */
    public double f15588j;

    /* JADX INFO: renamed from: io.sentry.profilemeasurements.b$a */
    /* JADX INFO: compiled from: ProfileMeasurementValue.java */
    public static final class a implements JsonDeserializer2<ProfileMeasurementValue> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProfileMeasurementValue mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            ProfileMeasurementValue profileMeasurementValue = new ProfileMeasurementValue();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("elapsed_since_start_ns")) {
                    String strMo16100P = objectReader2.mo16100P();
                    if (strMo16100P != null) {
                        profileMeasurementValue.f15587i = strMo16100P;
                    }
                } else if (strMo16104Z.equals("value")) {
                    Double dMo16103Y = objectReader2.mo16103Y();
                    if (dMo16103Y != null) {
                        profileMeasurementValue.f15588j = dMo16103Y.doubleValue();
                    }
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                }
            }
            profileMeasurementValue.m17730c(concurrentHashMap);
            objectReader2.mo16109j();
            return profileMeasurementValue;
        }
    }

    public ProfileMeasurementValue() {
        this(0L, 0);
    }

    /* JADX INFO: renamed from: c */
    public void m17730c(Map<String, Object> map) {
        this.f15586e = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ProfileMeasurementValue.class != obj.getClass()) {
            return false;
        }
        ProfileMeasurementValue profileMeasurementValue = (ProfileMeasurementValue) obj;
        return Objects.m18572a(this.f15586e, profileMeasurementValue.f15586e) && this.f15587i.equals(profileMeasurementValue.f15587i) && this.f15588j == profileMeasurementValue.f15588j;
    }

    public int hashCode() {
        return Objects.m18573b(this.f15586e, this.f15587i, Double.valueOf(this.f15588j));
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("value").mo16126g(iLogger, Double.valueOf(this.f15588j));
        objectWriter2.mo16133n("elapsed_since_start_ns").mo16126g(iLogger, this.f15587i);
        Map<String, Object> map = this.f15586e;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15586e.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public ProfileMeasurementValue(Long l9, Number number) {
        this.f15587i = l9.toString();
        this.f15588j = number.doubleValue();
    }
}
