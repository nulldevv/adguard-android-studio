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

/* JADX INFO: compiled from: EmptyResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lcom/adguard/flm/protobuf/EmptyResponse;", "Lcom/squareup/wire/m;", "", "Lcom/adguard/flm/protobuf/AGOuterError;", "error", "LZ8/e;", "unknownFields", "<init>", "(Lcom/adguard/flm/protobuf/AGOuterError;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Lcom/adguard/flm/protobuf/AGOuterError;LZ8/e;)Lcom/adguard/flm/protobuf/EmptyResponse;", "Lcom/adguard/flm/protobuf/AGOuterError;", "getError", "()Lcom/adguard/flm/protobuf/AGOuterError;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EmptyResponse extends Message2 {
    public static final AbstractC7871q<EmptyResponse> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER", schemaIndex = 0, tag = 1)
    private final AGOuterError error;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(EmptyResponse.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<EmptyResponse>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.EmptyResponse$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public EmptyResponse decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                AGOuterError aGOuterErrorDecode = null;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new EmptyResponse(aGOuterErrorDecode, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        aGOuterErrorDecode = AGOuterError.ADAPTER.decode(reader);
                    } else {
                        reader.m26276p(iM26270j);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(EmptyResponse value) {
                Intrinsics3.m34267g(value, "value");
                return value.unknownFields().m14179u() + AGOuterError.ADAPTER.encodedSizeWithTag(1, value.getError());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public EmptyResponse redact(EmptyResponse value) {
                Intrinsics3.m34267g(value, "value");
                AGOuterError error = value.getError();
                return value.copy(error != null ? AGOuterError.ADAPTER.redact(error) : null, ByteString.f12757l);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, EmptyResponse value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                AGOuterError.ADAPTER.encodeWithTag(writer, 1, value.getError());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, EmptyResponse value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                AGOuterError.ADAPTER.encodeWithTag(writer, 1, value.getError());
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EmptyResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ EmptyResponse copy$default(EmptyResponse emptyResponse, AGOuterError aGOuterError, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aGOuterError = emptyResponse.error;
        }
        if ((i10 & 2) != 0) {
            byteString = emptyResponse.unknownFields();
        }
        return emptyResponse.copy(aGOuterError, byteString);
    }

    public final EmptyResponse copy(AGOuterError error, ByteString unknownFields) {
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new EmptyResponse(error, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof EmptyResponse)) {
            return false;
        }
        EmptyResponse emptyResponse = (EmptyResponse) other;
        return Intrinsics3.m34262b(unknownFields(), emptyResponse.unknownFields()) && Intrinsics3.m34262b(this.error, emptyResponse.error);
    }

    public final AGOuterError getError() {
        return this.error;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        AGOuterError aGOuterError = this.error;
        int iHashCode2 = iHashCode + (aGOuterError != null ? aGOuterError.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40942newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        AGOuterError aGOuterError = this.error;
        if (aGOuterError != null) {
            arrayList.add("error=" + aGOuterError);
        }
        return _Collections.m28223u0(arrayList, ", ", "EmptyResponse{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ EmptyResponse(AGOuterError aGOuterError, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : aGOuterError, (i10 & 2) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40942newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyResponse(AGOuterError aGOuterError, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.error = aGOuterError;
    }
}
