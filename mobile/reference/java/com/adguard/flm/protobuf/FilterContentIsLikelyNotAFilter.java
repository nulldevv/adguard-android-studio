package com.adguard.flm.protobuf;

import com.squareup.wire.AbstractC7871q;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message2;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import p259Z8.ByteString;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: FilterContentIsLikelyNotAFilter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;", "Lcom/squareup/wire/m;", "", "LZ8/e;", "unknownFields", "<init>", "(LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(LZ8/e;)Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterContentIsLikelyNotAFilter extends Message2 {
    public static final AbstractC7871q<FilterContentIsLikelyNotAFilter> ADAPTER;
    private static final long serialVersionUID = 0;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(FilterContentIsLikelyNotAFilter.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<FilterContentIsLikelyNotAFilter>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.FilterContentIsLikelyNotAFilter$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public FilterContentIsLikelyNotAFilter decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new FilterContentIsLikelyNotAFilter(reader.m26266f(jM26265e));
                    }
                    reader.m26276p(iM26270j);
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(FilterContentIsLikelyNotAFilter value) {
                Intrinsics3.m34267g(value, "value");
                return value.unknownFields().m14179u();
            }

            @Override // com.squareup.wire.AbstractC7871q
            public FilterContentIsLikelyNotAFilter redact(FilterContentIsLikelyNotAFilter value) {
                Intrinsics3.m34267g(value, "value");
                return value.copy(ByteString.f12757l);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, FilterContentIsLikelyNotAFilter value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, FilterContentIsLikelyNotAFilter value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilterContentIsLikelyNotAFilter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FilterContentIsLikelyNotAFilter copy$default(FilterContentIsLikelyNotAFilter filterContentIsLikelyNotAFilter, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            byteString = filterContentIsLikelyNotAFilter.unknownFields();
        }
        return filterContentIsLikelyNotAFilter.copy(byteString);
    }

    public final FilterContentIsLikelyNotAFilter copy(ByteString unknownFields) {
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new FilterContentIsLikelyNotAFilter(unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        return (other instanceof FilterContentIsLikelyNotAFilter) && Intrinsics3.m34262b(unknownFields(), ((FilterContentIsLikelyNotAFilter) other).unknownFields());
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40951newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        return "FilterContentIsLikelyNotAFilter{}";
    }

    public /* synthetic */ FilterContentIsLikelyNotAFilter(ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40951newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterContentIsLikelyNotAFilter(ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(unknownFields, "unknownFields");
    }
}
