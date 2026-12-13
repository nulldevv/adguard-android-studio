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
/* JADX INFO: loaded from: classes2.dex */
public final class ProfileMeasurement implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public Map<String, Object> f15583e;

    /* JADX INFO: renamed from: i */
    public String f15584i;

    /* JADX INFO: renamed from: j */
    public Collection<ProfileMeasurementValue> f15585j;

    /* JADX INFO: renamed from: io.sentry.profilemeasurements.a$a */
    /* JADX INFO: compiled from: ProfileMeasurement.java */
    public static final class a implements JsonDeserializer2<ProfileMeasurement> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProfileMeasurement mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            ProfileMeasurement profileMeasurement = new ProfileMeasurement();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("values")) {
                    List listMo16095C0 = objectReader2.mo16095C0(iLogger, new ProfileMeasurementValue.a());
                    if (listMo16095C0 != null) {
                        profileMeasurement.f15585j = listMo16095C0;
                    }
                } else if (strMo16104Z.equals("unit")) {
                    String strMo16100P = objectReader2.mo16100P();
                    if (strMo16100P != null) {
                        profileMeasurement.f15584i = strMo16100P;
                    }
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                }
            }
            profileMeasurement.m17726c(concurrentHashMap);
            objectReader2.mo16109j();
            return profileMeasurement;
        }
    }

    public ProfileMeasurement() {
        this(EnvironmentCompat.MEDIA_UNKNOWN, new ArrayList());
    }

    /* JADX INFO: renamed from: c */
    public void m17726c(Map<String, Object> map) {
        this.f15583e = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ProfileMeasurement.class != obj.getClass()) {
            return false;
        }
        ProfileMeasurement profileMeasurement = (ProfileMeasurement) obj;
        return Objects.m18572a(this.f15583e, profileMeasurement.f15583e) && this.f15584i.equals(profileMeasurement.f15584i) && new ArrayList(this.f15585j).equals(new ArrayList(profileMeasurement.f15585j));
    }

    public int hashCode() {
        return Objects.m18573b(this.f15583e, this.f15584i, this.f15585j);
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("unit").mo16126g(iLogger, this.f15584i);
        objectWriter2.mo16133n("values").mo16126g(iLogger, this.f15585j);
        Map<String, Object> map = this.f15583e;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15583e.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public ProfileMeasurement(String str, Collection<ProfileMeasurementValue> collection) {
        this.f15584i = str;
        this.f15585j = collection;
    }
}
