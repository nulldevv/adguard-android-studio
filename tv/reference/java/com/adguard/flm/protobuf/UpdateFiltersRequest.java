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
import p328h8.ByteString2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: UpdateFiltersRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b¨\u0006 "}, m19802d2 = {"Lcom/adguard/flm/protobuf/UpdateFiltersRequest;", "Lcom/squareup/wire/m;", "", "", "ignore_filters_expiration", "", "loose_timeout", "ignore_filters_status", "Lh8/e;", "unknownFields", "<init>", "(ZIZLh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(ZIZLh8/e;)Lcom/adguard/flm/protobuf/UpdateFiltersRequest;", "Z", "getIgnore_filters_expiration", "()Z", "I", "getLoose_timeout", "getIgnore_filters_status", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class UpdateFiltersRequest extends Message2 {
    public static final AbstractC5259q<UpdateFiltersRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "ignoreFiltersExpiration", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean ignore_filters_expiration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "ignoreFiltersStatus", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean ignore_filters_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "looseTimeout", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int loose_timeout;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(UpdateFiltersRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<UpdateFiltersRequest>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.UpdateFiltersRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public UpdateFiltersRequest decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                boolean zBooleanValue = false;
                int iIntValue = 0;
                boolean zBooleanValue2 = false;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new UpdateFiltersRequest(zBooleanValue, iIntValue, zBooleanValue2, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        zBooleanValue = AbstractC5259q.BOOL.decode(reader).booleanValue();
                    } else if (iM14195j == 2) {
                        iIntValue = AbstractC5259q.INT32.decode(reader).intValue();
                    } else if (iM14195j != 3) {
                        reader.m14201p(iM14195j);
                    } else {
                        zBooleanValue2 = AbstractC5259q.BOOL.decode(reader).booleanValue();
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(UpdateFiltersRequest value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                if (value.getIgnore_filters_expiration()) {
                    iM15459u += AbstractC5259q.BOOL.encodedSizeWithTag(1, Boolean.valueOf(value.getIgnore_filters_expiration()));
                }
                if (value.getLoose_timeout() != 0) {
                    iM15459u += AbstractC5259q.INT32.encodedSizeWithTag(2, Integer.valueOf(value.getLoose_timeout()));
                }
                return value.getIgnore_filters_status() ? iM15459u + AbstractC5259q.BOOL.encodedSizeWithTag(3, Boolean.valueOf(value.getIgnore_filters_status())) : iM15459u;
            }

            @Override // com.squareup.wire.AbstractC5259q
            public UpdateFiltersRequest redact(UpdateFiltersRequest value) {
                Intrinsics.m19859f(value, "value");
                return UpdateFiltersRequest.copy$default(value, false, 0, false, ByteString2.f13770l, 7, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, UpdateFiltersRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (value.getIgnore_filters_expiration()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 1, Boolean.valueOf(value.getIgnore_filters_expiration()));
                }
                if (value.getLoose_timeout() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getLoose_timeout()));
                }
                if (value.getIgnore_filters_status()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIgnore_filters_status()));
                }
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, UpdateFiltersRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                if (value.getIgnore_filters_status()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIgnore_filters_status()));
                }
                if (value.getLoose_timeout() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getLoose_timeout()));
                }
                if (value.getIgnore_filters_expiration()) {
                    AbstractC5259q.BOOL.encodeWithTag(writer, 1, Boolean.valueOf(value.getIgnore_filters_expiration()));
                }
            }
        };
    }

    public UpdateFiltersRequest() {
        this(false, 0, false, null, 15, null);
    }

    public static /* synthetic */ UpdateFiltersRequest copy$default(UpdateFiltersRequest updateFiltersRequest, boolean z9, int i9, boolean z10, ByteString2 byteString2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = updateFiltersRequest.ignore_filters_expiration;
        }
        if ((i10 & 2) != 0) {
            i9 = updateFiltersRequest.loose_timeout;
        }
        if ((i10 & 4) != 0) {
            z10 = updateFiltersRequest.ignore_filters_status;
        }
        if ((i10 & 8) != 0) {
            byteString2 = updateFiltersRequest.unknownFields();
        }
        return updateFiltersRequest.copy(z9, i9, z10, byteString2);
    }

    public final UpdateFiltersRequest copy(boolean ignore_filters_expiration, int loose_timeout, boolean ignore_filters_status, ByteString2 unknownFields) {
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new UpdateFiltersRequest(ignore_filters_expiration, loose_timeout, ignore_filters_status, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof UpdateFiltersRequest)) {
            return false;
        }
        UpdateFiltersRequest updateFiltersRequest = (UpdateFiltersRequest) other;
        return Intrinsics.m19854a(unknownFields(), updateFiltersRequest.unknownFields()) && this.ignore_filters_expiration == updateFiltersRequest.ignore_filters_expiration && this.loose_timeout == updateFiltersRequest.loose_timeout && this.ignore_filters_status == updateFiltersRequest.ignore_filters_status;
    }

    public final boolean getIgnore_filters_expiration() {
        return this.ignore_filters_expiration;
    }

    public final boolean getIgnore_filters_status() {
        return this.ignore_filters_status;
    }

    public final int getLoose_timeout() {
        return this.loose_timeout;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (((((unknownFields().hashCode() * 37) + Boolean.hashCode(this.ignore_filters_expiration)) * 37) + Integer.hashCode(this.loose_timeout)) * 37) + Boolean.hashCode(this.ignore_filters_status);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26540newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("ignore_filters_expiration=" + this.ignore_filters_expiration);
        arrayList.add("loose_timeout=" + this.loose_timeout);
        arrayList.add("ignore_filters_status=" + this.ignore_filters_status);
        return _Collections.m21932v0(arrayList, ", ", "UpdateFiltersRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ UpdateFiltersRequest(boolean z9, int i9, boolean z10, ByteString2 byteString2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z9, (i10 & 2) != 0 ? 0 : i9, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26540newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateFiltersRequest(boolean z9, int i9, boolean z10, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.ignore_filters_expiration = z9;
        this.loose_timeout = i9;
        this.ignore_filters_status = z10;
    }
}
