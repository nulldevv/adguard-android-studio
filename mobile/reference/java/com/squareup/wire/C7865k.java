package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Map;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.k */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B%\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, m34209d2 = {"Lcom/squareup/wire/k;", "K", "V", "Lcom/squareup/wire/q;", "", "keyAdapter", "valueAdapter", "<init>", "(Lcom/squareup/wire/q;Lcom/squareup/wire/q;)V", "value", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/Map$Entry;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;Ljava/util/Map$Entry;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/util/Map$Entry;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/util/Map$Entry;", "g", "(Ljava/util/Map$Entry;)Ljava/util/Map$Entry;", "Lcom/squareup/wire/q;", "e", "()Lcom/squareup/wire/q;", "f", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C7865k<K, V> extends AbstractC7871q<Map.Entry<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AbstractC7871q<K> keyAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AbstractC7871q<V> valueAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7865k(AbstractC7871q<K> keyAdapter, AbstractC7871q<V> valueAdapter) {
        super(FieldEncoding.LENGTH_DELIMITED, (KClass<?>) Reflection.m34216b(Map.Entry.class), (String) null, valueAdapter.getSyntax());
        Intrinsics3.m34267g(keyAdapter, "keyAdapter");
        Intrinsics3.m34267g(valueAdapter, "valueAdapter");
        this.keyAdapter = keyAdapter;
        this.valueAdapter = valueAdapter;
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map.Entry<K, V> decode(ProtoReader reader) {
        Intrinsics3.m34267g(reader, "reader");
        throw new UnsupportedOperationException();
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void encode(ProtoWriter writer, Map.Entry<? extends K, ? extends V> value) {
        Intrinsics3.m34267g(writer, "writer");
        Intrinsics3.m34267g(value, "value");
        this.keyAdapter.encodeWithTag(writer, 1, value.getKey());
        this.valueAdapter.encodeWithTag(writer, 2, value.getValue());
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void encode(ReverseProtoWriter writer, Map.Entry<? extends K, ? extends V> value) {
        Intrinsics3.m34267g(writer, "writer");
        Intrinsics3.m34267g(value, "value");
        this.valueAdapter.encodeWithTag(writer, 2, value.getValue());
        this.keyAdapter.encodeWithTag(writer, 1, value.getKey());
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int encodedSize(Map.Entry<? extends K, ? extends V> value) {
        Intrinsics3.m34267g(value, "value");
        return this.keyAdapter.encodedSizeWithTag(1, value.getKey()) + this.valueAdapter.encodedSizeWithTag(2, value.getValue());
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC7871q<K> m26103e() {
        return this.keyAdapter;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC7871q<V> m26104f() {
        return this.valueAdapter;
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Map.Entry<K, V> redact(Map.Entry<? extends K, ? extends V> value) {
        Intrinsics3.m34267g(value, "value");
        throw new UnsupportedOperationException();
    }
}
