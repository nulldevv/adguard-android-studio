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

/* JADX INFO: compiled from: GetStoredFilterMetadataByIdRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/flm/protobuf/GetStoredFilterMetadataByIdRequest;", "Lcom/squareup/wire/m;", "", "", "id", "LZ8/e;", "unknownFields", "<init>", "(ILZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(ILZ8/e;)Lcom/adguard/flm/protobuf/GetStoredFilterMetadataByIdRequest;", "I", "getId", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class GetStoredFilterMetadataByIdRequest extends Message2 {
    public static final AbstractC7871q<GetStoredFilterMetadataByIdRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int id;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(GetStoredFilterMetadataByIdRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<GetStoredFilterMetadataByIdRequest>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.GetStoredFilterMetadataByIdRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public GetStoredFilterMetadataByIdRequest decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                int iIntValue = 0;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new GetStoredFilterMetadataByIdRequest(iIntValue, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                    } else {
                        reader.m26276p(iM26270j);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(GetStoredFilterMetadataByIdRequest value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                return value.getId() != 0 ? iM14179u + AbstractC7871q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getId())) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public GetStoredFilterMetadataByIdRequest redact(GetStoredFilterMetadataByIdRequest value) {
                Intrinsics3.m34267g(value, "value");
                return GetStoredFilterMetadataByIdRequest.copy$default(value, 0, ByteString.f12757l, 1, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, GetStoredFilterMetadataByIdRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getId() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getId()));
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, GetStoredFilterMetadataByIdRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (value.getId() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getId()));
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GetStoredFilterMetadataByIdRequest() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GetStoredFilterMetadataByIdRequest copy$default(GetStoredFilterMetadataByIdRequest getStoredFilterMetadataByIdRequest, int i10, ByteString byteString, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = getStoredFilterMetadataByIdRequest.id;
        }
        if ((i11 & 2) != 0) {
            byteString = getStoredFilterMetadataByIdRequest.unknownFields();
        }
        return getStoredFilterMetadataByIdRequest.copy(i10, byteString);
    }

    public final GetStoredFilterMetadataByIdRequest copy(int id, ByteString unknownFields) {
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new GetStoredFilterMetadataByIdRequest(id, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof GetStoredFilterMetadataByIdRequest)) {
            return false;
        }
        GetStoredFilterMetadataByIdRequest getStoredFilterMetadataByIdRequest = (GetStoredFilterMetadataByIdRequest) other;
        return Intrinsics3.m34262b(unknownFields(), getStoredFilterMetadataByIdRequest.unknownFields()) && this.id == getStoredFilterMetadataByIdRequest.id;
    }

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (unknownFields().hashCode() * 37) + Integer.hashCode(this.id);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40980newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("id=" + this.id);
        return _Collections.m28223u0(arrayList, ", ", "GetStoredFilterMetadataByIdRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ GetStoredFilterMetadataByIdRequest(int i10, ByteString byteString, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40980newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetStoredFilterMetadataByIdRequest(int i10, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.id = i10;
    }
}
