package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.PrimitiveCompanionObjects2;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.a */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0010\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 ¨\u0006!"}, m19802d2 = {"Lcom/squareup/wire/a;", "Lcom/squareup/wire/q;", "", "", "originalAdapter", "<init>", "(Lcom/squareup/wire/q;)V", "Lcom/squareup/wire/u;", "writer", "", "tag", "value", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Lcom/squareup/wire/u;I[D)V", "Lcom/squareup/wire/w;", "e", "(Lcom/squareup/wire/w;I[D)V", "f", "([D)I", "g", "(I[D)I", "b", "(Lcom/squareup/wire/u;[D)V", "c", "(Lcom/squareup/wire/w;[D)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)[D", "h", "([D)[D", "Lcom/squareup/wire/q;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C5243a extends AbstractC5259q<double[]> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AbstractC5259q<Double> originalAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5243a(AbstractC5259q<Double> originalAdapter) {
        super(FieldEncoding.LENGTH_DELIMITED, (KClass<?>) Reflection.m19809b(double[].class), (String) null, originalAdapter.getSyntax(), new double[0]);
        Intrinsics.m19859f(originalAdapter, "originalAdapter");
        this.originalAdapter = originalAdapter;
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public double[] decode(ProtoReader reader) {
        Intrinsics.m19859f(reader, "reader");
        PrimitiveCompanionObjects2 primitiveCompanionObjects2 = PrimitiveCompanionObjects2.f16770a;
        return new double[]{Double.longBitsToDouble(reader.m14199n())};
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void encode(ProtoWriter writer, double[] value) {
        Intrinsics.m19859f(writer, "writer");
        Intrinsics.m19859f(value, "value");
        for (double d9 : value) {
            this.originalAdapter.encode(writer, Double.valueOf(d9));
        }
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void encode(ReverseProtoWriter writer, double[] value) {
        Intrinsics.m19859f(writer, "writer");
        Intrinsics.m19859f(value, "value");
        int length = value.length;
        while (true) {
            length--;
            if (-1 >= length) {
                return;
            } else {
                writer.m14239i(Double.doubleToLongBits(value[length]));
            }
        }
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void encodeWithTag(ProtoWriter writer, int tag, double[] value) {
        Intrinsics.m19859f(writer, "writer");
        if (value != null) {
            if (!(value.length == 0)) {
                super.encodeWithTag(writer, tag, value);
            }
        }
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void encodeWithTag(ReverseProtoWriter writer, int tag, double[] value) {
        Intrinsics.m19859f(writer, "writer");
        if (value != null) {
            if (!(value.length == 0)) {
                super.encodeWithTag(writer, tag, value);
            }
        }
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int encodedSize(double[] value) {
        Intrinsics.m19859f(value, "value");
        int iEncodedSize = 0;
        for (double d9 : value) {
            iEncodedSize += this.originalAdapter.encodedSize(Double.valueOf(d9));
        }
        return iEncodedSize;
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int encodedSizeWithTag(int tag, double[] value) {
        if (value == null || value.length == 0) {
            return 0;
        }
        return super.encodedSizeWithTag(tag, value);
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public double[] redact(double[] value) {
        Intrinsics.m19859f(value, "value");
        return new double[0];
    }
}
