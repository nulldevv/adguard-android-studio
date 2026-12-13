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

/* JADX INFO: compiled from: UpdateFilterError.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001e\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001f\u0010\u0017¨\u0006!"}, m19802d2 = {"Lcom/adguard/flm/protobuf/UpdateFilterError;", "Lcom/squareup/wire/m;", "", "", "filter_id", "", "message", "filter_url", "http_client_error", "Lh8/e;", "unknownFields", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lh8/e;)Lcom/adguard/flm/protobuf/UpdateFilterError;", "I", "getFilter_id", "Ljava/lang/String;", "getMessage", "getFilter_url", "getHttp_client_error", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class UpdateFilterError extends Message2 {
    public static final AbstractC5259q<UpdateFilterError> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "filterUrl", schemaIndex = 2, tag = 3)
    private final String filter_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "httpClientError", schemaIndex = 3, tag = 4)
    private final String http_client_error;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String message;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(UpdateFilterError.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<UpdateFilterError>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.UpdateFilterError$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public UpdateFilterError decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                String strDecode = "";
                String strDecode2 = null;
                int iIntValue = 0;
                String strDecode3 = null;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new UpdateFilterError(iIntValue, strDecode, strDecode2, strDecode3, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        iIntValue = AbstractC5259q.INT32.decode(reader).intValue();
                    } else if (iM14195j == 2) {
                        strDecode = AbstractC5259q.STRING.decode(reader);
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
            public int encodedSize(UpdateFilterError value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (value.getFilter_id() != 0) {
                    iM15459u += AbstractC5259q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics.m19854a(value.getMessage(), "")) {
                    iM15459u += AbstractC5259q.STRING.encodedSizeWithTag(2, value.getMessage());
                }
                AbstractC5259q<String> abstractC5259q = AbstractC5259q.STRING;
                return iM15459u + abstractC5259q.encodedSizeWithTag(3, value.getFilter_url()) + abstractC5259q.encodedSizeWithTag(4, value.getHttp_client_error());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public UpdateFilterError redact(UpdateFilterError value) {
                Intrinsics.m19859f(value, "value");
                return UpdateFilterError.copy$default(value, 0, null, null, null, ByteString2.f13770l, 15, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, UpdateFilterError value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics.m19854a(value.getMessage(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 2, value.getMessage());
                }
                AbstractC5259q<String> abstractC5259q = AbstractC5259q.STRING;
                abstractC5259q.encodeWithTag(writer, 3, value.getFilter_url());
                abstractC5259q.encodeWithTag(writer, 4, value.getHttp_client_error());
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, UpdateFilterError value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                AbstractC5259q<String> abstractC5259q = AbstractC5259q.STRING;
                abstractC5259q.encodeWithTag(writer, 4, value.getHttp_client_error());
                abstractC5259q.encodeWithTag(writer, 3, value.getFilter_url());
                if (!Intrinsics.m19854a(value.getMessage(), "")) {
                    abstractC5259q.encodeWithTag(writer, 2, value.getMessage());
                }
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public UpdateFilterError() {
        this(0, null, null, null, null, 31, null);
    }

    public static /* synthetic */ UpdateFilterError copy$default(UpdateFilterError updateFilterError, int i9, String str, String str2, String str3, ByteString2 byteString2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i9 = updateFilterError.filter_id;
        }
        if ((i10 & 2) != 0) {
            str = updateFilterError.message;
        }
        String str4 = str;
        if ((i10 & 4) != 0) {
            str2 = updateFilterError.filter_url;
        }
        String str5 = str2;
        if ((i10 & 8) != 0) {
            str3 = updateFilterError.http_client_error;
        }
        String str6 = str3;
        if ((i10 & 16) != 0) {
            byteString2 = updateFilterError.unknownFields();
        }
        return updateFilterError.copy(i9, str4, str5, str6, byteString2);
    }

    public final UpdateFilterError copy(int filter_id, String message, String filter_url, String http_client_error, ByteString2 unknownFields) {
        Intrinsics.m19859f(message, "message");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new UpdateFilterError(filter_id, message, filter_url, http_client_error, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof UpdateFilterError)) {
            return false;
        }
        UpdateFilterError updateFilterError = (UpdateFilterError) other;
        return Intrinsics.m19854a(unknownFields(), updateFilterError.unknownFields()) && this.filter_id == updateFilterError.filter_id && Intrinsics.m19854a(this.message, updateFilterError.message) && Intrinsics.m19854a(this.filter_url, updateFilterError.filter_url) && Intrinsics.m19854a(this.http_client_error, updateFilterError.http_client_error);
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public final String getFilter_url() {
        return this.filter_url;
    }

    public final String getHttp_client_error() {
        return this.http_client_error;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = ((((unknownFields().hashCode() * 37) + Integer.hashCode(this.filter_id)) * 37) + this.message.hashCode()) * 37;
        String str = this.filter_url;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.http_client_error;
        int iHashCode3 = iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26537newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        arrayList.add("message=" + C0971d.m4155f(this.message));
        String str = this.filter_url;
        if (str != null) {
            arrayList.add("filter_url=" + C0971d.m4155f(str));
        }
        String str2 = this.http_client_error;
        if (str2 != null) {
            arrayList.add("http_client_error=" + C0971d.m4155f(str2));
        }
        return _Collections.m21932v0(arrayList, ", ", "UpdateFilterError{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ UpdateFilterError(int i9, String str, String str2, String str3, ByteString2 byteString2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i9, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) == 0 ? str3 : null, (i10 & 16) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26537newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateFilterError(int i9, String message, String str, String str2, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(message, "message");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.filter_id = i9;
        this.message = message;
        this.filter_url = str;
        this.http_client_error = str2;
    }
}
