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

/* JADX INFO: compiled from: ActiveRulesInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0013\u0018\u0000 #2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001d\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u0007\u0010\u001fR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m19802d2 = {"Lcom/adguard/flm/protobuf/ActiveRulesInfo;", "Lcom/squareup/wire/m;", "", "", "filter_id", "group_id", "", "is_trusted", "", "", "rules", "Lh8/e;", "unknownFields", "<init>", "(IIZLjava/util/List;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(IIZLjava/util/List;Lh8/e;)Lcom/adguard/flm/protobuf/ActiveRulesInfo;", "I", "getFilter_id", "getGroup_id", "Z", "()Z", "Ljava/util/List;", "getRules", "()Ljava/util/List;", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ActiveRulesInfo extends Message2 {
    public static final AbstractC5259q<ActiveRulesInfo> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "groupId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_trusted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.REPEATED, schemaIndex = 3, tag = 4)
    private final List<String> rules;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(ActiveRulesInfo.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<ActiveRulesInfo>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.ActiveRulesInfo$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public ActiveRulesInfo decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                ArrayList arrayList = new ArrayList();
                long jM14190e = reader.m14190e();
                int iIntValue = 0;
                int iIntValue2 = 0;
                boolean zBooleanValue = false;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new ActiveRulesInfo(iIntValue, iIntValue2, zBooleanValue, arrayList, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        iIntValue = AbstractC5259q.INT32.decode(reader).intValue();
                    } else if (iM14195j == 2) {
                        iIntValue2 = AbstractC5259q.INT32.decode(reader).intValue();
                    } else if (iM14195j == 3) {
                        zBooleanValue = AbstractC5259q.BOOL.decode(reader).booleanValue();
                    } else if (iM14195j != 4) {
                        reader.m14201p(iM14195j);
                    } else {
                        arrayList.add(AbstractC5259q.STRING.decode(reader));
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(ActiveRulesInfo value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (value.getFilter_id() != 0) {
                    iM15459u += AbstractC5259q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                if (value.getGroup_id() != 0) {
                    iM15459u += AbstractC5259q.INT32.encodedSizeWithTag(2, Integer.valueOf(value.getGroup_id()));
                }
                if (value.getIs_trusted()) {
                    iM15459u += AbstractC5259q.BOOL.encodedSizeWithTag(3, Boolean.valueOf(value.getIs_trusted()));
                }
                return iM15459u + AbstractC5259q.STRING.asRepeated().encodedSizeWithTag(4, value.getRules());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public ActiveRulesInfo redact(ActiveRulesInfo value) {
                Intrinsics.m19859f(value, "value");
                return ActiveRulesInfo.copy$default(value, 0, 0, false, null, ByteString2.f13770l, 15, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, ActiveRulesInfo value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                if (value.getGroup_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getGroup_id()));
                }
                if (value.getIs_trusted()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIs_trusted()));
                }
                AbstractC5259q.STRING.asRepeated().encodeWithTag(writer, 4, value.getRules());
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, ActiveRulesInfo value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                AbstractC5259q.STRING.asRepeated().encodeWithTag(writer, 4, value.getRules());
                if (value.getIs_trusted()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIs_trusted()));
                }
                if (value.getGroup_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getGroup_id()));
                }
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public ActiveRulesInfo() {
        this(0, 0, false, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActiveRulesInfo copy$default(ActiveRulesInfo activeRulesInfo, int i9, int i10, boolean z9, List list, ByteString2 byteString2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = activeRulesInfo.filter_id;
        }
        if ((i11 & 2) != 0) {
            i10 = activeRulesInfo.group_id;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            z9 = activeRulesInfo.is_trusted;
        }
        boolean z10 = z9;
        if ((i11 & 8) != 0) {
            list = activeRulesInfo.rules;
        }
        List list2 = list;
        if ((i11 & 16) != 0) {
            byteString2 = activeRulesInfo.unknownFields();
        }
        return activeRulesInfo.copy(i9, i12, z10, list2, byteString2);
    }

    public final ActiveRulesInfo copy(int filter_id, int group_id, boolean is_trusted, List<String> rules, ByteString2 unknownFields) {
        Intrinsics.m19859f(rules, "rules");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new ActiveRulesInfo(filter_id, group_id, is_trusted, rules, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ActiveRulesInfo)) {
            return false;
        }
        ActiveRulesInfo activeRulesInfo = (ActiveRulesInfo) other;
        return Intrinsics.m19854a(unknownFields(), activeRulesInfo.unknownFields()) && this.filter_id == activeRulesInfo.filter_id && this.group_id == activeRulesInfo.group_id && this.is_trusted == activeRulesInfo.is_trusted && Intrinsics.m19854a(this.rules, activeRulesInfo.rules);
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public final int getGroup_id() {
        return this.group_id;
    }

    public final List<String> getRules() {
        return this.rules;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (((((((unknownFields().hashCode() * 37) + Integer.hashCode(this.filter_id)) * 37) + Integer.hashCode(this.group_id)) * 37) + Boolean.hashCode(this.is_trusted)) * 37) + this.rules.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_trusted, reason: from getter */
    public final boolean getIs_trusted() {
        return this.is_trusted;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26455newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        arrayList.add("group_id=" + this.group_id);
        arrayList.add("is_trusted=" + this.is_trusted);
        if (!this.rules.isEmpty()) {
            arrayList.add("rules=" + C0971d.m4156g(this.rules));
        }
        return _Collections.m21932v0(arrayList, ", ", "ActiveRulesInfo{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ ActiveRulesInfo(int i9, int i10, boolean z9, List list, ByteString2 byteString2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i9, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) == 0 ? z9 : false, (i11 & 8) != 0 ? Collections5.m22325m() : list, (i11 & 16) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26455newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveRulesInfo(int i9, int i10, boolean z9, List<String> rules, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(rules, "rules");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.filter_id = i9;
        this.group_id = i10;
        this.is_trusted = z9;
        this.rules = C0971d.m4154e("rules", rules);
    }
}
