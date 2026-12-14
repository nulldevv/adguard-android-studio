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

public final class FetchFilterListMetadataWithBodyRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(FetchFilterListMetadataWithBodyRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final String url;

    public FetchFilterListMetadataWithBodyRequest() {
        this("", e.l);
    }

    public FetchFilterListMetadataWithBodyRequest(String url, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.url = Objects.requireNonNull(url, "url");
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public FetchFilterListMetadataWithBodyRequest(String url, e unknownFields, int mask, h marker) {
        this((mask & 1) != 0 ? "" : url, (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final String getUrl() {
        return url;
    }

    public final FetchFilterListMetadataWithBodyRequest copy(String url, e unknownFields) {
        return new FetchFilterListMetadataWithBodyRequest(url, unknownFields);
    }

    public static FetchFilterListMetadataWithBodyRequest copy$default(
            FetchFilterListMetadataWithBodyRequest source,
            String url,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.url : url,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FetchFilterListMetadataWithBodyRequest)) return false;
        FetchFilterListMetadataWithBodyRequest that = (FetchFilterListMetadataWithBodyRequest) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.url, that.url);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.url);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("url=" + E6.d.f(this.url));
        return "FetchFilterListMetadataWithBodyRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.FetchFilterListMetadataWithBodyRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public FetchFilterListMetadataWithBodyRequest decode(t reader) {
            long token = reader.e();
            String url = "";
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        url = (String) q.STRING.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new FetchFilterListMetadataWithBodyRequest(url, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((FetchFilterListMetadataWithBodyRequest) value);
        }

        public int encodedSize(FetchFilterListMetadataWithBodyRequest value) {
            int size = value.unknownFields().u();
            if (!value.url.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(1, value.url);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (FetchFilterListMetadataWithBodyRequest) value);
        }

        public void encode(u writer, FetchFilterListMetadataWithBodyRequest value) {
            if (!value.url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.url);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (FetchFilterListMetadataWithBodyRequest) value);
        }

        public void encode(w writer, FetchFilterListMetadataWithBodyRequest value) {
            writer.g(value.unknownFields());
            if (!value.url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.url);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((FetchFilterListMetadataWithBodyRequest) value);
        }

        public FetchFilterListMetadataWithBodyRequest redact(FetchFilterListMetadataWithBodyRequest value) {
            return value.copy(value.url, e.l);
        }
    }
}
