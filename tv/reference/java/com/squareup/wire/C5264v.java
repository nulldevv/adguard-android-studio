package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.v */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00132\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 ¨\u0006!"}, m19802d2 = {"Lcom/squareup/wire/v;", "E", "Lcom/squareup/wire/q;", "", "originalAdapter", "<init>", "(Lcom/squareup/wire/q;)V", "value", "", "f", "(Ljava/util/List;)I", "tag", "g", "(ILjava/util/List;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;Ljava/util/List;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/util/List;)V", DateTokenConverter.CONVERTER_KEY, "(Lcom/squareup/wire/u;ILjava/util/List;)V", "e", "(Lcom/squareup/wire/w;ILjava/util/List;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/util/List;", "h", "(Ljava/util/List;)Ljava/util/List;", "Lcom/squareup/wire/q;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C5264v<E> extends AbstractC5259q<List<? extends E>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AbstractC5259q<E> originalAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5264v(AbstractC5259q<E> originalAdapter) {
        super(originalAdapter.getFieldEncoding(), (KClass<?>) Reflection.m19809b(List.class), (String) null, originalAdapter.getSyntax(), Collections5.m22325m());
        Intrinsics.m19859f(originalAdapter, "originalAdapter");
        this.originalAdapter = originalAdapter;
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<E> decode(ProtoReader reader) {
        Intrinsics.m19859f(reader, "reader");
        return CollectionsJVM.m22317e(this.originalAdapter.decode(reader));
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void encode(ProtoWriter writer, List<? extends E> value) {
        Intrinsics.m19859f(writer, "writer");
        Intrinsics.m19859f(value, "value");
        throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void encode(ReverseProtoWriter writer, List<? extends E> value) {
        Intrinsics.m19859f(writer, "writer");
        Intrinsics.m19859f(value, "value");
        throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void encodeWithTag(ProtoWriter writer, int tag, List<? extends E> value) {
        Intrinsics.m19859f(writer, "writer");
        if (value == null) {
            return;
        }
        int size = value.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.originalAdapter.encodeWithTag(writer, tag, value.get(i9));
        }
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void encodeWithTag(ReverseProtoWriter writer, int tag, List<? extends E> value) {
        Intrinsics.m19859f(writer, "writer");
        if (value == null) {
            return;
        }
        int size = value.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                this.originalAdapter.encodeWithTag(writer, tag, value.get(size));
            }
        }
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int encodedSize(List<? extends E> value) {
        Intrinsics.m19859f(value, "value");
        throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int encodedSizeWithTag(int tag, List<? extends E> value) {
        if (value == null) {
            return 0;
        }
        int size = value.size();
        int iEncodedSizeWithTag = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iEncodedSizeWithTag += this.originalAdapter.encodedSizeWithTag(tag, value.get(i9));
        }
        return iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List<E> redact(List<? extends E> value) {
        Intrinsics.m19859f(value, "value");
        return Collections5.m22325m();
    }
}
