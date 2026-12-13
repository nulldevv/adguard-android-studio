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
import java.util.List;
import p047E6.C0482d;
import p259Z8.ByteString;
import p334f7.Collections4;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: SaveDisabledRulesRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/flm/protobuf/SaveDisabledRulesRequest;", "Lcom/squareup/wire/m;", "", "", "filter_id", "", "", "disabled_rules", "LZ8/e;", "unknownFields", "<init>", "(ILjava/util/List;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/util/List;LZ8/e;)Lcom/adguard/flm/protobuf/SaveDisabledRulesRequest;", "I", "getFilter_id", "Ljava/util/List;", "getDisabled_rules", "()Ljava/util/List;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SaveDisabledRulesRequest extends Message2 {
    public static final AbstractC7871q<SaveDisabledRulesRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "disabledRules", label = WireField.a.REPEATED, schemaIndex = 1, tag = 2)
    private final List<String> disabled_rules;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(SaveDisabledRulesRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<SaveDisabledRulesRequest>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.SaveDisabledRulesRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public SaveDisabledRulesRequest decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                ArrayList arrayList = new ArrayList();
                long jM26265e = reader.m26265e();
                int iIntValue = 0;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new SaveDisabledRulesRequest(iIntValue, arrayList, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                    } else if (iM26270j != 2) {
                        reader.m26276p(iM26270j);
                    } else {
                        arrayList.add(AbstractC7871q.STRING.decode(reader));
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(SaveDisabledRulesRequest value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getFilter_id() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                return iM14179u + AbstractC7871q.STRING.asRepeated().encodedSizeWithTag(2, value.getDisabled_rules());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public SaveDisabledRulesRequest redact(SaveDisabledRulesRequest value) {
                Intrinsics3.m34267g(value, "value");
                return SaveDisabledRulesRequest.copy$default(value, 0, null, ByteString.f12757l, 3, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, SaveDisabledRulesRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                AbstractC7871q.STRING.asRepeated().encodeWithTag(writer, 2, value.getDisabled_rules());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, SaveDisabledRulesRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                AbstractC7871q.STRING.asRepeated().encodeWithTag(writer, 2, value.getDisabled_rules());
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public SaveDisabledRulesRequest() {
        this(0, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SaveDisabledRulesRequest copy$default(SaveDisabledRulesRequest saveDisabledRulesRequest, int i10, List list, ByteString byteString, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = saveDisabledRulesRequest.filter_id;
        }
        if ((i11 & 2) != 0) {
            list = saveDisabledRulesRequest.disabled_rules;
        }
        if ((i11 & 4) != 0) {
            byteString = saveDisabledRulesRequest.unknownFields();
        }
        return saveDisabledRulesRequest.copy(i10, list, byteString);
    }

    public final SaveDisabledRulesRequest copy(int filter_id, List<String> disabled_rules, ByteString unknownFields) {
        Intrinsics3.m34267g(disabled_rules, "disabled_rules");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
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
        return Intrinsics3.m34262b(unknownFields(), saveDisabledRulesRequest.unknownFields()) && this.filter_id == saveDisabledRulesRequest.filter_id && Intrinsics3.m34262b(this.disabled_rules, saveDisabledRulesRequest.disabled_rules);
    }

    public final List<String> getDisabled_rules() {
        return this.disabled_rules;
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((unknownFields().hashCode() * 37) + Integer.hashCode(this.filter_id)) * 37) + this.disabled_rules.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m41004newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        if (!this.disabled_rules.isEmpty()) {
            arrayList.add("disabled_rules=" + C0482d.m2955g(this.disabled_rules));
        }
        return _Collections.m28223u0(arrayList, ", ", "SaveDisabledRulesRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ SaveDisabledRulesRequest(int i10, List list, ByteString byteString, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? Collections4.m28624m() : list, (i11 & 4) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m41004newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveDisabledRulesRequest(int i10, List<String> disabled_rules, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(disabled_rules, "disabled_rules");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.filter_id = i10;
        this.disabled_rules = C0482d.m2953e("disabled_rules", disabled_rules);
    }
}
