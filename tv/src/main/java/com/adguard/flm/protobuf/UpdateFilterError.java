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

public final class UpdateFilterError extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(UpdateFilterError.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int filter_id;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final String message;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "filterUrl",
            schemaIndex = 2, tag = 3)
    private final String filter_url;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "httpClientError",
            schemaIndex = 3, tag = 4)
    private final String http_client_error;

    public UpdateFilterError() {
        this(0, "", null, null, e.l);
    }

    public UpdateFilterError(
            int filter_id,
            String message,
            String filter_url,
            String http_client_error,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.filter_id = filter_id;
        this.message = Objects.requireNonNull(message, "message");
        this.filter_url = filter_url;
        this.http_client_error = http_client_error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public UpdateFilterError(
            int filter_id,
            String message,
            String filter_url,
            String http_client_error,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? 0 : filter_id,
                (mask & 2) != 0 ? "" : message,
                (mask & 4) != 0 ? null : filter_url,
                (mask & 8) != 0 ? null : http_client_error,
                (mask & 16) != 0 ? e.l : unknownFields);
    }

    public final int getFilter_id() {
        return filter_id;
    }

    public final String getMessage() {
        return message;
    }

    public final String getFilter_url() {
        return filter_url;
    }

    public final String getHttp_client_error() {
        return http_client_error;
    }

    public final UpdateFilterError copy(
            int filter_id,
            String message,
            String filter_url,
            String http_client_error,
            e unknownFields) {
        return new UpdateFilterError(filter_id, message, filter_url, http_client_error, unknownFields);
    }

    public static UpdateFilterError copy$default(
            UpdateFilterError source,
            int filter_id,
            String message,
            String filter_url,
            String http_client_error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.filter_id : filter_id,
                (mask & 2) != 0 ? source.message : message,
                (mask & 4) != 0 ? source.filter_url : filter_url,
                (mask & 8) != 0 ? source.http_client_error : http_client_error,
                (mask & 16) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof UpdateFilterError)) return false;
        UpdateFilterError that = (UpdateFilterError) other;
        return unknownFields().equals(that.unknownFields())
                && this.filter_id == that.filter_id
                && Objects.equals(this.message, that.message)
                && Objects.equals(this.filter_url, that.filter_url)
                && Objects.equals(this.http_client_error, that.http_client_error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.filter_id);
        hash = 37 * hash + Objects.hashCode(this.message);
        hash = 37 * hash + Objects.hashCode(this.filter_url);
        hash = 37 * hash + Objects.hashCode(this.http_client_error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("filter_id=" + this.filter_id);
        parts.add("message=" + M5.d.f(this.message));
        if (this.filter_url != null) {
            parts.add("filter_url=" + M5.d.f(this.filter_url));
        }
        if (this.http_client_error != null) {
            parts.add("http_client_error=" + M5.d.f(this.http_client_error));
        }
        return "UpdateFilterError{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.UpdateFilterError",
                    syntax, null, "misc_models.proto");
        }

        @Override
        public UpdateFilterError decode(t reader) {
            long token = reader.e();
            int filter_id = 0;
            String message = "";
            String filter_url = null;
            String http_client_error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        filter_id = (Integer) q.INT32.decode(reader);
                        break;
                    case 2:
                        message = (String) q.STRING.decode(reader);
                        break;
                    case 3:
                        filter_url = (String) q.STRING.decode(reader);
                        break;
                    case 4:
                        http_client_error = (String) q.STRING.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new UpdateFilterError(filter_id, message, filter_url, http_client_error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((UpdateFilterError) value);
        }

        public int encodedSize(UpdateFilterError value) {
            int size = value.unknownFields().u();
            if (value.filter_id != 0) {
                size += q.INT32.encodedSizeWithTag(1, value.filter_id);
            }
            if (!value.message.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(2, value.message);
            }
            size += q.STRING.encodedSizeWithTag(3, value.filter_url);
            size += q.STRING.encodedSizeWithTag(4, value.http_client_error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (UpdateFilterError) value);
        }

        public void encode(u writer, UpdateFilterError value) {
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
            if (!value.message.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.message);
            }
            q.STRING.encodeWithTag(writer, 3, value.filter_url);
            q.STRING.encodeWithTag(writer, 4, value.http_client_error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (UpdateFilterError) value);
        }

        public void encode(w writer, UpdateFilterError value) {
            writer.g(value.unknownFields());
            q.STRING.encodeWithTag(writer, 4, value.http_client_error);
            q.STRING.encodeWithTag(writer, 3, value.filter_url);
            if (!value.message.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.message);
            }
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((UpdateFilterError) value);
        }

        public UpdateFilterError redact(UpdateFilterError value) {
            return value.copy(
                    value.filter_id,
                    value.message,
                    value.filter_url,
                    value.http_client_error,
                    e.l);
        }
    }
}
