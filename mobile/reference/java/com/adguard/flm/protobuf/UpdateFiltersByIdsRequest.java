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
import java.util.List;
import p047E6.C0482d;
import p259Z8.ByteString;
import p334f7.Collections4;
import p334f7._Collections;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: UpdateFiltersByIdsRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B?\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b \u0010\u001dR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, m34209d2 = {"Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;", "Lcom/squareup/wire/m;", "", "", "", "ids", "", "ignore_filters_expiration", "loose_timeout", "ignore_filters_status", "LZ8/e;", "unknownFields", "<init>", "(Ljava/util/List;ZIZLZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Ljava/util/List;ZIZLZ8/e;)Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;", "Z", "getIgnore_filters_expiration", "()Z", "I", "getLoose_timeout", "getIgnore_filters_status", "Ljava/util/List;", "getIds", "()Ljava/util/List;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpdateFiltersByIdsRequest extends Message2 {
    public static final AbstractC7871q<UpdateFiltersByIdsRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.a.PACKED, schemaIndex = 0, tag = 1)
    private final List<Integer> ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "ignoreFiltersExpiration", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean ignore_filters_expiration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "ignoreFiltersStatus", label = WireField.a.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean ignore_filters_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "looseTimeout", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int loose_timeout;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(UpdateFiltersByIdsRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<UpdateFiltersByIdsRequest>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.UpdateFiltersByIdsRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public UpdateFiltersByIdsRequest decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                List listM28624m = null;
                boolean zBooleanValue = false;
                int iIntValue = 0;
                boolean zBooleanValue2 = false;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        break;
                    }
                    if (iM26270j == 1) {
                        if (listM28624m == null) {
                            listM28624m = new ArrayList((int) _Ranges.m40823g(reader.m26269i() / ((long) 1), 2147483647L));
                        }
                        listM28624m.add(AbstractC7871q.INT32.decode(reader));
                    } else if (iM26270j == 2) {
                        zBooleanValue = AbstractC7871q.BOOL.decode(reader).booleanValue();
                    } else if (iM26270j == 3) {
                        iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                    } else if (iM26270j != 4) {
                        reader.m26276p(iM26270j);
                    } else {
                        zBooleanValue2 = AbstractC7871q.BOOL.decode(reader).booleanValue();
                    }
                }
                ByteString byteStringM26266f = reader.m26266f(jM26265e);
                if (listM28624m == null) {
                    listM28624m = Collections4.m28624m();
                }
                return new UpdateFiltersByIdsRequest(listM28624m, zBooleanValue, iIntValue, zBooleanValue2, byteStringM26266f);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(UpdateFiltersByIdsRequest value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                AbstractC7871q<Integer> abstractC7871q = AbstractC7871q.INT32;
                int iEncodedSizeWithTag = iM14179u + abstractC7871q.asPacked().encodedSizeWithTag(1, value.getIds());
                if (value.getIgnore_filters_expiration()) {
                    iEncodedSizeWithTag += AbstractC7871q.BOOL.encodedSizeWithTag(2, Boolean.valueOf(value.getIgnore_filters_expiration()));
                }
                if (value.getLoose_timeout() != 0) {
                    iEncodedSizeWithTag += abstractC7871q.encodedSizeWithTag(3, Integer.valueOf(value.getLoose_timeout()));
                }
                return value.getIgnore_filters_status() ? iEncodedSizeWithTag + AbstractC7871q.BOOL.encodedSizeWithTag(4, Boolean.valueOf(value.getIgnore_filters_status())) : iEncodedSizeWithTag;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public UpdateFiltersByIdsRequest redact(UpdateFiltersByIdsRequest value) {
                Intrinsics3.m34267g(value, "value");
                return UpdateFiltersByIdsRequest.copy$default(value, null, false, 0, false, ByteString.f12757l, 15, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, UpdateFiltersByIdsRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                AbstractC7871q<Integer> abstractC7871q = AbstractC7871q.INT32;
                abstractC7871q.asPacked().encodeWithTag(writer, 1, value.getIds());
                if (value.getIgnore_filters_expiration()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 2, Boolean.valueOf(value.getIgnore_filters_expiration()));
                }
                if (value.getLoose_timeout() != 0) {
                    abstractC7871q.encodeWithTag(writer, 3, Integer.valueOf(value.getLoose_timeout()));
                }
                if (value.getIgnore_filters_status()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 4, Boolean.valueOf(value.getIgnore_filters_status()));
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, UpdateFiltersByIdsRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (value.getIgnore_filters_status()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 4, Boolean.valueOf(value.getIgnore_filters_status()));
                }
                if (value.getLoose_timeout() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 3, Integer.valueOf(value.getLoose_timeout()));
                }
                if (value.getIgnore_filters_expiration()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 2, Boolean.valueOf(value.getIgnore_filters_expiration()));
                }
                AbstractC7871q.INT32.asPacked().encodeWithTag(writer, 1, value.getIds());
            }
        };
    }

    public UpdateFiltersByIdsRequest() {
        this(null, false, 0, false, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateFiltersByIdsRequest copy$default(UpdateFiltersByIdsRequest updateFiltersByIdsRequest, List list, boolean z9, int i10, boolean z10, ByteString byteString, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = updateFiltersByIdsRequest.ids;
        }
        if ((i11 & 2) != 0) {
            z9 = updateFiltersByIdsRequest.ignore_filters_expiration;
        }
        boolean z11 = z9;
        if ((i11 & 4) != 0) {
            i10 = updateFiltersByIdsRequest.loose_timeout;
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            z10 = updateFiltersByIdsRequest.ignore_filters_status;
        }
        boolean z12 = z10;
        if ((i11 & 16) != 0) {
            byteString = updateFiltersByIdsRequest.unknownFields();
        }
        return updateFiltersByIdsRequest.copy(list, z11, i12, z12, byteString);
    }

    public final UpdateFiltersByIdsRequest copy(List<Integer> ids, boolean ignore_filters_expiration, int loose_timeout, boolean ignore_filters_status, ByteString unknownFields) {
        Intrinsics3.m34267g(ids, "ids");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new UpdateFiltersByIdsRequest(ids, ignore_filters_expiration, loose_timeout, ignore_filters_status, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof UpdateFiltersByIdsRequest)) {
            return false;
        }
        UpdateFiltersByIdsRequest updateFiltersByIdsRequest = (UpdateFiltersByIdsRequest) other;
        return Intrinsics3.m34262b(unknownFields(), updateFiltersByIdsRequest.unknownFields()) && Intrinsics3.m34262b(this.ids, updateFiltersByIdsRequest.ids) && this.ignore_filters_expiration == updateFiltersByIdsRequest.ignore_filters_expiration && this.loose_timeout == updateFiltersByIdsRequest.loose_timeout && this.ignore_filters_status == updateFiltersByIdsRequest.ignore_filters_status;
    }

    public final List<Integer> getIds() {
        return this.ids;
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
        int iHashCode = (((((((unknownFields().hashCode() * 37) + this.ids.hashCode()) * 37) + Boolean.hashCode(this.ignore_filters_expiration)) * 37) + Integer.hashCode(this.loose_timeout)) * 37) + Boolean.hashCode(this.ignore_filters_status);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m41013newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.ids.isEmpty()) {
            arrayList.add("ids=" + this.ids);
        }
        arrayList.add("ignore_filters_expiration=" + this.ignore_filters_expiration);
        arrayList.add("loose_timeout=" + this.loose_timeout);
        arrayList.add("ignore_filters_status=" + this.ignore_filters_status);
        return _Collections.m28223u0(arrayList, ", ", "UpdateFiltersByIdsRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ UpdateFiltersByIdsRequest(List list, boolean z9, int i10, boolean z10, ByteString byteString, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? Collections4.m28624m() : list, (i11 & 2) != 0 ? false : z9, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) == 0 ? z10 : false, (i11 & 16) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m41013newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateFiltersByIdsRequest(List<Integer> ids, boolean z9, int i10, boolean z10, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(ids, "ids");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.ignore_filters_expiration = z9;
        this.loose_timeout = i10;
        this.ignore_filters_status = z10;
        this.ids = C0482d.m2953e("ids", ids);
    }
}
