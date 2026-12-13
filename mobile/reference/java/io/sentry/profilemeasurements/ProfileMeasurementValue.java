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
/* JADX INFO: loaded from: classes3.dex */
public final class ProfileMeasurementValue implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public Map<String, Object> f35438e;

    /* JADX INFO: renamed from: i */
    public String f35439i;

    /* JADX INFO: renamed from: j */
    public double f35440j;

    /* JADX INFO: renamed from: io.sentry.profilemeasurements.b$a */
    /* JADX INFO: compiled from: ProfileMeasurementValue.java */
    public static final class a implements JsonDeserializer2<ProfileMeasurementValue> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProfileMeasurementValue mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            ProfileMeasurementValue profileMeasurementValue = new ProfileMeasurementValue();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("elapsed_since_start_ns")) {
                    String strMo30282P = objectReader2.mo30282P();
                    if (strMo30282P != null) {
                        profileMeasurementValue.f35439i = strMo30282P;
                    }
                } else if (strMo30286a0.equals("value")) {
                    Double dMo30285Y = objectReader2.mo30285Y();
                    if (dMo30285Y != null) {
                        profileMeasurementValue.f35440j = dMo30285Y.doubleValue();
                    }
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                }
            }
            profileMeasurementValue.m31910c(concurrentHashMap);
            objectReader2.mo30291k();
            return profileMeasurementValue;
        }
    }

    public ProfileMeasurementValue() {
        this(0L, 0);
    }

    /* JADX INFO: renamed from: c */
    public void m31910c(Map<String, Object> map) {
        this.f35438e = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ProfileMeasurementValue.class != obj.getClass()) {
            return false;
        }
        ProfileMeasurementValue profileMeasurementValue = (ProfileMeasurementValue) obj;
        return Objects.m32752a(this.f35438e, profileMeasurementValue.f35438e) && this.f35439i.equals(profileMeasurementValue.f35439i) && this.f35440j == profileMeasurementValue.f35440j;
    }

    public int hashCode() {
        return Objects.m32753b(this.f35438e, this.f35439i, Double.valueOf(this.f35440j));
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("value").mo30306g(iLogger, Double.valueOf(this.f35440j));
        objectWriter2.mo30313n("elapsed_since_start_ns").mo30306g(iLogger, this.f35439i);
        Map<String, Object> map = this.f35438e;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35438e.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public ProfileMeasurementValue(Long l10, Number number) {
        this.f35439i = l10.toString();
        this.f35440j = number.doubleValue();
    }
}
