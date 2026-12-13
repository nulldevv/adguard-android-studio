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

/* JADX INFO: compiled from: SaveDisabledRulesRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m19802d2 = {"Lcom/adguard/flm/protobuf/SaveDisabledRulesRequest;", "Lcom/squareup/wire/m;", "", "", "filter_id", "", "", "disabled_rules", "Lh8/e;", "unknownFields", "<init>", "(ILjava/util/List;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/util/List;Lh8/e;)Lcom/adguard/flm/protobuf/SaveDisabledRulesRequest;", "I", "getFilter_id", "Ljava/util/List;", "getDisabled_rules", "()Ljava/util/List;", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SaveDisabledRulesRequest extends Message2 {
    public static final AbstractC5259q<SaveDisabledRulesRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "disabledRules", label = WireField.a.REPEATED, schemaIndex = 1, tag = 2)
    private final List<String> disabled_rules;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(SaveDisabledRulesRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<SaveDisabledRulesRequest>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.SaveDisabledRulesRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public SaveDisabledRulesRequest decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                ArrayList arrayList = new ArrayList();
                long jM14190e = reader.m14190e();
                int iIntValue = 0;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new SaveDisabledRulesRequest(iIntValue, arrayList, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        iIntValue = AbstractC5259q.INT32.decode(reader).intValue();
                    } else if (iM14195j != 2) {
                        reader.m14201p(iM14195j);
                    } else {
                        arrayList.add(AbstractC5259q.STRING.decode(reader));
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(SaveDisabledRulesRequest value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (value.getFilter_id() != 0) {
                    iM15459u += AbstractC5259q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                return iM15459u + AbstractC5259q.STRING.asRepeated().encodedSizeWithTag(2, value.getDisabled_rules());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public SaveDisabledRulesRequest redact(SaveDisabledRulesRequest value) {
                Intrinsics.m19859f(value, "value");
                return SaveDisabledRulesRequest.copy$default(value, 0, null, ByteString2.f13770l, 3, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, SaveDisabledRulesRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                AbstractC5259q.STRING.asRepeated().encodeWithTag(writer, 2, value.getDisabled_rules());
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, SaveDisabledRulesRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                AbstractC5259q.STRING.asRepeated().encodeWithTag(writer, 2, value.getDisabled_rules());
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public SaveDisabledRulesRequest() {
        this(0, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SaveDisabledRulesRequest copy$default(SaveDisabledRulesRequest saveDisabledRulesRequest, int i9, List list, ByteString2 byteString2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i9 = saveDisabledRulesRequest.filter_id;
        }
        if ((i10 & 2) != 0) {
            list = saveDisabledRulesRequest.disabled_rules;
        }
        if ((i10 & 4) != 0) {
            byteString2 = saveDisabledRulesRequest.unknownFields();
        }
        return saveDisabledRulesRequest.copy(i9, list, byteString2);
    }

    public final SaveDisabledRulesRequest copy(int filter_id, List<String> disabled_rules, ByteString2 unknownFields) {
        Intrinsics.m19859f(disabled_rules, "disabled_rules");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new SaveDisabledRulesRequest(filter_id, disabled_rules, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof SaveDisabledRulesRequest)) {
            return false;
        }
        SaveDisabledRulesRequest saveDisabledRulesRequest = (SaveDisabledRulesRequest) other;
        return Intrinsics.m19854a(unknownFields(), saveDisabledRulesRequest.unknownFields()) && this.filter_id == saveDisabledRulesRequest.filter_id && Intrinsics.m19854a(this.disabled_rules, saveDisabledRulesRequest.disabled_rules);
    }

    public final List<String> getDisabled_rules() {
        return this.disabled_rules;
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (((unknownFields().hashCode() * 37) + Integer.hashCode(this.filter_id)) * 37) + this.disabled_rules.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26529newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        if (!this.disabled_rules.isEmpty()) {
            arrayList.add("disabled_rules=" + C0971d.m4156g(this.disabled_rules));
        }
        return _Collections.m21932v0(arrayList, ", ", "SaveDisabledRulesRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ SaveDisabledRulesRequest(int i9, List list, ByteString2 byteString2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i9, (i10 & 2) != 0 ? Collections5.m22325m() : list, (i10 & 4) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26529newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveDisabledRulesRequest(int i9, List<String> disabled_rules, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(disabled_rules, "disabled_rules");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.filter_id = i9;
        this.disabled_rules = C0971d.m4154e("disabled_rules", disabled_rules);
    }
}
