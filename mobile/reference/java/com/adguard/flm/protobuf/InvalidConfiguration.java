package com.adguard.flm.protobuf;

import androidx.core.app.NotificationCompat;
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

/* JADX INFO: compiled from: InvalidConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0014¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/flm/protobuf/InvalidConfiguration;", "Lcom/squareup/wire/m;", "", "", NotificationCompat.CATEGORY_MESSAGE, "LZ8/e;", "unknownFields", "<init>", "(Ljava/lang/String;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;LZ8/e;)Lcom/adguard/flm/protobuf/InvalidConfiguration;", "Ljava/lang/String;", "getMsg", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class InvalidConfiguration extends Message2 {
    public static final AbstractC7871q<InvalidConfiguration> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final String msg;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(InvalidConfiguration.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<InvalidConfiguration>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.InvalidConfiguration$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public InvalidConfiguration decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                String strDecode = "";
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new InvalidConfiguration(strDecode, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        strDecode = AbstractC7871q.STRING.decode(reader);
                    } else {
                        reader.m26276p(iM26270j);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(InvalidConfiguration value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                return !Intrinsics3.m34262b(value.getMsg(), "") ? iM14179u + AbstractC7871q.STRING.encodedSizeWithTag(1, value.getMsg()) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public InvalidConfiguration redact(InvalidConfiguration value) {
                Intrinsics3.m34267g(value, "value");
                return InvalidConfiguration.copy$default(value, null, ByteString.f12757l, 1, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, InvalidConfiguration value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (!Intrinsics3.m34262b(value.getMsg(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 1, value.getMsg());
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, InvalidConfiguration value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (Intrinsics3.m34262b(value.getMsg(), "")) {
                    return;
                }
                AbstractC7871q.STRING.encodeWithTag(writer, 1, value.getMsg());
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InvalidConfiguration() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ InvalidConfiguration copy$default(InvalidConfiguration invalidConfiguration, String str, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = invalidConfiguration.msg;
        }
        if ((i10 & 2) != 0) {
            byteString = invalidConfiguration.unknownFields();
        }
        return invalidConfiguration.copy(str, byteString);
    }

    public final InvalidConfiguration copy(String msg, ByteString unknownFields) {
        Intrinsics3.m34267g(msg, "msg");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new InvalidConfiguration(msg, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof InvalidConfiguration)) {
            return false;
        }
        InvalidConfiguration invalidConfiguration = (InvalidConfiguration) other;
        return Intrinsics3.m34262b(unknownFields(), invalidConfiguration.unknownFields()) && Intrinsics3.m34262b(this.msg, invalidConfiguration.msg);
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (unknownFields().hashCode() * 37) + this.msg.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40992newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("msg=" + C0482d.m2954f(this.msg));
        return _Collections.m28223u0(arrayList, ", ", "InvalidConfiguration{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ InvalidConfiguration(String str, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40992newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidConfiguration(String msg, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(msg, "msg");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.msg = msg;
    }
}
