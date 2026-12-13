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

/* JADX INFO: compiled from: InstallFilterListsRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB+\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u0007\u0010\u001aR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/flm/protobuf/InstallFilterListsRequest;", "Lcom/squareup/wire/m;", "", "", "", "ids", "", "is_installed", "LZ8/e;", "unknownFields", "<init>", "(Ljava/util/List;ZLZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Ljava/util/List;ZLZ8/e;)Lcom/adguard/flm/protobuf/InstallFilterListsRequest;", "Z", "()Z", "Ljava/util/List;", "getIds", "()Ljava/util/List;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class InstallFilterListsRequest extends Message2 {
    public static final AbstractC7871q<InstallFilterListsRequest> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.a.PACKED, schemaIndex = 0, tag = 1)
    private final List<Integer> ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isInstalled", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean is_installed;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(InstallFilterListsRequest.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<InstallFilterListsRequest>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.InstallFilterListsRequest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public InstallFilterListsRequest decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                List listM28624m = null;
                boolean zBooleanValue = false;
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
                    } else if (iM26270j != 2) {
                        reader.m26276p(iM26270j);
                    } else {
                        zBooleanValue = AbstractC7871q.BOOL.decode(reader).booleanValue();
                    }
                }
                ByteString byteStringM26266f = reader.m26266f(jM26265e);
                if (listM28624m == null) {
                    listM28624m = Collections4.m28624m();
                }
                return new InstallFilterListsRequest(listM28624m, zBooleanValue, byteStringM26266f);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(InstallFilterListsRequest value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u() + AbstractC7871q.INT32.asPacked().encodedSizeWithTag(1, value.getIds());
                return value.getIs_installed() ? iM14179u + AbstractC7871q.BOOL.encodedSizeWithTag(2, Boolean.valueOf(value.getIs_installed())) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public InstallFilterListsRequest redact(InstallFilterListsRequest value) {
                Intrinsics3.m34267g(value, "value");
                return InstallFilterListsRequest.copy$default(value, null, false, ByteString.f12757l, 3, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, InstallFilterListsRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                AbstractC7871q.INT32.asPacked().encodeWithTag(writer, 1, value.getIds());
                if (value.getIs_installed()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 2, Boolean.valueOf(value.getIs_installed()));
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, InstallFilterListsRequest value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (value.getIs_installed()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 2, Boolean.valueOf(value.getIs_installed()));
                }
                AbstractC7871q.INT32.asPacked().encodeWithTag(writer, 1, value.getIds());
            }
        };
    }

    public InstallFilterListsRequest() {
        this(null, false, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InstallFilterListsRequest copy$default(InstallFilterListsRequest installFilterListsRequest, List list, boolean z9, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = installFilterListsRequest.ids;
        }
        if ((i10 & 2) != 0) {
            z9 = installFilterListsRequest.is_installed;
        }
        if ((i10 & 4) != 0) {
            byteString = installFilterListsRequest.unknownFields();
        }
        return installFilterListsRequest.copy(list, z9, byteString);
    }

    public final InstallFilterListsRequest copy(List<Integer> ids, boolean is_installed, ByteString unknownFields) {
        Intrinsics3.m34267g(ids, "ids");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new InstallFilterListsRequest(ids, is_installed, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof InstallFilterListsRequest)) {
            return false;
        }
        InstallFilterListsRequest installFilterListsRequest = (InstallFilterListsRequest) other;
        return Intrinsics3.m34262b(unknownFields(), installFilterListsRequest.unknownFields()) && Intrinsics3.m34262b(this.ids, installFilterListsRequest.ids) && this.is_installed == installFilterListsRequest.is_installed;
    }

    public final List<Integer> getIds() {
        return this.ids;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((unknownFields().hashCode() * 37) + this.ids.hashCode()) * 37) + Boolean.hashCode(this.is_installed);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_installed, reason: from getter */
    public final boolean getIs_installed() {
        return this.is_installed;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40990newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.ids.isEmpty()) {
            arrayList.add("ids=" + this.ids);
        }
        arrayList.add("is_installed=" + this.is_installed);
        return _Collections.m28223u0(arrayList, ", ", "InstallFilterListsRequest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ InstallFilterListsRequest(List list, boolean z9, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections4.m28624m() : list, (i10 & 2) != 0 ? false : z9, (i10 & 4) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40990newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstallFilterListsRequest(List<Integer> ids, boolean z9, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(ids, "ids");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.is_installed = z9;
        this.ids = C0482d.m2953e("ids", ids);
    }
}
