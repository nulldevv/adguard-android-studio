package com.adguard.flm.protobuf;

import com.squareup.wire.AbstractC7871q;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message2;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import p259Z8.ByteString;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: FetchFilterListMetadataWithBodyResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m34209d2 = {"Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;", "Lcom/squareup/wire/m;", "", "Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;", "metadata", "Lcom/adguard/flm/protobuf/AGOuterError;", "error", "LZ8/e;", "unknownFields", "<init>", "(Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;LZ8/e;)Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;", "Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;", "getMetadata", "()Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;", "Lcom/adguard/flm/protobuf/AGOuterError;", "getError", "()Lcom/adguard/flm/protobuf/AGOuterError;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FetchFilterListMetadataWithBodyResponse extends Message2 {
    public static final AbstractC7871q<FetchFilterListMetadataWithBodyResponse> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER", schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    @WireField(adapter = "com.adguard.flm.protobuf.FilterListMetadataWithBody#ADAPTER", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final FilterListMetadataWithBody metadata;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(FetchFilterListMetadataWithBodyResponse.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<FetchFilterListMetadataWithBodyResponse>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.FetchFilterListMetadataWithBodyResponse$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public FetchFilterListMetadataWithBodyResponse decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                FilterListMetadataWithBody filterListMetadataWithBodyDecode = null;
                AGOuterError aGOuterErrorDecode = null;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new FetchFilterListMetadataWithBodyResponse(filterListMetadataWithBodyDecode, aGOuterErrorDecode, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        filterListMetadataWithBodyDecode = FilterListMetadataWithBody.ADAPTER.decode(reader);
                    } else if (iM26270j != 2) {
                        reader.m26276p(iM26270j);
                    } else {
                        aGOuterErrorDecode = AGOuterError.ADAPTER.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(FetchFilterListMetadataWithBodyResponse value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getMetadata() != null) {
                    iM14179u += FilterListMetadataWithBody.ADAPTER.encodedSizeWithTag(1, value.getMetadata());
                }
                return iM14179u + AGOuterError.ADAPTER.encodedSizeWithTag(2, value.getError());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public FetchFilterListMetadataWithBodyResponse redact(FetchFilterListMetadataWithBodyResponse value) {
                Intrinsics3.m34267g(value, "value");
                FilterListMetadataWithBody metadata = value.getMetadata();
                FilterListMetadataWithBody filterListMetadataWithBodyRedact = metadata != null ? FilterListMetadataWithBody.ADAPTER.redact(metadata) : null;
                AGOuterError error = value.getError();
                return value.copy(filterListMetadataWithBodyRedact, error != null ? AGOuterError.ADAPTER.redact(error) : null, ByteString.f12757l);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, FetchFilterListMetadataWithBodyResponse value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getMetadata() != null) {
                    FilterListMetadataWithBody.ADAPTER.encodeWithTag(writer, 1, value.getMetadata());
                }
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, FetchFilterListMetadataWithBodyResponse value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                if (value.getMetadata() != null) {
                    FilterListMetadataWithBody.ADAPTER.encodeWithTag(writer, 1, value.getMetadata());
                }
            }
        };
    }

    public FetchFilterListMetadataWithBodyResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ FetchFilterListMetadataWithBodyResponse copy$default(FetchFilterListMetadataWithBodyResponse fetchFilterListMetadataWithBodyResponse, FilterListMetadataWithBody filterListMetadataWithBody, AGOuterError aGOuterError, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            filterListMetadataWithBody = fetchFilterListMetadataWithBodyResponse.metadata;
        }
        if ((i10 & 2) != 0) {
            aGOuterError = fetchFilterListMetadataWithBodyResponse.error;
        }
        if ((i10 & 4) != 0) {
            byteString = fetchFilterListMetadataWithBodyResponse.unknownFields();
        }
        return fetchFilterListMetadataWithBodyResponse.copy(filterListMetadataWithBody, aGOuterError, byteString);
    }

    public final FetchFilterListMetadataWithBodyResponse copy(FilterListMetadataWithBody metadata, AGOuterError error, ByteString unknownFields) {
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new FetchFilterListMetadataWithBodyResponse(metadata, error, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof FetchFilterListMetadataWithBodyResponse)) {
            return false;
        }
        FetchFilterListMetadataWithBodyResponse fetchFilterListMetadataWithBodyResponse = (FetchFilterListMetadataWithBodyResponse) other;
        return Intrinsics3.m34262b(unknownFields(), fetchFilterListMetadataWithBodyResponse.unknownFields()) && Intrinsics3.m34262b(this.metadata, fetchFilterListMetadataWithBodyResponse.metadata) && Intrinsics3.m34262b(this.error, fetchFilterListMetadataWithBodyResponse.error);
    }

    public final AGOuterError getError() {
        return this.error;
    }

    public final FilterListMetadataWithBody getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        FilterListMetadataWithBody filterListMetadataWithBody = this.metadata;
        int iHashCode2 = (iHashCode + (filterListMetadataWithBody != null ? filterListMetadataWithBody.hashCode() : 0)) * 37;
        AGOuterError aGOuterError = this.error;
        int iHashCode3 = iHashCode2 + (aGOuterError != null ? aGOuterError.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40949newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        FilterListMetadataWithBody filterListMetadataWithBody = this.metadata;
        if (filterListMetadataWithBody != null) {
            arrayList.add("metadata=" + filterListMetadataWithBody);
        }
        AGOuterError aGOuterError = this.error;
        if (aGOuterError != null) {
            arrayList.add("error=" + aGOuterError);
        }
        return _Collections.m28223u0(arrayList, ", ", "FetchFilterListMetadataWithBodyResponse{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ FetchFilterListMetadataWithBodyResponse(FilterListMetadataWithBody filterListMetadataWithBody, AGOuterError aGOuterError, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : filterListMetadataWithBody, (i10 & 2) != 0 ? null : aGOuterError, (i10 & 4) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40949newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchFilterListMetadataWithBodyResponse(FilterListMetadataWithBody filterListMetadataWithBody, AGOuterError aGOuterError, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.metadata = filterListMetadataWithBody;
        this.error = aGOuterError;
    }
}
