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

/* JADX INFO: compiled from: InstallCustomFilterFromStringRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u0000 (2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B[\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJa\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b\b\u0010$R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b\t\u0010$R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b%\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b&\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b'\u0010\u001b¨\u0006)"}, m19802d2 = {"Lcom/adguard/flm/protobuf/InstallCustomFilterFromStringRequest;", "Lcom/squareup/wire/m;", "", "", "download_url", "", "last_download_time", "", "is_enabled", "is_trusted", "filter_body", "custom_title", "custom_description", "Lh8/e;", "unknownFields", "<init>", "(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lh8/e;)Lcom/adguard/flm/protobuf/InstallCustomFilterFromStringRequest;", "Ljava/lang/String;", "getDownload_url", "J", "getLast_download_time", "()J", "Z", "()Z", "getFilter_body", "getCustom_title", "getCustom_description", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class InstallCustomFilterFromStringRequest extends Message2 {
    public static final AbstractC5259q<InstallCustomFilterFromStringRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "customDescription", schemaIndex = 6, tag = 7)
    private final String custom_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "customTitle", schemaIndex = 5, tag = 6)
    private final String custom_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "downloadUrl", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final String download_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "filterBody", label = WireField.a.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final String filter_body;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isEnabled", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted", label = WireField.a.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean is_trusted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "lastDownloadTime", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long last_download_time;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(InstallCustomFilterFromStringRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<InstallCustomFilterFromStringRequest>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.InstallCustomFilterFromStringRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public InstallCustomFilterFromStringRequest decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                String strDecode = "";
                boolean zBooleanValue = false;
                boolean zBooleanValue2 = false;
                String strDecode2 = null;
                long jLongValue = 0;
                String strDecode3 = null;
                String strDecode4 = "";
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new InstallCustomFilterFromStringRequest(strDecode, jLongValue, zBooleanValue, zBooleanValue2, strDecode4, strDecode3, strDecode2, reader.m14191f(jM14190e));
                    }
                    switch (iM14195j) {
                        case 1:
                            strDecode = AbstractC5259q.STRING.decode(reader);
                            break;
                        case 2:
                            jLongValue = AbstractC5259q.INT64.decode(reader).longValue();
                            break;
                        case 3:
                            zBooleanValue = AbstractC5259q.BOOL.decode(reader).booleanValue();
                            break;
                        case 4:
                            zBooleanValue2 = AbstractC5259q.BOOL.decode(reader).booleanValue();
                            break;
                        case 5:
                            strDecode4 = AbstractC5259q.STRING.decode(reader);
                            break;
                        case 6:
                            strDecode3 = AbstractC5259q.STRING.decode(reader);
                            break;
                        case 7:
                            strDecode2 = AbstractC5259q.STRING.decode(reader);
                            break;
                        default:
                            reader.m14201p(iM14195j);
                            break;
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(InstallCustomFilterFromStringRequest value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (!Intrinsics.m19854a(value.getDownload_url(), "")) {
                    iM15459u += AbstractC5259q.STRING.encodedSizeWithTag(1, value.getDownload_url());
                }
                if (value.getLast_download_time() != 0) {
                    iM15459u += AbstractC5259q.INT64.encodedSizeWithTag(2, Long.valueOf(value.getLast_download_time()));
                }
                if (value.getIs_enabled()) {
                    iM15459u += AbstractC5259q.BOOL.encodedSizeWithTag(3, Boolean.valueOf(value.getIs_enabled()));
                }
                if (value.getIs_trusted()) {
                    iM15459u += AbstractC5259q.BOOL.encodedSizeWithTag(4, Boolean.valueOf(value.getIs_trusted()));
                }
                if (!Intrinsics.m19854a(value.getFilter_body(), "")) {
                    iM15459u += AbstractC5259q.STRING.encodedSizeWithTag(5, value.getFilter_body());
                }
                AbstractC5259q<String> abstractC5259q = AbstractC5259q.STRING;
                return iM15459u + abstractC5259q.encodedSizeWithTag(6, value.getCustom_title()) + abstractC5259q.encodedSizeWithTag(7, value.getCustom_description());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public InstallCustomFilterFromStringRequest redact(InstallCustomFilterFromStringRequest value) {
                Intrinsics.m19859f(value, "value");
                return value.copy((127 & 1) != 0 ? value.download_url : null, (127 & 2) != 0 ? value.last_download_time : 0L, (127 & 4) != 0 ? value.is_enabled : false, (127 & 8) != 0 ? value.is_trusted : false, (127 & 16) != 0 ? value.filter_body : null, (127 & 32) != 0 ? value.custom_title : null, (127 & 64) != 0 ? value.custom_description : null, (127 & 128) != 0 ? value.unknownFields() : ByteString2.f13770l);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, InstallCustomFilterFromStringRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (!Intrinsics.m19854a(value.getDownload_url(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 1, value.getDownload_url());
                }
                if (value.getLast_download_time() != 0) {
                    AbstractC5259q.INT64.encodeWithTag(writer, 2, Long.valueOf(value.getLast_download_time()));
                }
                if (value.getIs_enabled()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIs_enabled()));
                }
                if (value.getIs_trusted()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 4, Boolean.valueOf(value.getIs_trusted()));
                }
                if (!Intrinsics.m19854a(value.getFilter_body(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 5, value.getFilter_body());
                }
                AbstractC5259q<String> abstractC5259q = AbstractC5259q.STRING;
                abstractC5259q.encodeWithTag(writer, 6, value.getCustom_title());
                abstractC5259q.encodeWithTag(writer, 7, value.getCustom_description());
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, InstallCustomFilterFromStringRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                AbstractC5259q<String> abstractC5259q = AbstractC5259q.STRING;
                abstractC5259q.encodeWithTag(writer, 7, value.getCustom_description());
                abstractC5259q.encodeWithTag(writer, 6, value.getCustom_title());
                if (!Intrinsics.m19854a(value.getFilter_body(), "")) {
                    abstractC5259q.encodeWithTag(writer, 5, value.getFilter_body());
                }
                if (value.getIs_trusted()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 4, Boolean.valueOf(value.getIs_trusted()));
                }
                if (value.getIs_enabled()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIs_enabled()));
                }
                if (value.getLast_download_time() != 0) {
                    AbstractC5259q.INT64.encodeWithTag(writer, 2, Long.valueOf(value.getLast_download_time()));
                }
                if (Intrinsics.m19854a(value.getDownload_url(), "")) {
                    return;
                }
                abstractC5259q.encodeWithTag(writer, 1, value.getDownload_url());
            }
        };
    }

    public InstallCustomFilterFromStringRequest() {
        this(null, 0L, false, false, null, null, null, null, 255, null);
    }

    public final InstallCustomFilterFromStringRequest copy(String download_url, long last_download_time, boolean is_enabled, boolean is_trusted, String filter_body, String custom_title, String custom_description, ByteString2 unknownFields) {
        Intrinsics.m19859f(download_url, "download_url");
        Intrinsics.m19859f(filter_body, "filter_body");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new InstallCustomFilterFromStringRequest(download_url, last_download_time, is_enabled, is_trusted, filter_body, custom_title, custom_description, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof InstallCustomFilterFromStringRequest)) {
            return false;
        }
        InstallCustomFilterFromStringRequest installCustomFilterFromStringRequest = (InstallCustomFilterFromStringRequest) other;
        return Intrinsics.m19854a(unknownFields(), installCustomFilterFromStringRequest.unknownFields()) && Intrinsics.m19854a(this.download_url, installCustomFilterFromStringRequest.download_url) && this.last_download_time == installCustomFilterFromStringRequest.last_download_time && this.is_enabled == installCustomFilterFromStringRequest.is_enabled && this.is_trusted == installCustomFilterFromStringRequest.is_trusted && Intrinsics.m19854a(this.filter_body, installCustomFilterFromStringRequest.filter_body) && Intrinsics.m19854a(this.custom_title, installCustomFilterFromStringRequest.custom_title) && Intrinsics.m19854a(this.custom_description, installCustomFilterFromStringRequest.custom_description);
    }

    public final String getCustom_description() {
        return this.custom_description;
    }

    public final String getCustom_title() {
        return this.custom_title;
    }

    public final String getDownload_url() {
        return this.download_url;
    }

    public final String getFilter_body() {
        return this.filter_body;
    }

    public final long getLast_download_time() {
        return this.last_download_time;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = ((((((((((unknownFields().hashCode() * 37) + this.download_url.hashCode()) * 37) + Long.hashCode(this.last_download_time)) * 37) + Boolean.hashCode(this.is_enabled)) * 37) + Boolean.hashCode(this.is_trusted)) * 37) + this.filter_body.hashCode()) * 37;
        String str = this.custom_title;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.custom_description;
        int iHashCode3 = iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: is_enabled, reason: from getter */
    public final boolean getIs_enabled() {
        return this.is_enabled;
    }

    /* JADX INFO: renamed from: is_trusted, reason: from getter */
    public final boolean getIs_trusted() {
        return this.is_trusted;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26511newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("download_url=" + C0971d.m4155f(this.download_url));
        arrayList.add("last_download_time=" + this.last_download_time);
        arrayList.add("is_enabled=" + this.is_enabled);
        arrayList.add("is_trusted=" + this.is_trusted);
        arrayList.add("filter_body=" + C0971d.m4155f(this.filter_body));
        String str = this.custom_title;
        if (str != null) {
            arrayList.add("custom_title=" + C0971d.m4155f(str));
        }
        String str2 = this.custom_description;
        if (str2 != null) {
            arrayList.add("custom_description=" + C0971d.m4155f(str2));
        }
        return _Collections.m21932v0(arrayList, ", ", "InstallCustomFilterFromStringRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ InstallCustomFilterFromStringRequest(String str, long j9, boolean z9, boolean z10, String str2, String str3, String str4, ByteString2 byteString2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? 0L : j9, (i9 & 4) != 0 ? false : z9, (i9 & 8) == 0 ? z10 : false, (i9 & 16) == 0 ? str2 : "", (i9 & 32) != 0 ? null : str3, (i9 & 64) == 0 ? str4 : null, (i9 & 128) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26511newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstallCustomFilterFromStringRequest(String download_url, long j9, boolean z9, boolean z10, String filter_body, String str, String str2, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(download_url, "download_url");
        Intrinsics.m19859f(filter_body, "filter_body");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.download_url = download_url;
        this.last_download_time = j9;
        this.is_enabled = z9;
        this.is_trusted = z10;
        this.filter_body = filter_body;
        this.custom_title = str;
        this.custom_description = str2;
    }
}
