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

/* JADX INFO: compiled from: PullMetadataResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 BA\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JG\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001f\u0010\u001d¨\u0006!"}, m34209d2 = {"Lcom/adguard/flm/protobuf/PullMetadataResult;", "Lcom/squareup/wire/m;", "", "", "", "added_filters", "removed_filters", "Lcom/adguard/flm/protobuf/MovedFilterInfo;", "moved_filters", "LZ8/e;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;LZ8/e;)Lcom/adguard/flm/protobuf/PullMetadataResult;", "Ljava/util/List;", "getAdded_filters", "()Ljava/util/List;", "getRemoved_filters", "getMoved_filters", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PullMetadataResult extends Message2 {
    public static final AbstractC7871q<PullMetadataResult> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "addedFilters", label = WireField.a.PACKED, schemaIndex = 0, tag = 1)
    private final List<Integer> added_filters;

    @WireField(adapter = "com.adguard.flm.protobuf.MovedFilterInfo#ADAPTER", jsonName = "movedFilters", label = WireField.a.REPEATED, schemaIndex = 2, tag = 3)
    private final List<MovedFilterInfo> moved_filters;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "removedFilters", label = WireField.a.PACKED, schemaIndex = 1, tag = 2)
    private final List<Integer> removed_filters;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(PullMetadataResult.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<PullMetadataResult>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.PullMetadataResult$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public PullMetadataResult decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                ArrayList arrayList = new ArrayList();
                long jM26265e = reader.m26265e();
                List listM28624m = null;
                List listM28624m2 = null;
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
                        if (listM28624m2 == null) {
                            listM28624m2 = new ArrayList((int) _Ranges.m40823g(reader.m26269i() / ((long) 1), 2147483647L));
                        }
                        listM28624m2.add(AbstractC7871q.INT32.decode(reader));
                    } else if (iM26270j != 3) {
                        reader.m26276p(iM26270j);
                    } else {
                        arrayList.add(MovedFilterInfo.ADAPTER.decode(reader));
                    }
                }
                ByteString byteStringM26266f = reader.m26266f(jM26265e);
                if (listM28624m == null) {
                    listM28624m = Collections4.m28624m();
                }
                if (listM28624m2 == null) {
                    listM28624m2 = Collections4.m28624m();
                }
                return new PullMetadataResult(listM28624m, listM28624m2, arrayList, byteStringM26266f);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(PullMetadataResult value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                AbstractC7871q<Integer> abstractC7871q = AbstractC7871q.INT32;
                return iM14179u + abstractC7871q.asPacked().encodedSizeWithTag(1, value.getAdded_filters()) + abstractC7871q.asPacked().encodedSizeWithTag(2, value.getRemoved_filters()) + MovedFilterInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, value.getMoved_filters());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public PullMetadataResult redact(PullMetadataResult value) {
                Intrinsics3.m34267g(value, "value");
                return PullMetadataResult.copy$default(value, null, null, C0482d.m2949a(value.getMoved_filters(), MovedFilterInfo.ADAPTER), ByteString.f12757l, 3, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, PullMetadataResult value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                AbstractC7871q<Integer> abstractC7871q = AbstractC7871q.INT32;
                abstractC7871q.asPacked().encodeWithTag(writer, 1, value.getAdded_filters());
                abstractC7871q.asPacked().encodeWithTag(writer, 2, value.getRemoved_filters());
                MovedFilterInfo.ADAPTER.asRepeated().encodeWithTag(writer, 3, value.getMoved_filters());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, PullMetadataResult value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                MovedFilterInfo.ADAPTER.asRepeated().encodeWithTag(writer, 3, value.getMoved_filters());
                AbstractC7871q<Integer> abstractC7871q = AbstractC7871q.INT32;
                abstractC7871q.asPacked().encodeWithTag(writer, 2, value.getRemoved_filters());
                abstractC7871q.asPacked().encodeWithTag(writer, 1, value.getAdded_filters());
            }
        };
    }

    public PullMetadataResult() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PullMetadataResult copy$default(PullMetadataResult pullMetadataResult, List list, List list2, List list3, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = pullMetadataResult.added_filters;
        }
        if ((i10 & 2) != 0) {
            list2 = pullMetadataResult.removed_filters;
        }
        if ((i10 & 4) != 0) {
            list3 = pullMetadataResult.moved_filters;
        }
        if ((i10 & 8) != 0) {
            byteString = pullMetadataResult.unknownFields();
        }
        return pullMetadataResult.copy(list, list2, list3, byteString);
    }

    public final PullMetadataResult copy(List<Integer> added_filters, List<Integer> removed_filters, List<MovedFilterInfo> moved_filters, ByteString unknownFields) {
        Intrinsics3.m34267g(added_filters, "added_filters");
        Intrinsics3.m34267g(removed_filters, "removed_filters");
        Intrinsics3.m34267g(moved_filters, "moved_filters");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new PullMetadataResult(added_filters, removed_filters, moved_filters, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof PullMetadataResult)) {
            return false;
        }
        PullMetadataResult pullMetadataResult = (PullMetadataResult) other;
        return Intrinsics3.m34262b(unknownFields(), pullMetadataResult.unknownFields()) && Intrinsics3.m34262b(this.added_filters, pullMetadataResult.added_filters) && Intrinsics3.m34262b(this.removed_filters, pullMetadataResult.removed_filters) && Intrinsics3.m34262b(this.moved_filters, pullMetadataResult.moved_filters);
    }

    public final List<Integer> getAdded_filters() {
        return this.added_filters;
    }

    public final List<MovedFilterInfo> getMoved_filters() {
        return this.moved_filters;
    }

    public final List<Integer> getRemoved_filters() {
        return this.removed_filters;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((((unknownFields().hashCode() * 37) + this.added_filters.hashCode()) * 37) + this.removed_filters.hashCode()) * 37) + this.moved_filters.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m41001newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.added_filters.isEmpty()) {
            arrayList.add("added_filters=" + this.added_filters);
        }
        if (!this.removed_filters.isEmpty()) {
            arrayList.add("removed_filters=" + this.removed_filters);
        }
        if (!this.moved_filters.isEmpty()) {
            arrayList.add("moved_filters=" + this.moved_filters);
        }
        return _Collections.m28223u0(arrayList, ", ", "PullMetadataResult{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ PullMetadataResult(List list, List list2, List list3, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections4.m28624m() : list, (i10 & 2) != 0 ? Collections4.m28624m() : list2, (i10 & 4) != 0 ? Collections4.m28624m() : list3, (i10 & 8) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m41001newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullMetadataResult(List<Integer> added_filters, List<Integer> removed_filters, List<MovedFilterInfo> moved_filters, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(added_filters, "added_filters");
        Intrinsics3.m34267g(removed_filters, "removed_filters");
        Intrinsics3.m34267g(moved_filters, "moved_filters");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.added_filters = C0482d.m2953e("added_filters", added_filters);
        this.removed_filters = C0482d.m2953e("removed_filters", removed_filters);
        this.moved_filters = C0482d.m2953e("moved_filters", moved_filters);
    }
}
