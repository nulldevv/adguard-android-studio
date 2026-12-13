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
import p114M5.C0971d;
import p328h8.ByteString2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: FilterListRulesRaw.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001e\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001f\u0010\u0015¨\u0006!"}, m19802d2 = {"Lcom/adguard/flm/protobuf/FilterListRulesRaw;", "Lcom/squareup/wire/m;", "", "", "filter_id", "", "rules", "disabled_rules", "rules_count", "Lh8/e;", "unknownFields", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;Ljava/lang/String;ILh8/e;)Lcom/adguard/flm/protobuf/FilterListRulesRaw;", "I", "getFilter_id", "Ljava/lang/String;", "getRules", "getDisabled_rules", "getRules_count", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilterListRulesRaw extends Message2 {
    public static final AbstractC5259q<FilterListRulesRaw> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "disabledRules", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final String disabled_rules;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String rules;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "rulesCount", label = WireField.a.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int rules_count;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(FilterListRulesRaw.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<FilterListRulesRaw>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.FilterListRulesRaw$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public FilterListRulesRaw decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                String strDecode = "";
                int iIntValue = 0;
                int iIntValue2 = 0;
                String strDecode2 = "";
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new FilterListRulesRaw(iIntValue, strDecode, strDecode2, iIntValue2, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        iIntValue = AbstractC5259q.INT32.decode(reader).intValue();
                    } else if (iM14195j == 2) {
                        strDecode = AbstractC5259q.STRING.decode(reader);
                    } else if (iM14195j == 3) {
                        strDecode2 = AbstractC5259q.STRING.decode(reader);
                    } else if (iM14195j != 4) {
                        reader.m14201p(iM14195j);
                    } else {
                        iIntValue2 = AbstractC5259q.INT32.decode(reader).intValue();
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(FilterListRulesRaw value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (value.getFilter_id() != 0) {
                    iM15459u += AbstractC5259q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics.m19854a(value.getRules(), "")) {
                    iM15459u += AbstractC5259q.STRING.encodedSizeWithTag(2, value.getRules());
                }
                if (!Intrinsics.m19854a(value.getDisabled_rules(), "")) {
                    iM15459u += AbstractC5259q.STRING.encodedSizeWithTag(3, value.getDisabled_rules());
                }
                return value.getRules_count() != 0 ? iM15459u + AbstractC5259q.INT32.encodedSizeWithTag(4, Integer.valueOf(value.getRules_count())) : iM15459u;
            }

            @Override // com.squareup.wire.AbstractC5259q
            public FilterListRulesRaw redact(FilterListRulesRaw value) {
                Intrinsics.m19859f(value, "value");
                return FilterListRulesRaw.copy$default(value, 0, null, null, 0, ByteString2.f13770l, 15, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, FilterListRulesRaw value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics.m19854a(value.getRules(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 2, value.getRules());
                }
                if (!Intrinsics.m19854a(value.getDisabled_rules(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 3, value.getDisabled_rules());
                }
                if (value.getRules_count() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 4, Integer.valueOf(value.getRules_count()));
                }
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, FilterListRulesRaw value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                if (value.getRules_count() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 4, Integer.valueOf(value.getRules_count()));
                }
                if (!Intrinsics.m19854a(value.getDisabled_rules(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 3, value.getDisabled_rules());
                }
                if (!Intrinsics.m19854a(value.getRules(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 2, value.getRules());
                }
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public FilterListRulesRaw() {
        this(0, null, null, 0, null, 31, null);
    }

    public static /* synthetic */ FilterListRulesRaw copy$default(FilterListRulesRaw filterListRulesRaw, int i9, String str, String str2, int i10, ByteString2 byteString2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = filterListRulesRaw.filter_id;
        }
        if ((i11 & 2) != 0) {
            str = filterListRulesRaw.rules;
        }
        String str3 = str;
        if ((i11 & 4) != 0) {
            str2 = filterListRulesRaw.disabled_rules;
        }
        String str4 = str2;
        if ((i11 & 8) != 0) {
            i10 = filterListRulesRaw.rules_count;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            byteString2 = filterListRulesRaw.unknownFields();
        }
        return filterListRulesRaw.copy(i9, str3, str4, i12, byteString2);
    }

    public final FilterListRulesRaw copy(int filter_id, String rules, String disabled_rules, int rules_count, ByteString2 unknownFields) {
        Intrinsics.m19859f(rules, "rules");
        Intrinsics.m19859f(disabled_rules, "disabled_rules");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new FilterListRulesRaw(filter_id, rules, disabled_rules, rules_count, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof FilterListRulesRaw)) {
            return false;
        }
        FilterListRulesRaw filterListRulesRaw = (FilterListRulesRaw) other;
        return Intrinsics.m19854a(unknownFields(), filterListRulesRaw.unknownFields()) && this.filter_id == filterListRulesRaw.filter_id && Intrinsics.m19854a(this.rules, filterListRulesRaw.rules) && Intrinsics.m19854a(this.disabled_rules, filterListRulesRaw.disabled_rules) && this.rules_count == filterListRulesRaw.rules_count;
    }

    public final String getDisabled_rules() {
        return this.disabled_rules;
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public final String getRules() {
        return this.rules;
    }

    public final int getRules_count() {
        return this.rules_count;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (((((((unknownFields().hashCode() * 37) + Integer.hashCode(this.filter_id)) * 37) + this.rules.hashCode()) * 37) + this.disabled_rules.hashCode()) * 37) + Integer.hashCode(this.rules_count);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26482newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        arrayList.add("rules=" + C0971d.m4155f(this.rules));
        arrayList.add("disabled_rules=" + C0971d.m4155f(this.disabled_rules));
        arrayList.add("rules_count=" + this.rules_count);
        return _Collections.m21932v0(arrayList, ", ", "FilterListRulesRaw{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ FilterListRulesRaw(int i9, String str, String str2, int i10, ByteString2 byteString2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i9, (i11 & 2) != 0 ? "" : str, (i11 & 4) == 0 ? str2 : "", (i11 & 8) == 0 ? i10 : 0, (i11 & 16) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26482newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterListRulesRaw(int i9, String rules, String disabled_rules, int i10, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(rules, "rules");
        Intrinsics.m19859f(disabled_rules, "disabled_rules");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.filter_id = i9;
        this.rules = rules;
        this.disabled_rules = disabled_rules;
        this.rules_count = i10;
    }
}
