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

public final class UpdateCustomFilterMetadataRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(UpdateCustomFilterMetadataRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int filter_id;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final String title;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 2, tag = 3)
    private final boolean is_trusted;

    public UpdateCustomFilterMetadataRequest() {
        this(0, "", false, e.l);
    }

    public UpdateCustomFilterMetadataRequest(int filter_id, String title, boolean is_trusted, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.filter_id = filter_id;
        this.title = Objects.requireNonNull(title, "title");
        this.is_trusted = is_trusted;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public UpdateCustomFilterMetadataRequest(
            int filter_id,
            String title,
            boolean is_trusted,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? 0 : filter_id,
                (mask & 2) != 0 ? "" : title,
                (mask & 4) != 0 ? false : is_trusted,
                (mask & 8) != 0 ? e.l : unknownFields);
    }

    public final int getFilter_id() {
        return filter_id;
    }

    public final String getTitle() {
        return title;
    }

    public final boolean is_trusted() {
        return is_trusted;
    }

    public final UpdateCustomFilterMetadataRequest copy(int filter_id, String title, boolean is_trusted, e unknownFields) {
        return new UpdateCustomFilterMetadataRequest(filter_id, title, is_trusted, unknownFields);
    }

    public static UpdateCustomFilterMetadataRequest copy$default(
            UpdateCustomFilterMetadataRequest source,
            int filter_id,
            String title,
            boolean is_trusted,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.filter_id : filter_id,
                (mask & 2) != 0 ? source.title : title,
                (mask & 4) != 0 ? source.is_trusted : is_trusted,
                (mask & 8) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof UpdateCustomFilterMetadataRequest)) return false;
        UpdateCustomFilterMetadataRequest that = (UpdateCustomFilterMetadataRequest) other;
        return unknownFields().equals(that.unknownFields())
                && this.filter_id == that.filter_id
                && Objects.equals(this.title, that.title)
                && this.is_trusted == that.is_trusted;
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.filter_id);
        hash = 37 * hash + Objects.hashCode(this.title);
        hash = 37 * hash + Boolean.hashCode(this.is_trusted);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("filter_id=" + this.filter_id);
        parts.add("title=" + M5.d.f(this.title));
        parts.add("is_trusted=" + this.is_trusted);
        return "UpdateCustomFilterMetadataRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.UpdateCustomFilterMetadataRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public UpdateCustomFilterMetadataRequest decode(t reader) {
            long token = reader.e();
            int filter_id = 0;
            String title = "";
            boolean is_trusted = false;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        filter_id = (Integer) q.INT32.decode(reader);
                        break;
                    case 2:
                        title = (String) q.STRING.decode(reader);
                        break;
                    case 3:
                        is_trusted = (Boolean) q.BOOL.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new UpdateCustomFilterMetadataRequest(filter_id, title, is_trusted, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((UpdateCustomFilterMetadataRequest) value);
        }

        public int encodedSize(UpdateCustomFilterMetadataRequest value) {
            int size = value.unknownFields().u();
            if (value.filter_id != 0) {
                size += q.INT32.encodedSizeWithTag(1, value.filter_id);
            }
            if (!value.title.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(2, value.title);
            }
            if (value.is_trusted) {
                size += q.BOOL.encodedSizeWithTag(3, value.is_trusted);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (UpdateCustomFilterMetadataRequest) value);
        }

        public void encode(u writer, UpdateCustomFilterMetadataRequest value) {
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
            if (!value.title.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.title);
            }
            if (value.is_trusted) {
                q.BOOL.encodeWithTag(writer, 3, value.is_trusted);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (UpdateCustomFilterMetadataRequest) value);
        }

        public void encode(w writer, UpdateCustomFilterMetadataRequest value) {
            writer.g(value.unknownFields());
            if (value.is_trusted) {
                q.BOOL.encodeWithTag(writer, 3, value.is_trusted);
            }
            if (!value.title.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.title);
            }
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((UpdateCustomFilterMetadataRequest) value);
        }

        public UpdateCustomFilterMetadataRequest redact(UpdateCustomFilterMetadataRequest value) {
            return value.copy(value.filter_id, value.title, value.is_trusted, e.l);
        }
    }
}
