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

/* JADX INFO: compiled from: DeleteCustomFilterListsRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB!\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lcom/adguard/flm/protobuf/DeleteCustomFilterListsRequest;", "Lcom/squareup/wire/m;", "", "", "", "ids", "LZ8/e;", "unknownFields", "<init>", "(Ljava/util/List;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Ljava/util/List;LZ8/e;)Lcom/adguard/flm/protobuf/DeleteCustomFilterListsRequest;", "Ljava/util/List;", "getIds", "()Ljava/util/List;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DeleteCustomFilterListsRequest extends Message2 {
    public static final AbstractC7871q<DeleteCustomFilterListsRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.a.PACKED, schemaIndex = 0, tag = 1)
    private final List<Integer> ids;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(DeleteCustomFilterListsRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<DeleteCustomFilterListsRequest>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.DeleteCustomFilterListsRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public DeleteCustomFilterListsRequest decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                List listM28624m = null;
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
                    } else {
                        reader.m26276p(iM26270j);
                    }
                }
                ByteString byteStringM26266f = reader.m26266f(jM26265e);
                if (listM28624m == null) {
                    listM28624m = Collections4.m28624m();
                }
                return new DeleteCustomFilterListsRequest(listM28624m, byteStringM26266f);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(DeleteCustomFilterListsRequest value) {
                Intrinsics3.m34267g(value, "value");
                return value.unknownFields().m14179u() + AbstractC7871q.INT32.asPacked().encodedSizeWithTag(1, value.getIds());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public DeleteCustomFilterListsRequest redact(DeleteCustomFilterListsRequest value) {
                Intrinsics3.m34267g(value, "value");
                return DeleteCustomFilterListsRequest.copy$default(value, null, ByteString.f12757l, 1, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, DeleteCustomFilterListsRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                AbstractC7871q.INT32.asPacked().encodeWithTag(writer, 1, value.getIds());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, DeleteCustomFilterListsRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                AbstractC7871q.INT32.asPacked().encodeWithTag(writer, 1, value.getIds());
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeleteCustomFilterListsRequest() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeleteCustomFilterListsRequest copy$default(DeleteCustomFilterListsRequest deleteCustomFilterListsRequest, List list, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = deleteCustomFilterListsRequest.ids;
        }
        if ((i10 & 2) != 0) {
            byteString = deleteCustomFilterListsRequest.unknownFields();
        }
        return deleteCustomFilterListsRequest.copy(list, byteString);
    }

    public final DeleteCustomFilterListsRequest copy(List<Integer> ids, ByteString unknownFields) {
        Intrinsics3.m34267g(ids, "ids");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new DeleteCustomFilterListsRequest(ids, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof DeleteCustomFilterListsRequest)) {
            return false;
        }
        DeleteCustomFilterListsRequest deleteCustomFilterListsRequest = (DeleteCustomFilterListsRequest) other;
        return Intrinsics3.m34262b(unknownFields(), deleteCustomFilterListsRequest.unknownFields()) && Intrinsics3.m34262b(this.ids, deleteCustomFilterListsRequest.ids);
    }

    public final List<Integer> getIds() {
        return this.ids;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (unknownFields().hashCode() * 37) + this.ids.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40937newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.ids.isEmpty()) {
            arrayList.add("ids=" + this.ids);
        }
        return _Collections.m28223u0(arrayList, ", ", "DeleteCustomFilterListsRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ DeleteCustomFilterListsRequest(List list, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections4.m28624m() : list, (i10 & 2) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40937newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteCustomFilterListsRequest(List<Integer> ids, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(ids, "ids");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.ids = C0482d.m2953e("ids", ids);
    }
}
