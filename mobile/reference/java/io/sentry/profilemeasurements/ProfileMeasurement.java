package io.sentry.profilemeasurements;

import androidx.core.os.EnvironmentCompat;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.profilemeasurements.a, reason: use source file name */
/* JADX INFO: compiled from: ProfileMeasurement.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ProfileMeasurement implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public Map<String, Object> f35435e;

    /* JADX INFO: renamed from: i */
    public String f35436i;

    /* JADX INFO: renamed from: j */
    public Collection<ProfileMeasurementValue> f35437j;

    /* JADX INFO: renamed from: io.sentry.profilemeasurements.a$a */
    /* JADX INFO: compiled from: ProfileMeasurement.java */
    public static final class a implements JsonDeserializer2<ProfileMeasurement> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProfileMeasurement mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            ProfileMeasurement profileMeasurement = new ProfileMeasurement();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("values")) {
                    List listMo30278H0 = objectReader2.mo30278H0(iLogger, new ProfileMeasurementValue.a());
                    if (listMo30278H0 != null) {
                        profileMeasurement.f35437j = listMo30278H0;
                    }
                } else if (strMo30286a0.equals("unit")) {
                    String strMo30282P = objectReader2.mo30282P();
                    if (strMo30282P != null) {
                        profileMeasurement.f35436i = strMo30282P;
                    }
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                }
            }
            profileMeasurement.m31906c(concurrentHashMap);
            objectReader2.mo30291k();
            return profileMeasurement;
        }
    }

    public ProfileMeasurement() {
        this(EnvironmentCompat.MEDIA_UNKNOWN, new ArrayList());
    }

    /* JADX INFO: renamed from: c */
    public void m31906c(Map<String, Object> map) {
        this.f35435e = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ProfileMeasurement.class != obj.getClass()) {
            return false;
        }
        ProfileMeasurement profileMeasurement = (ProfileMeasurement) obj;
        return Objects.m32752a(this.f35435e, profileMeasurement.f35435e) && this.f35436i.equals(profileMeasurement.f35436i) && new ArrayList(this.f35437j).equals(new ArrayList(profileMeasurement.f35437j));
    }

    public int hashCode() {
        return Objects.m32753b(this.f35435e, this.f35436i, this.f35437j);
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("unit").mo30306g(iLogger, this.f35436i);
        objectWriter2.mo30313n("values").mo30306g(iLogger, this.f35437j);
        Map<String, Object> map = this.f35435e;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35435e.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public ProfileMeasurement(String str, Collection<ProfileMeasurementValue> collection) {
        this.f35436i = str;
        this.f35437j = collection;
    }
}
