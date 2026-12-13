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
/* JADX INFO: loaded from: classes3.dex */
public final class Message3 implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35545e;

    /* JADX INFO: renamed from: i */
    public String f35546i;

    /* JADX INFO: renamed from: j */
    public List<String> f35547j;

    /* JADX INFO: renamed from: k */
    public Map<String, Object> f35548k;

    /* JADX INFO: renamed from: io.sentry.protocol.j$a */
    /* JADX INFO: compiled from: Message.java */
    public static final class a implements JsonDeserializer2<Message3> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Message3 mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            Message3 message3 = new Message3();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "params":
                        List list = (List) objectReader2.mo30297y0();
                        if (list == null) {
                            break;
                        } else {
                            message3.f35547j = list;
                            break;
                        }
                        break;
                    case "message":
                        message3.f35546i = objectReader2.mo30282P();
                        break;
                    case "formatted":
                        message3.f35545e = objectReader2.mo30282P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            message3.m32108e(concurrentHashMap);
            objectReader2.mo30291k();
            return message3;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m32107d(String str) {
        this.f35545e = str;
    }

    /* JADX INFO: renamed from: e */
    public void m32108e(Map<String, Object> map) {
        this.f35548k = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35545e != null) {
            objectWriter2.mo30313n("formatted").mo30302c(this.f35545e);
        }
        if (this.f35546i != null) {
            objectWriter2.mo30313n("message").mo30302c(this.f35546i);
        }
        List<String> list = this.f35547j;
        if (list != null && !list.isEmpty()) {
            objectWriter2.mo30313n("params").mo30306g(iLogger, this.f35547j);
        }
        Map<String, Object> map = this.f35548k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35548k.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }
}
