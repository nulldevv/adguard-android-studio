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

public final class FilterListMetadataWithBody extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(FilterListMetadataWithBody.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.FilterListMetadata#ADAPTER",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final FilterListMetadata metadata;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "filterBody",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final String filter_body;

    public FilterListMetadataWithBody() {
        this(null, "", e.l);
    }

    public FilterListMetadataWithBody(FilterListMetadata metadata, String filter_body, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.metadata = metadata;
        this.filter_body = Objects.requireNonNull(filter_body, "filter_body");
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public FilterListMetadataWithBody(
            FilterListMetadata metadata,
            String filter_body,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? null : metadata,
                (mask & 2) != 0 ? "" : filter_body,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final FilterListMetadata getMetadata() {
        return metadata;
    }

    public final String getFilter_body() {
        return filter_body;
    }

    public final FilterListMetadataWithBody copy(FilterListMetadata metadata, String filter_body, e unknownFields) {
        return new FilterListMetadataWithBody(metadata, filter_body, unknownFields);
    }

    public static FilterListMetadataWithBody copy$default(
            FilterListMetadataWithBody source,
            FilterListMetadata metadata,
            String filter_body,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.metadata : metadata,
                (mask & 2) != 0 ? source.filter_body : filter_body,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FilterListMetadataWithBody)) return false;
        FilterListMetadataWithBody that = (FilterListMetadataWithBody) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.metadata, that.metadata)
                && Objects.equals(this.filter_body, that.filter_body);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.metadata);
        hash = 37 * hash + Objects.hashCode(this.filter_body);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (this.metadata != null) {
            parts.add("metadata=" + this.metadata);
        }
        parts.add("filter_body=" + E6.d.f(this.filter_body));
        return "FilterListMetadataWithBody{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.FilterListMetadataWithBody",
                    syntax, null, "filters.proto");
        }

        @Override
        public FilterListMetadataWithBody decode(t reader) {
            long token = reader.e();
            FilterListMetadata metadata = null;
            String filter_body = "";
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        metadata = (FilterListMetadata) FilterListMetadata.ADAPTER.decode(reader);
                        break;
                    case 2:
                        filter_body = (String) q.STRING.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new FilterListMetadataWithBody(metadata, filter_body, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((FilterListMetadataWithBody) value);
        }

        public int encodedSize(FilterListMetadataWithBody value) {
            int size = value.unknownFields().u();
            if (value.metadata != null) {
                size += FilterListMetadata.ADAPTER.encodedSizeWithTag(1, value.metadata);
            }
            if (!value.filter_body.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(2, value.filter_body);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (FilterListMetadataWithBody) value);
        }

        public void encode(u writer, FilterListMetadataWithBody value) {
            if (value.metadata != null) {
                FilterListMetadata.ADAPTER.encodeWithTag(writer, 1, value.metadata);
            }
            if (!value.filter_body.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.filter_body);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (FilterListMetadataWithBody) value);
        }

        public void encode(w writer, FilterListMetadataWithBody value) {
            writer.g(value.unknownFields());
            if (!value.filter_body.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.filter_body);
            }
            if (value.metadata != null) {
                FilterListMetadata.ADAPTER.encodeWithTag(writer, 1, value.metadata);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((FilterListMetadataWithBody) value);
        }

        public FilterListMetadataWithBody redact(FilterListMetadataWithBody value) {
            return value.copy(
                    value.metadata == null ? null : (FilterListMetadata) FilterListMetadata.ADAPTER.redact(value.metadata),
                    value.filter_body,
                    e.l);
        }
    }
}
