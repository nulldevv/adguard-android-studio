package com.google.crypto.tink.shaded.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.N, reason: use source file name */
/* JADX INFO: compiled from: MapFieldSchemaLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class MapFieldSchemaLite implements MapFieldSchema {
    /* JADX INFO: renamed from: i */
    public static <K, V> int m25050i(int i10, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        MapEntryLite mapEntryLite = (MapEntryLite) obj2;
        int iM25029a = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : mapFieldLite.entrySet()) {
            iM25029a += mapEntryLite.m25029a(i10, entry.getKey(), entry.getValue());
        }
        return iM25029a;
    }

    /* JADX INFO: renamed from: j */
    public static <K, V> MapFieldLite<K, V> m25051j(Object obj, Object obj2) {
        MapFieldLite<K, V> mapFieldLiteM25041k = (MapFieldLite) obj;
        MapFieldLite<K, V> mapFieldLite = (MapFieldLite) obj2;
        if (!mapFieldLite.isEmpty()) {
            if (!mapFieldLiteM25041k.m25038h()) {
                mapFieldLiteM25041k = mapFieldLiteM25041k.m25041k();
            }
            mapFieldLiteM25041k.m25040j(mapFieldLite);
        }
        return mapFieldLiteM25041k;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: a */
    public Object mo25042a(Object obj, Object obj2) {
        return m25051j(obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: b */
    public Object mo25043b(Object obj) {
        ((MapFieldLite) obj).m25039i();
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: c */
    public MapEntryLite.a<?, ?> mo25044c(Object obj) {
        ((MapEntryLite) obj).m25030c();
        return null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: d */
    public Map<?, ?> mo25045d(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: e */
    public Object mo25046e(Object obj) {
        return MapFieldLite.m25034d().m25041k();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: f */
    public int mo25047f(int i10, Object obj, Object obj2) {
        return m25050i(i10, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: g */
    public boolean mo25048g(Object obj) {
        return !((MapFieldLite) obj).m25038h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: h */
    public Map<?, ?> mo25049h(Object obj) {
        return (MapFieldLite) obj;
    }
}
