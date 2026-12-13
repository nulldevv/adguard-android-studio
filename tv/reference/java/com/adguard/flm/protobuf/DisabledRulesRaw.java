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

/* JADX INFO: compiled from: DisabledRulesRaw.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, m19802d2 = {"Lcom/adguard/flm/protobuf/DisabledRulesRaw;", "Lcom/squareup/wire/m;", "", "", "filter_id", "", "text", "Lh8/e;", "unknownFields", "<init>", "(ILjava/lang/String;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;Lh8/e;)Lcom/adguard/flm/protobuf/DisabledRulesRaw;", "I", "getFilter_id", "Ljava/lang/String;", "getText", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DisabledRulesRaw extends Message2 {
    public static final AbstractC5259q<DisabledRulesRaw> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String text;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(DisabledRulesRaw.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<DisabledRulesRaw>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.DisabledRulesRaw$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public DisabledRulesRaw decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                int iIntValue = 0;
                String strDecode = "";
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new DisabledRulesRaw(iIntValue, strDecode, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        iIntValue = AbstractC5259q.INT32.decode(reader).intValue();
                    } else if (iM14195j != 2) {
                        reader.m14201p(iM14195j);
                    } else {
                        strDecode = AbstractC5259q.STRING.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(DisabledRulesRaw value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (value.getFilter_id() != 0) {
                    iM15459u += AbstractC5259q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                return !Intrinsics.m19854a(value.getText(), "") ? iM15459u + AbstractC5259q.STRING.encodedSizeWithTag(2, value.getText()) : iM15459u;
            }

            @Override // com.squareup.wire.AbstractC5259q
            public DisabledRulesRaw redact(DisabledRulesRaw value) {
                Intrinsics.m19859f(value, "value");
                return DisabledRulesRaw.copy$default(value, 0, null, ByteString2.f13770l, 3, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, DisabledRulesRaw value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics.m19854a(value.getText(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 2, value.getText());
                }
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, DisabledRulesRaw value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                if (!Intrinsics.m19854a(value.getText(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 2, value.getText());
                }
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public DisabledRulesRaw() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ DisabledRulesRaw copy$default(DisabledRulesRaw disabledRulesRaw, int i9, String str, ByteString2 byteString2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i9 = disabledRulesRaw.filter_id;
        }
        if ((i10 & 2) != 0) {
            str = disabledRulesRaw.text;
        }
        if ((i10 & 4) != 0) {
            byteString2 = disabledRulesRaw.unknownFields();
        }
        return disabledRulesRaw.copy(i9, str, byteString2);
    }

    public final DisabledRulesRaw copy(int filter_id, String text, ByteString2 unknownFields) {
        Intrinsics.m19859f(text, "text");
        Intrinsics.m19859f(unknownFields, "unknownFields");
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
        return Intrinsics.m19854a(unknownFields(), disabledRulesRaw.unknownFields()) && this.filter_id == disabledRulesRaw.filter_id && Intrinsics.m19854a(this.text, disabledRulesRaw.text);
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (((unknownFields().hashCode() * 37) + Integer.hashCode(this.filter_id)) * 37) + this.text.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26464newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        arrayList.add("text=" + C0971d.m4155f(this.text));
        return _Collections.m21932v0(arrayList, ", ", "DisabledRulesRaw{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ DisabledRulesRaw(int i9, String str, ByteString2 byteString2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i9, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26464newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisabledRulesRaw(int i9, String text, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(text, "text");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.filter_id = i9;
        this.text = text;
    }
}
