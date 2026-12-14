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

public final class ForceUpdateFiltersByIdsRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(ForceUpdateFiltersByIdsRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32",
            label = A.a.PACKED,
            schemaIndex = 0, tag = 1)
    private final List<Integer> ids;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "looseTimeout",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final int loose_timeout;

    public ForceUpdateFiltersByIdsRequest() {
        this(Collections.emptyList(), 0, e.l);
    }

    public ForceUpdateFiltersByIdsRequest(List<Integer> ids, int loose_timeout, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.ids = M5.d.e("ids", ids);
        this.loose_timeout = loose_timeout;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public ForceUpdateFiltersByIdsRequest(List<Integer> ids, int loose_timeout, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : ids,
                (mask & 2) != 0 ? 0 : loose_timeout,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final List<Integer> getIds() {
        return ids;
    }

    public final int getLoose_timeout() {
        return loose_timeout;
    }

    public final ForceUpdateFiltersByIdsRequest copy(List<Integer> ids, int loose_timeout, e unknownFields) {
        return new ForceUpdateFiltersByIdsRequest(ids, loose_timeout, unknownFields);
    }

    public static ForceUpdateFiltersByIdsRequest copy$default(
            ForceUpdateFiltersByIdsRequest source,
            List<Integer> ids,
            int loose_timeout,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.ids : ids,
                (mask & 2) != 0 ? source.loose_timeout : loose_timeout,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ForceUpdateFiltersByIdsRequest)) return false;
        ForceUpdateFiltersByIdsRequest that = (ForceUpdateFiltersByIdsRequest) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.ids, that.ids)
                && this.loose_timeout == that.loose_timeout;
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.ids);
        hash = 37 * hash + Integer.hashCode(this.loose_timeout);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.ids.isEmpty()) {
            parts.add("ids=" + this.ids);
        }
        parts.add("loose_timeout=" + this.loose_timeout);
        return "ForceUpdateFiltersByIdsRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.ForceUpdateFiltersByIdsRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public ForceUpdateFiltersByIdsRequest decode(t reader) {
            long token = reader.e();
            List<Integer> ids = new ArrayList<>();
            int loose_timeout = 0;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        ids.add((Integer) q.INT32.decode(reader));
                        break;
                    case 2:
                        loose_timeout = (Integer) q.INT32.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new ForceUpdateFiltersByIdsRequest(ids, loose_timeout, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((ForceUpdateFiltersByIdsRequest) value);
        }

        public int encodedSize(ForceUpdateFiltersByIdsRequest value) {
            int size = value.unknownFields().u();
            size += q.INT32.asPacked().encodedSizeWithTag(1, value.ids);
            if (value.loose_timeout != 0) {
                size += q.INT32.encodedSizeWithTag(2, value.loose_timeout);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (ForceUpdateFiltersByIdsRequest) value);
        }

        public void encode(u writer, ForceUpdateFiltersByIdsRequest value) {
            q.INT32.asPacked().encodeWithTag(writer, 1, value.ids);
            if (value.loose_timeout != 0) {
                q.INT32.encodeWithTag(writer, 2, value.loose_timeout);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (ForceUpdateFiltersByIdsRequest) value);
        }

        public void encode(w writer, ForceUpdateFiltersByIdsRequest value) {
            writer.g(value.unknownFields());
            if (value.loose_timeout != 0) {
                q.INT32.encodeWithTag(writer, 2, value.loose_timeout);
            }
            q.INT32.asPacked().encodeWithTag(writer, 1, value.ids);
        }

        @Override
        public Object redact(Object value) {
            return redact((ForceUpdateFiltersByIdsRequest) value);
        }

        public ForceUpdateFiltersByIdsRequest redact(ForceUpdateFiltersByIdsRequest value) {
            return value.copy(value.ids, value.loose_timeout, e.l);
        }
    }
}
