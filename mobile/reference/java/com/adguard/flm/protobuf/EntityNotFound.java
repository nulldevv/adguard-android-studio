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

/* JADX INFO: compiled from: EntityNotFound.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lcom/adguard/flm/protobuf/EntityNotFound;", "Lcom/squareup/wire/m;", "", "", "entity_id", "LZ8/e;", "unknownFields", "<init>", "(JLZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(JLZ8/e;)Lcom/adguard/flm/protobuf/EntityNotFound;", "J", "getEntity_id", "()J", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EntityNotFound extends Message2 {
    public static final AbstractC7871q<EntityNotFound> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "entityId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long entity_id;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(EntityNotFound.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<EntityNotFound>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.EntityNotFound$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public EntityNotFound decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                long jLongValue = 0;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new EntityNotFound(jLongValue, reader.m26266f(jM26265e));
                    }
                    if (iM26270j == 1) {
                        jLongValue = AbstractC7871q.INT64.decode(reader).longValue();
                    } else {
                        reader.m26276p(iM26270j);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(EntityNotFound value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                return value.getEntity_id() != 0 ? iM14179u + AbstractC7871q.INT64.encodedSizeWithTag(1, Long.valueOf(value.getEntity_id())) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public EntityNotFound redact(EntityNotFound value) {
                Intrinsics3.m34267g(value, "value");
                return EntityNotFound.copy$default(value, 0L, ByteString.f12757l, 1, null);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, EntityNotFound value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getEntity_id() != 0) {
                    AbstractC7871q.INT64.encodeWithTag(writer, 1, Long.valueOf(value.getEntity_id()));
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, EntityNotFound value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (value.getEntity_id() != 0) {
                    AbstractC7871q.INT64.encodeWithTag(writer, 1, Long.valueOf(value.getEntity_id()));
                }
            }
        };
    }

    public EntityNotFound() {
        this(0L, null, 3, null);
    }

    public static /* synthetic */ EntityNotFound copy$default(EntityNotFound entityNotFound, long j10, ByteString byteString, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = entityNotFound.entity_id;
        }
        if ((i10 & 2) != 0) {
            byteString = entityNotFound.unknownFields();
        }
        return entityNotFound.copy(j10, byteString);
    }

    public final EntityNotFound copy(long entity_id, ByteString unknownFields) {
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new EntityNotFound(entity_id, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof EntityNotFound)) {
            return false;
        }
        EntityNotFound entityNotFound = (EntityNotFound) other;
        return Intrinsics3.m34262b(unknownFields(), entityNotFound.unknownFields()) && this.entity_id == entityNotFound.entity_id;
    }

    public final long getEntity_id() {
        return this.entity_id;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (unknownFields().hashCode() * 37) + Long.hashCode(this.entity_id);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40945newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("entity_id=" + this.entity_id);
        return _Collections.m28223u0(arrayList, ", ", "EntityNotFound{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ EntityNotFound(long j10, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40945newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityNotFound(long j10, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.entity_id = j10;
    }
}
