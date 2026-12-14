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
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class UpdateFiltersByIdsRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(UpdateFiltersByIdsRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32",
            label = A.a.PACKED,
            schemaIndex = 0, tag = 1)
    private final List<Integer> ids;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "ignoreFiltersExpiration",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final boolean ignore_filters_expiration;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "looseTimeout",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 2, tag = 3)
    private final int loose_timeout;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "ignoreFiltersStatus",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 3, tag = 4)
    private final boolean ignore_filters_status;

    public UpdateFiltersByIdsRequest() {
        this(Collections.emptyList(), false, 0, false, e.l);
    }

    public UpdateFiltersByIdsRequest(
            List<Integer> ids,
            boolean ignore_filters_expiration,
            int loose_timeout,
            boolean ignore_filters_status,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.ids = M5.d.e("ids", ids);
        this.ignore_filters_expiration = ignore_filters_expiration;
        this.loose_timeout = loose_timeout;
        this.ignore_filters_status = ignore_filters_status;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public UpdateFiltersByIdsRequest(
            List<Integer> ids,
            boolean ignore_filters_expiration,
            int loose_timeout,
            boolean ignore_filters_status,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : ids,
                (mask & 2) != 0 ? false : ignore_filters_expiration,
                (mask & 4) != 0 ? 0 : loose_timeout,
                (mask & 8) != 0 ? false : ignore_filters_status,
                (mask & 16) != 0 ? e.l : unknownFields);
    }

    public final List<Integer> getIds() {
        return ids;
    }

    public final boolean getIgnore_filters_expiration() {
        return ignore_filters_expiration;
    }

    public final int getLoose_timeout() {
        return loose_timeout;
    }

    public final boolean getIgnore_filters_status() {
        return ignore_filters_status;
    }

    public final UpdateFiltersByIdsRequest copy(
            List<Integer> ids,
            boolean ignore_filters_expiration,
            int loose_timeout,
            boolean ignore_filters_status,
            e unknownFields) {
        return new UpdateFiltersByIdsRequest(
                ids,
                ignore_filters_expiration,
                loose_timeout,
                ignore_filters_status,
                unknownFields);
    }

    public static UpdateFiltersByIdsRequest copy$default(
            UpdateFiltersByIdsRequest source,
            List<Integer> ids,
            boolean ignore_filters_expiration,
            int loose_timeout,
            boolean ignore_filters_status,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.ids : ids,
                (mask & 2) != 0 ? source.ignore_filters_expiration : ignore_filters_expiration,
                (mask & 4) != 0 ? source.loose_timeout : loose_timeout,
                (mask & 8) != 0 ? source.ignore_filters_status : ignore_filters_status,
                (mask & 16) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof UpdateFiltersByIdsRequest)) return false;
        UpdateFiltersByIdsRequest that = (UpdateFiltersByIdsRequest) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.ids, that.ids)
                && this.ignore_filters_expiration == that.ignore_filters_expiration
                && this.loose_timeout == that.loose_timeout
                && this.ignore_filters_status == that.ignore_filters_status;
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.ids);
        hash = 37 * hash + Boolean.hashCode(this.ignore_filters_expiration);
        hash = 37 * hash + Integer.hashCode(this.loose_timeout);
        hash = 37 * hash + Boolean.hashCode(this.ignore_filters_status);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.ids.isEmpty()) {
            parts.add("ids=" + this.ids);
        }
        parts.add("ignore_filters_expiration=" + this.ignore_filters_expiration);
        parts.add("loose_timeout=" + this.loose_timeout);
        parts.add("ignore_filters_status=" + this.ignore_filters_status);
        return "UpdateFiltersByIdsRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.UpdateFiltersByIdsRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public UpdateFiltersByIdsRequest decode(t reader) {
            long token = reader.e();
            List<Integer> ids = new ArrayList<>();
            boolean ignore_filters_expiration = false;
            int loose_timeout = 0;
            boolean ignore_filters_status = false;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        ids.add((Integer) q.INT32.decode(reader));
                        break;
                    case 2:
                        ignore_filters_expiration = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 3:
                        loose_timeout = (Integer) q.INT32.decode(reader);
                        break;
                    case 4:
                        ignore_filters_status = (Boolean) q.BOOL.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new UpdateFiltersByIdsRequest(
                    ids,
                    ignore_filters_expiration,
                    loose_timeout,
                    ignore_filters_status,
                    reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((UpdateFiltersByIdsRequest) value);
        }

        public int encodedSize(UpdateFiltersByIdsRequest value) {
            int size = value.unknownFields().u();
            size += q.INT32.asPacked().encodedSizeWithTag(1, value.ids);
            if (value.ignore_filters_expiration) {
                size += q.BOOL.encodedSizeWithTag(2, value.ignore_filters_expiration);
            }
            if (value.loose_timeout != 0) {
                size += q.INT32.encodedSizeWithTag(3, value.loose_timeout);
            }
            if (value.ignore_filters_status) {
                size += q.BOOL.encodedSizeWithTag(4, value.ignore_filters_status);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (UpdateFiltersByIdsRequest) value);
        }

        public void encode(u writer, UpdateFiltersByIdsRequest value) {
            q.INT32.asPacked().encodeWithTag(writer, 1, value.ids);
            if (value.ignore_filters_expiration) {
                q.BOOL.encodeWithTag(writer, 2, value.ignore_filters_expiration);
            }
            if (value.loose_timeout != 0) {
                q.INT32.encodeWithTag(writer, 3, value.loose_timeout);
            }
            if (value.ignore_filters_status) {
                q.BOOL.encodeWithTag(writer, 4, value.ignore_filters_status);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (UpdateFiltersByIdsRequest) value);
        }

        public void encode(w writer, UpdateFiltersByIdsRequest value) {
            writer.g(value.unknownFields());
            if (value.ignore_filters_status) {
                q.BOOL.encodeWithTag(writer, 4, value.ignore_filters_status);
            }
            if (value.loose_timeout != 0) {
                q.INT32.encodeWithTag(writer, 3, value.loose_timeout);
            }
            if (value.ignore_filters_expiration) {
                q.BOOL.encodeWithTag(writer, 2, value.ignore_filters_expiration);
            }
            q.INT32.asPacked().encodeWithTag(writer, 1, value.ids);
        }

        @Override
        public Object redact(Object value) {
            return redact((UpdateFiltersByIdsRequest) value);
        }

        public UpdateFiltersByIdsRequest redact(UpdateFiltersByIdsRequest value) {
            return value.copy(
                    value.ids,
                    value.ignore_filters_expiration,
                    value.loose_timeout,
                    value.ignore_filters_status,
                    e.l);
        }
    }
}
