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

public final class GetStoredFiltersMetadataResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(GetStoredFiltersMetadataResponse.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.StoredFilterMetadata#ADAPTER", jsonName = "filterLists",
            label = A.a.REPEATED,
            schemaIndex = 0, tag = 1)
    private final List<StoredFilterMetadata> filter_lists;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public GetStoredFiltersMetadataResponse() {
        this(Collections.emptyList(), null, e.l);
    }

    public GetStoredFiltersMetadataResponse(
            List<StoredFilterMetadata> filter_lists,
            AGOuterError error,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.filter_lists = M5.d.e("filter_lists", filter_lists);
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GetStoredFiltersMetadataResponse(
            List<StoredFilterMetadata> filter_lists,
            AGOuterError error,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : filter_lists,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final List<StoredFilterMetadata> getFilter_lists() {
        return filter_lists;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final GetStoredFiltersMetadataResponse copy(
            List<StoredFilterMetadata> filter_lists,
            AGOuterError error,
            e unknownFields) {
        return new GetStoredFiltersMetadataResponse(filter_lists, error, unknownFields);
    }

    public static GetStoredFiltersMetadataResponse copy$default(
            GetStoredFiltersMetadataResponse source,
            List<StoredFilterMetadata> filter_lists,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.filter_lists : filter_lists,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GetStoredFiltersMetadataResponse)) return false;
        GetStoredFiltersMetadataResponse that = (GetStoredFiltersMetadataResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.filter_lists, that.filter_lists)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.filter_lists);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.filter_lists.isEmpty()) {
            parts.add("filter_lists=" + this.filter_lists);
        }
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "GetStoredFiltersMetadataResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GetStoredFiltersMetadataResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GetStoredFiltersMetadataResponse decode(t reader) {
            long token = reader.e();
            List<StoredFilterMetadata> filter_lists = new ArrayList<>();
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        filter_lists.add((StoredFilterMetadata) StoredFilterMetadata.ADAPTER.decode(reader));
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GetStoredFiltersMetadataResponse(filter_lists, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GetStoredFiltersMetadataResponse) value);
        }

        public int encodedSize(GetStoredFiltersMetadataResponse value) {
            int size = value.unknownFields().u();
            size += StoredFilterMetadata.ADAPTER.asRepeated().encodedSizeWithTag(1, value.filter_lists);
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GetStoredFiltersMetadataResponse) value);
        }

        public void encode(u writer, GetStoredFiltersMetadataResponse value) {
            StoredFilterMetadata.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.filter_lists);
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GetStoredFiltersMetadataResponse) value);
        }

        public void encode(w writer, GetStoredFiltersMetadataResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            StoredFilterMetadata.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.filter_lists);
        }

        @Override
        public Object redact(Object value) {
            return redact((GetStoredFiltersMetadataResponse) value);
        }

        public GetStoredFiltersMetadataResponse redact(GetStoredFiltersMetadataResponse value) {
            return value.copy(
                    M5.d.a(value.filter_lists, StoredFilterMetadata.ADAPTER),
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
