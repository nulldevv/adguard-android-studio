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
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: FiltersCompilationPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB!\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;", "Lcom/squareup/wire/m;", "", "", "", "constants", "LZ8/e;", "unknownFields", "<init>", "(Ljava/util/List;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/util/List;LZ8/e;)Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;", "Ljava/util/List;", "getConstants", "()Ljava/util/List;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FiltersCompilationPolicy extends Message2 {
    public static final AbstractC7871q<FiltersCompilationPolicy> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.REPEATED, schemaIndex = 0, tag = 1)
    private final List<String> constants;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(FiltersCompilationPolicy.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<FiltersCompilationPolicy>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.FiltersCompilationPolicy$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public FiltersCompilationPolicy decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                ArrayList arrayList = new ArrayList();
                long jM26265e = reader.m26265e();
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new FiltersCompilationPolicy(arrayList, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        arrayList.add(AbstractC7871q.STRING.decode(reader));
                    } else {
                        reader.m26276p(iM26270j);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(FiltersCompilationPolicy value) {
                Intrinsics3.m34267g(value, "value");
                return value.unknownFields().m14179u() + AbstractC7871q.STRING.asRepeated().encodedSizeWithTag(1, value.getConstants());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public FiltersCompilationPolicy redact(FiltersCompilationPolicy value) {
                Intrinsics3.m34267g(value, "value");
                return FiltersCompilationPolicy.copy$default(value, null, ByteString.f12757l, 1, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, FiltersCompilationPolicy value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                AbstractC7871q.STRING.asRepeated().encodeWithTag(writer, 1, value.getConstants());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, FiltersCompilationPolicy value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                AbstractC7871q.STRING.asRepeated().encodeWithTag(writer, 1, value.getConstants());
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FiltersCompilationPolicy() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FiltersCompilationPolicy copy$default(FiltersCompilationPolicy filtersCompilationPolicy, List list, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = filtersCompilationPolicy.constants;
        }
        if ((i10 & 2) != 0) {
            byteString = filtersCompilationPolicy.unknownFields();
        }
        return filtersCompilationPolicy.copy(list, byteString);
    }

    public final FiltersCompilationPolicy copy(List<String> constants, ByteString unknownFields) {
        Intrinsics3.m34267g(constants, "constants");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new FiltersCompilationPolicy(constants, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof FiltersCompilationPolicy)) {
            return false;
        }
        FiltersCompilationPolicy filtersCompilationPolicy = (FiltersCompilationPolicy) other;
        return Intrinsics3.m34262b(unknownFields(), filtersCompilationPolicy.unknownFields()) && Intrinsics3.m34262b(this.constants, filtersCompilationPolicy.constants);
    }

    public final List<String> getConstants() {
        return this.constants;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (unknownFields().hashCode() * 37) + this.constants.hashCode();
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40960newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.constants.isEmpty()) {
            arrayList.add("constants=" + C0482d.m2955g(this.constants));
        }
        return _Collections.m28223u0(arrayList, ", ", "FiltersCompilationPolicy{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ FiltersCompilationPolicy(List list, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections4.m28624m() : list, (i10 & 2) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40960newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FiltersCompilationPolicy(List<String> constants, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(constants, "constants");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.constants = C0482d.m2953e("constants", constants);
    }
}
