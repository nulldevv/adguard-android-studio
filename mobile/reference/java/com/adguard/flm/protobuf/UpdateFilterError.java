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

/* JADX INFO: compiled from: UpdateFilterError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001e\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001f\u0010\u0017¨\u0006!"}, m34209d2 = {"Lcom/adguard/flm/protobuf/UpdateFilterError;", "Lcom/squareup/wire/m;", "", "", "filter_id", "", "message", "filter_url", "http_client_error", "LZ8/e;", "unknownFields", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LZ8/e;)Lcom/adguard/flm/protobuf/UpdateFilterError;", "I", "getFilter_id", "Ljava/lang/String;", "getMessage", "getFilter_url", "getHttp_client_error", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpdateFilterError extends Message2 {
    public static final AbstractC7871q<UpdateFilterError> ADAPTER;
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
        final KClass kClassM34216b = Reflection.m34216b(UpdateFilterError.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<UpdateFilterError>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.UpdateFilterError$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public UpdateFilterError decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                String strDecode = "";
                String strDecode2 = null;
                int iIntValue = 0;
                String strDecode3 = null;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new UpdateFilterError(iIntValue, strDecode, strDecode2, strDecode3, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                    } else if (iM26270j == 2) {
                        strDecode = AbstractC7871q.STRING.decode(reader);
                    } else if (iM26270j == 3) {
                        strDecode2 = AbstractC7871q.STRING.decode(reader);
                    } else if (iM26270j != 4) {
                        reader.m26276p(iM26270j);
                    } else {
                        strDecode3 = AbstractC7871q.STRING.decode(reader);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(UpdateFilterError value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getFilter_id() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics3.m34262b(value.getMessage(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(2, value.getMessage());
                }
                AbstractC7871q<String> abstractC7871q = AbstractC7871q.STRING;
                return iM14179u + abstractC7871q.encodedSizeWithTag(3, value.getFilter_url()) + abstractC7871q.encodedSizeWithTag(4, value.getHttp_client_error());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public UpdateFilterError redact(UpdateFilterError value) {
                Intrinsics3.m34267g(value, "value");
                return UpdateFilterError.copy$default(value, 0, null, null, null, ByteString.f12757l, 15, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, UpdateFilterError value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics3.m34262b(value.getMessage(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getMessage());
                }
                AbstractC7871q<String> abstractC7871q = AbstractC7871q.STRING;
                abstractC7871q.encodeWithTag(writer, 3, value.getFilter_url());
                abstractC7871q.encodeWithTag(writer, 4, value.getHttp_client_error());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, UpdateFilterError value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                AbstractC7871q<String> abstractC7871q = AbstractC7871q.STRING;
                abstractC7871q.encodeWithTag(writer, 4, value.getHttp_client_error());
                abstractC7871q.encodeWithTag(writer, 3, value.getFilter_url());
                if (!Intrinsics3.m34262b(value.getMessage(), "")) {
                    abstractC7871q.encodeWithTag(writer, 2, value.getMessage());
                }
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public UpdateFilterError() {
        this(0, null, null, null, null, 31, null);
    }

    public static /* synthetic */ UpdateFilterError copy$default(UpdateFilterError updateFilterError, int i10, String str, String str2, String str3, ByteString byteString, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = updateFilterError.filter_id;
        }
        if ((i11 & 2) != 0) {
            str = updateFilterError.message;
        }
        String str4 = str;
        if ((i11 & 4) != 0) {
            str2 = updateFilterError.filter_url;
        }
        String str5 = str2;
        if ((i11 & 8) != 0) {
            str3 = updateFilterError.http_client_error;
        }
        String str6 = str3;
        if ((i11 & 16) != 0) {
            byteString = updateFilterError.unknownFields();
        }
        return updateFilterError.copy(i10, str4, str5, str6, byteString);
    }

    public final UpdateFilterError copy(int filter_id, String message, String filter_url, String http_client_error, ByteString unknownFields) {
        Intrinsics3.m34267g(message, "message");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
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
        return Intrinsics3.m34262b(unknownFields(), updateFilterError.unknownFields()) && this.filter_id == updateFilterError.filter_id && Intrinsics3.m34262b(this.message, updateFilterError.message) && Intrinsics3.m34262b(this.filter_url, updateFilterError.filter_url) && Intrinsics3.m34262b(this.http_client_error, updateFilterError.http_client_error);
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
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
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
        return (Message2.a) m41012newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        arrayList.add("message=" + C0482d.m2954f(this.message));
        String str = this.filter_url;
        if (str != null) {
            arrayList.add("filter_url=" + C0482d.m2954f(str));
        }
        String str2 = this.http_client_error;
        if (str2 != null) {
            arrayList.add("http_client_error=" + C0482d.m2954f(str2));
        }
        return _Collections.m28223u0(arrayList, ", ", "UpdateFilterError{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ UpdateFilterError(int i10, String str, String str2, String str3, ByteString byteString, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) == 0 ? str3 : null, (i11 & 16) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m41012newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateFilterError(int i10, String message, String str, String str2, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(message, "message");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.filter_id = i10;
        this.message = message;
        this.filter_url = str;
        this.http_client_error = str2;
    }
}
