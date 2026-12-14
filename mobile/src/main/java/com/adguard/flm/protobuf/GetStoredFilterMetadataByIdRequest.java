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

public final class GetStoredFilterMetadataByIdRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(GetStoredFilterMetadataByIdRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int id;

    public GetStoredFilterMetadataByIdRequest() {
        this(0, e.l);
    }

    public GetStoredFilterMetadataByIdRequest(int id, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.id = id;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GetStoredFilterMetadataByIdRequest(int id, e unknownFields, int mask, h marker) {
        this((mask & 1) != 0 ? 0 : id, (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final int getId() {
        return id;
    }

    public final GetStoredFilterMetadataByIdRequest copy(int id, e unknownFields) {
        return new GetStoredFilterMetadataByIdRequest(id, unknownFields);
    }

    public static GetStoredFilterMetadataByIdRequest copy$default(
            GetStoredFilterMetadataByIdRequest source,
            int id,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.id : id,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GetStoredFilterMetadataByIdRequest)) return false;
        GetStoredFilterMetadataByIdRequest that = (GetStoredFilterMetadataByIdRequest) other;
        return unknownFields().equals(that.unknownFields())
                && this.id == that.id;
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.id);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("id=" + this.id);
        return "GetStoredFilterMetadataByIdRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GetStoredFilterMetadataByIdRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GetStoredFilterMetadataByIdRequest decode(t reader) {
            long token = reader.e();
            int id = 0;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        id = (Integer) q.INT32.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GetStoredFilterMetadataByIdRequest(id, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GetStoredFilterMetadataByIdRequest) value);
        }

        public int encodedSize(GetStoredFilterMetadataByIdRequest value) {
            int size = value.unknownFields().u();
            if (value.id != 0) {
                size += q.INT32.encodedSizeWithTag(1, value.id);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GetStoredFilterMetadataByIdRequest) value);
        }

        public void encode(u writer, GetStoredFilterMetadataByIdRequest value) {
            if (value.id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.id);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GetStoredFilterMetadataByIdRequest) value);
        }

        public void encode(w writer, GetStoredFilterMetadataByIdRequest value) {
            writer.g(value.unknownFields());
            if (value.id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((GetStoredFilterMetadataByIdRequest) value);
        }

        public GetStoredFilterMetadataByIdRequest redact(GetStoredFilterMetadataByIdRequest value) {
            return value.copy(value.id, e.l);
        }
    }
}
