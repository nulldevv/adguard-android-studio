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
import p114M5.C0971d;
import p328h8.ByteString2;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: UpdateResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B;\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019JA\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b!\u0010 ¨\u0006#"}, m19802d2 = {"Lcom/adguard/flm/protobuf/UpdateResult;", "Lcom/squareup/wire/m;", "", "", "Lcom/adguard/flm/protobuf/FullFilterList;", "updated_list", "", "remaining_filters_count", "Lcom/adguard/flm/protobuf/UpdateFilterError;", "filters_errors", "Lh8/e;", "unknownFields", "<init>", "(Ljava/util/List;ILjava/util/List;Lh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Ljava/util/List;ILjava/util/List;Lh8/e;)Lcom/adguard/flm/protobuf/UpdateResult;", "I", "getRemaining_filters_count", "Ljava/util/List;", "getUpdated_list", "()Ljava/util/List;", "getFilters_errors", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class UpdateResult extends Message2 {
    public static final AbstractC5259q<UpdateResult> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.adguard.flm.protobuf.UpdateFilterError#ADAPTER", jsonName = "filtersErrors", label = WireField.a.REPEATED, schemaIndex = 2, tag = 3)
    private final List<UpdateFilterError> filters_errors;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "remainingFiltersCount", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int remaining_filters_count;

    @WireField(adapter = "com.adguard.flm.protobuf.FullFilterList#ADAPTER", jsonName = "updatedList", label = WireField.a.REPEATED, schemaIndex = 0, tag = 1)
    private final List<FullFilterList> updated_list;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(UpdateResult.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<UpdateResult>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.UpdateResult$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public UpdateResult decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                long jM14190e = reader.m14190e();
                int iIntValue = 0;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new UpdateResult(arrayList, iIntValue, arrayList2, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        arrayList.add(FullFilterList.ADAPTER.decode(reader));
                    } else if (iM14195j == 2) {
                        iIntValue = AbstractC5259q.INT32.decode(reader).intValue();
                    } else if (iM14195j != 3) {
                        reader.m14201p(iM14195j);
                    } else {
                        arrayList2.add(UpdateFilterError.ADAPTER.decode(reader));
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(UpdateResult value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u() + FullFilterList.ADAPTER.asRepeated().encodedSizeWithTag(1, value.getUpdated_list());
                if (value.getRemaining_filters_count() != 0) {
                    iM15459u += AbstractC5259q.INT32.encodedSizeWithTag(2, Integer.valueOf(value.getRemaining_filters_count()));
                }
                return iM15459u + UpdateFilterError.ADAPTER.asRepeated().encodedSizeWithTag(3, value.getFilters_errors());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public UpdateResult redact(UpdateResult value) {
                Intrinsics.m19859f(value, "value");
                return UpdateResult.copy$default(value, C0971d.m4150a(value.getUpdated_list(), FullFilterList.ADAPTER), 0, C0971d.m4150a(value.getFilters_errors(), UpdateFilterError.ADAPTER), ByteString2.f13770l, 2, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, UpdateResult value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                FullFilterList.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.getUpdated_list());
                if (value.getRemaining_filters_count() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getRemaining_filters_count()));
                }
                UpdateFilterError.ADAPTER.asRepeated().encodeWithTag(writer, 3, value.getFilters_errors());
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, UpdateResult value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                UpdateFilterError.ADAPTER.asRepeated().encodeWithTag(writer, 3, value.getFilters_errors());
                if (value.getRemaining_filters_count() != 0) {
                    AbstractC5259q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getRemaining_filters_count()));
                }
                FullFilterList.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.getUpdated_list());
            }
        };
    }

    public UpdateResult() {
        this(null, 0, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateResult copy$default(UpdateResult updateResult, List list, int i9, List list2, ByteString2 byteString2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = updateResult.updated_list;
        }
        if ((i10 & 2) != 0) {
            i9 = updateResult.remaining_filters_count;
        }
        if ((i10 & 4) != 0) {
            list2 = updateResult.filters_errors;
        }
        if ((i10 & 8) != 0) {
            byteString2 = updateResult.unknownFields();
        }
        return updateResult.copy(list, i9, list2, byteString2);
    }

    public final UpdateResult copy(List<FullFilterList> updated_list, int remaining_filters_count, List<UpdateFilterError> filters_errors, ByteString2 unknownFields) {
        Intrinsics.m19859f(updated_list, "updated_list");
        Intrinsics.m19859f(filters_errors, "filters_errors");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        return new UpdateResult(updated_list, remaining_filters_count, filters_errors, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof UpdateResult)) {
            return false;
        }
        UpdateResult updateResult = (UpdateResult) other;
        return Intrinsics.m19854a(unknownFields(), updateResult.unknownFields()) && Intrinsics.m19854a(this.updated_list, updateResult.updated_list) && this.remaining_filters_count == updateResult.remaining_filters_count && Intrinsics.m19854a(this.filters_errors, updateResult.filters_errors);
    }

    public final List<UpdateFilterError> getFilters_errors() {
        return this.filters_errors;
    }

    public final int getRemaining_filters_count() {
        return this.remaining_filters_count;
    }

    public final List<FullFilterList> getUpdated_list() {
        return this.updated_list;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (((((unknownFields().hashCode() * 37) + this.updated_list.hashCode()) * 37) + Integer.hashCode(this.remaining_filters_count)) * 37) + this.filters_errors.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26542newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.updated_list.isEmpty()) {
            arrayList.add("updated_list=" + this.updated_list);
        }
        arrayList.add("remaining_filters_count=" + this.remaining_filters_count);
        if (!this.filters_errors.isEmpty()) {
            arrayList.add("filters_errors=" + this.filters_errors);
        }
        return _Collections.m21932v0(arrayList, ", ", "UpdateResult{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ UpdateResult(List list, int i9, List list2, ByteString2 byteString2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections5.m22325m() : list, (i10 & 2) != 0 ? 0 : i9, (i10 & 4) != 0 ? Collections5.m22325m() : list2, (i10 & 8) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26542newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateResult(List<FullFilterList> updated_list, int i9, List<UpdateFilterError> filters_errors, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(updated_list, "updated_list");
        Intrinsics.m19859f(filters_errors, "filters_errors");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.remaining_filters_count = i9;
        this.updated_list = C0971d.m4154e("updated_list", updated_list);
        this.filters_errors = C0971d.m4154e("filters_errors", filters_errors);
    }
}
