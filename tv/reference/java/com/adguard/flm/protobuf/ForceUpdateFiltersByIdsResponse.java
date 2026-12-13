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
import p328h8.ByteString2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: ForceUpdateFiltersByIdsResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m19802d2 = {"Lcom/adguard/flm/protobuf/ForceUpdateFiltersByIdsResponse;", "Lcom/squareup/wire/m;", "", "Lcom/adguard/flm/protobuf/UpdateResult;", "result", "Lcom/adguard/flm/protobuf/AGOuterError;", "error", "Lh8/e;", "unknownFields", "<init>", "(Lcom/adguard/flm/protobuf/UpdateResult;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Lcom/adguard/flm/protobuf/UpdateResult;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)Lcom/adguard/flm/protobuf/ForceUpdateFiltersByIdsResponse;", "Lcom/adguard/flm/protobuf/UpdateResult;", "getResult", "()Lcom/adguard/flm/protobuf/UpdateResult;", "Lcom/adguard/flm/protobuf/AGOuterError;", "getError", "()Lcom/adguard/flm/protobuf/AGOuterError;", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ForceUpdateFiltersByIdsResponse extends Message2 {
    public static final AbstractC5259q<ForceUpdateFiltersByIdsResponse> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER", schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    @WireField(adapter = "com.adguard.flm.protobuf.UpdateResult#ADAPTER", schemaIndex = 0, tag = 1)
    private final UpdateResult result;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(ForceUpdateFiltersByIdsResponse.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<ForceUpdateFiltersByIdsResponse>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.ForceUpdateFiltersByIdsResponse$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public ForceUpdateFiltersByIdsResponse decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                UpdateResult updateResultDecode = null;
                AGOuterError aGOuterErrorDecode = null;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new ForceUpdateFiltersByIdsResponse(updateResultDecode, aGOuterErrorDecode, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        updateResultDecode = UpdateResult.ADAPTER.decode(reader);
                    } else if (iM14195j != 2) {
                        reader.m14201p(iM14195j);
                    } else {
                        aGOuterErrorDecode = AGOuterError.ADAPTER.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(ForceUpdateFiltersByIdsResponse value) {
                Intrinsics.m19859f(value, "value");
                return value.unknownFields().m15459u() + UpdateResult.ADAPTER.encodedSizeWithTag(1, value.getResult()) + AGOuterError.ADAPTER.encodedSizeWithTag(2, value.getError());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public ForceUpdateFiltersByIdsResponse redact(ForceUpdateFiltersByIdsResponse value) {
                Intrinsics.m19859f(value, "value");
                UpdateResult result = value.getResult();
                UpdateResult updateResultRedact = result != null ? UpdateResult.ADAPTER.redact(result) : null;
                AGOuterError error = value.getError();
                return value.copy(updateResultRedact, error != null ? AGOuterError.ADAPTER.redact(error) : null, ByteString2.f13770l);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, ForceUpdateFiltersByIdsResponse value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                UpdateResult.ADAPTER.encodeWithTag(writer, 1, value.getResult());
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, ForceUpdateFiltersByIdsResponse value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                UpdateResult.ADAPTER.encodeWithTag(writer, 1, value.getResult());
            }
        };
    }

    public ForceUpdateFiltersByIdsResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ForceUpdateFiltersByIdsResponse copy$default(ForceUpdateFiltersByIdsResponse forceUpdateFiltersByIdsResponse, UpdateResult updateResult, AGOuterError aGOuterError, ByteString2 byteString2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            updateResult = forceUpdateFiltersByIdsResponse.result;
        }
        if ((i9 & 2) != 0) {
            aGOuterError = forceUpdateFiltersByIdsResponse.error;
        }
        if ((i9 & 4) != 0) {
            byteString2 = forceUpdateFiltersByIdsResponse.unknownFields();
        }
        return forceUpdateFiltersByIdsResponse.copy(updateResult, aGOuterError, byteString2);
    }

    public final ForceUpdateFiltersByIdsResponse copy(UpdateResult result, AGOuterError error, ByteString2 unknownFields) {
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new ForceUpdateFiltersByIdsResponse(result, error, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ForceUpdateFiltersByIdsResponse)) {
            return false;
        }
        ForceUpdateFiltersByIdsResponse forceUpdateFiltersByIdsResponse = (ForceUpdateFiltersByIdsResponse) other;
        return Intrinsics.m19854a(unknownFields(), forceUpdateFiltersByIdsResponse.unknownFields()) && Intrinsics.m19854a(this.result, forceUpdateFiltersByIdsResponse.result) && Intrinsics.m19854a(this.error, forceUpdateFiltersByIdsResponse.error);
    }

    public final AGOuterError getError() {
        return this.error;
    }

    public final UpdateResult getResult() {
        return this.result;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        UpdateResult updateResult = this.result;
        int iHashCode2 = (iHashCode + (updateResult != null ? updateResult.hashCode() : 0)) * 37;
        AGOuterError aGOuterError = this.error;
        int iHashCode3 = iHashCode2 + (aGOuterError != null ? aGOuterError.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26487newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        UpdateResult updateResult = this.result;
        if (updateResult != null) {
            arrayList.add("result=" + updateResult);
        }
        AGOuterError aGOuterError = this.error;
        if (aGOuterError != null) {
            arrayList.add("error=" + aGOuterError);
        }
        return _Collections.m21932v0(arrayList, ", ", "ForceUpdateFiltersByIdsResponse{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ ForceUpdateFiltersByIdsResponse(UpdateResult updateResult, AGOuterError aGOuterError, ByteString2 byteString2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : updateResult, (i9 & 2) != 0 ? null : aGOuterError, (i9 & 4) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26487newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForceUpdateFiltersByIdsResponse(UpdateResult updateResult, AGOuterError aGOuterError, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.result = updateResult;
        this.error = aGOuterError;
    }
}
