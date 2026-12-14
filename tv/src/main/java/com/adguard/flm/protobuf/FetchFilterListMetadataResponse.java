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

public final class FetchFilterListMetadataResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(FetchFilterListMetadataResponse.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.FilterListMetadata#ADAPTER",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final FilterListMetadata metadata;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public FetchFilterListMetadataResponse() {
        this(null, null, e.l);
    }

    public FetchFilterListMetadataResponse(FilterListMetadata metadata, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.metadata = metadata;
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public FetchFilterListMetadataResponse(
            FilterListMetadata metadata,
            AGOuterError error,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? null : metadata,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final FilterListMetadata getMetadata() {
        return metadata;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final FetchFilterListMetadataResponse copy(FilterListMetadata metadata, AGOuterError error, e unknownFields) {
        return new FetchFilterListMetadataResponse(metadata, error, unknownFields);
    }

    public static FetchFilterListMetadataResponse copy$default(
            FetchFilterListMetadataResponse source,
            FilterListMetadata metadata,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.metadata : metadata,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FetchFilterListMetadataResponse)) return false;
        FetchFilterListMetadataResponse that = (FetchFilterListMetadataResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.metadata, that.metadata)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.metadata);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (this.metadata != null) {
            parts.add("metadata=" + this.metadata);
        }
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "FetchFilterListMetadataResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.FetchFilterListMetadataResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public FetchFilterListMetadataResponse decode(t reader) {
            long token = reader.e();
            FilterListMetadata metadata = null;
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        metadata = (FilterListMetadata) FilterListMetadata.ADAPTER.decode(reader);
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new FetchFilterListMetadataResponse(metadata, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((FetchFilterListMetadataResponse) value);
        }

        public int encodedSize(FetchFilterListMetadataResponse value) {
            int size = value.unknownFields().u();
            if (value.metadata != null) {
                size += FilterListMetadata.ADAPTER.encodedSizeWithTag(1, value.metadata);
            }
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (FetchFilterListMetadataResponse) value);
        }

        public void encode(u writer, FetchFilterListMetadataResponse value) {
            if (value.metadata != null) {
                FilterListMetadata.ADAPTER.encodeWithTag(writer, 1, value.metadata);
            }
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (FetchFilterListMetadataResponse) value);
        }

        public void encode(w writer, FetchFilterListMetadataResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            if (value.metadata != null) {
                FilterListMetadata.ADAPTER.encodeWithTag(writer, 1, value.metadata);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((FetchFilterListMetadataResponse) value);
        }

        public FetchFilterListMetadataResponse redact(FetchFilterListMetadataResponse value) {
            return value.copy(
                    value.metadata == null ? null : (FilterListMetadata) FilterListMetadata.ADAPTER.redact(value.metadata),
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
