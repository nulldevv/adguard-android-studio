package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.PrimitiveCompanionObjects2;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.b */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"Lcom/squareup/wire/b;", "Lcom/squareup/wire/q;", "", "<init>", "()V", "value", "", DateTokenConverter.CONVERTER_KEY, "(D)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;D)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;D)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Double;", "e", "(D)Ljava/lang/Double;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C5244b extends AbstractC5259q<Double> {
    public C5244b() {
        super(FieldEncoding.FIXED64, (KClass<?>) Reflection.m19809b(Double.TYPE), (String) null, Syntax.PROTO_2, Double.valueOf(0.0d));
    }

    @Override // com.squareup.wire.AbstractC5259q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double decode(ProtoReader reader) {
        Intrinsics.m19859f(reader, "reader");
        PrimitiveCompanionObjects2 primitiveCompanionObjects2 = PrimitiveCompanionObjects2.f16770a;
        return Double.valueOf(Double.longBitsToDouble(reader.m14199n()));
    }

    /* JADX INFO: renamed from: b */
    public void m13981b(ProtoWriter writer, double value) {
        Intrinsics.m19859f(writer, "writer");
        writer.m14208c(Double.doubleToLongBits(value));
    }

    /* JADX INFO: renamed from: c */
    public void m13982c(ReverseProtoWriter writer, double value) {
        Intrinsics.m19859f(writer, "writer");
        writer.m14239i(Double.doubleToLongBits(value));
    }

    /* JADX INFO: renamed from: d */
    public int m13983d(double value) {
        return 8;
    }

    /* JADX INFO: renamed from: e */
    public Double m13984e(double value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.squareup.wire.AbstractC5259q
    public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Double d9) {
        m13981b(protoWriter, d9.doubleValue());
    }

    @Override // com.squareup.wire.AbstractC5259q
    public /* bridge */ /* synthetic */ int encodedSize(Double d9) {
        return m13983d(d9.doubleValue());
    }

    @Override // com.squareup.wire.AbstractC5259q
    public /* bridge */ /* synthetic */ Double redact(Double d9) {
        return m13984e(d9.doubleValue());
    }

    @Override // com.squareup.wire.AbstractC5259q
    public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Double d9) {
        m13982c(reverseProtoWriter, d9.doubleValue());
    }
}
