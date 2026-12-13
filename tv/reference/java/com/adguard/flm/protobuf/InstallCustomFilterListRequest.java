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

/* JADX INFO: compiled from: InstallCustomFilterListRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u0006\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001e\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001f\u0010\u0017¨\u0006!"}, m19802d2 = {"Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;", "Lcom/squareup/wire/m;", "", "", "download_url", "", "is_trusted", "title", "description", "Lh8/e;", "unknownFields", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;)Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;", "Ljava/lang/String;", "getDownload_url", "Z", "()Z", "getTitle", "getDescription", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class InstallCustomFilterListRequest extends Message2 {
    public static final AbstractC5259q<InstallCustomFilterListRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 3, tag = 4)
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "downloadUrl", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final String download_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean is_trusted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 2, tag = 3)
    private final String title;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(InstallCustomFilterListRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<InstallCustomFilterListRequest>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.InstallCustomFilterListRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public InstallCustomFilterListRequest decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                String strDecode = "";
                String strDecode2 = null;
                boolean zBooleanValue = false;
                String strDecode3 = null;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new InstallCustomFilterListRequest(strDecode, zBooleanValue, strDecode2, strDecode3, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        strDecode = AbstractC5259q.STRING.decode(reader);
                    } else if (iM14195j == 2) {
                        zBooleanValue = AbstractC5259q.BOOL.decode(reader).booleanValue();
                    } else if (iM14195j == 3) {
                        strDecode2 = AbstractC5259q.STRING.decode(reader);
                    } else if (iM14195j != 4) {
                        reader.m14201p(iM14195j);
                    } else {
                        strDecode3 = AbstractC5259q.STRING.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(InstallCustomFilterListRequest value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (!Intrinsics.m19854a(value.getDownload_url(), "")) {
                    iM15459u += AbstractC5259q.STRING.encodedSizeWithTag(1, value.getDownload_url());
                }
                if (value.getIs_trusted()) {
                    iM15459u += AbstractC5259q.BOOL.encodedSizeWithTag(2, Boolean.valueOf(value.getIs_trusted()));
                }
                AbstractC5259q<String> abstractC5259q = AbstractC5259q.STRING;
                return iM15459u + abstractC5259q.encodedSizeWithTag(3, value.getTitle()) + abstractC5259q.encodedSizeWithTag(4, value.getDescription());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public InstallCustomFilterListRequest redact(InstallCustomFilterListRequest value) {
                Intrinsics.m19859f(value, "value");
                return InstallCustomFilterListRequest.copy$default(value, null, false, null, null, ByteString2.f13770l, 15, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, InstallCustomFilterListRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (!Intrinsics.m19854a(value.getDownload_url(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 1, value.getDownload_url());
                }
                if (value.getIs_trusted()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 2, Boolean.valueOf(value.getIs_trusted()));
                }
                AbstractC5259q<String> abstractC5259q = AbstractC5259q.STRING;
                abstractC5259q.encodeWithTag(writer, 3, value.getTitle());
                abstractC5259q.encodeWithTag(writer, 4, value.getDescription());
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, InstallCustomFilterListRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                AbstractC5259q<String> abstractC5259q = AbstractC5259q.STRING;
                abstractC5259q.encodeWithTag(writer, 4, value.getDescription());
                abstractC5259q.encodeWithTag(writer, 3, value.getTitle());
                if (value.getIs_trusted()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 2, Boolean.valueOf(value.getIs_trusted()));
                }
                if (Intrinsics.m19854a(value.getDownload_url(), "")) {
                    return;
                }
                abstractC5259q.encodeWithTag(writer, 1, value.getDownload_url());
            }
        };
    }

    public InstallCustomFilterListRequest() {
        this(null, false, null, null, null, 31, null);
    }

    public static /* synthetic */ InstallCustomFilterListRequest copy$default(InstallCustomFilterListRequest installCustomFilterListRequest, String str, boolean z9, String str2, String str3, ByteString2 byteString2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = installCustomFilterListRequest.download_url;
        }
        if ((i9 & 2) != 0) {
            z9 = installCustomFilterListRequest.is_trusted;
        }
        boolean z10 = z9;
        if ((i9 & 4) != 0) {
            str2 = installCustomFilterListRequest.title;
        }
        String str4 = str2;
        if ((i9 & 8) != 0) {
            str3 = installCustomFilterListRequest.description;
        }
        String str5 = str3;
        if ((i9 & 16) != 0) {
            byteString2 = installCustomFilterListRequest.unknownFields();
        }
        return installCustomFilterListRequest.copy(str, z10, str4, str5, byteString2);
    }

    public final InstallCustomFilterListRequest copy(String download_url, boolean is_trusted, String title, String description, ByteString2 unknownFields) {
        Intrinsics.m19859f(download_url, "download_url");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new InstallCustomFilterListRequest(download_url, is_trusted, title, description, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof InstallCustomFilterListRequest)) {
            return false;
        }
        InstallCustomFilterListRequest installCustomFilterListRequest = (InstallCustomFilterListRequest) other;
        return Intrinsics.m19854a(unknownFields(), installCustomFilterListRequest.unknownFields()) && Intrinsics.m19854a(this.download_url, installCustomFilterListRequest.download_url) && this.is_trusted == installCustomFilterListRequest.is_trusted && Intrinsics.m19854a(this.title, installCustomFilterListRequest.title) && Intrinsics.m19854a(this.description, installCustomFilterListRequest.description);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDownload_url() {
        return this.download_url;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = ((((unknownFields().hashCode() * 37) + this.download_url.hashCode()) * 37) + Boolean.hashCode(this.is_trusted)) * 37;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.description;
        int iHashCode3 = iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: is_trusted, reason: from getter */
    public final boolean getIs_trusted() {
        return this.is_trusted;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26513newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("download_url=" + C0971d.m4155f(this.download_url));
        arrayList.add("is_trusted=" + this.is_trusted);
        String str = this.title;
        if (str != null) {
            arrayList.add("title=" + C0971d.m4155f(str));
        }
        String str2 = this.description;
        if (str2 != null) {
            arrayList.add("description=" + C0971d.m4155f(str2));
        }
        return _Collections.m21932v0(arrayList, ", ", "InstallCustomFilterListRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ InstallCustomFilterListRequest(String str, boolean z9, String str2, String str3, ByteString2 byteString2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? false : z9, (i9 & 4) != 0 ? null : str2, (i9 & 8) == 0 ? str3 : null, (i9 & 16) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26513newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstallCustomFilterListRequest(String download_url, boolean z9, String str, String str2, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(download_url, "download_url");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.download_url = download_url;
        this.is_trusted = z9;
        this.title = str;
        this.description = str2;
    }
}
