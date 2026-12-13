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

/* JADX INFO: compiled from: PullMetadataResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m34209d2 = {"Lcom/adguard/flm/protobuf/PullMetadataResponse;", "Lcom/squareup/wire/m;", "", "Lcom/adguard/flm/protobuf/PullMetadataResult;", "result", "Lcom/adguard/flm/protobuf/AGOuterError;", "error", "LZ8/e;", "unknownFields", "<init>", "(Lcom/adguard/flm/protobuf/PullMetadataResult;Lcom/adguard/flm/protobuf/AGOuterError;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Lcom/adguard/flm/protobuf/PullMetadataResult;Lcom/adguard/flm/protobuf/AGOuterError;LZ8/e;)Lcom/adguard/flm/protobuf/PullMetadataResponse;", "Lcom/adguard/flm/protobuf/PullMetadataResult;", "getResult", "()Lcom/adguard/flm/protobuf/PullMetadataResult;", "Lcom/adguard/flm/protobuf/AGOuterError;", "getError", "()Lcom/adguard/flm/protobuf/AGOuterError;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PullMetadataResponse extends Message2 {
    public static final AbstractC7871q<PullMetadataResponse> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER", schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    @WireField(adapter = "com.adguard.flm.protobuf.PullMetadataResult#ADAPTER", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final PullMetadataResult result;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(PullMetadataResponse.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<PullMetadataResponse>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.PullMetadataResponse$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public PullMetadataResponse decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                PullMetadataResult pullMetadataResultDecode = null;
                AGOuterError aGOuterErrorDecode = null;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new PullMetadataResponse(pullMetadataResultDecode, aGOuterErrorDecode, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        pullMetadataResultDecode = PullMetadataResult.ADAPTER.decode(reader);
                    } else if (iM26270j != 2) {
                        reader.m26276p(iM26270j);
                    } else {
                        aGOuterErrorDecode = AGOuterError.ADAPTER.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(PullMetadataResponse value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getResult() != null) {
                    iM14179u += PullMetadataResult.ADAPTER.encodedSizeWithTag(1, value.getResult());
                }
                return iM14179u + AGOuterError.ADAPTER.encodedSizeWithTag(2, value.getError());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public PullMetadataResponse redact(PullMetadataResponse value) {
                Intrinsics3.m34267g(value, "value");
                PullMetadataResult result = value.getResult();
                PullMetadataResult pullMetadataResultRedact = result != null ? PullMetadataResult.ADAPTER.redact(result) : null;
                AGOuterError error = value.getError();
                return value.copy(pullMetadataResultRedact, error != null ? AGOuterError.ADAPTER.redact(error) : null, ByteString.f12757l);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, PullMetadataResponse value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getResult() != null) {
                    PullMetadataResult.ADAPTER.encodeWithTag(writer, 1, value.getResult());
                }
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, PullMetadataResponse value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                if (value.getResult() != null) {
                    PullMetadataResult.ADAPTER.encodeWithTag(writer, 1, value.getResult());
                }
            }
        };
    }

    public PullMetadataResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ PullMetadataResponse copy$default(PullMetadataResponse pullMetadataResponse, PullMetadataResult pullMetadataResult, AGOuterError aGOuterError, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            pullMetadataResult = pullMetadataResponse.result;
        }
        if ((i10 & 2) != 0) {
            aGOuterError = pullMetadataResponse.error;
        }
        if ((i10 & 4) != 0) {
            byteString = pullMetadataResponse.unknownFields();
        }
        return pullMetadataResponse.copy(pullMetadataResult, aGOuterError, byteString);
    }

    public final PullMetadataResponse copy(PullMetadataResult result, AGOuterError error, ByteString unknownFields) {
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new PullMetadataResponse(result, error, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof PullMetadataResponse)) {
            return false;
        }
        PullMetadataResponse pullMetadataResponse = (PullMetadataResponse) other;
        return Intrinsics3.m34262b(unknownFields(), pullMetadataResponse.unknownFields()) && Intrinsics3.m34262b(this.result, pullMetadataResponse.result) && Intrinsics3.m34262b(this.error, pullMetadataResponse.error);
    }

    public final AGOuterError getError() {
        return this.error;
    }

    public final PullMetadataResult getResult() {
        return this.result;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        PullMetadataResult pullMetadataResult = this.result;
        int iHashCode2 = (iHashCode + (pullMetadataResult != null ? pullMetadataResult.hashCode() : 0)) * 37;
        AGOuterError aGOuterError = this.error;
        int iHashCode3 = iHashCode2 + (aGOuterError != null ? aGOuterError.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m41000newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        PullMetadataResult pullMetadataResult = this.result;
        if (pullMetadataResult != null) {
            arrayList.add("result=" + pullMetadataResult);
        }
        AGOuterError aGOuterError = this.error;
        if (aGOuterError != null) {
            arrayList.add("error=" + aGOuterError);
        }
        return _Collections.m28223u0(arrayList, ", ", "PullMetadataResponse{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ PullMetadataResponse(PullMetadataResult pullMetadataResult, AGOuterError aGOuterError, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : pullMetadataResult, (i10 & 2) != 0 ? null : aGOuterError, (i10 & 4) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m41000newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullMetadataResponse(PullMetadataResult pullMetadataResult, AGOuterError aGOuterError, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.result = pullMetadataResult;
        this.error = aGOuterError;
    }
}
