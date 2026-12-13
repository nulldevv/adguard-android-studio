package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.PrimitiveCompanionObjects2;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.b */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lcom/squareup/wire/b;", "Lcom/squareup/wire/q;", "", "<init>", "()V", "value", "", DateTokenConverter.CONVERTER_KEY, "(D)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;D)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;D)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Double;", "e", "(D)Ljava/lang/Double;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C7856b extends AbstractC7871q<Double> {
    public C7856b() {
        super(FieldEncoding.FIXED64, (KClass<?>) Reflection.m34216b(Double.TYPE), (String) null, Syntax.PROTO_2, Double.valueOf(0.0d));
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double decode(ProtoReader reader) {
        Intrinsics3.m34267g(reader, "reader");
        PrimitiveCompanionObjects2 primitiveCompanionObjects2 = PrimitiveCompanionObjects2.f36732a;
        return Double.valueOf(Double.longBitsToDouble(reader.m26274n()));
    }

    /* JADX INFO: renamed from: b */
    public void m26056b(ProtoWriter writer, double value) {
        Intrinsics3.m34267g(writer, "writer");
        writer.m26283c(Double.doubleToLongBits(value));
    }

    /* JADX INFO: renamed from: c */
    public void m26057c(ReverseProtoWriter writer, double value) {
        Intrinsics3.m34267g(writer, "writer");
        writer.m26314i(Double.doubleToLongBits(value));
    }

    /* JADX INFO: renamed from: d */
    public int m26058d(double value) {
        return 8;
    }

    /* JADX INFO: renamed from: e */
    public Double m26059e(double value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.squareup.wire.AbstractC7871q
    public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Double d10) {
        m26056b(protoWriter, d10.doubleValue());
    }

    @Override // com.squareup.wire.AbstractC7871q
    public /* bridge */ /* synthetic */ int encodedSize(Double d10) {
        return m26058d(d10.doubleValue());
    }

    @Override // com.squareup.wire.AbstractC7871q
    public /* bridge */ /* synthetic */ Double redact(Double d10) {
        return m26059e(d10.doubleValue());
    }

    @Override // com.squareup.wire.AbstractC7871q
    public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Double d10) {
        m26057c(reverseProtoWriter, d10.doubleValue());
    }
}
