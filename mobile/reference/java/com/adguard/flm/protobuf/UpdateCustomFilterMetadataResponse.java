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

/* JADX INFO: compiled from: UpdateCustomFilterMetadataResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m34209d2 = {"Lcom/adguard/flm/protobuf/UpdateCustomFilterMetadataResponse;", "Lcom/squareup/wire/m;", "", "", "success", "Lcom/adguard/flm/protobuf/AGOuterError;", "error", "LZ8/e;", "unknownFields", "<init>", "(ZLcom/adguard/flm/protobuf/AGOuterError;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(ZLcom/adguard/flm/protobuf/AGOuterError;LZ8/e;)Lcom/adguard/flm/protobuf/UpdateCustomFilterMetadataResponse;", "Z", "getSuccess", "()Z", "Lcom/adguard/flm/protobuf/AGOuterError;", "getError", "()Lcom/adguard/flm/protobuf/AGOuterError;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpdateCustomFilterMetadataResponse extends Message2 {
    public static final AbstractC7871q<UpdateCustomFilterMetadataResponse> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER", schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean success;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(UpdateCustomFilterMetadataResponse.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<UpdateCustomFilterMetadataResponse>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.UpdateCustomFilterMetadataResponse$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public UpdateCustomFilterMetadataResponse decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                boolean zBooleanValue = false;
                AGOuterError aGOuterErrorDecode = null;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new UpdateCustomFilterMetadataResponse(zBooleanValue, aGOuterErrorDecode, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        zBooleanValue = AbstractC7871q.BOOL.decode(reader).booleanValue();
                    } else if (iM26270j != 2) {
                        reader.m26276p(iM26270j);
                    } else {
                        aGOuterErrorDecode = AGOuterError.ADAPTER.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(UpdateCustomFilterMetadataResponse value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getSuccess()) {
                    iM14179u += AbstractC7871q.BOOL.encodedSizeWithTag(1, Boolean.valueOf(value.getSuccess()));
                }
                return iM14179u + AGOuterError.ADAPTER.encodedSizeWithTag(2, value.getError());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public UpdateCustomFilterMetadataResponse redact(UpdateCustomFilterMetadataResponse value) {
                Intrinsics3.m34267g(value, "value");
                AGOuterError error = value.getError();
                return UpdateCustomFilterMetadataResponse.copy$default(value, false, error != null ? AGOuterError.ADAPTER.redact(error) : null, ByteString.f12757l, 1, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, UpdateCustomFilterMetadataResponse value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getSuccess()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 1, Boolean.valueOf(value.getSuccess()));
                }
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, UpdateCustomFilterMetadataResponse value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                if (value.getSuccess()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 1, Boolean.valueOf(value.getSuccess()));
                }
            }
        };
    }

    public UpdateCustomFilterMetadataResponse() {
        this(false, null, null, 7, null);
    }

    public static /* synthetic */ UpdateCustomFilterMetadataResponse copy$default(UpdateCustomFilterMetadataResponse updateCustomFilterMetadataResponse, boolean z9, AGOuterError aGOuterError, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = updateCustomFilterMetadataResponse.success;
        }
        if ((i10 & 2) != 0) {
            aGOuterError = updateCustomFilterMetadataResponse.error;
        }
        if ((i10 & 4) != 0) {
            byteString = updateCustomFilterMetadataResponse.unknownFields();
        }
        return updateCustomFilterMetadataResponse.copy(z9, aGOuterError, byteString);
    }

    public final UpdateCustomFilterMetadataResponse copy(boolean success, AGOuterError error, ByteString unknownFields) {
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new UpdateCustomFilterMetadataResponse(success, error, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof UpdateCustomFilterMetadataResponse)) {
            return false;
        }
        UpdateCustomFilterMetadataResponse updateCustomFilterMetadataResponse = (UpdateCustomFilterMetadataResponse) other;
        return Intrinsics3.m34262b(unknownFields(), updateCustomFilterMetadataResponse.unknownFields()) && this.success == updateCustomFilterMetadataResponse.success && Intrinsics3.m34262b(this.error, updateCustomFilterMetadataResponse.error);
    }

    public final AGOuterError getError() {
        return this.error;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((unknownFields().hashCode() * 37) + Boolean.hashCode(this.success)) * 37;
        AGOuterError aGOuterError = this.error;
        int iHashCode2 = iHashCode + (aGOuterError != null ? aGOuterError.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m41011newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("success=" + this.success);
        AGOuterError aGOuterError = this.error;
        if (aGOuterError != null) {
            arrayList.add("error=" + aGOuterError);
        }
        return _Collections.m28223u0(arrayList, ", ", "UpdateCustomFilterMetadataResponse{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ UpdateCustomFilterMetadataResponse(boolean z9, AGOuterError aGOuterError, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z9, (i10 & 2) != 0 ? null : aGOuterError, (i10 & 4) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m41011newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateCustomFilterMetadataResponse(boolean z9, AGOuterError aGOuterError, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.success = z9;
        this.error = aGOuterError;
    }
}
