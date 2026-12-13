package com.adguard.flm.protobuf;

import ch.qos.logback.core.joran.action.Action;
import com.squareup.wire.AbstractC5259q;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message2;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import p114M5.C0971d;
import p328h8.ByteString2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: GenerateRandomKeyResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m19802d2 = {"Lcom/adguard/flm/protobuf/GenerateRandomKeyResponse;", "Lcom/squareup/wire/m;", "", "", Action.KEY_ATTRIBUTE, "Lcom/adguard/flm/protobuf/AGOuterError;", "error", "Lh8/e;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)Lcom/adguard/flm/protobuf/GenerateRandomKeyResponse;", "Ljava/lang/String;", "getKey", "Lcom/adguard/flm/protobuf/AGOuterError;", "getError", "()Lcom/adguard/flm/protobuf/AGOuterError;", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class GenerateRandomKeyResponse extends Message2 {
    public static final AbstractC5259q<GenerateRandomKeyResponse> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER", schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final String key;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(GenerateRandomKeyResponse.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<GenerateRandomKeyResponse>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.GenerateRandomKeyResponse$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public GenerateRandomKeyResponse decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                String strDecode = "";
                AGOuterError aGOuterErrorDecode = null;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new GenerateRandomKeyResponse(strDecode, aGOuterErrorDecode, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        strDecode = AbstractC5259q.STRING.decode(reader);
                    } else if (iM14195j != 2) {
                        reader.m14201p(iM14195j);
                    } else {
                        aGOuterErrorDecode = AGOuterError.ADAPTER.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(GenerateRandomKeyResponse value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (!Intrinsics.m19854a(value.getKey(), "")) {
                    iM15459u += AbstractC5259q.STRING.encodedSizeWithTag(1, value.getKey());
                }
                return iM15459u + AGOuterError.ADAPTER.encodedSizeWithTag(2, value.getError());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public GenerateRandomKeyResponse redact(GenerateRandomKeyResponse value) {
                Intrinsics.m19859f(value, "value");
                AGOuterError error = value.getError();
                return GenerateRandomKeyResponse.copy$default(value, null, error != null ? AGOuterError.ADAPTER.redact(error) : null, ByteString2.f13770l, 1, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, GenerateRandomKeyResponse value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (!Intrinsics.m19854a(value.getKey(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 1, value.getKey());
                }
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, GenerateRandomKeyResponse value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                if (Intrinsics.m19854a(value.getKey(), "")) {
                    return;
                }
                AbstractC5259q.STRING.encodeWithTag(writer, 1, value.getKey());
            }
        };
    }

    public GenerateRandomKeyResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ GenerateRandomKeyResponse copy$default(GenerateRandomKeyResponse generateRandomKeyResponse, String str, AGOuterError aGOuterError, ByteString2 byteString2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = generateRandomKeyResponse.key;
        }
        if ((i9 & 2) != 0) {
            aGOuterError = generateRandomKeyResponse.error;
        }
        if ((i9 & 4) != 0) {
            byteString2 = generateRandomKeyResponse.unknownFields();
        }
        return generateRandomKeyResponse.copy(str, aGOuterError, byteString2);
    }

    public final GenerateRandomKeyResponse copy(String key, AGOuterError error, ByteString2 unknownFields) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new GenerateRandomKeyResponse(key, error, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof GenerateRandomKeyResponse)) {
            return false;
        }
        GenerateRandomKeyResponse generateRandomKeyResponse = (GenerateRandomKeyResponse) other;
        return Intrinsics.m19854a(unknownFields(), generateRandomKeyResponse.unknownFields()) && Intrinsics.m19854a(this.key, generateRandomKeyResponse.key) && Intrinsics.m19854a(this.error, generateRandomKeyResponse.error);
    }

    public final AGOuterError getError() {
        return this.error;
    }

    public final String getKey() {
        return this.key;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = ((unknownFields().hashCode() * 37) + this.key.hashCode()) * 37;
        AGOuterError aGOuterError = this.error;
        int iHashCode2 = iHashCode + (aGOuterError != null ? aGOuterError.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26489newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("key=" + C0971d.m4155f(this.key));
        AGOuterError aGOuterError = this.error;
        if (aGOuterError != null) {
            arrayList.add("error=" + aGOuterError);
        }
        return _Collections.m21932v0(arrayList, ", ", "GenerateRandomKeyResponse{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ GenerateRandomKeyResponse(String str, AGOuterError aGOuterError, ByteString2 byteString2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? null : aGOuterError, (i9 & 4) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26489newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateRandomKeyResponse(String key, AGOuterError aGOuterError, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.key = key;
        this.error = aGOuterError;
    }
}
