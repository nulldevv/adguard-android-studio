package com.adguard.flm.protobuf;

import com.squareup.wire.AbstractC5259q;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message2;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import p328h8.ByteString2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: FilterContentIsLikelyNotAFilter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;", "Lcom/squareup/wire/m;", "", "Lh8/e;", "unknownFields", "<init>", "(Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Lh8/e;)Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilterContentIsLikelyNotAFilter extends Message2 {
    public static final AbstractC5259q<FilterContentIsLikelyNotAFilter> ADAPTER;
    private static final long serialVersionUID = 0;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(FilterContentIsLikelyNotAFilter.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<FilterContentIsLikelyNotAFilter>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.FilterContentIsLikelyNotAFilter$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public FilterContentIsLikelyNotAFilter decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new FilterContentIsLikelyNotAFilter(reader.m14191f(jM14190e));
                    }
                    reader.m14201p(iM14195j);
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(FilterContentIsLikelyNotAFilter value) {
                Intrinsics.m19859f(value, "value");
                return value.unknownFields().m15459u();
            }

            @Override // com.squareup.wire.AbstractC5259q
            public FilterContentIsLikelyNotAFilter redact(FilterContentIsLikelyNotAFilter value) {
                Intrinsics.m19859f(value, "value");
                return value.copy(ByteString2.f13770l);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, FilterContentIsLikelyNotAFilter value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, FilterContentIsLikelyNotAFilter value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilterContentIsLikelyNotAFilter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FilterContentIsLikelyNotAFilter copy$default(FilterContentIsLikelyNotAFilter filterContentIsLikelyNotAFilter, ByteString2 byteString2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            byteString2 = filterContentIsLikelyNotAFilter.unknownFields();
        }
        return filterContentIsLikelyNotAFilter.copy(byteString2);
    }

    public final FilterContentIsLikelyNotAFilter copy(ByteString2 unknownFields) {
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new FilterContentIsLikelyNotAFilter(unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        return (other instanceof FilterContentIsLikelyNotAFilter) && Intrinsics.m19854a(unknownFields(), ((FilterContentIsLikelyNotAFilter) other).unknownFields());
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26476newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        return "FilterContentIsLikelyNotAFilter{}";
    }

    public /* synthetic */ FilterContentIsLikelyNotAFilter(ByteString2 byteString2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26476newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterContentIsLikelyNotAFilter(ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(unknownFields, "unknownFields");
    }
}
