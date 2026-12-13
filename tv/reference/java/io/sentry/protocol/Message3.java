package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.j, reason: use source file name */
/* JADX INFO: compiled from: Message.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Message3 implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15693e;

    /* JADX INFO: renamed from: i */
    public String f15694i;

    /* JADX INFO: renamed from: j */
    public List<String> f15695j;

    /* JADX INFO: renamed from: k */
    public Map<String, Object> f15696k;

    /* JADX INFO: renamed from: io.sentry.protocol.j$a */
    /* JADX INFO: compiled from: Message.java */
    public static final class a implements JsonDeserializer2<Message3> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Message3 mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            Message3 message3 = new Message3();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "params":
                        List list = (List) objectReader2.mo16115w0();
                        if (list == null) {
                            break;
                        } else {
                            message3.f15695j = list;
                            break;
                        }
                        break;
                    case "message":
                        message3.f15694i = objectReader2.mo16100P();
                        break;
                    case "formatted":
                        message3.f15693e = objectReader2.mo16100P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            message3.m17928e(concurrentHashMap);
            objectReader2.mo16109j();
            return message3;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m17927d(String str) {
        this.f15693e = str;
    }

    /* JADX INFO: renamed from: e */
    public void m17928e(Map<String, Object> map) {
        this.f15696k = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15693e != null) {
            objectWriter2.mo16133n("formatted").mo16122c(this.f15693e);
        }
        if (this.f15694i != null) {
            objectWriter2.mo16133n("message").mo16122c(this.f15694i);
        }
        List<String> list = this.f15695j;
        if (list != null && !list.isEmpty()) {
            objectWriter2.mo16133n("params").mo16126g(iLogger, this.f15695j);
        }
        Map<String, Object> map = this.f15696k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15696k.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }
}
