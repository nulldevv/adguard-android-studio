package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.PrimitiveCompanionObjects3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.f */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lcom/squareup/wire/f;", "Lcom/squareup/wire/q;", "", "<init>", "()V", "Lcom/squareup/wire/u;", "writer", "value", "Le7/E;", "b", "(Lcom/squareup/wire/u;F)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;F)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Float;", "", DateTokenConverter.CONVERTER_KEY, "(F)I", "e", "(F)Ljava/lang/Float;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C7860f extends AbstractC7871q<Float> {
    public C7860f() {
        super(FieldEncoding.FIXED32, (KClass<?>) Reflection.m34216b(Float.TYPE), (String) null, Syntax.PROTO_2, Float.valueOf(0.0f));
    }

    @Override // com.squareup.wire.AbstractC7871q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float decode(ProtoReader reader) {
        Intrinsics3.m34267g(reader, "reader");
        PrimitiveCompanionObjects3 primitiveCompanionObjects3 = PrimitiveCompanionObjects3.f36733a;
        return Float.valueOf(Float.intBitsToFloat(reader.m26273m()));
    }

    /* JADX INFO: renamed from: b */
    public void m26070b(ProtoWriter writer, float value) {
        Intrinsics3.m34267g(writer, "writer");
        writer.m26282b(Float.floatToIntBits(value));
    }

    /* JADX INFO: renamed from: c */
    public void m26071c(ReverseProtoWriter writer, float value) {
        Intrinsics3.m34267g(writer, "writer");
        writer.m26313h(Float.floatToIntBits(value));
    }

    /* JADX INFO: renamed from: d */
    public int m26072d(float value) {
        return 4;
    }

    /* JADX INFO: renamed from: e */
    public Float m26073e(float value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.squareup.wire.AbstractC7871q
    public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Float f10) {
        m26070b(protoWriter, f10.floatValue());
    }

    @Override // com.squareup.wire.AbstractC7871q
    public /* bridge */ /* synthetic */ int encodedSize(Float f10) {
        return m26072d(f10.floatValue());
    }

    @Override // com.squareup.wire.AbstractC7871q
    public /* bridge */ /* synthetic */ Float redact(Float f10) {
        return m26073e(f10.floatValue());
    }

    @Override // com.squareup.wire.AbstractC7871q
    public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Float f10) {
        m26071c(reverseProtoWriter, f10.floatValue());
    }
}
