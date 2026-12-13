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
import java.util.List;
import p070H6._Ranges;
import p114M5.C0971d;
import p328h8.ByteString2;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: ForceUpdateFiltersByIdsRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB+\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u0013R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m19802d2 = {"Lcom/adguard/flm/protobuf/ForceUpdateFiltersByIdsRequest;", "Lcom/squareup/wire/m;", "", "", "", "ids", "loose_timeout", "Lh8/e;", "unknownFields", "<init>", "(Ljava/util/List;ILh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Ljava/util/List;ILh8/e;)Lcom/adguard/flm/protobuf/ForceUpdateFiltersByIdsRequest;", "I", "getLoose_timeout", "Ljava/util/List;", "getIds", "()Ljava/util/List;", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ForceUpdateFiltersByIdsRequest extends Message2 {
    public static final AbstractC5259q<ForceUpdateFiltersByIdsRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.a.PACKED, schemaIndex = 0, tag = 1)
    private final List<Integer> ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "looseTimeout", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int loose_timeout;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(ForceUpdateFiltersByIdsRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<ForceUpdateFiltersByIdsRequest>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.ForceUpdateFiltersByIdsRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public ForceUpdateFiltersByIdsRequest decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                List listM22325m = null;
                int iIntValue = 0;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        break;
                    }
                    if (iM14195j == 1) {
                        if (listM22325m == null) {
                            listM22325m = new ArrayList((int) _Ranges.m2282f(reader.m14194i() / ((long) 1), 2147483647L));
                        }
                        listM22325m.add(AbstractC5259q.INT32.decode(reader));
                    } else if (iM14195j != 2) {
                        reader.m14201p(iM14195j);
                    } else {
                        iIntValue = AbstractC5259q.INT32.decode(reader).intValue();
                    }
                }
                ByteString2 byteString2M14191f = reader.m14191f(jM14190e);
                if (listM22325m == null) {
                    listM22325m = Collections5.m22325m();
                }
                return new ForceUpdateFiltersByIdsRequest(listM22325m, iIntValue, byteString2M14191f);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(ForceUpdateFiltersByIdsRequest value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                AbstractC5259q<Integer> abstractC5259q = AbstractC5259q.INT32;
                int iEncodedSizeWithTag = iM15459u + abstractC5259q.asPacked().encodedSizeWithTag(1, value.getIds());
                return value.getLoose_timeout() != 0 ? iEncodedSizeWithTag + abstractC5259q.encodedSizeWithTag(2, Integer.valueOf(value.getLoose_timeout())) : iEncodedSizeWithTag;
            }

            @Override // com.squareup.wire.AbstractC5259q
            public ForceUpdateFiltersByIdsRequest redact(ForceUpdateFiltersByIdsRequest value) {
                Intrinsics.m19859f(value, "value");
                return ForceUpdateFiltersByIdsRequest.copy$default(value, null, 0, ByteString2.f13770l, 3, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, ForceUpdateFiltersByIdsRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                AbstractC5259q<Integer> abstractC5259q = AbstractC5259q.INT32;
                abstractC5259q.asPacked().encodeWithTag(writer, 1, value.getIds());
                if (value.getLoose_timeout() != 0) {
                    abstractC5259q.encodeWithTag(writer, 2, Integer.valueOf(value.getLoose_timeout()));
                }
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, ForceUpdateFiltersByIdsRequest value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                if (value.getLoose_timeout() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getLoose_timeout()));
                }
                AbstractC5259q.INT32.asPacked().encodeWithTag(writer, 1, value.getIds());
            }
        };
    }

    public ForceUpdateFiltersByIdsRequest() {
        this(null, 0, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ForceUpdateFiltersByIdsRequest copy$default(ForceUpdateFiltersByIdsRequest forceUpdateFiltersByIdsRequest, List list, int i9, ByteString2 byteString2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = forceUpdateFiltersByIdsRequest.ids;
        }
        if ((i10 & 2) != 0) {
            i9 = forceUpdateFiltersByIdsRequest.loose_timeout;
        }
        if ((i10 & 4) != 0) {
            byteString2 = forceUpdateFiltersByIdsRequest.unknownFields();
        }
        return forceUpdateFiltersByIdsRequest.copy(list, i9, byteString2);
    }

    public final ForceUpdateFiltersByIdsRequest copy(List<Integer> ids, int loose_timeout, ByteString2 unknownFields) {
        Intrinsics.m19859f(ids, "ids");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new ForceUpdateFiltersByIdsRequest(ids, loose_timeout, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ForceUpdateFiltersByIdsRequest)) {
            return false;
        }
        ForceUpdateFiltersByIdsRequest forceUpdateFiltersByIdsRequest = (ForceUpdateFiltersByIdsRequest) other;
        return Intrinsics.m19854a(unknownFields(), forceUpdateFiltersByIdsRequest.unknownFields()) && Intrinsics.m19854a(this.ids, forceUpdateFiltersByIdsRequest.ids) && this.loose_timeout == forceUpdateFiltersByIdsRequest.loose_timeout;
    }

    public final List<Integer> getIds() {
        return this.ids;
    }

    public final int getLoose_timeout() {
        return this.loose_timeout;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (((unknownFields().hashCode() * 37) + this.ids.hashCode()) * 37) + Integer.hashCode(this.loose_timeout);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26486newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.ids.isEmpty()) {
            arrayList.add("ids=" + this.ids);
        }
        arrayList.add("loose_timeout=" + this.loose_timeout);
        return _Collections.m21932v0(arrayList, ", ", "ForceUpdateFiltersByIdsRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ ForceUpdateFiltersByIdsRequest(List list, int i9, ByteString2 byteString2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections5.m22325m() : list, (i10 & 2) != 0 ? 0 : i9, (i10 & 4) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26486newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForceUpdateFiltersByIdsRequest(List<Integer> ids, int i9, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(ids, "ids");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.loose_timeout = i9;
        this.ids = C0971d.m4154e("ids", ids);
    }
}
