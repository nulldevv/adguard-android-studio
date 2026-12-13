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

/* JADX INFO: compiled from: ActiveRulesInfoRaw.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0012\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u0007\u0010\u001eR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010\u0017¨\u0006\""}, m19802d2 = {"Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;", "Lcom/squareup/wire/m;", "", "", "filter_id", "group_id", "", "is_trusted", "", "rules", "Lh8/e;", "unknownFields", "<init>", "(IIZLjava/lang/String;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(IIZLjava/lang/String;Lh8/e;)Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;", "I", "getFilter_id", "getGroup_id", "Z", "()Z", "Ljava/lang/String;", "getRules", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ActiveRulesInfoRaw extends Message2 {
    public static final AbstractC5259q<ActiveRulesInfoRaw> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "groupId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_trusted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final String rules;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(ActiveRulesInfoRaw.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<ActiveRulesInfoRaw>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.ActiveRulesInfoRaw$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public ActiveRulesInfoRaw decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                String strDecode = "";
                int iIntValue = 0;
                int iIntValue2 = 0;
                boolean zBooleanValue = false;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new ActiveRulesInfoRaw(iIntValue, iIntValue2, zBooleanValue, strDecode, reader.m14191f(jM14190e));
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
                        strDecode = AbstractC5259q.STRING.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(ActiveRulesInfoRaw value) {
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
                return !Intrinsics.m19854a(value.getRules(), "") ? iM15459u + AbstractC5259q.STRING.encodedSizeWithTag(4, value.getRules()) : iM15459u;
            }

            @Override // com.squareup.wire.AbstractC5259q
            public ActiveRulesInfoRaw redact(ActiveRulesInfoRaw value) {
                Intrinsics.m19859f(value, "value");
                return ActiveRulesInfoRaw.copy$default(value, 0, 0, false, null, ByteString2.f13770l, 15, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, ActiveRulesInfoRaw value) {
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
                if (!Intrinsics.m19854a(value.getRules(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 4, value.getRules());
                }
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, ActiveRulesInfoRaw value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                if (!Intrinsics.m19854a(value.getRules(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 4, value.getRules());
                }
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

    public ActiveRulesInfoRaw() {
        this(0, 0, false, null, null, 31, null);
    }

    public static /* synthetic */ ActiveRulesInfoRaw copy$default(ActiveRulesInfoRaw activeRulesInfoRaw, int i9, int i10, boolean z9, String str, ByteString2 byteString2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = activeRulesInfoRaw.filter_id;
        }
        if ((i11 & 2) != 0) {
            i10 = activeRulesInfoRaw.group_id;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            z9 = activeRulesInfoRaw.is_trusted;
        }
        boolean z10 = z9;
        if ((i11 & 8) != 0) {
            str = activeRulesInfoRaw.rules;
        }
        String str2 = str;
        if ((i11 & 16) != 0) {
            byteString2 = activeRulesInfoRaw.unknownFields();
        }
        return activeRulesInfoRaw.copy(i9, i12, z10, str2, byteString2);
    }

    public final ActiveRulesInfoRaw copy(int filter_id, int group_id, boolean is_trusted, String rules, ByteString2 unknownFields) {
        Intrinsics.m19859f(rules, "rules");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new ActiveRulesInfoRaw(filter_id, group_id, is_trusted, rules, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ActiveRulesInfoRaw)) {
            return false;
        }
        ActiveRulesInfoRaw activeRulesInfoRaw = (ActiveRulesInfoRaw) other;
        return Intrinsics.m19854a(unknownFields(), activeRulesInfoRaw.unknownFields()) && this.filter_id == activeRulesInfoRaw.filter_id && this.group_id == activeRulesInfoRaw.group_id && this.is_trusted == activeRulesInfoRaw.is_trusted && Intrinsics.m19854a(this.rules, activeRulesInfoRaw.rules);
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public final int getGroup_id() {
        return this.group_id;
    }

    public final String getRules() {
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
        return (Message2.a) m26456newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        arrayList.add("group_id=" + this.group_id);
        arrayList.add("is_trusted=" + this.is_trusted);
        arrayList.add("rules=" + C0971d.m4155f(this.rules));
        return _Collections.m21932v0(arrayList, ", ", "ActiveRulesInfoRaw{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ ActiveRulesInfoRaw(int i9, int i10, boolean z9, String str, ByteString2 byteString2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i9, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) == 0 ? z9 : false, (i11 & 8) != 0 ? "" : str, (i11 & 16) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26456newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveRulesInfoRaw(int i9, int i10, boolean z9, String rules, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(rules, "rules");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.filter_id = i9;
        this.group_id = i10;
        this.is_trusted = z9;
        this.rules = rules;
    }
}
