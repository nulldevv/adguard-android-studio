package com.adguard.flm.protobuf;

import Z8.e;
import com.squareup.wire.A;
import com.squareup.wire.d;
import com.squareup.wire.m;
import com.squareup.wire.m$a;
import com.squareup.wire.q;
import com.squareup.wire.t;
import com.squareup.wire.u;
import com.squareup.wire.w;
import com.squareup.wire.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class FilterIntegrityCheckFailed extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(FilterIntegrityCheckFailed.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int filter_id;

    public FilterIntegrityCheckFailed() {
        this(0, e.l);
    }

    public FilterIntegrityCheckFailed(int filter_id, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.filter_id = filter_id;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public FilterIntegrityCheckFailed(int filter_id, e unknownFields, int mask, h marker) {
        this((mask & 1) != 0 ? 0 : filter_id, (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final int getFilter_id() {
        return filter_id;
    }

    public final FilterIntegrityCheckFailed copy(int filter_id, e unknownFields) {
        return new FilterIntegrityCheckFailed(filter_id, unknownFields);
    }

    public static FilterIntegrityCheckFailed copy$default(
            FilterIntegrityCheckFailed source,
            int filter_id,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.filter_id : filter_id,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FilterIntegrityCheckFailed)) return false;
        FilterIntegrityCheckFailed that = (FilterIntegrityCheckFailed) other;
        return unknownFields().equals(that.unknownFields())
                && this.filter_id == that.filter_id;
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.filter_id);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("filter_id=" + this.filter_id);
        return "FilterIntegrityCheckFailed{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.FilterIntegrityCheckFailed",
                    syntax, null, "outer_error.proto");
        }

        @Override
        public FilterIntegrityCheckFailed decode(t reader) {
            long token = reader.e();
            int filter_id = 0;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        filter_id = (Integer) q.INT32.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new FilterIntegrityCheckFailed(filter_id, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((FilterIntegrityCheckFailed) value);
        }

        public int encodedSize(FilterIntegrityCheckFailed value) {
            int size = value.unknownFields().u();
            if (value.filter_id != 0) {
                size += q.INT32.encodedSizeWithTag(1, value.filter_id);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (FilterIntegrityCheckFailed) value);
        }

        public void encode(u writer, FilterIntegrityCheckFailed value) {
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (FilterIntegrityCheckFailed) value);
        }

        public void encode(w writer, FilterIntegrityCheckFailed value) {
            writer.g(value.unknownFields());
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((FilterIntegrityCheckFailed) value);
        }

        public FilterIntegrityCheckFailed redact(FilterIntegrityCheckFailed value) {
            return value.copy(value.filter_id, e.l);
        }
    }
}
