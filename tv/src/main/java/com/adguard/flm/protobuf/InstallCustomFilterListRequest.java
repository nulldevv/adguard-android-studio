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

public final class InstallCustomFilterListRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(InstallCustomFilterListRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "downloadUrl",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final String download_url;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final boolean is_trusted;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            schemaIndex = 2, tag = 3)
    private final String title;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            schemaIndex = 3, tag = 4)
    private final String description;

    public InstallCustomFilterListRequest() {
        this("", false, null, null, e.l);
    }

    public InstallCustomFilterListRequest(
            String download_url,
            boolean is_trusted,
            String title,
            String description,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.download_url = Objects.requireNonNull(download_url, "download_url");
        this.is_trusted = is_trusted;
        this.title = title;
        this.description = description;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public InstallCustomFilterListRequest(
            String download_url,
            boolean is_trusted,
            String title,
            String description,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? "" : download_url,
                (mask & 2) != 0 ? false : is_trusted,
                (mask & 4) != 0 ? null : title,
                (mask & 8) != 0 ? null : description,
                (mask & 16) != 0 ? e.l : unknownFields);
    }

    public final String getDownload_url() {
        return download_url;
    }

    public final boolean is_trusted() {
        return is_trusted;
    }

    public final String getTitle() {
        return title;
    }

    public final String getDescription() {
        return description;
    }

    public final InstallCustomFilterListRequest copy(
            String download_url,
            boolean is_trusted,
            String title,
            String description,
            e unknownFields) {
        return new InstallCustomFilterListRequest(download_url, is_trusted, title, description, unknownFields);
    }

    public static InstallCustomFilterListRequest copy$default(
            InstallCustomFilterListRequest source,
            String download_url,
            boolean is_trusted,
            String title,
            String description,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.download_url : download_url,
                (mask & 2) != 0 ? source.is_trusted : is_trusted,
                (mask & 4) != 0 ? source.title : title,
                (mask & 8) != 0 ? source.description : description,
                (mask & 16) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof InstallCustomFilterListRequest)) return false;
        InstallCustomFilterListRequest that = (InstallCustomFilterListRequest) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.download_url, that.download_url)
                && this.is_trusted == that.is_trusted
                && Objects.equals(this.title, that.title)
                && Objects.equals(this.description, that.description);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.download_url);
        hash = 37 * hash + Boolean.hashCode(this.is_trusted);
        hash = 37 * hash + Objects.hashCode(this.title);
        hash = 37 * hash + Objects.hashCode(this.description);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("download_url=" + M5.d.f(this.download_url));
        parts.add("is_trusted=" + this.is_trusted);
        if (this.title != null) {
            parts.add("title=" + M5.d.f(this.title));
        }
        if (this.description != null) {
            parts.add("description=" + M5.d.f(this.description));
        }
        return "InstallCustomFilterListRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.InstallCustomFilterListRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public InstallCustomFilterListRequest decode(t reader) {
            long token = reader.e();
            String download_url = "";
            boolean is_trusted = false;
            String title = null;
            String description = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        download_url = (String) q.STRING.decode(reader);
                        break;
                    case 2:
                        is_trusted = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 3:
                        title = (String) q.STRING.decode(reader);
                        break;
                    case 4:
                        description = (String) q.STRING.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new InstallCustomFilterListRequest(download_url, is_trusted, title, description, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((InstallCustomFilterListRequest) value);
        }

        public int encodedSize(InstallCustomFilterListRequest value) {
            int size = value.unknownFields().u();
            if (!value.download_url.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(1, value.download_url);
            }
            if (value.is_trusted) {
                size += q.BOOL.encodedSizeWithTag(2, value.is_trusted);
            }
            size += q.STRING.encodedSizeWithTag(3, value.title);
            size += q.STRING.encodedSizeWithTag(4, value.description);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (InstallCustomFilterListRequest) value);
        }

        public void encode(u writer, InstallCustomFilterListRequest value) {
            if (!value.download_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.download_url);
            }
            if (value.is_trusted) {
                q.BOOL.encodeWithTag(writer, 2, value.is_trusted);
            }
            q.STRING.encodeWithTag(writer, 3, value.title);
            q.STRING.encodeWithTag(writer, 4, value.description);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (InstallCustomFilterListRequest) value);
        }

        public void encode(w writer, InstallCustomFilterListRequest value) {
            writer.g(value.unknownFields());
            q.STRING.encodeWithTag(writer, 4, value.description);
            q.STRING.encodeWithTag(writer, 3, value.title);
            if (value.is_trusted) {
                q.BOOL.encodeWithTag(writer, 2, value.is_trusted);
            }
            if (!value.download_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.download_url);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((InstallCustomFilterListRequest) value);
        }

        public InstallCustomFilterListRequest redact(InstallCustomFilterListRequest value) {
            return value.copy(value.download_url, value.is_trusted, value.title, value.description, e.l);
        }
    }
}
