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

/* JADX INFO: compiled from: SetProxyModeRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/flm/protobuf/SetProxyModeRequest;", "Lcom/squareup/wire/m;", "", "Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "mode", "", "custom_proxy_addr", "LZ8/e;", "unknownFields", "<init>", "(Lcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Lcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;LZ8/e;)Lcom/adguard/flm/protobuf/SetProxyModeRequest;", "Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "getMode", "()Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "Ljava/lang/String;", "getCustom_proxy_addr", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SetProxyModeRequest extends Message2 {
    public static final AbstractC7871q<SetProxyModeRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "customProxyAddr", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String custom_proxy_addr;

    @WireField(adapter = "com.adguard.flm.protobuf.RawRequestProxyMode#ADAPTER", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final RawRequestProxyMode mode;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(SetProxyModeRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<SetProxyModeRequest>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.SetProxyModeRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public SetProxyModeRequest decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                RawRequestProxyMode rawRequestProxyModeDecode = RawRequestProxyMode.USE_SYSTEM_PROXY;
                long jM26265e = reader.m26265e();
                String strDecode = "";
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new SetProxyModeRequest(rawRequestProxyModeDecode, strDecode, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        try {
                            rawRequestProxyModeDecode = RawRequestProxyMode.ADAPTER.decode(reader);
                        } catch (AbstractC7871q.b e10) {
                            reader.m26261a(iM26270j, FieldEncoding.VARINT, Long.valueOf(e10.value));
                        }
                    } else if (iM26270j != 2) {
                        reader.m26276p(iM26270j);
                    } else {
                        strDecode = AbstractC7871q.STRING.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(SetProxyModeRequest value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getMode() != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                    iM14179u += RawRequestProxyMode.ADAPTER.encodedSizeWithTag(1, value.getMode());
                }
                return !Intrinsics3.m34262b(value.getCustom_proxy_addr(), "") ? iM14179u + AbstractC7871q.STRING.encodedSizeWithTag(2, value.getCustom_proxy_addr()) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public SetProxyModeRequest redact(SetProxyModeRequest value) {
                Intrinsics3.m34267g(value, "value");
                return SetProxyModeRequest.copy$default(value, null, null, ByteString.f12757l, 3, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, SetProxyModeRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getMode() != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                    RawRequestProxyMode.ADAPTER.encodeWithTag(writer, 1, value.getMode());
                }
                if (!Intrinsics3.m34262b(value.getCustom_proxy_addr(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getCustom_proxy_addr());
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, SetProxyModeRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (!Intrinsics3.m34262b(value.getCustom_proxy_addr(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getCustom_proxy_addr());
                }
                if (value.getMode() != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                    RawRequestProxyMode.ADAPTER.encodeWithTag(writer, 1, value.getMode());
                }
            }
        };
    }

    public SetProxyModeRequest() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SetProxyModeRequest copy$default(SetProxyModeRequest setProxyModeRequest, RawRequestProxyMode rawRequestProxyMode, String str, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            rawRequestProxyMode = setProxyModeRequest.mode;
        }
        if ((i10 & 2) != 0) {
            str = setProxyModeRequest.custom_proxy_addr;
        }
        if ((i10 & 4) != 0) {
            byteString = setProxyModeRequest.unknownFields();
        }
        return setProxyModeRequest.copy(rawRequestProxyMode, str, byteString);
    }

    public final SetProxyModeRequest copy(RawRequestProxyMode mode, String custom_proxy_addr, ByteString unknownFields) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(custom_proxy_addr, "custom_proxy_addr");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new SetProxyModeRequest(mode, custom_proxy_addr, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof SetProxyModeRequest)) {
            return false;
        }
        SetProxyModeRequest setProxyModeRequest = (SetProxyModeRequest) other;
        return Intrinsics3.m34262b(unknownFields(), setProxyModeRequest.unknownFields()) && this.mode == setProxyModeRequest.mode && Intrinsics3.m34262b(this.custom_proxy_addr, setProxyModeRequest.custom_proxy_addr);
    }

    public final String getCustom_proxy_addr() {
        return this.custom_proxy_addr;
    }

    public final RawRequestProxyMode getMode() {
        return this.mode;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((unknownFields().hashCode() * 37) + this.mode.hashCode()) * 37) + this.custom_proxy_addr.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m41006newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("mode=" + this.mode);
        arrayList.add("custom_proxy_addr=" + C0482d.m2954f(this.custom_proxy_addr));
        return _Collections.m28223u0(arrayList, ", ", "SetProxyModeRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ SetProxyModeRequest(RawRequestProxyMode rawRequestProxyMode, String str, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? RawRequestProxyMode.USE_SYSTEM_PROXY : rawRequestProxyMode, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m41006newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetProxyModeRequest(RawRequestProxyMode mode, String custom_proxy_addr, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(custom_proxy_addr, "custom_proxy_addr");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.mode = mode;
        this.custom_proxy_addr = custom_proxy_addr;
    }
}
