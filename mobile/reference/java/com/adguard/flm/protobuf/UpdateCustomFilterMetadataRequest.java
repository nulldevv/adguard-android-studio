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

/* JADX INFO: compiled from: UpdateCustomFilterMetadataRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0011\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\b\u0010\u001e¨\u0006 "}, m34209d2 = {"Lcom/adguard/flm/protobuf/UpdateCustomFilterMetadataRequest;", "Lcom/squareup/wire/m;", "", "", "filter_id", "", "title", "", "is_trusted", "LZ8/e;", "unknownFields", "<init>", "(ILjava/lang/String;ZLZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;ZLZ8/e;)Lcom/adguard/flm/protobuf/UpdateCustomFilterMetadataRequest;", "I", "getFilter_id", "Ljava/lang/String;", "getTitle", "Z", "()Z", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpdateCustomFilterMetadataRequest extends Message2 {
    public static final AbstractC7871q<UpdateCustomFilterMetadataRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_trusted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String title;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(UpdateCustomFilterMetadataRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<UpdateCustomFilterMetadataRequest>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.UpdateCustomFilterMetadataRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public UpdateCustomFilterMetadataRequest decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                int iIntValue = 0;
                String strDecode = "";
                boolean zBooleanValue = false;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new UpdateCustomFilterMetadataRequest(iIntValue, strDecode, zBooleanValue, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                    } else if (iM26270j == 2) {
                        strDecode = AbstractC7871q.STRING.decode(reader);
                    } else if (iM26270j != 3) {
                        reader.m26276p(iM26270j);
                    } else {
                        zBooleanValue = AbstractC7871q.BOOL.decode(reader).booleanValue();
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(UpdateCustomFilterMetadataRequest value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getFilter_id() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics3.m34262b(value.getTitle(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(2, value.getTitle());
                }
                return value.getIs_trusted() ? iM14179u + AbstractC7871q.BOOL.encodedSizeWithTag(3, Boolean.valueOf(value.getIs_trusted())) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public UpdateCustomFilterMetadataRequest redact(UpdateCustomFilterMetadataRequest value) {
                Intrinsics3.m34267g(value, "value");
                return UpdateCustomFilterMetadataRequest.copy$default(value, 0, null, false, ByteString.f12757l, 7, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, UpdateCustomFilterMetadataRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics3.m34262b(value.getTitle(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getTitle());
                }
                if (value.getIs_trusted()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIs_trusted()));
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, UpdateCustomFilterMetadataRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (value.getIs_trusted()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIs_trusted()));
                }
                if (!Intrinsics3.m34262b(value.getTitle(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getTitle());
                }
                if (value.getFilter_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public UpdateCustomFilterMetadataRequest() {
        this(0, null, false, null, 15, null);
    }

    public static /* synthetic */ UpdateCustomFilterMetadataRequest copy$default(UpdateCustomFilterMetadataRequest updateCustomFilterMetadataRequest, int i10, String str, boolean z9, ByteString byteString, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = updateCustomFilterMetadataRequest.filter_id;
        }
        if ((i11 & 2) != 0) {
            str = updateCustomFilterMetadataRequest.title;
        }
        if ((i11 & 4) != 0) {
            z9 = updateCustomFilterMetadataRequest.is_trusted;
        }
        if ((i11 & 8) != 0) {
            byteString = updateCustomFilterMetadataRequest.unknownFields();
        }
        return updateCustomFilterMetadataRequest.copy(i10, str, z9, byteString);
    }

    public final UpdateCustomFilterMetadataRequest copy(int filter_id, String title, boolean is_trusted, ByteString unknownFields) {
        Intrinsics3.m34267g(title, "title");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new UpdateCustomFilterMetadataRequest(filter_id, title, is_trusted, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof UpdateCustomFilterMetadataRequest)) {
            return false;
        }
        UpdateCustomFilterMetadataRequest updateCustomFilterMetadataRequest = (UpdateCustomFilterMetadataRequest) other;
        return Intrinsics3.m34262b(unknownFields(), updateCustomFilterMetadataRequest.unknownFields()) && this.filter_id == updateCustomFilterMetadataRequest.filter_id && Intrinsics3.m34262b(this.title, updateCustomFilterMetadataRequest.title) && this.is_trusted == updateCustomFilterMetadataRequest.is_trusted;
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((((unknownFields().hashCode() * 37) + Integer.hashCode(this.filter_id)) * 37) + this.title.hashCode()) * 37) + Boolean.hashCode(this.is_trusted);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_trusted, reason: from getter */
    public final boolean getIs_trusted() {
        return this.is_trusted;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m41010newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        arrayList.add("title=" + C0482d.m2954f(this.title));
        arrayList.add("is_trusted=" + this.is_trusted);
        return _Collections.m28223u0(arrayList, ", ", "UpdateCustomFilterMetadataRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ UpdateCustomFilterMetadataRequest(int i10, String str, boolean z9, ByteString byteString, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? false : z9, (i11 & 8) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m41010newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateCustomFilterMetadataRequest(int i10, String title, boolean z9, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(title, "title");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.filter_id = i10;
        this.title = title;
        this.is_trusted = z9;
    }
}
