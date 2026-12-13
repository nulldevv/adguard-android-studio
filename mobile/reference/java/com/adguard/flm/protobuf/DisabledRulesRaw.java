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

/* JADX INFO: compiled from: DisabledRulesRaw.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, m34209d2 = {"Lcom/adguard/flm/protobuf/DisabledRulesRaw;", "Lcom/squareup/wire/m;", "", "", "filter_id", "", "text", "LZ8/e;", "unknownFields", "<init>", "(ILjava/lang/String;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;LZ8/e;)Lcom/adguard/flm/protobuf/DisabledRulesRaw;", "I", "getFilter_id", "Ljava/lang/String;", "getText", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DisabledRulesRaw extends Message2 {
    public static final AbstractC7871q<DisabledRulesRaw> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String text;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(DisabledRulesRaw.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<DisabledRulesRaw>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.DisabledRulesRaw$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public DisabledRulesRaw decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                int iIntValue = 0;
                String strDecode = "";
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new DisabledRulesRaw(iIntValue, strDecode, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                    } else if (iM26270j != 2) {
                        reader.m26276p(iM26270j);
                    } else {
                        strDecode = AbstractC7871q.STRING.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(DisabledRulesRaw value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getFilter_id() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                return !Intrinsics3.m34262b(value.getText(), "") ? iM14179u + AbstractC7871q.STRING.encodedSizeWithTag(2, value.getText()) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public DisabledRulesRaw redact(DisabledRulesRaw value) {
                Intrinsics3.m34267g(value, "value");
                return DisabledRulesRaw.copy$default(value, 0, null, ByteString.f12757l, 3, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, DisabledRulesRaw value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics3.m34262b(value.getText(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getText());
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, DisabledRulesRaw value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (!Intrinsics3.m34262b(value.getText(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getText());
                }
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public DisabledRulesRaw() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ DisabledRulesRaw copy$default(DisabledRulesRaw disabledRulesRaw, int i10, String str, ByteString byteString, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = disabledRulesRaw.filter_id;
        }
        if ((i11 & 2) != 0) {
            str = disabledRulesRaw.text;
        }
        if ((i11 & 4) != 0) {
            byteString = disabledRulesRaw.unknownFields();
        }
        return disabledRulesRaw.copy(i10, str, byteString);
    }

    public final DisabledRulesRaw copy(int filter_id, String text, ByteString unknownFields) {
        Intrinsics3.m34267g(text, "text");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new DisabledRulesRaw(filter_id, text, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof DisabledRulesRaw)) {
            return false;
        }
        DisabledRulesRaw disabledRulesRaw = (DisabledRulesRaw) other;
        return Intrinsics3.m34262b(unknownFields(), disabledRulesRaw.unknownFields()) && this.filter_id == disabledRulesRaw.filter_id && Intrinsics3.m34262b(this.text, disabledRulesRaw.text);
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((unknownFields().hashCode() * 37) + Integer.hashCode(this.filter_id)) * 37) + this.text.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40939newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        arrayList.add("text=" + C0482d.m2954f(this.text));
        return _Collections.m28223u0(arrayList, ", ", "DisabledRulesRaw{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ DisabledRulesRaw(int i10, String str, ByteString byteString, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40939newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisabledRulesRaw(int i10, String text, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(text, "text");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.filter_id = i10;
        this.text = text;
    }
}
