package com.adguard.flm.protobuf;

import ch.qos.logback.core.joran.action.Action;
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

/* JADX INFO: compiled from: FilterGroup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001d\u0010\u0014¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/flm/protobuf/FilterGroup;", "Lcom/squareup/wire/m;", "", "", "id", "", Action.NAME_ATTRIBUTE, "display_number", "LZ8/e;", "unknownFields", "<init>", "(ILjava/lang/String;ILZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;ILZ8/e;)Lcom/adguard/flm/protobuf/FilterGroup;", "I", "getId", "Ljava/lang/String;", "getName", "getDisplay_number", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterGroup extends Message2 {
    public static final AbstractC7871q<FilterGroup> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "displayNumber", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int display_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String name;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(FilterGroup.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<FilterGroup>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.FilterGroup$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public FilterGroup decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                int iIntValue = 0;
                String strDecode = "";
                int iIntValue2 = 0;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new FilterGroup(iIntValue, strDecode, iIntValue2, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                    } else if (iM26270j == 2) {
                        strDecode = AbstractC7871q.STRING.decode(reader);
                    } else if (iM26270j != 3) {
                        reader.m26276p(iM26270j);
                    } else {
                        iIntValue2 = AbstractC7871q.INT32.decode(reader).intValue();
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(FilterGroup value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getId() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getId()));
                }
                if (!Intrinsics3.m34262b(value.getName(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(2, value.getName());
                }
                return value.getDisplay_number() != 0 ? iM14179u + AbstractC7871q.INT32.encodedSizeWithTag(3, Integer.valueOf(value.getDisplay_number())) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public FilterGroup redact(FilterGroup value) {
                Intrinsics3.m34267g(value, "value");
                return FilterGroup.copy$default(value, 0, null, 0, ByteString.f12757l, 7, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, FilterGroup value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getId() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getId()));
                }
                if (!Intrinsics3.m34262b(value.getName(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getName());
                }
                if (value.getDisplay_number() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 3, Integer.valueOf(value.getDisplay_number()));
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, FilterGroup value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (value.getDisplay_number() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 3, Integer.valueOf(value.getDisplay_number()));
                }
                if (!Intrinsics3.m34262b(value.getName(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getName());
                }
                if (value.getId() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getId()));
                }
            }
        };
    }

    public FilterGroup() {
        this(0, null, 0, null, 15, null);
    }

    public static /* synthetic */ FilterGroup copy$default(FilterGroup filterGroup, int i10, String str, int i11, ByteString byteString, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = filterGroup.id;
        }
        if ((i12 & 2) != 0) {
            str = filterGroup.name;
        }
        if ((i12 & 4) != 0) {
            i11 = filterGroup.display_number;
        }
        if ((i12 & 8) != 0) {
            byteString = filterGroup.unknownFields();
        }
        return filterGroup.copy(i10, str, i11, byteString);
    }

    public final FilterGroup copy(int id, String name, int display_number, ByteString unknownFields) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new FilterGroup(id, name, display_number, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof FilterGroup)) {
            return false;
        }
        FilterGroup filterGroup = (FilterGroup) other;
        return Intrinsics3.m34262b(unknownFields(), filterGroup.unknownFields()) && this.id == filterGroup.id && Intrinsics3.m34262b(this.name, filterGroup.name) && this.display_number == filterGroup.display_number;
    }

    public final int getDisplay_number() {
        return this.display_number;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((((unknownFields().hashCode() * 37) + Integer.hashCode(this.id)) * 37) + this.name.hashCode()) * 37) + Integer.hashCode(this.display_number);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40952newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("id=" + this.id);
        arrayList.add("name=" + C0482d.m2954f(this.name));
        arrayList.add("display_number=" + this.display_number);
        return _Collections.m28223u0(arrayList, ", ", "FilterGroup{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ FilterGroup(int i10, String str, int i11, ByteString byteString, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? "" : str, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40952newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterGroup(int i10, String name, int i11, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.id = i10;
        this.name = name;
        this.display_number = i11;
    }
}
