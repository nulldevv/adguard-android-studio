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

/* JADX INFO: compiled from: GetDisabledRulesResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m19802d2 = {"Lcom/adguard/flm/protobuf/GetDisabledRulesResponse;", "Lcom/squareup/wire/m;", "", "", "Lcom/adguard/flm/protobuf/DisabledRulesRaw;", "rules_raw", "Lcom/adguard/flm/protobuf/AGOuterError;", "error", "Lh8/e;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)Lcom/adguard/flm/protobuf/GetDisabledRulesResponse;", "Lcom/adguard/flm/protobuf/AGOuterError;", "getError", "()Lcom/adguard/flm/protobuf/AGOuterError;", "Ljava/util/List;", "getRules_raw", "()Ljava/util/List;", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class GetDisabledRulesResponse extends Message2 {
    public static final AbstractC5259q<GetDisabledRulesResponse> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER", schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    @WireField(adapter = "com.adguard.flm.protobuf.DisabledRulesRaw#ADAPTER", jsonName = "rulesRaw", label = WireField.a.REPEATED, schemaIndex = 0, tag = 1)
    private final List<DisabledRulesRaw> rules_raw;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(GetDisabledRulesResponse.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<GetDisabledRulesResponse>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.GetDisabledRulesResponse$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public GetDisabledRulesResponse decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                ArrayList arrayList = new ArrayList();
                long jM14190e = reader.m14190e();
                AGOuterError aGOuterErrorDecode = null;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new GetDisabledRulesResponse(arrayList, aGOuterErrorDecode, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        arrayList.add(DisabledRulesRaw.ADAPTER.decode(reader));
                    } else if (iM14195j != 2) {
                        reader.m14201p(iM14195j);
                    } else {
                        aGOuterErrorDecode = AGOuterError.ADAPTER.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(GetDisabledRulesResponse value) {
                Intrinsics.m19859f(value, "value");
                return value.unknownFields().m15459u() + DisabledRulesRaw.ADAPTER.asRepeated().encodedSizeWithTag(1, value.getRules_raw()) + AGOuterError.ADAPTER.encodedSizeWithTag(2, value.getError());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public GetDisabledRulesResponse redact(GetDisabledRulesResponse value) {
                Intrinsics.m19859f(value, "value");
                List<DisabledRulesRaw> listM4150a = C0971d.m4150a(value.getRules_raw(), DisabledRulesRaw.ADAPTER);
                AGOuterError error = value.getError();
                return value.copy(listM4150a, error != null ? AGOuterError.ADAPTER.redact(error) : null, ByteString2.f13770l);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, GetDisabledRulesResponse value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                DisabledRulesRaw.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.getRules_raw());
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, GetDisabledRulesResponse value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.getError());
                DisabledRulesRaw.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.getRules_raw());
            }
        };
    }

    public GetDisabledRulesResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetDisabledRulesResponse copy$default(GetDisabledRulesResponse getDisabledRulesResponse, List list, AGOuterError aGOuterError, ByteString2 byteString2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            list = getDisabledRulesResponse.rules_raw;
        }
        if ((i9 & 2) != 0) {
            aGOuterError = getDisabledRulesResponse.error;
        }
        if ((i9 & 4) != 0) {
            byteString2 = getDisabledRulesResponse.unknownFields();
        }
        return getDisabledRulesResponse.copy(list, aGOuterError, byteString2);
    }

    public final GetDisabledRulesResponse copy(List<DisabledRulesRaw> rules_raw, AGOuterError error, ByteString2 unknownFields) {
        Intrinsics.m19859f(rules_raw, "rules_raw");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new GetDisabledRulesResponse(rules_raw, error, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof GetDisabledRulesResponse)) {
            return false;
        }
        GetDisabledRulesResponse getDisabledRulesResponse = (GetDisabledRulesResponse) other;
        return Intrinsics.m19854a(unknownFields(), getDisabledRulesResponse.unknownFields()) && Intrinsics.m19854a(this.rules_raw, getDisabledRulesResponse.rules_raw) && Intrinsics.m19854a(this.error, getDisabledRulesResponse.error);
    }

    public final AGOuterError getError() {
        return this.error;
    }

    public final List<DisabledRulesRaw> getRules_raw() {
        return this.rules_raw;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = ((unknownFields().hashCode() * 37) + this.rules_raw.hashCode()) * 37;
        AGOuterError aGOuterError = this.error;
        int iHashCode2 = iHashCode + (aGOuterError != null ? aGOuterError.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26498newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.rules_raw.isEmpty()) {
            arrayList.add("rules_raw=" + this.rules_raw);
        }
        AGOuterError aGOuterError = this.error;
        if (aGOuterError != null) {
            arrayList.add("error=" + aGOuterError);
        }
        return _Collections.m21932v0(arrayList, ", ", "GetDisabledRulesResponse{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ GetDisabledRulesResponse(List list, AGOuterError aGOuterError, ByteString2 byteString2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? Collections5.m22325m() : list, (i9 & 2) != 0 ? null : aGOuterError, (i9 & 4) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26498newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetDisabledRulesResponse(List<DisabledRulesRaw> rules_raw, AGOuterError aGOuterError, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(rules_raw, "rules_raw");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.error = aGOuterError;
        this.rules_raw = C0971d.m4154e("rules_raw", rules_raw);
    }
}
