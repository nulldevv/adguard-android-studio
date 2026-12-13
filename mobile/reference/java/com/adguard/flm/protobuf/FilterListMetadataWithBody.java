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
import p047E6.C0482d;
import p259Z8.ByteString;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: FilterListMetadataWithBody.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB'\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;", "Lcom/squareup/wire/m;", "", "Lcom/adguard/flm/protobuf/FilterListMetadata;", "metadata", "", "filter_body", "LZ8/e;", "unknownFields", "<init>", "(Lcom/adguard/flm/protobuf/FilterListMetadata;Ljava/lang/String;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Lcom/adguard/flm/protobuf/FilterListMetadata;Ljava/lang/String;LZ8/e;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;", "Lcom/adguard/flm/protobuf/FilterListMetadata;", "getMetadata", "()Lcom/adguard/flm/protobuf/FilterListMetadata;", "Ljava/lang/String;", "getFilter_body", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterListMetadataWithBody extends Message2 {
    public static final AbstractC7871q<FilterListMetadataWithBody> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "filterBody", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String filter_body;

    @WireField(adapter = "com.adguard.flm.protobuf.FilterListMetadata#ADAPTER", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final FilterListMetadata metadata;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(FilterListMetadataWithBody.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<FilterListMetadataWithBody>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.FilterListMetadataWithBody$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public FilterListMetadataWithBody decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                FilterListMetadata filterListMetadataDecode = null;
                String strDecode = "";
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new FilterListMetadataWithBody(filterListMetadataDecode, strDecode, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        filterListMetadataDecode = FilterListMetadata.ADAPTER.decode(reader);
                    } else if (iM26270j != 2) {
                        reader.m26276p(iM26270j);
                    } else {
                        strDecode = AbstractC7871q.STRING.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(FilterListMetadataWithBody value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getMetadata() != null) {
                    iM14179u += FilterListMetadata.ADAPTER.encodedSizeWithTag(1, value.getMetadata());
                }
                return !Intrinsics3.m34262b(value.getFilter_body(), "") ? iM14179u + AbstractC7871q.STRING.encodedSizeWithTag(2, value.getFilter_body()) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public FilterListMetadataWithBody redact(FilterListMetadataWithBody value) {
                Intrinsics3.m34267g(value, "value");
                FilterListMetadata metadata = value.getMetadata();
                return FilterListMetadataWithBody.copy$default(value, metadata != null ? FilterListMetadata.ADAPTER.redact(metadata) : null, null, ByteString.f12757l, 2, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, FilterListMetadataWithBody value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getMetadata() != null) {
                    FilterListMetadata.ADAPTER.encodeWithTag(writer, 1, value.getMetadata());
                }
                if (!Intrinsics3.m34262b(value.getFilter_body(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getFilter_body());
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, FilterListMetadataWithBody value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (!Intrinsics3.m34262b(value.getFilter_body(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getFilter_body());
                }
                if (value.getMetadata() != null) {
                    FilterListMetadata.ADAPTER.encodeWithTag(writer, 1, value.getMetadata());
                }
            }
        };
    }

    public FilterListMetadataWithBody() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ FilterListMetadataWithBody copy$default(FilterListMetadataWithBody filterListMetadataWithBody, FilterListMetadata filterListMetadata, String str, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            filterListMetadata = filterListMetadataWithBody.metadata;
        }
        if ((i10 & 2) != 0) {
            str = filterListMetadataWithBody.filter_body;
        }
        if ((i10 & 4) != 0) {
            byteString = filterListMetadataWithBody.unknownFields();
        }
        return filterListMetadataWithBody.copy(filterListMetadata, str, byteString);
    }

    public final FilterListMetadataWithBody copy(FilterListMetadata metadata, String filter_body, ByteString unknownFields) {
        Intrinsics3.m34267g(filter_body, "filter_body");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new FilterListMetadataWithBody(metadata, filter_body, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof FilterListMetadataWithBody)) {
            return false;
        }
        FilterListMetadataWithBody filterListMetadataWithBody = (FilterListMetadataWithBody) other;
        return Intrinsics3.m34262b(unknownFields(), filterListMetadataWithBody.unknownFields()) && Intrinsics3.m34262b(this.metadata, filterListMetadataWithBody.metadata) && Intrinsics3.m34262b(this.filter_body, filterListMetadataWithBody.filter_body);
    }

    public final String getFilter_body() {
        return this.filter_body;
    }

    public final FilterListMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        FilterListMetadata filterListMetadata = this.metadata;
        int iHashCode2 = ((iHashCode + (filterListMetadata != null ? filterListMetadata.hashCode() : 0)) * 37) + this.filter_body.hashCode();
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40955newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        FilterListMetadata filterListMetadata = this.metadata;
        if (filterListMetadata != null) {
            arrayList.add("metadata=" + filterListMetadata);
        }
        arrayList.add("filter_body=" + C0482d.m2954f(this.filter_body));
        return _Collections.m28223u0(arrayList, ", ", "FilterListMetadataWithBody{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ FilterListMetadataWithBody(FilterListMetadata filterListMetadata, String str, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : filterListMetadata, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40955newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterListMetadataWithBody(FilterListMetadata filterListMetadata, String filter_body, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(filter_body, "filter_body");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.metadata = filterListMetadata;
        this.filter_body = filter_body;
    }
}
