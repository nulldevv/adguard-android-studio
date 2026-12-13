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
/* JADX INFO: loaded from: classes3.dex */
public final class ViewHierarchy implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final String f35450e;

    /* JADX INFO: renamed from: i */
    public final List<ViewHierarchyNode2> f35451i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f35452j;

    /* JADX INFO: renamed from: io.sentry.protocol.C$a */
    /* JADX INFO: compiled from: ViewHierarchy.java */
    public static final class a implements JsonDeserializer2<ViewHierarchy> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ViewHierarchy mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            String strMo30282P = null;
            List listMo30278H0 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("rendering_system")) {
                    strMo30282P = objectReader2.mo30282P();
                } else if (strMo30286a0.equals("windows")) {
                    listMo30278H0 = objectReader2.mo30278H0(iLogger, new ViewHierarchyNode2.a());
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            objectReader2.mo30291k();
            ViewHierarchy viewHierarchy = new ViewHierarchy(strMo30282P, listMo30278H0);
            viewHierarchy.m31929a(map);
            return viewHierarchy;
        }
    }

    public ViewHierarchy(String str, List<ViewHierarchyNode2> list) {
        this.f35450e = str;
        this.f35451i = list;
    }

    /* JADX INFO: renamed from: a */
    public void m31929a(Map<String, Object> map) {
        this.f35452j = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35450e != null) {
            objectWriter2.mo30313n("rendering_system").mo30302c(this.f35450e);
        }
        if (this.f35451i != null) {
            objectWriter2.mo30313n("windows").mo30306g(iLogger, this.f35451i);
        }
        Map<String, Object> map = this.f35452j;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35452j.get(str));
            }
        }
        objectWriter2.mo30310k();
    }
}
