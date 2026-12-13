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

/* JADX INFO: compiled from: FilterListRules.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JK\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001d\u0010\u0016R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b!\u0010 ¨\u0006#"}, m34209d2 = {"Lcom/adguard/flm/protobuf/FilterListRules;", "Lcom/squareup/wire/m;", "", "", "filter_id", "", "", "rules", "disabled_rules", "rules_count", "LZ8/e;", "unknownFields", "<init>", "(ILjava/util/List;Ljava/util/List;ILZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/util/List;Ljava/util/List;ILZ8/e;)Lcom/adguard/flm/protobuf/FilterListRules;", "I", "getFilter_id", "getRules_count", "Ljava/util/List;", "getRules", "()Ljava/util/List;", "getDisabled_rules", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterListRules extends Message2 {
    public static final AbstractC7871q<FilterListRules> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "disabledRules", label = WireField.a.REPEATED, schemaIndex = 2, tag = 3)
    private final List<String> disabled_rules;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.REPEATED, schemaIndex = 1, tag = 2)
    private final List<String> rules;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "rulesCount", label = WireField.a.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int rules_count;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(FilterListRules.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<FilterListRules>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.FilterListRules$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public FilterListRules decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                long jM26265e = reader.m26265e();
                int iIntValue = 0;
                int iIntValue2 = 0;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new FilterListRules(iIntValue, arrayList, arrayList2, iIntValue2, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                    } else if (iM26270j == 2) {
                        arrayList.add(AbstractC7871q.STRING.decode(reader));
                    } else if (iM26270j == 3) {
                        arrayList2.add(AbstractC7871q.STRING.decode(reader));
                    } else if (iM26270j != 4) {
                        reader.m26276p(iM26270j);
                    } else {
                        iIntValue2 = AbstractC7871q.INT32.decode(reader).intValue();
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(FilterListRules value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getFilter_id() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                AbstractC7871q<String> abstractC7871q = AbstractC7871q.STRING;
                int iEncodedSizeWithTag = iM14179u + abstractC7871q.asRepeated().encodedSizeWithTag(2, value.getRules()) + abstractC7871q.asRepeated().encodedSizeWithTag(3, value.getDisabled_rules());
                return value.getRules_count() != 0 ? iEncodedSizeWithTag + AbstractC7871q.INT32.encodedSizeWithTag(4, Integer.valueOf(value.getRules_count())) : iEncodedSizeWithTag;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public FilterListRules redact(FilterListRules value) {
                Intrinsics3.m34267g(value, "value");
                return FilterListRules.copy$default(value, 0, null, null, 0, ByteString.f12757l, 15, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, FilterListRules value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                AbstractC7871q<String> abstractC7871q = AbstractC7871q.STRING;
                abstractC7871q.asRepeated().encodeWithTag(writer, 2, value.getRules());
                abstractC7871q.asRepeated().encodeWithTag(writer, 3, value.getDisabled_rules());
                if (value.getRules_count() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 4, Integer.valueOf(value.getRules_count()));
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, FilterListRules value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (value.getRules_count() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 4, Integer.valueOf(value.getRules_count()));
                }
                AbstractC7871q<String> abstractC7871q = AbstractC7871q.STRING;
                abstractC7871q.asRepeated().encodeWithTag(writer, 3, value.getDisabled_rules());
                abstractC7871q.asRepeated().encodeWithTag(writer, 2, value.getRules());
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public FilterListRules() {
        this(0, null, null, 0, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterListRules copy$default(FilterListRules filterListRules, int i10, List list, List list2, int i11, ByteString byteString, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = filterListRules.filter_id;
        }
        if ((i12 & 2) != 0) {
            list = filterListRules.rules;
        }
        List list3 = list;
        if ((i12 & 4) != 0) {
            list2 = filterListRules.disabled_rules;
        }
        List list4 = list2;
        if ((i12 & 8) != 0) {
            i11 = filterListRules.rules_count;
        }
        int i13 = i11;
        if ((i12 & 16) != 0) {
            byteString = filterListRules.unknownFields();
        }
        return filterListRules.copy(i10, list3, list4, i13, byteString);
    }

    public final FilterListRules copy(int filter_id, List<String> rules, List<String> disabled_rules, int rules_count, ByteString unknownFields) {
        Intrinsics3.m34267g(rules, "rules");
        Intrinsics3.m34267g(disabled_rules, "disabled_rules");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new FilterListRules(filter_id, rules, disabled_rules, rules_count, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof FilterListRules)) {
            return false;
        }
        FilterListRules filterListRules = (FilterListRules) other;
        return Intrinsics3.m34262b(unknownFields(), filterListRules.unknownFields()) && this.filter_id == filterListRules.filter_id && Intrinsics3.m34262b(this.rules, filterListRules.rules) && Intrinsics3.m34262b(this.disabled_rules, filterListRules.disabled_rules) && this.rules_count == filterListRules.rules_count;
    }

    public final List<String> getDisabled_rules() {
        return this.disabled_rules;
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public final List<String> getRules() {
        return this.rules;
    }

    public final int getRules_count() {
        return this.rules_count;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((((((unknownFields().hashCode() * 37) + Integer.hashCode(this.filter_id)) * 37) + this.rules.hashCode()) * 37) + this.disabled_rules.hashCode()) * 37) + Integer.hashCode(this.rules_count);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40956newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        if (!this.rules.isEmpty()) {
            arrayList.add("rules=" + C0482d.m2955g(this.rules));
        }
        if (!this.disabled_rules.isEmpty()) {
            arrayList.add("disabled_rules=" + C0482d.m2955g(this.disabled_rules));
        }
        arrayList.add("rules_count=" + this.rules_count);
        return _Collections.m28223u0(arrayList, ", ", "FilterListRules{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ FilterListRules(int i10, List list, List list2, int i11, ByteString byteString, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? Collections4.m28624m() : list, (i12 & 4) != 0 ? Collections4.m28624m() : list2, (i12 & 8) == 0 ? i11 : 0, (i12 & 16) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40956newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterListRules(int i10, List<String> rules, List<String> disabled_rules, int i11, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(rules, "rules");
        Intrinsics3.m34267g(disabled_rules, "disabled_rules");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.filter_id = i10;
        this.rules_count = i11;
        this.rules = C0482d.m2953e("rules", rules);
        this.disabled_rules = C0482d.m2953e("disabled_rules", disabled_rules);
    }
}
