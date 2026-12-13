package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.Map;
import p376m6.Tuples3;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.l */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B%\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00152\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\n2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\n2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b \u0010!R \u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010#¨\u0006%"}, m19802d2 = {"Lcom/squareup/wire/l;", "K", "V", "Lcom/squareup/wire/q;", "", "keyAdapter", "valueAdapter", "<init>", "(Lcom/squareup/wire/q;Lcom/squareup/wire/q;)V", "value", "", "f", "(Ljava/util/Map;)I", "tag", "g", "(ILjava/util/Map;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;Ljava/util/Map;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/util/Map;)V", DateTokenConverter.CONVERTER_KEY, "(Lcom/squareup/wire/u;ILjava/util/Map;)V", "e", "(Lcom/squareup/wire/w;ILjava/util/Map;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/util/Map;", "h", "(Ljava/util/Map;)Ljava/util/Map;", "Lcom/squareup/wire/k;", "Lcom/squareup/wire/k;", "entryAdapter", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C5254l<K, V> extends AbstractC5259q<Map<K, ? extends V>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C5253k<K, V> entryAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5254l(AbstractC5259q<K> keyAdapter, AbstractC5259q<V> valueAdapter) {
        super(FieldEncoding.LENGTH_DELIMITED, (KClass<?>) Reflection.m19809b(Map.class), (String) null, valueAdapter.getSyntax(), Maps2.m21986h());
        Intrinsics.m19859f(keyAdapter, "keyAdapter");
        Intrinsics.m19859f(valueAdapter, "valueAdapter");
        this.entryAdapter = new C5253k<>(keyAdapter, valueAdapter);
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map<K, V> decode(ProtoReader reader) {
        Intrinsics.m19859f(reader, "reader");
        K identity = this.entryAdapter.m14028e().getIdentity();
        V identity2 = this.entryAdapter.m14029f().getIdentity();
        long jM14190e = reader.m14190e();
        while (true) {
            int iM14195j = reader.m14195j();
            if (iM14195j == -1) {
                break;
            }
            if (iM14195j == 1) {
                identity = this.entryAdapter.m14028e().decode(reader);
            } else if (iM14195j == 2) {
                identity2 = this.entryAdapter.m14029f().decode(reader);
            }
        }
        reader.m14191f(jM14190e);
        if (identity == null) {
            throw new IllegalStateException("Map entry with null key".toString());
        }
        if (identity2 != null) {
            return MapsJVM.m21983e(Tuples3.m21624a(identity, identity2));
        }
        throw new IllegalStateException("Map entry with null value".toString());
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void encode(ProtoWriter writer, Map<K, ? extends V> value) {
        Intrinsics.m19859f(writer, "writer");
        Intrinsics.m19859f(value, "value");
        throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void encode(ReverseProtoWriter writer, Map<K, ? extends V> value) {
        Intrinsics.m19859f(writer, "writer");
        Intrinsics.m19859f(value, "value");
        throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void encodeWithTag(ProtoWriter writer, int tag, Map<K, ? extends V> value) {
        Intrinsics.m19859f(writer, "writer");
        if (value == null) {
            return;
        }
        Iterator<Map.Entry<K, ? extends V>> it = value.entrySet().iterator();
        while (it.hasNext()) {
            this.entryAdapter.encodeWithTag(writer, tag, it.next());
        }
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void encodeWithTag(ReverseProtoWriter writer, int tag, Map<K, ? extends V> value) {
        Intrinsics.m19859f(writer, "writer");
        if (value == null) {
            return;
        }
        Map.Entry[] entryArr = (Map.Entry[]) value.entrySet().toArray(new Map.Entry[0]);
        _Arrays.m22199f0(entryArr);
        for (Map.Entry entry : entryArr) {
            this.entryAdapter.encodeWithTag(writer, tag, entry);
        }
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int encodedSize(Map<K, ? extends V> value) {
        Intrinsics.m19859f(value, "value");
        throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int encodedSizeWithTag(int tag, Map<K, ? extends V> value) {
        int iEncodedSizeWithTag = 0;
        if (value == null) {
            return 0;
        }
        Iterator<Map.Entry<K, ? extends V>> it = value.entrySet().iterator();
        while (it.hasNext()) {
            iEncodedSizeWithTag += this.entryAdapter.encodedSizeWithTag(tag, it.next());
        }
        return iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Map<K, V> redact(Map<K, ? extends V> value) {
        Intrinsics.m19859f(value, "value");
        return Maps2.m21986h();
    }
}
