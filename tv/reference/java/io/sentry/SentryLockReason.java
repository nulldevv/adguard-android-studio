package io.sentry;

import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.i2, reason: use source file name */
/* JADX INFO: compiled from: SentryLockReason.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryLockReason implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public int f15446e;

    /* JADX INFO: renamed from: i */
    public String f15447i;

    /* JADX INFO: renamed from: j */
    public String f15448j;

    /* JADX INFO: renamed from: k */
    public String f15449k;

    /* JADX INFO: renamed from: l */
    public Long f15450l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f15451m;

    /* JADX INFO: renamed from: io.sentry.i2$a */
    /* JADX INFO: compiled from: SentryLockReason.java */
    public static final class a implements JsonDeserializer2<SentryLockReason> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryLockReason mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryLockReason sentryLockReason = new SentryLockReason();
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "package_name":
                        sentryLockReason.f15448j = objectReader2.mo16100P();
                        break;
                    case "thread_id":
                        sentryLockReason.f15450l = objectReader2.mo16096D();
                        break;
                    case "address":
                        sentryLockReason.f15447i = objectReader2.mo16100P();
                        break;
                    case "class_name":
                        sentryLockReason.f15449k = objectReader2.mo16100P();
                        break;
                    case "type":
                        sentryLockReason.f15446e = objectReader2.mo16106e0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            sentryLockReason.m17576m(concurrentHashMap);
            objectReader2.mo16109j();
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
        return Objects.m18572a(this.f15447i, ((SentryLockReason) obj).f15447i);
    }

    /* JADX INFO: renamed from: f */
    public String m17569f() {
        return this.f15447i;
    }

    /* JADX INFO: renamed from: g */
    public int m17570g() {
        return this.f15446e;
    }

    /* JADX INFO: renamed from: h */
    public void m17571h(String str) {
        this.f15447i = str;
    }

    public int hashCode() {
        return Objects.m18573b(this.f15447i);
    }

    /* JADX INFO: renamed from: i */
    public void m17572i(String str) {
        this.f15449k = str;
    }

    /* JADX INFO: renamed from: j */
    public void m17573j(String str) {
        this.f15448j = str;
    }

    /* JADX INFO: renamed from: k */
    public void m17574k(Long l9) {
        this.f15450l = l9;
    }

    /* JADX INFO: renamed from: l */
    public void m17575l(int i9) {
        this.f15446e = i9;
    }

    /* JADX INFO: renamed from: m */
    public void m17576m(Map<String, Object> map) {
        this.f15451m = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("type").mo16120a(this.f15446e);
        if (this.f15447i != null) {
            objectWriter2.mo16133n("address").mo16122c(this.f15447i);
        }
        if (this.f15448j != null) {
            objectWriter2.mo16133n("package_name").mo16122c(this.f15448j);
        }
        if (this.f15449k != null) {
            objectWriter2.mo16133n("class_name").mo16122c(this.f15449k);
        }
        if (this.f15450l != null) {
            objectWriter2.mo16133n("thread_id").mo16125f(this.f15450l);
        }
        Map<String, Object> map = this.f15451m;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15451m.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public SentryLockReason(SentryLockReason sentryLockReason) {
        this.f15446e = sentryLockReason.f15446e;
        this.f15447i = sentryLockReason.f15447i;
        this.f15448j = sentryLockReason.f15448j;
        this.f15449k = sentryLockReason.f15449k;
        this.f15450l = sentryLockReason.f15450l;
        this.f15451m = CollectionUtils.m18526d(sentryLockReason.f15451m);
    }
}
