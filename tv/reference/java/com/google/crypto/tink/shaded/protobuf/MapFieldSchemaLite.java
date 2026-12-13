package com.google.crypto.tink.shaded.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.N, reason: use source file name */
/* JADX INFO: compiled from: MapFieldSchemaLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class MapFieldSchemaLite implements MapFieldSchema {
    /* JADX INFO: renamed from: i */
    public static <K, V> int m13071i(int i9, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        MapEntryLite mapEntryLite = (MapEntryLite) obj2;
        int iM13050a = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : mapFieldLite.entrySet()) {
            iM13050a += mapEntryLite.m13050a(i9, entry.getKey(), entry.getValue());
        }
        return iM13050a;
    }

    /* JADX INFO: renamed from: j */
    public static <K, V> MapFieldLite<K, V> m13072j(Object obj, Object obj2) {
        MapFieldLite<K, V> mapFieldLiteM13062k = (MapFieldLite) obj;
        MapFieldLite<K, V> mapFieldLite = (MapFieldLite) obj2;
        if (!mapFieldLite.isEmpty()) {
            if (!mapFieldLiteM13062k.m13059h()) {
                mapFieldLiteM13062k = mapFieldLiteM13062k.m13062k();
            }
            mapFieldLiteM13062k.m13061j(mapFieldLite);
        }
        return mapFieldLiteM13062k;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: a */
    public Object mo13063a(Object obj, Object obj2) {
        return m13072j(obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: b */
    public Object mo13064b(Object obj) {
        ((MapFieldLite) obj).m13060i();
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: c */
    public MapEntryLite.a<?, ?> mo13065c(Object obj) {
        ((MapEntryLite) obj).m13051c();
        return null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: d */
    public Map<?, ?> mo13066d(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: e */
    public Object mo13067e(Object obj) {
        return MapFieldLite.m13055d().m13062k();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: f */
    public int mo13068f(int i9, Object obj, Object obj2) {
        return m13071i(i9, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: g */
    public boolean mo13069g(Object obj) {
        return !((MapFieldLite) obj).m13059h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    /* JADX INFO: renamed from: h */
    public Map<?, ?> mo13070h(Object obj) {
        return (MapFieldLite) obj;
    }
}
