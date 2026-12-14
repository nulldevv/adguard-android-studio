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
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class HttpClientBodyRecoveryFailed extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(HttpClientBodyRecoveryFailed.class), y.PROTO_3);

    public HttpClientBodyRecoveryFailed() {
        this(e.l);
    }

    public HttpClientBodyRecoveryFailed(e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public HttpClientBodyRecoveryFailed(e unknownFields, int mask, h marker) {
        this((mask & 1) != 0 ? e.l : unknownFields);
    }

    public final HttpClientBodyRecoveryFailed copy(e unknownFields) {
        return new HttpClientBodyRecoveryFailed(unknownFields);
    }

    public static HttpClientBodyRecoveryFailed copy$default(
            HttpClientBodyRecoveryFailed source,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy((mask & 1) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof HttpClientBodyRecoveryFailed)) return false;
        HttpClientBodyRecoveryFailed that = (HttpClientBodyRecoveryFailed) other;
        return unknownFields().equals(that.unknownFields());
    }

    @Override
    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override
    public String toString() {
        return "HttpClientBodyRecoveryFailed{}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.HttpClientBodyRecoveryFailed",
                    syntax, null, "outer_error.proto");
        }

        @Override
        public HttpClientBodyRecoveryFailed decode(t reader) {
            long token = reader.e();
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                reader.p(tag);
            }
            return new HttpClientBodyRecoveryFailed(reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((HttpClientBodyRecoveryFailed) value);
        }

        public int encodedSize(HttpClientBodyRecoveryFailed value) {
            int size = value.unknownFields().u();
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (HttpClientBodyRecoveryFailed) value);
        }

        public void encode(u writer, HttpClientBodyRecoveryFailed value) {
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (HttpClientBodyRecoveryFailed) value);
        }

        public void encode(w writer, HttpClientBodyRecoveryFailed value) {
            writer.g(value.unknownFields());
        }

        @Override
        public Object redact(Object value) {
            return redact((HttpClientBodyRecoveryFailed) value);
        }

        public HttpClientBodyRecoveryFailed redact(HttpClientBodyRecoveryFailed value) {
            return value.copy(e.l);
        }
    }
}
