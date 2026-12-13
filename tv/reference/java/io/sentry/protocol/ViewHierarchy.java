package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.C, reason: use source file name */
/* JADX INFO: compiled from: ViewHierarchy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewHierarchy implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final String f15598e;

    /* JADX INFO: renamed from: i */
    public final List<ViewHierarchyNode2> f15599i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f15600j;

    /* JADX INFO: renamed from: io.sentry.protocol.C$a */
    /* JADX INFO: compiled from: ViewHierarchy.java */
    public static final class a implements JsonDeserializer2<ViewHierarchy> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ViewHierarchy mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            String strMo16100P = null;
            List listMo16095C0 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("rendering_system")) {
                    strMo16100P = objectReader2.mo16100P();
                } else if (strMo16104Z.equals("windows")) {
                    listMo16095C0 = objectReader2.mo16095C0(iLogger, new ViewHierarchyNode2.a());
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            objectReader2.mo16109j();
            ViewHierarchy viewHierarchy = new ViewHierarchy(strMo16100P, listMo16095C0);
            viewHierarchy.m17749a(map);
            return viewHierarchy;
        }
    }

    public ViewHierarchy(String str, List<ViewHierarchyNode2> list) {
        this.f15598e = str;
        this.f15599i = list;
    }

    /* JADX INFO: renamed from: a */
    public void m17749a(Map<String, Object> map) {
        this.f15600j = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15598e != null) {
            objectWriter2.mo16133n("rendering_system").mo16122c(this.f15598e);
        }
        if (this.f15599i != null) {
            objectWriter2.mo16133n("windows").mo16126g(iLogger, this.f15599i);
        }
        Map<String, Object> map = this.f15600j;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15600j.get(str));
            }
        }
        objectWriter2.mo16129j();
    }
}
