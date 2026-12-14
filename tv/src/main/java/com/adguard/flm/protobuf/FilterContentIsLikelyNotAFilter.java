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
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class FilterContentIsLikelyNotAFilter extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(FilterContentIsLikelyNotAFilter.class), y.PROTO_3);

    public FilterContentIsLikelyNotAFilter() {
        this(e.l);
    }

    public FilterContentIsLikelyNotAFilter(e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public FilterContentIsLikelyNotAFilter(e unknownFields, int mask, h marker) {
        this((mask & 1) != 0 ? e.l : unknownFields);
    }

    public final FilterContentIsLikelyNotAFilter copy(e unknownFields) {
        return new FilterContentIsLikelyNotAFilter(unknownFields);
    }

    public static FilterContentIsLikelyNotAFilter copy$default(
            FilterContentIsLikelyNotAFilter source,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy((mask & 1) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FilterContentIsLikelyNotAFilter)) return false;
        FilterContentIsLikelyNotAFilter that = (FilterContentIsLikelyNotAFilter) other;
        return unknownFields().equals(that.unknownFields());
    }

    @Override
    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override
    public String toString() {
        return "FilterContentIsLikelyNotAFilter{}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.FilterContentIsLikelyNotAFilter",
                    syntax, null, "outer_error.proto");
        }

        @Override
        public FilterContentIsLikelyNotAFilter decode(t reader) {
            long token = reader.e();
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                reader.p(tag);
            }
            return new FilterContentIsLikelyNotAFilter(reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((FilterContentIsLikelyNotAFilter) value);
        }

        public int encodedSize(FilterContentIsLikelyNotAFilter value) {
            int size = value.unknownFields().u();
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (FilterContentIsLikelyNotAFilter) value);
        }

        public void encode(u writer, FilterContentIsLikelyNotAFilter value) {
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (FilterContentIsLikelyNotAFilter) value);
        }

        public void encode(w writer, FilterContentIsLikelyNotAFilter value) {
            writer.g(value.unknownFields());
        }

        @Override
        public Object redact(Object value) {
            return redact((FilterContentIsLikelyNotAFilter) value);
        }

        public FilterContentIsLikelyNotAFilter redact(FilterContentIsLikelyNotAFilter value) {
            return value.copy(e.l);
        }
    }
}
