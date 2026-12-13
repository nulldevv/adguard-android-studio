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
import p047E6.C0482d;
import p259Z8.ByteString;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: ActiveRulesInfoRaw.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0012\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u0007\u0010\u001eR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010\u0017¨\u0006\""}, m34209d2 = {"Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;", "Lcom/squareup/wire/m;", "", "", "filter_id", "group_id", "", "is_trusted", "", "rules", "LZ8/e;", "unknownFields", "<init>", "(IIZLjava/lang/String;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(IIZLjava/lang/String;LZ8/e;)Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;", "I", "getFilter_id", "getGroup_id", "Z", "()Z", "Ljava/lang/String;", "getRules", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ActiveRulesInfoRaw extends Message2 {
    public static final AbstractC7871q<ActiveRulesInfoRaw> ADAPTER;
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
        final KClass kClassM34216b = Reflection.m34216b(ActiveRulesInfoRaw.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<ActiveRulesInfoRaw>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.ActiveRulesInfoRaw$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public ActiveRulesInfoRaw decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                String strDecode = "";
                int iIntValue = 0;
                int iIntValue2 = 0;
                boolean zBooleanValue = false;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new ActiveRulesInfoRaw(iIntValue, iIntValue2, zBooleanValue, strDecode, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                    } else if (iM26270j == 2) {
                        iIntValue2 = AbstractC7871q.INT32.decode(reader).intValue();
                    } else if (iM26270j == 3) {
                        zBooleanValue = AbstractC7871q.BOOL.decode(reader).booleanValue();
                    } else if (iM26270j != 4) {
                        reader.m26276p(iM26270j);
                    } else {
                        strDecode = AbstractC7871q.STRING.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(ActiveRulesInfoRaw value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getFilter_id() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                if (value.getGroup_id() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(2, Integer.valueOf(value.getGroup_id()));
                }
                if (value.getIs_trusted()) {
                    iM14179u += AbstractC7871q.BOOL.encodedSizeWithTag(3, Boolean.valueOf(value.getIs_trusted()));
                }
                return !Intrinsics3.m34262b(value.getRules(), "") ? iM14179u + AbstractC7871q.STRING.encodedSizeWithTag(4, value.getRules()) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public ActiveRulesInfoRaw redact(ActiveRulesInfoRaw value) {
                Intrinsics3.m34267g(value, "value");
                return ActiveRulesInfoRaw.copy$default(value, 0, 0, false, null, ByteString.f12757l, 15, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, ActiveRulesInfoRaw value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                if (value.getGroup_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getGroup_id()));
                }
                if (value.getIs_trusted()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIs_trusted()));
                }
                if (!Intrinsics3.m34262b(value.getRules(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 4, value.getRules());
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, ActiveRulesInfoRaw value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (!Intrinsics3.m34262b(value.getRules(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 4, value.getRules());
                }
                if (value.getIs_trusted()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIs_trusted()));
                }
                if (value.getGroup_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getGroup_id()));
                }
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public ActiveRulesInfoRaw() {
        this(0, 0, false, null, null, 31, null);
    }

    public static /* synthetic */ ActiveRulesInfoRaw copy$default(ActiveRulesInfoRaw activeRulesInfoRaw, int i10, int i11, boolean z9, String str, ByteString byteString, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = activeRulesInfoRaw.filter_id;
        }
        if ((i12 & 2) != 0) {
            i11 = activeRulesInfoRaw.group_id;
        }
        int i13 = i11;
        if ((i12 & 4) != 0) {
            z9 = activeRulesInfoRaw.is_trusted;
        }
        boolean z10 = z9;
        if ((i12 & 8) != 0) {
            str = activeRulesInfoRaw.rules;
        }
        String str2 = str;
        if ((i12 & 16) != 0) {
            byteString = activeRulesInfoRaw.unknownFields();
        }
        return activeRulesInfoRaw.copy(i10, i13, z10, str2, byteString);
    }

    public final ActiveRulesInfoRaw copy(int filter_id, int group_id, boolean is_trusted, String rules, ByteString unknownFields) {
        Intrinsics3.m34267g(rules, "rules");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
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
        return Intrinsics3.m34262b(unknownFields(), activeRulesInfoRaw.unknownFields()) && this.filter_id == activeRulesInfoRaw.filter_id && this.group_id == activeRulesInfoRaw.group_id && this.is_trusted == activeRulesInfoRaw.is_trusted && Intrinsics3.m34262b(this.rules, activeRulesInfoRaw.rules);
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
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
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
        return (Message2.a) m40931newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        arrayList.add("group_id=" + this.group_id);
        arrayList.add("is_trusted=" + this.is_trusted);
        arrayList.add("rules=" + C0482d.m2954f(this.rules));
        return _Collections.m28223u0(arrayList, ", ", "ActiveRulesInfoRaw{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ ActiveRulesInfoRaw(int i10, int i11, boolean z9, String str, ByteString byteString, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) == 0 ? z9 : false, (i12 & 8) != 0 ? "" : str, (i12 & 16) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40931newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveRulesInfoRaw(int i10, int i11, boolean z9, String rules, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(rules, "rules");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.filter_id = i10;
        this.group_id = i11;
        this.is_trusted = z9;
        this.rules = rules;
    }
}
