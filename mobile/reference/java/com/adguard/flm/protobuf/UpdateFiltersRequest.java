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
import p259Z8.ByteString;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: UpdateFiltersRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b¨\u0006 "}, m34209d2 = {"Lcom/adguard/flm/protobuf/UpdateFiltersRequest;", "Lcom/squareup/wire/m;", "", "", "ignore_filters_expiration", "", "loose_timeout", "ignore_filters_status", "LZ8/e;", "unknownFields", "<init>", "(ZIZLZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(ZIZLZ8/e;)Lcom/adguard/flm/protobuf/UpdateFiltersRequest;", "Z", "getIgnore_filters_expiration", "()Z", "I", "getLoose_timeout", "getIgnore_filters_status", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpdateFiltersRequest extends Message2 {
    public static final AbstractC7871q<UpdateFiltersRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "ignoreFiltersExpiration", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean ignore_filters_expiration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "ignoreFiltersStatus", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean ignore_filters_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "looseTimeout", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int loose_timeout;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(UpdateFiltersRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<UpdateFiltersRequest>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.UpdateFiltersRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public UpdateFiltersRequest decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                boolean zBooleanValue = false;
                int iIntValue = 0;
                boolean zBooleanValue2 = false;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new UpdateFiltersRequest(zBooleanValue, iIntValue, zBooleanValue2, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        zBooleanValue = AbstractC7871q.BOOL.decode(reader).booleanValue();
                    } else if (iM26270j == 2) {
                        iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                    } else if (iM26270j != 3) {
                        reader.m26276p(iM26270j);
                    } else {
                        zBooleanValue2 = AbstractC7871q.BOOL.decode(reader).booleanValue();
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(UpdateFiltersRequest value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getIgnore_filters_expiration()) {
                    iM14179u += AbstractC7871q.BOOL.encodedSizeWithTag(1, Boolean.valueOf(value.getIgnore_filters_expiration()));
                }
                if (value.getLoose_timeout() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(2, Integer.valueOf(value.getLoose_timeout()));
                }
                return value.getIgnore_filters_status() ? iM14179u + AbstractC7871q.BOOL.encodedSizeWithTag(3, Boolean.valueOf(value.getIgnore_filters_status())) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public UpdateFiltersRequest redact(UpdateFiltersRequest value) {
                Intrinsics3.m34267g(value, "value");
                return UpdateFiltersRequest.copy$default(value, false, 0, false, ByteString.f12757l, 7, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, UpdateFiltersRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getIgnore_filters_expiration()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 1, Boolean.valueOf(value.getIgnore_filters_expiration()));
                }
                if (value.getLoose_timeout() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getLoose_timeout()));
                }
                if (value.getIgnore_filters_status()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIgnore_filters_status()));
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, UpdateFiltersRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (value.getIgnore_filters_status()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 3, Boolean.valueOf(value.getIgnore_filters_status()));
                }
                if (value.getLoose_timeout() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getLoose_timeout()));
                }
                if (value.getIgnore_filters_expiration()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 1, Boolean.valueOf(value.getIgnore_filters_expiration()));
                }
            }
        };
    }

    public UpdateFiltersRequest() {
        this(false, 0, false, null, 15, null);
    }

    public static /* synthetic */ UpdateFiltersRequest copy$default(UpdateFiltersRequest updateFiltersRequest, boolean z9, int i10, boolean z10, ByteString byteString, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z9 = updateFiltersRequest.ignore_filters_expiration;
        }
        if ((i11 & 2) != 0) {
            i10 = updateFiltersRequest.loose_timeout;
        }
        if ((i11 & 4) != 0) {
            z10 = updateFiltersRequest.ignore_filters_status;
        }
        if ((i11 & 8) != 0) {
            byteString = updateFiltersRequest.unknownFields();
        }
        return updateFiltersRequest.copy(z9, i10, z10, byteString);
    }

    public final UpdateFiltersRequest copy(boolean ignore_filters_expiration, int loose_timeout, boolean ignore_filters_status, ByteString unknownFields) {
        Intrinsics3.m34267g(unknownFields, "unknownFields");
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
        return Intrinsics3.m34262b(unknownFields(), updateFiltersRequest.unknownFields()) && this.ignore_filters_expiration == updateFiltersRequest.ignore_filters_expiration && this.loose_timeout == updateFiltersRequest.loose_timeout && this.ignore_filters_status == updateFiltersRequest.ignore_filters_status;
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
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((((unknownFields().hashCode() * 37) + Boolean.hashCode(this.ignore_filters_expiration)) * 37) + Integer.hashCode(this.loose_timeout)) * 37) + Boolean.hashCode(this.ignore_filters_status);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m41015newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("ignore_filters_expiration=" + this.ignore_filters_expiration);
        arrayList.add("loose_timeout=" + this.loose_timeout);
        arrayList.add("ignore_filters_status=" + this.ignore_filters_status);
        return _Collections.m28223u0(arrayList, ", ", "UpdateFiltersRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ UpdateFiltersRequest(boolean z9, int i10, boolean z10, ByteString byteString, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z9, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m41015newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateFiltersRequest(boolean z9, int i10, boolean z10, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.ignore_filters_expiration = z9;
        this.loose_timeout = i10;
        this.ignore_filters_status = z10;
    }
}
