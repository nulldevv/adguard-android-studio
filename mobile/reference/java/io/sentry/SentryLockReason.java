package io.sentry;

import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.i2, reason: use source file name */
/* JADX INFO: compiled from: SentryLockReason.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryLockReason implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public int f35298e;

    /* JADX INFO: renamed from: i */
    public String f35299i;

    /* JADX INFO: renamed from: j */
    public String f35300j;

    /* JADX INFO: renamed from: k */
    public String f35301k;

    /* JADX INFO: renamed from: l */
    public Long f35302l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f35303m;

    /* JADX INFO: renamed from: io.sentry.i2$a */
    /* JADX INFO: compiled from: SentryLockReason.java */
    public static final class a implements JsonDeserializer2<SentryLockReason> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryLockReason mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryLockReason sentryLockReason = new SentryLockReason();
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "package_name":
                        sentryLockReason.f35300j = objectReader2.mo30282P();
                        break;
                    case "thread_id":
                        sentryLockReason.f35302l = objectReader2.mo30277F();
                        break;
                    case "address":
                        sentryLockReason.f35299i = objectReader2.mo30282P();
                        break;
                    case "class_name":
                        sentryLockReason.f35301k = objectReader2.mo30282P();
                        break;
                    case "type":
                        sentryLockReason.f35298e = objectReader2.mo30288e0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            sentryLockReason.m31756m(concurrentHashMap);
            objectReader2.mo30291k();
            return sentryLockReason;
        }
    }

    public SentryLockReason() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SentryLockReason.class != obj.getClass()) {
            return false;
        }
        return Objects.m32752a(this.f35299i, ((SentryLockReason) obj).f35299i);
    }

    /* JADX INFO: renamed from: f */
    public String m31749f() {
        return this.f35299i;
    }

    /* JADX INFO: renamed from: g */
    public int m31750g() {
        return this.f35298e;
    }

    /* JADX INFO: renamed from: h */
    public void m31751h(String str) {
        this.f35299i = str;
    }

    public int hashCode() {
        return Objects.m32753b(this.f35299i);
    }

    /* JADX INFO: renamed from: i */
    public void m31752i(String str) {
        this.f35301k = str;
    }

    /* JADX INFO: renamed from: j */
    public void m31753j(String str) {
        this.f35300j = str;
    }

    /* JADX INFO: renamed from: k */
    public void m31754k(Long l10) {
        this.f35302l = l10;
    }

    /* JADX INFO: renamed from: l */
    public void m31755l(int i10) {
        this.f35298e = i10;
    }

    /* JADX INFO: renamed from: m */
    public void m31756m(Map<String, Object> map) {
        this.f35303m = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("type").mo30300a(this.f35298e);
        if (this.f35299i != null) {
            objectWriter2.mo30313n("address").mo30302c(this.f35299i);
        }
        if (this.f35300j != null) {
            objectWriter2.mo30313n("package_name").mo30302c(this.f35300j);
        }
        if (this.f35301k != null) {
            objectWriter2.mo30313n("class_name").mo30302c(this.f35301k);
        }
        if (this.f35302l != null) {
            objectWriter2.mo30313n("thread_id").mo30305f(this.f35302l);
        }
        Map<String, Object> map = this.f35303m;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35303m.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public SentryLockReason(SentryLockReason sentryLockReason) {
        this.f35298e = sentryLockReason.f35298e;
        this.f35299i = sentryLockReason.f35299i;
        this.f35300j = sentryLockReason.f35300j;
        this.f35301k = sentryLockReason.f35301k;
        this.f35302l = sentryLockReason.f35302l;
        this.f35303m = CollectionUtils.m32706d(sentryLockReason.f35303m);
    }
}
