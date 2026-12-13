package io.sentry.protocol;

import ch.qos.logback.core.joran.action.Action;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.SentryLevel;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.s, reason: use source file name */
/* JADX INFO: compiled from: SentryPackage.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryPackage implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15747e;

    /* JADX INFO: renamed from: i */
    public String f15748i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f15749j;

    /* JADX INFO: renamed from: io.sentry.protocol.s$a */
    /* JADX INFO: compiled from: SentryPackage.java */
    public static final class a implements JsonDeserializer2<SentryPackage> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryPackage mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            String strMo16113q = null;
            String strMo16113q2 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals(Action.NAME_ATTRIBUTE)) {
                    strMo16113q = objectReader2.mo16113q();
                } else if (strMo16104Z.equals("version")) {
                    strMo16113q2 = objectReader2.mo16113q();
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            objectReader2.mo16109j();
            if (strMo16113q == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
                iLogger.mo15856b(SentryLevel.ERROR, "Missing required field \"name\"", illegalStateException);
                throw illegalStateException;
            }
            if (strMo16113q2 != null) {
                SentryPackage sentryPackage = new SentryPackage(strMo16113q, strMo16113q2);
                sentryPackage.m18011a(map);
                return sentryPackage;
            }
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
            iLogger.mo15856b(SentryLevel.ERROR, "Missing required field \"version\"", illegalStateException2);
            throw illegalStateException2;
        }
    }

    public SentryPackage(String str, String str2) {
        this.f15747e = (String) Objects.m18574c(str, "name is required.");
        this.f15748i = (String) Objects.m18574c(str2, "version is required.");
    }

    /* JADX INFO: renamed from: a */
    public void m18011a(Map<String, Object> map) {
        this.f15749j = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SentryPackage.class != obj.getClass()) {
            return false;
        }
        SentryPackage sentryPackage = (SentryPackage) obj;
        return java.util.Objects.equals(this.f15747e, sentryPackage.f15747e) && java.util.Objects.equals(this.f15748i, sentryPackage.f15748i);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.f15747e, this.f15748i);
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n(Action.NAME_ATTRIBUTE).mo16122c(this.f15747e);
        objectWriter2.mo16133n("version").mo16122c(this.f15748i);
        Map<String, Object> map = this.f15749j;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15749j.get(str));
            }
        }
        objectWriter2.mo16129j();
    }
}
