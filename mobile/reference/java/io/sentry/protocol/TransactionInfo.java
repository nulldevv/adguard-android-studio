package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.z, reason: use source file name */
/* JADX INFO: compiled from: TransactionInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TransactionInfo implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final String f35662e;

    /* JADX INFO: renamed from: i */
    public Map<String, Object> f35663i;

    /* JADX INFO: renamed from: io.sentry.protocol.z$a */
    /* JADX INFO: compiled from: TransactionInfo.java */
    public static final class a implements JsonDeserializer2<TransactionInfo> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TransactionInfo mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            String strMo30282P = null;
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("source")) {
                    strMo30282P = objectReader2.mo30282P();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                }
            }
            TransactionInfo transactionInfo = new TransactionInfo(strMo30282P);
            transactionInfo.m32292a(concurrentHashMap);
            objectReader2.mo30291k();
            return transactionInfo;
        }
    }

    public TransactionInfo(String str) {
        this.f35662e = str;
    }

    /* JADX INFO: renamed from: a */
    public void m32292a(Map<String, Object> map) {
        this.f35663i = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35662e != null) {
            objectWriter2.mo30313n("source").mo30306g(iLogger, this.f35662e);
        }
        Map<String, Object> map = this.f35663i;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35663i.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }
}
