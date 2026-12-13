package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.p */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 ¨\u0006!"}, m19802d2 = {"Lcom/squareup/wire/p;", "E", "Lcom/squareup/wire/q;", "", "originalAdapter", "<init>", "(Lcom/squareup/wire/q;)V", "Lcom/squareup/wire/u;", "writer", "", "tag", "value", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Lcom/squareup/wire/u;ILjava/util/List;)V", "Lcom/squareup/wire/w;", "e", "(Lcom/squareup/wire/w;ILjava/util/List;)V", "f", "(Ljava/util/List;)I", "g", "(ILjava/util/List;)I", "b", "(Lcom/squareup/wire/u;Ljava/util/List;)V", "c", "(Lcom/squareup/wire/w;Ljava/util/List;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/util/List;", "h", "(Ljava/util/List;)Ljava/util/List;", "Lcom/squareup/wire/q;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C5258p<E> extends AbstractC5259q<List<? extends E>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AbstractC5259q<E> originalAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258p(AbstractC5259q<E> originalAdapter) {
        super(FieldEncoding.LENGTH_DELIMITED, (KClass<?>) Reflection.m19809b(List.class), (String) null, originalAdapter.getSyntax(), Collections5.m22325m());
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
        int size = value.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.originalAdapter.encode(writer, value.get(i9));
        }
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void encode(ReverseProtoWriter writer, List<? extends E> value) {
        Intrinsics.m19859f(writer, "writer");
        Intrinsics.m19859f(value, "value");
        int size = value.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                this.originalAdapter.encode(writer, value.get(size));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void encodeWithTag(ProtoWriter writer, int tag, List<? extends E> value) {
        Intrinsics.m19859f(writer, "writer");
        if (value == 0 || !(!value.isEmpty())) {
            return;
        }
        super.encodeWithTag(writer, tag, value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void encodeWithTag(ReverseProtoWriter writer, int tag, List<? extends E> value) {
        Intrinsics.m19859f(writer, "writer");
        if (value == 0 || !(!value.isEmpty())) {
            return;
        }
        super.encodeWithTag(writer, tag, value);
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int encodedSize(List<? extends E> value) {
        Intrinsics.m19859f(value, "value");
        int size = value.size();
        int iEncodedSize = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iEncodedSize += this.originalAdapter.encodedSize(value.get(i9));
        }
        return iEncodedSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int encodedSizeWithTag(int tag, List<? extends E> value) {
        if (value == 0 || value.isEmpty()) {
            return 0;
        }
        return super.encodedSizeWithTag(tag, value);
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List<E> redact(List<? extends E> value) {
        Intrinsics.m19859f(value, "value");
        return Collections5.m22325m();
    }
}
