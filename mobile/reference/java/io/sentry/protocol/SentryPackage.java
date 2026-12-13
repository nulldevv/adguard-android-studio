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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryPackage implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35599e;

    /* JADX INFO: renamed from: i */
    public String f35600i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f35601j;

    /* JADX INFO: renamed from: io.sentry.protocol.s$a */
    /* JADX INFO: compiled from: SentryPackage.java */
    public static final class a implements JsonDeserializer2<SentryPackage> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryPackage mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            String strMo30295s = null;
            String strMo30295s2 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals(Action.NAME_ATTRIBUTE)) {
                    strMo30295s = objectReader2.mo30295s();
                } else if (strMo30286a0.equals("version")) {
                    strMo30295s2 = objectReader2.mo30295s();
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            objectReader2.mo30291k();
            if (strMo30295s == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
                iLogger.mo30036b(SentryLevel.ERROR, "Missing required field \"name\"", illegalStateException);
                throw illegalStateException;
            }
            if (strMo30295s2 != null) {
                SentryPackage sentryPackage = new SentryPackage(strMo30295s, strMo30295s2);
                sentryPackage.m32191a(map);
                return sentryPackage;
            }
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
            iLogger.mo30036b(SentryLevel.ERROR, "Missing required field \"version\"", illegalStateException2);
            throw illegalStateException2;
        }
    }

    public SentryPackage(String str, String str2) {
        this.f35599e = (String) Objects.m32754c(str, "name is required.");
        this.f35600i = (String) Objects.m32754c(str2, "version is required.");
    }

    /* JADX INFO: renamed from: a */
    public void m32191a(Map<String, Object> map) {
        this.f35601j = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SentryPackage.class != obj.getClass()) {
            return false;
        }
        SentryPackage sentryPackage = (SentryPackage) obj;
        return java.util.Objects.equals(this.f35599e, sentryPackage.f35599e) && java.util.Objects.equals(this.f35600i, sentryPackage.f35600i);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.f35599e, this.f35600i);
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n(Action.NAME_ATTRIBUTE).mo30302c(this.f35599e);
        objectWriter2.mo30313n("version").mo30302c(this.f35600i);
        Map<String, Object> map = this.f35601j;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35601j.get(str));
            }
        }
        objectWriter2.mo30310k();
    }
}
