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

/* JADX INFO: compiled from: HttpStrict200Response.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, m19802d2 = {"Lcom/adguard/flm/protobuf/HttpStrict200Response;", "Lcom/squareup/wire/m;", "", "", "status_code", "", "url", "Lh8/e;", "unknownFields", "<init>", "(ILjava/lang/String;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;Lh8/e;)Lcom/adguard/flm/protobuf/HttpStrict200Response;", "I", "getStatus_code", "Ljava/lang/String;", "getUrl", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HttpStrict200Response extends Message2 {
    public static final AbstractC5259q<HttpStrict200Response> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "statusCode", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String url;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(HttpStrict200Response.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<HttpStrict200Response>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.HttpStrict200Response$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public HttpStrict200Response decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                int iIntValue = 0;
                String strDecode = "";
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new HttpStrict200Response(iIntValue, strDecode, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        iIntValue = AbstractC5259q.UINT32.decode(reader).intValue();
                    } else if (iM14195j != 2) {
                        reader.m14201p(iM14195j);
                    } else {
                        strDecode = AbstractC5259q.STRING.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(HttpStrict200Response value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (value.getStatus_code() != 0) {
                    iM15459u += AbstractC5259q.UINT32.encodedSizeWithTag(1, Integer.valueOf(value.getStatus_code()));
                }
                return !Intrinsics.m19854a(value.getUrl(), "") ? iM15459u + AbstractC5259q.STRING.encodedSizeWithTag(2, value.getUrl()) : iM15459u;
            }

            @Override // com.squareup.wire.AbstractC5259q
            public HttpStrict200Response redact(HttpStrict200Response value) {
                Intrinsics.m19859f(value, "value");
                return HttpStrict200Response.copy$default(value, 0, null, ByteString2.f13770l, 3, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, HttpStrict200Response value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (value.getStatus_code() != 0) {
                    AbstractC5259q.UINT32.encodeWithTag(writer, 1, Integer.valueOf(value.getStatus_code()));
                }
                if (!Intrinsics.m19854a(value.getUrl(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 2, value.getUrl());
                }
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, HttpStrict200Response value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                if (!Intrinsics.m19854a(value.getUrl(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 2, value.getUrl());
                }
                if (value.getStatus_code() != 0) {
                    AbstractC5259q.UINT32.encodeWithTag(writer, 1, Integer.valueOf(value.getStatus_code()));
                }
            }
        };
    }

    public HttpStrict200Response() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ HttpStrict200Response copy$default(HttpStrict200Response httpStrict200Response, int i9, String str, ByteString2 byteString2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i9 = httpStrict200Response.status_code;
        }
        if ((i10 & 2) != 0) {
            str = httpStrict200Response.url;
        }
        if ((i10 & 4) != 0) {
            byteString2 = httpStrict200Response.unknownFields();
        }
        return httpStrict200Response.copy(i9, str, byteString2);
    }

    public final HttpStrict200Response copy(int status_code, String url, ByteString2 unknownFields) {
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new HttpStrict200Response(status_code, url, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof HttpStrict200Response)) {
            return false;
        }
        HttpStrict200Response httpStrict200Response = (HttpStrict200Response) other;
        return Intrinsics.m19854a(unknownFields(), httpStrict200Response.unknownFields()) && this.status_code == httpStrict200Response.status_code && Intrinsics.m19854a(this.url, httpStrict200Response.url);
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (((unknownFields().hashCode() * 37) + Integer.hashCode(this.status_code)) * 37) + this.url.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26510newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("status_code=" + this.status_code);
        arrayList.add("url=" + C0971d.m4155f(this.url));
        return _Collections.m21932v0(arrayList, ", ", "HttpStrict200Response{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ HttpStrict200Response(int i9, String str, ByteString2 byteString2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i9, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26510newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpStrict200Response(int i9, String url, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.status_code = i9;
        this.url = url;
    }
}
