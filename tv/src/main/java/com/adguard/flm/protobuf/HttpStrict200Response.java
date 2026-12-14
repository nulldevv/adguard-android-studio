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

public final class HttpStrict200Response extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(HttpStrict200Response.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "statusCode",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int status_code;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final String url;

    public HttpStrict200Response() {
        this(0, "", e.l);
    }

    public HttpStrict200Response(int status_code, String url, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.status_code = status_code;
        this.url = Objects.requireNonNull(url, "url");
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public HttpStrict200Response(int status_code, String url, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? 0 : status_code,
                (mask & 2) != 0 ? "" : url,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final int getStatus_code() {
        return status_code;
    }

    public final String getUrl() {
        return url;
    }

    public final HttpStrict200Response copy(int status_code, String url, e unknownFields) {
        return new HttpStrict200Response(status_code, url, unknownFields);
    }

    public static HttpStrict200Response copy$default(
            HttpStrict200Response source,
            int status_code,
            String url,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.status_code : status_code,
                (mask & 2) != 0 ? source.url : url,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof HttpStrict200Response)) return false;
        HttpStrict200Response that = (HttpStrict200Response) other;
        return unknownFields().equals(that.unknownFields())
                && this.status_code == that.status_code
                && Objects.equals(this.url, that.url);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.status_code);
        hash = 37 * hash + Objects.hashCode(this.url);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("status_code=" + this.status_code);
        parts.add("url=" + M5.d.f(this.url));
        return "HttpStrict200Response{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.HttpStrict200Response",
                    syntax, null, "outer_error.proto");
        }

        @Override
        public HttpStrict200Response decode(t reader) {
            long token = reader.e();
            int status_code = 0;
            String url = "";
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        status_code = (Integer) q.UINT32.decode(reader);
                        break;
                    case 2:
                        url = (String) q.STRING.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new HttpStrict200Response(status_code, url, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((HttpStrict200Response) value);
        }

        public int encodedSize(HttpStrict200Response value) {
            int size = value.unknownFields().u();
            if (value.status_code != 0) {
                size += q.UINT32.encodedSizeWithTag(1, value.status_code);
            }
            if (!value.url.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(2, value.url);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (HttpStrict200Response) value);
        }

        public void encode(u writer, HttpStrict200Response value) {
            if (value.status_code != 0) {
                q.UINT32.encodeWithTag(writer, 1, value.status_code);
            }
            if (!value.url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.url);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (HttpStrict200Response) value);
        }

        public void encode(w writer, HttpStrict200Response value) {
            writer.g(value.unknownFields());
            if (!value.url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.url);
            }
            if (value.status_code != 0) {
                q.UINT32.encodeWithTag(writer, 1, value.status_code);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((HttpStrict200Response) value);
        }

        public HttpStrict200Response redact(HttpStrict200Response value) {
            return value.copy(value.status_code, value.url, e.l);
        }
    }
}
