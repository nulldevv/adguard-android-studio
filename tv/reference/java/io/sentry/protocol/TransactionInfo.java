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
/* JADX INFO: loaded from: classes2.dex */
public final class TransactionInfo implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final String f15810e;

    /* JADX INFO: renamed from: i */
    public Map<String, Object> f15811i;

    /* JADX INFO: renamed from: io.sentry.protocol.z$a */
    /* JADX INFO: compiled from: TransactionInfo.java */
    public static final class a implements JsonDeserializer2<TransactionInfo> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TransactionInfo mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            String strMo16100P = null;
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("source")) {
                    strMo16100P = objectReader2.mo16100P();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                }
            }
            TransactionInfo transactionInfo = new TransactionInfo(strMo16100P);
            transactionInfo.m18112a(concurrentHashMap);
            objectReader2.mo16109j();
            return transactionInfo;
        }
    }

    public TransactionInfo(String str) {
        this.f15810e = str;
    }

    /* JADX INFO: renamed from: a */
    public void m18112a(Map<String, Object> map) {
        this.f15811i = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15810e != null) {
            objectWriter2.mo16133n("source").mo16126g(iLogger, this.f15810e);
        }
        Map<String, Object> map = this.f15811i;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15811i.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }
}
