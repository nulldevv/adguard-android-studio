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

/* JADX INFO: compiled from: RulesCountByFilter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001a\u0010\u0012¨\u0006\u001c"}, m34209d2 = {"Lcom/adguard/flm/protobuf/RulesCountByFilter;", "Lcom/squareup/wire/m;", "", "", "filter_id", "rules_count", "LZ8/e;", "unknownFields", "<init>", "(IILZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(IILZ8/e;)Lcom/adguard/flm/protobuf/RulesCountByFilter;", "I", "getFilter_id", "getRules_count", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RulesCountByFilter extends Message2 {
    public static final AbstractC7871q<RulesCountByFilter> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "rulesCount", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int rules_count;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(RulesCountByFilter.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<RulesCountByFilter>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.RulesCountByFilter$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public RulesCountByFilter decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                int iIntValue = 0;
                int iIntValue2 = 0;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new RulesCountByFilter(iIntValue, iIntValue2, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                    } else if (iM26270j != 2) {
                        reader.m26276p(iM26270j);
                    } else {
                        iIntValue2 = AbstractC7871q.INT32.decode(reader).intValue();
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(RulesCountByFilter value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getFilter_id() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                return value.getRules_count() != 0 ? iM14179u + AbstractC7871q.INT32.encodedSizeWithTag(2, Integer.valueOf(value.getRules_count())) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public RulesCountByFilter redact(RulesCountByFilter value) {
                Intrinsics3.m34267g(value, "value");
                return RulesCountByFilter.copy$default(value, 0, 0, ByteString.f12757l, 3, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, RulesCountByFilter value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                if (value.getRules_count() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getRules_count()));
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, RulesCountByFilter value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (value.getRules_count() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getRules_count()));
                }
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public RulesCountByFilter() {
        this(0, 0, null, 7, null);
    }

    public static /* synthetic */ RulesCountByFilter copy$default(RulesCountByFilter rulesCountByFilter, int i10, int i11, ByteString byteString, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = rulesCountByFilter.filter_id;
        }
        if ((i12 & 2) != 0) {
            i11 = rulesCountByFilter.rules_count;
        }
        if ((i12 & 4) != 0) {
            byteString = rulesCountByFilter.unknownFields();
        }
        return rulesCountByFilter.copy(i10, i11, byteString);
    }

    public final RulesCountByFilter copy(int filter_id, int rules_count, ByteString unknownFields) {
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new RulesCountByFilter(filter_id, rules_count, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof RulesCountByFilter)) {
            return false;
        }
        RulesCountByFilter rulesCountByFilter = (RulesCountByFilter) other;
        return Intrinsics3.m34262b(unknownFields(), rulesCountByFilter.unknownFields()) && this.filter_id == rulesCountByFilter.filter_id && this.rules_count == rulesCountByFilter.rules_count;
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public final int getRules_count() {
        return this.rules_count;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((unknownFields().hashCode() * 37) + Integer.hashCode(this.filter_id)) * 37) + Integer.hashCode(this.rules_count);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m41002newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        arrayList.add("rules_count=" + this.rules_count);
        return _Collections.m28223u0(arrayList, ", ", "RulesCountByFilter{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ RulesCountByFilter(int i10, int i11, ByteString byteString, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m41002newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RulesCountByFilter(int i10, int i11, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.filter_id = i10;
        this.rules_count = i11;
    }
}
