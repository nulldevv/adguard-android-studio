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

/* JADX INFO: compiled from: SetProxyModeRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016¨\u0006\u001f"}, m19802d2 = {"Lcom/adguard/flm/protobuf/SetProxyModeRequest;", "Lcom/squareup/wire/m;", "", "Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "mode", "", "custom_proxy_addr", "Lh8/e;", "unknownFields", "<init>", "(Lcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Lcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Lh8/e;)Lcom/adguard/flm/protobuf/SetProxyModeRequest;", "Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "getMode", "()Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "Ljava/lang/String;", "getCustom_proxy_addr", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SetProxyModeRequest extends Message2 {
    public static final AbstractC5259q<SetProxyModeRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "customProxyAddr", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String custom_proxy_addr;

    @WireField(adapter = "com.adguard.flm.protobuf.RawRequestProxyMode#ADAPTER", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final RawRequestProxyMode mode;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(SetProxyModeRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<SetProxyModeRequest>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.SetProxyModeRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public SetProxyModeRequest decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                RawRequestProxyMode rawRequestProxyModeDecode = RawRequestProxyMode.USE_SYSTEM_PROXY;
                long jM14190e = reader.m14190e();
                String strDecode = "";
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new SetProxyModeRequest(rawRequestProxyModeDecode, strDecode, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        try {
                            rawRequestProxyModeDecode = RawRequestProxyMode.ADAPTER.decode(reader);
                        } catch (AbstractC5259q.b e9) {
                            reader.m14186a(iM14195j, FieldEncoding.VARINT, Long.valueOf(e9.value));
                        }
                    } else if (iM14195j != 2) {
                        reader.m14201p(iM14195j);
                    } else {
                        strDecode = AbstractC5259q.STRING.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(SetProxyModeRequest value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (value.getMode() != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                    iM15459u += RawRequestProxyMode.ADAPTER.encodedSizeWithTag(1, value.getMode());
                }
                return !Intrinsics.m19854a(value.getCustom_proxy_addr(), "") ? iM15459u + AbstractC5259q.STRING.encodedSizeWithTag(2, value.getCustom_proxy_addr()) : iM15459u;
            }

            @Override // com.squareup.wire.AbstractC5259q
            public SetProxyModeRequest redact(SetProxyModeRequest value) {
                Intrinsics.m19859f(value, "value");
                return SetProxyModeRequest.copy$default(value, null, null, ByteString2.f13770l, 3, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, SetProxyModeRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (value.getMode() != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                    RawRequestProxyMode.ADAPTER.encodeWithTag(writer, 1, value.getMode());
                }
                if (!Intrinsics.m19854a(value.getCustom_proxy_addr(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 2, value.getCustom_proxy_addr());
                }
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, SetProxyModeRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                if (!Intrinsics.m19854a(value.getCustom_proxy_addr(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 2, value.getCustom_proxy_addr());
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

    public static /* synthetic */ SetProxyModeRequest copy$default(SetProxyModeRequest setProxyModeRequest, RawRequestProxyMode rawRequestProxyMode, String str, ByteString2 byteString2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            rawRequestProxyMode = setProxyModeRequest.mode;
        }
        if ((i9 & 2) != 0) {
            str = setProxyModeRequest.custom_proxy_addr;
        }
        if ((i9 & 4) != 0) {
            byteString2 = setProxyModeRequest.unknownFields();
        }
        return setProxyModeRequest.copy(rawRequestProxyMode, str, byteString2);
    }

    public final SetProxyModeRequest copy(RawRequestProxyMode mode, String custom_proxy_addr, ByteString2 unknownFields) {
        Intrinsics.m19859f(mode, "mode");
        Intrinsics.m19859f(custom_proxy_addr, "custom_proxy_addr");
        Intrinsics.m19859f(unknownFields, "unknownFields");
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
        return Intrinsics.m19854a(unknownFields(), setProxyModeRequest.unknownFields()) && this.mode == setProxyModeRequest.mode && Intrinsics.m19854a(this.custom_proxy_addr, setProxyModeRequest.custom_proxy_addr);
    }

    public final String getCustom_proxy_addr() {
        return this.custom_proxy_addr;
    }

    public final RawRequestProxyMode getMode() {
        return this.mode;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (((unknownFields().hashCode() * 37) + this.mode.hashCode()) * 37) + this.custom_proxy_addr.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26531newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("mode=" + this.mode);
        arrayList.add("custom_proxy_addr=" + C0971d.m4155f(this.custom_proxy_addr));
        return _Collections.m21932v0(arrayList, ", ", "SetProxyModeRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ SetProxyModeRequest(RawRequestProxyMode rawRequestProxyMode, String str, ByteString2 byteString2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? RawRequestProxyMode.USE_SYSTEM_PROXY : rawRequestProxyMode, (i9 & 2) != 0 ? "" : str, (i9 & 4) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26531newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetProxyModeRequest(RawRequestProxyMode mode, String custom_proxy_addr, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(mode, "mode");
        Intrinsics.m19859f(custom_proxy_addr, "custom_proxy_addr");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.mode = mode;
        this.custom_proxy_addr = custom_proxy_addr;
    }
}
