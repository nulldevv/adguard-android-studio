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

public final class GetStoredFilterMetadataByIdResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(GetStoredFilterMetadataByIdResponse.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.StoredFilterMetadata#ADAPTER", jsonName = "filterList",
            schemaIndex = 0, tag = 1)
    private final StoredFilterMetadata filter_list;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public GetStoredFilterMetadataByIdResponse() {
        this(null, null, e.l);
    }

    public GetStoredFilterMetadataByIdResponse(StoredFilterMetadata filter_list, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.filter_list = filter_list;
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GetStoredFilterMetadataByIdResponse(
            StoredFilterMetadata filter_list,
            AGOuterError error,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? null : filter_list,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final StoredFilterMetadata getFilter_list() {
        return filter_list;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final GetStoredFilterMetadataByIdResponse copy(StoredFilterMetadata filter_list, AGOuterError error, e unknownFields) {
        return new GetStoredFilterMetadataByIdResponse(filter_list, error, unknownFields);
    }

    public static GetStoredFilterMetadataByIdResponse copy$default(
            GetStoredFilterMetadataByIdResponse source,
            StoredFilterMetadata filter_list,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.filter_list : filter_list,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GetStoredFilterMetadataByIdResponse)) return false;
        GetStoredFilterMetadataByIdResponse that = (GetStoredFilterMetadataByIdResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.filter_list, that.filter_list)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.filter_list);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (this.filter_list != null) {
            parts.add("filter_list=" + this.filter_list);
        }
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "GetStoredFilterMetadataByIdResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GetStoredFilterMetadataByIdResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GetStoredFilterMetadataByIdResponse decode(t reader) {
            long token = reader.e();
            StoredFilterMetadata filter_list = null;
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        filter_list = (StoredFilterMetadata) StoredFilterMetadata.ADAPTER.decode(reader);
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GetStoredFilterMetadataByIdResponse(filter_list, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GetStoredFilterMetadataByIdResponse) value);
        }

        public int encodedSize(GetStoredFilterMetadataByIdResponse value) {
            int size = value.unknownFields().u();
            size += StoredFilterMetadata.ADAPTER.encodedSizeWithTag(1, value.filter_list);
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GetStoredFilterMetadataByIdResponse) value);
        }

        public void encode(u writer, GetStoredFilterMetadataByIdResponse value) {
            StoredFilterMetadata.ADAPTER.encodeWithTag(writer, 1, value.filter_list);
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GetStoredFilterMetadataByIdResponse) value);
        }

        public void encode(w writer, GetStoredFilterMetadataByIdResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            StoredFilterMetadata.ADAPTER.encodeWithTag(writer, 1, value.filter_list);
        }

        @Override
        public Object redact(Object value) {
            return redact((GetStoredFilterMetadataByIdResponse) value);
        }

        public GetStoredFilterMetadataByIdResponse redact(GetStoredFilterMetadataByIdResponse value) {
            return value.copy(
                    value.filter_list == null ? null : (StoredFilterMetadata) StoredFilterMetadata.ADAPTER.redact(value.filter_list),
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
