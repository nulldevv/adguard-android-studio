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

/* JADX INFO: compiled from: UpdateCustomFilterMetadataRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0011\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\b\u0010\u001e¨\u0006 "}, m19802d2 = {"Lcom/adguard/flm/protobuf/UpdateCustomFilterMetadataRequest;", "Lcom/squareup/wire/m;", "", "", "filter_id", "", "title", "", "is_trusted", "Lh8/e;", "unknownFields", "<init>", "(ILjava/lang/String;ZLh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;ZLh8/e;)Lcom/adguard/flm/protobuf/UpdateCustomFilterMetadataRequest;", "I", "getFilter_id", "Ljava/lang/String;", "getTitle", "Z", "()Z", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class UpdateCustomFilterMetadataRequest extends Message2 {
    public static final AbstractC5259q<UpdateCustomFilterMetadataRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int filter_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_trusted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String title;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(UpdateCustomFilterMetadataRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<UpdateCustomFilterMetadataRequest>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.UpdateCustomFilterMetadataRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public UpdateCustomFilterMetadataRequest decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                int iIntValue = 0;
                String strDecode = "";
                boolean zBooleanValue = false;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new UpdateCustomFilterMetadataRequest(iIntValue, strDecode, zBooleanValue, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        iIntValue = AbstractC5259q.INT32.decode(reader).intValue();
                    } else if (iM14195j == 2) {
                        strDecode = AbstractC5259q.STRING.decode(reader);
                    } else if (iM14195j != 3) {
                        reader.m14201p(iM14195j);
                    } else {
                        zBooleanValue = AbstractC5259q.BOOL.decode(reader).booleanValue();
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(UpdateCustomFilterMetadataRequest value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (value.getFilter_id() != 0) {
                    iM15459u += AbstractC5259q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics.m19854a(value.getTitle(), "")) {
                    iM15459u += AbstractC5259q.STRING.encodedSizeWithTag(2, value.getTitle());
                }
                return value.getIs_trusted() ? iM15459u + AbstractC5259q.BOOL.encodedSizeWithTag(3, Boolean.valueOf(value.getIs_trusted())) : iM15459u;
            }

            @Override // com.squareup.wire.AbstractC5259q
            public UpdateCustomFilterMetadataRequest redact(UpdateCustomFilterMetadataRequest value) {
                Intrinsics.m19859f(value, "value");
                return UpdateCustomFilterMetadataRequest.copy$default(value, 0, null, false, ByteString2.f13770l, 7, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, UpdateCustomFilterMetadataRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
                if (!Intrinsics.m19854a(value.getTitle(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 2, value.getTitle());
                }
                if (value.getIs_trusted()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIs_trusted()));
                }
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, UpdateCustomFilterMetadataRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                if (value.getIs_trusted()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIs_trusted()));
                }
                if (!Intrinsics.m19854a(value.getTitle(), "")) {
                    AbstractC5259q.STRING.encodeWithTag(writer, 2, value.getTitle());
                }
                if (value.getFilter_id() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFilter_id()));
                }
            }
        };
    }

    public UpdateCustomFilterMetadataRequest() {
        this(0, null, false, null, 15, null);
    }

    public static /* synthetic */ UpdateCustomFilterMetadataRequest copy$default(UpdateCustomFilterMetadataRequest updateCustomFilterMetadataRequest, int i9, String str, boolean z9, ByteString2 byteString2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i9 = updateCustomFilterMetadataRequest.filter_id;
        }
        if ((i10 & 2) != 0) {
            str = updateCustomFilterMetadataRequest.title;
        }
        if ((i10 & 4) != 0) {
            z9 = updateCustomFilterMetadataRequest.is_trusted;
        }
        if ((i10 & 8) != 0) {
            byteString2 = updateCustomFilterMetadataRequest.unknownFields();
        }
        return updateCustomFilterMetadataRequest.copy(i9, str, z9, byteString2);
    }

    public final UpdateCustomFilterMetadataRequest copy(int filter_id, String title, boolean is_trusted, ByteString2 unknownFields) {
        Intrinsics.m19859f(title, "title");
        Intrinsics.m19859f(unknownFields, "unknownFields");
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
        return Intrinsics.m19854a(unknownFields(), updateCustomFilterMetadataRequest.unknownFields()) && this.filter_id == updateCustomFilterMetadataRequest.filter_id && Intrinsics.m19854a(this.title, updateCustomFilterMetadataRequest.title) && this.is_trusted == updateCustomFilterMetadataRequest.is_trusted;
    }

    public final int getFilter_id() {
        return this.filter_id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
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
        return (Message2.a) m26535newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_id=" + this.filter_id);
        arrayList.add("title=" + C0971d.m4155f(this.title));
        arrayList.add("is_trusted=" + this.is_trusted);
        return _Collections.m21932v0(arrayList, ", ", "UpdateCustomFilterMetadataRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ UpdateCustomFilterMetadataRequest(int i9, String str, boolean z9, ByteString2 byteString2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i9, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? false : z9, (i10 & 8) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26535newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateCustomFilterMetadataRequest(int i9, String title, boolean z9, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(title, "title");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.filter_id = i9;
        this.title = title;
        this.is_trusted = z9;
    }
}
