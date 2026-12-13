package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.g */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001f¨\u0006 "}, m34209d2 = {"Lcom/squareup/wire/g;", "Lcom/squareup/wire/q;", "", "", "originalAdapter", "<init>", "(Lcom/squareup/wire/q;)V", "Lcom/squareup/wire/u;", "writer", "tag", "value", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(Lcom/squareup/wire/u;I[I)V", "Lcom/squareup/wire/w;", "e", "(Lcom/squareup/wire/w;I[I)V", "f", "([I)I", "g", "(I[I)I", "b", "(Lcom/squareup/wire/u;[I)V", "c", "(Lcom/squareup/wire/w;[I)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)[I", "h", "([I)[I", "Lcom/squareup/wire/q;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C7861g extends AbstractC7871q<int[]> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AbstractC7871q<Integer> originalAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7861g(AbstractC7871q<Integer> originalAdapter) {
        super(FieldEncoding.LENGTH_DELIMITED, (KClass<?>) Reflection.m34216b(int[].class), (String) null, originalAdapter.getSyntax(), new int[0]);
        Intrinsics3.m34267g(originalAdapter, "originalAdapter");
        this.originalAdapter = originalAdapter;
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int[] decode(ProtoReader reader) {
        Intrinsics3.m34267g(reader, "reader");
        return new int[]{this.originalAdapter.decode(reader).intValue()};
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void encode(ProtoWriter writer, int[] value) {
        Intrinsics3.m34267g(writer, "writer");
        Intrinsics3.m34267g(value, "value");
        for (int i10 : value) {
            this.originalAdapter.encode(writer, Integer.valueOf(i10));
        }
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void encode(ReverseProtoWriter writer, int[] value) {
        Intrinsics3.m34267g(writer, "writer");
        Intrinsics3.m34267g(value, "value");
        int length = value.length;
        while (true) {
            length--;
            if (-1 >= length) {
                return;
            } else {
                this.originalAdapter.encode(writer, Integer.valueOf(value[length]));
            }
        }
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void encodeWithTag(ProtoWriter writer, int tag, int[] value) {
        Intrinsics3.m34267g(writer, "writer");
        if (value != null) {
            if (!(value.length == 0)) {
                super.encodeWithTag(writer, tag, value);
            }
        }
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void encodeWithTag(ReverseProtoWriter writer, int tag, int[] value) {
        Intrinsics3.m34267g(writer, "writer");
        if (value != null) {
            if (!(value.length == 0)) {
                super.encodeWithTag(writer, tag, value);
            }
        }
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int encodedSize(int[] value) {
        Intrinsics3.m34267g(value, "value");
        int iEncodedSize = 0;
        for (int i10 : value) {
            iEncodedSize += this.originalAdapter.encodedSize(Integer.valueOf(i10));
        }
        return iEncodedSize;
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int encodedSizeWithTag(int tag, int[] value) {
        if (value == null || value.length == 0) {
            return 0;
        }
        return super.encodedSizeWithTag(tag, value);
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int[] redact(int[] value) {
        Intrinsics3.m34267g(value, "value");
        return new int[0];
    }
}
