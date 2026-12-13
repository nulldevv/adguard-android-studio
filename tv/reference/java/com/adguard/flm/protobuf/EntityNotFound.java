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
import p328h8.ByteString2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: EntityNotFound.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m19802d2 = {"Lcom/adguard/flm/protobuf/EntityNotFound;", "Lcom/squareup/wire/m;", "", "", "entity_id", "Lh8/e;", "unknownFields", "<init>", "(JLh8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(JLh8/e;)Lcom/adguard/flm/protobuf/EntityNotFound;", "J", "getEntity_id", "()J", "Companion", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EntityNotFound extends Message2 {
    public static final AbstractC5259q<EntityNotFound> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "entityId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long entity_id;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM19809b = Reflection.m19809b(EntityNotFound.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC5259q<EntityNotFound>(fieldEncoding, kClassM19809b, syntax) { // from class: com.adguard.flm.protobuf.EntityNotFound$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC5259q
            public EntityNotFound decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                long jM14190e = reader.m14190e();
                long jLongValue = 0;
                while (true) {
                    int iM14195j = reader.m14195j();
                    if (iM14195j == -1) {
                        return new EntityNotFound(jLongValue, reader.m14191f(jM14190e));
                    }
                    if (iM14195j == 1) {
                        jLongValue = AbstractC5259q.INT64.decode(reader).longValue();
                    } else {
                        reader.m14201p(iM14195j);
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC5259q
            public int encodedSize(EntityNotFound value) {
                Intrinsics.m19859f(value, "value");
                int iM15459u = value.unknownFields().m15459u();
                return value.getEntity_id() != 0 ? iM15459u + AbstractC5259q.INT64.encodedSizeWithTag(1, Long.valueOf(value.getEntity_id())) : iM15459u;
            }

            @Override // com.squareup.wire.AbstractC5259q
            public EntityNotFound redact(EntityNotFound value) {
                Intrinsics.m19859f(value, "value");
                return EntityNotFound.copy$default(value, 0L, ByteString2.f13770l, 1, null);
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ProtoWriter writer, EntityNotFound value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                if (value.getEntity_id() != 0) {
                    AbstractC5259q.INT64.encodeWithTag(writer, 1, Long.valueOf(value.getEntity_id()));
                }
                writer.m14206a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC5259q
            public void encode(ReverseProtoWriter writer, EntityNotFound value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                writer.m14237g(value.unknownFields());
                if (value.getEntity_id() != 0) {
                    AbstractC5259q.INT64.encodeWithTag(writer, 1, Long.valueOf(value.getEntity_id()));
                }
            }
        };
    }

    public EntityNotFound() {
        this(0L, null, 3, null);
    }

    public static /* synthetic */ EntityNotFound copy$default(EntityNotFound entityNotFound, long j9, ByteString2 byteString2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            j9 = entityNotFound.entity_id;
        }
        if ((i9 & 2) != 0) {
            byteString2 = entityNotFound.unknownFields();
        }
        return entityNotFound.copy(j9, byteString2);
    }

    public final EntityNotFound copy(long entity_id, ByteString2 unknownFields) {
        Intrinsics.m19859f(unknownFields, "unknownFields");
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
        return Intrinsics.m19854a(unknownFields(), entityNotFound.unknownFields()) && this.entity_id == entityNotFound.entity_id;
    }

    public final long getEntity_id() {
        return this.entity_id;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (unknownFields().hashCode() * 37) + Long.hashCode(this.entity_id);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m26470newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("entity_id=" + this.entity_id);
        return _Collections.m21932v0(arrayList, ", ", "EntityNotFound{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ EntityNotFound(long j9, ByteString2 byteString2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0L : j9, (i9 & 2) != 0 ? ByteString2.f13770l : byteString2);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m26470newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityNotFound(long j9, ByteString2 unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.entity_id = j9;
    }
}
