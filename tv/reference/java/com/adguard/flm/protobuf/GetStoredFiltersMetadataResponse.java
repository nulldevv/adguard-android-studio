package com.adguard.flm.protobuf;

import com.squareup.wire.AbstractC5259q;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message2;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import java.util.List;
import p114M5.C0971d;
import p328h8.ByteString2;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: GetStoredFiltersMetadataResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m19802d2 = {"Lcom/adguard/flm/protobuf/GetStoredFiltersMetadataResponse;", "Lcom/squareup/wire/m;", "", "", "Lcom/adguard/flm/protobuf/StoredFilterMetadata;", "filter_lists", "Lcom/adguard/flm/protobuf/AGOuterError;", "error", "Lh8/e;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)Lcom/adguard/flm/protobuf/GetStoredFiltersMetadataResponse;", "Lcom/adguard/flm/protobuf/AGOuterError;", "getError", "()Lcom/adguard/flm/protobuf/AGOuterError;", "Ljava/util/List;", "getFilter_lists", "()Ljava/util/List;", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class GetStoredFiltersMetadataResponse extends Message2 {
    public static final AbstractC5259q<GetStoredFiltersMetadataResponse> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER", schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    @WireField(adapter = "com.adguard.flm.protobuf.StoredFilterMetadata#ADAPTER", jsonName = "filterLists", label = WireField.a.REPEATED, schemaIndex = 0, tag = 1)
    private final List<StoredFilterMetadata> filter_lists;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(GetStoredFiltersMetadataResponse.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<GetStoredFiltersMetadataResponse>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.GetStoredFiltersMetadataResponse$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public GetStoredFiltersMetadataResponse decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                ArrayList arrayList = new ArrayList();
                long jM14190e = reader.m14190e();
                AGOuterError aGOuterErrorDecode = null;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new GetStoredFiltersMetadataResponse(arrayList, aGOuterErrorDecode, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        arrayList.add(StoredFilterMetadata.ADAPTER.decode(reader));
                    } else if (iM14195j != 2) {
                        reader.m14201p(iM14195j);
                    } else {
                        aGOuterErrorDecode = AGOuterError.ADAPTER.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(GetStoredFiltersMetadataResponse value) {
                Intrinsics.m19859f(value, "value");
                return value.unknownFields().m15459u() + StoredFilterMetadata.ADAPTER.asRepeated().encodedSizeWithTag(1, value.getFilter_lists()) + AGOuterError.ADAPTER.encodedSizeWithTag(2, value.getError());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public GetStoredFiltersMetadataResponse redact(GetStoredFiltersMetadataResponse value) {
                Intrinsics.m19859f(value, "value");
                List<StoredFilterMetadata> listM4150a = C0971d.m4150a(value.getFilter_lists(), StoredFilterMetadata.ADAPTER);
                AGOuterError error = value.getError();
                return value.copy(listM4150a, error != null ? AGOuterError.ADAPTER.redact(error) : null, ByteString2.f13770l);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, GetStoredFiltersMetadataResponse value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                StoredFilterMetadata.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.getFilter_lists());
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, GetStoredFiltersMetadataResponse value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                StoredFilterMetadata.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.getFilter_lists());
            }
        };
    }

    public GetStoredFiltersMetadataResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetStoredFiltersMetadataResponse copy$default(GetStoredFiltersMetadataResponse getStoredFiltersMetadataResponse, List list, AGOuterError aGOuterError, ByteString2 byteString2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            list = getStoredFiltersMetadataResponse.filter_lists;
        }
        if ((i9 & 2) != 0) {
            aGOuterError = getStoredFiltersMetadataResponse.error;
        }
        if ((i9 & 4) != 0) {
            byteString2 = getStoredFiltersMetadataResponse.unknownFields();
        }
        return getStoredFiltersMetadataResponse.copy(list, aGOuterError, byteString2);
    }

    public final GetStoredFiltersMetadataResponse copy(List<StoredFilterMetadata> filter_lists, AGOuterError error, ByteString2 unknownFields) {
        Intrinsics.m19859f(filter_lists, "filter_lists");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new GetStoredFiltersMetadataResponse(filter_lists, error, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof GetStoredFiltersMetadataResponse)) {
            return false;
        }
        GetStoredFiltersMetadataResponse getStoredFiltersMetadataResponse = (GetStoredFiltersMetadataResponse) other;
        return Intrinsics.m19854a(unknownFields(), getStoredFiltersMetadataResponse.unknownFields()) && Intrinsics.m19854a(this.filter_lists, getStoredFiltersMetadataResponse.filter_lists) && Intrinsics.m19854a(this.error, getStoredFiltersMetadataResponse.error);
    }

    public final AGOuterError getError() {
        return this.error;
    }

    public final List<StoredFilterMetadata> getFilter_lists() {
        return this.filter_lists;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = ((unknownFields().hashCode() * 37) + this.filter_lists.hashCode()) * 37;
        AGOuterError aGOuterError = this.error;
        int iHashCode2 = iHashCode + (aGOuterError != null ? aGOuterError.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26507newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.filter_lists.isEmpty()) {
            arrayList.add("filter_lists=" + this.filter_lists);
        }
        AGOuterError aGOuterError = this.error;
        if (aGOuterError != null) {
            arrayList.add("error=" + aGOuterError);
        }
        return _Collections.m21932v0(arrayList, ", ", "GetStoredFiltersMetadataResponse{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ GetStoredFiltersMetadataResponse(List list, AGOuterError aGOuterError, ByteString2 byteString2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? Collections5.m22325m() : list, (i9 & 2) != 0 ? null : aGOuterError, (i9 & 4) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26507newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetStoredFiltersMetadataResponse(List<StoredFilterMetadata> filter_lists, AGOuterError aGOuterError, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(filter_lists, "filter_lists");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.error = aGOuterError;
        this.filter_lists = C0971d.m4154e("filter_lists", filter_lists);
    }
}
