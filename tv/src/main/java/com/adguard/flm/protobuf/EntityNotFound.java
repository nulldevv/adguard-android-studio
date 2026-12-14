package com.adguard.flm.protobuf;

import com.squareup.wire.A;
import com.squareup.wire.d;
import com.squareup.wire.m;
import com.squareup.wire.m$a;
import com.squareup.wire.q;
import com.squareup.wire.t;
import com.squareup.wire.u;
import com.squareup.wire.w;
import com.squareup.wire.y;
import h8.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class EntityNotFound extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(EntityNotFound.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "entityId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final long entity_id;

    public EntityNotFound() {
        this(0L, e.l);
    }

    public EntityNotFound(long entity_id, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.entity_id = entity_id;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public EntityNotFound(long entity_id, e unknownFields, int mask, h marker) {
        this((mask & 1) != 0 ? 0L : entity_id, (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final long getEntity_id() {
        return entity_id;
    }

    public final EntityNotFound copy(long entity_id, e unknownFields) {
        return new EntityNotFound(entity_id, unknownFields);
    }

    public static EntityNotFound copy$default(
            EntityNotFound source,
            long entity_id,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.entity_id : entity_id,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof EntityNotFound)) return false;
        EntityNotFound that = (EntityNotFound) other;
        return unknownFields().equals(that.unknownFields())
                && this.entity_id == that.entity_id;
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Long.hashCode(this.entity_id);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("entity_id=" + this.entity_id);
        return "EntityNotFound{" + String.join(", ", parts) + "}";
    }

    @Override
    public m$a newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    public static final class Companion {
        private Companion() {}

        public Companion(h marker) {
            this();
        }
    }

    public static final class Companion$ADAPTER$1 extends q {
        public Companion$ADAPTER$1(d encoding, KClass type, y syntax) {
            super(encoding, type, "type.googleapis.com/filter_list_manager.EntityNotFound",
                    syntax, null, "outer_error.proto");
        }

        @Override
        public EntityNotFound decode(t reader) {
            long token = reader.e();
            long entity_id = 0L;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        entity_id = (Long) q.INT64.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new EntityNotFound(entity_id, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((EntityNotFound) value);
        }

        public int encodedSize(EntityNotFound value) {
            int size = value.unknownFields().u();
            if (value.entity_id != 0L) {
                size += q.INT64.encodedSizeWithTag(1, value.entity_id);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (EntityNotFound) value);
        }

        public void encode(u writer, EntityNotFound value) {
            if (value.entity_id != 0L) {
                q.INT64.encodeWithTag(writer, 1, value.entity_id);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (EntityNotFound) value);
        }

        public void encode(w writer, EntityNotFound value) {
            writer.g(value.unknownFields());
            if (value.entity_id != 0L) {
                q.INT64.encodeWithTag(writer, 1, value.entity_id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((EntityNotFound) value);
        }

        public EntityNotFound redact(EntityNotFound value) {
            return value.copy(value.entity_id, e.l);
        }
    }
}
