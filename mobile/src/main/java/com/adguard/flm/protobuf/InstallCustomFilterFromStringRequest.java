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

public final class InstallCustomFilterFromStringRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(InstallCustomFilterFromStringRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "downloadUrl",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final String download_url;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "lastDownloadTime",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final long last_download_time;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isEnabled",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 2, tag = 3)
    private final boolean is_enabled;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 3, tag = 4)
    private final boolean is_trusted;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "filterBody",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 4, tag = 5)
    private final String filter_body;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "customTitle",
            schemaIndex = 5, tag = 6)
    private final String custom_title;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "customDescription",
            schemaIndex = 6, tag = 7)
    private final String custom_description;

    public InstallCustomFilterFromStringRequest() {
        this("", 0L, false, false, "", null, null, e.l);
    }

    public InstallCustomFilterFromStringRequest(
            String download_url,
            long last_download_time,
            boolean is_enabled,
            boolean is_trusted,
            String filter_body,
            String custom_title,
            String custom_description,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.download_url = Objects.requireNonNull(download_url, "download_url");
        this.last_download_time = last_download_time;
        this.is_enabled = is_enabled;
        this.is_trusted = is_trusted;
        this.filter_body = Objects.requireNonNull(filter_body, "filter_body");
        this.custom_title = custom_title;
        this.custom_description = custom_description;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public InstallCustomFilterFromStringRequest(
            String download_url,
            long last_download_time,
            boolean is_enabled,
            boolean is_trusted,
            String filter_body,
            String custom_title,
            String custom_description,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? "" : download_url,
                (mask & 2) != 0 ? 0L : last_download_time,
                (mask & 4) != 0 ? false : is_enabled,
                (mask & 8) != 0 ? false : is_trusted,
                (mask & 16) != 0 ? "" : filter_body,
                (mask & 32) != 0 ? null : custom_title,
                (mask & 64) != 0 ? null : custom_description,
                (mask & 128) != 0 ? e.l : unknownFields);
    }

    public final String getDownload_url() {
        return download_url;
    }

    public final long getLast_download_time() {
        return last_download_time;
    }

    public final boolean is_enabled() {
        return is_enabled;
    }

    public final boolean is_trusted() {
        return is_trusted;
    }

    public final String getFilter_body() {
        return filter_body;
    }

    public final String getCustom_title() {
        return custom_title;
    }

    public final String getCustom_description() {
        return custom_description;
    }

    public final InstallCustomFilterFromStringRequest copy(
            String download_url,
            long last_download_time,
            boolean is_enabled,
            boolean is_trusted,
            String filter_body,
            String custom_title,
            String custom_description,
            e unknownFields) {
        return new InstallCustomFilterFromStringRequest(
                download_url,
                last_download_time,
                is_enabled,
                is_trusted,
                filter_body,
                custom_title,
                custom_description,
                unknownFields);
    }

    public static InstallCustomFilterFromStringRequest copy$default(
            InstallCustomFilterFromStringRequest source,
            String download_url,
            long last_download_time,
            boolean is_enabled,
            boolean is_trusted,
            String filter_body,
            String custom_title,
            String custom_description,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.download_url : download_url,
                (mask & 2) != 0 ? source.last_download_time : last_download_time,
                (mask & 4) != 0 ? source.is_enabled : is_enabled,
                (mask & 8) != 0 ? source.is_trusted : is_trusted,
                (mask & 16) != 0 ? source.filter_body : filter_body,
                (mask & 32) != 0 ? source.custom_title : custom_title,
                (mask & 64) != 0 ? source.custom_description : custom_description,
                (mask & 128) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof InstallCustomFilterFromStringRequest)) return false;
        InstallCustomFilterFromStringRequest that = (InstallCustomFilterFromStringRequest) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.download_url, that.download_url)
                && this.last_download_time == that.last_download_time
                && this.is_enabled == that.is_enabled
                && this.is_trusted == that.is_trusted
                && Objects.equals(this.filter_body, that.filter_body)
                && Objects.equals(this.custom_title, that.custom_title)
                && Objects.equals(this.custom_description, that.custom_description);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.download_url);
        hash = 37 * hash + Long.hashCode(this.last_download_time);
        hash = 37 * hash + Boolean.hashCode(this.is_enabled);
        hash = 37 * hash + Boolean.hashCode(this.is_trusted);
        hash = 37 * hash + Objects.hashCode(this.filter_body);
        hash = 37 * hash + Objects.hashCode(this.custom_title);
        hash = 37 * hash + Objects.hashCode(this.custom_description);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("download_url=" + E6.d.f(this.download_url));
        parts.add("last_download_time=" + this.last_download_time);
        parts.add("is_enabled=" + this.is_enabled);
        parts.add("is_trusted=" + this.is_trusted);
        parts.add("filter_body=" + E6.d.f(this.filter_body));
        if (this.custom_title != null) {
            parts.add("custom_title=" + E6.d.f(this.custom_title));
        }
        if (this.custom_description != null) {
            parts.add("custom_description=" + E6.d.f(this.custom_description));
        }
        return "InstallCustomFilterFromStringRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.InstallCustomFilterFromStringRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public InstallCustomFilterFromStringRequest decode(t reader) {
            long token = reader.e();
            String download_url = "";
            long last_download_time = 0L;
            boolean is_enabled = false;
            boolean is_trusted = false;
            String filter_body = "";
            String custom_title = null;
            String custom_description = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        download_url = (String) q.STRING.decode(reader);
                        break;
                    case 2:
                        last_download_time = (Long) q.INT64.decode(reader);
                        break;
                    case 3:
                        is_enabled = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 4:
                        is_trusted = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 5:
                        filter_body = (String) q.STRING.decode(reader);
                        break;
                    case 6:
                        custom_title = (String) q.STRING.decode(reader);
                        break;
                    case 7:
                        custom_description = (String) q.STRING.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new InstallCustomFilterFromStringRequest(
                    download_url,
                    last_download_time,
                    is_enabled,
                    is_trusted,
                    filter_body,
                    custom_title,
                    custom_description,
                    reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((InstallCustomFilterFromStringRequest) value);
        }

        public int encodedSize(InstallCustomFilterFromStringRequest value) {
            int size = value.unknownFields().u();
            if (!value.download_url.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(1, value.download_url);
            }
            if (value.last_download_time != 0L) {
                size += q.INT64.encodedSizeWithTag(2, value.last_download_time);
            }
            if (value.is_enabled) {
                size += q.BOOL.encodedSizeWithTag(3, value.is_enabled);
            }
            if (value.is_trusted) {
                size += q.BOOL.encodedSizeWithTag(4, value.is_trusted);
            }
            if (!value.filter_body.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(5, value.filter_body);
            }
            size += q.STRING.encodedSizeWithTag(6, value.custom_title);
            size += q.STRING.encodedSizeWithTag(7, value.custom_description);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (InstallCustomFilterFromStringRequest) value);
        }

        public void encode(u writer, InstallCustomFilterFromStringRequest value) {
            if (!value.download_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.download_url);
            }
            if (value.last_download_time != 0L) {
                q.INT64.encodeWithTag(writer, 2, value.last_download_time);
            }
            if (value.is_enabled) {
                q.BOOL.encodeWithTag(writer, 3, value.is_enabled);
            }
            if (value.is_trusted) {
                q.BOOL.encodeWithTag(writer, 4, value.is_trusted);
            }
            if (!value.filter_body.isEmpty()) {
                q.STRING.encodeWithTag(writer, 5, value.filter_body);
            }
            q.STRING.encodeWithTag(writer, 6, value.custom_title);
            q.STRING.encodeWithTag(writer, 7, value.custom_description);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (InstallCustomFilterFromStringRequest) value);
        }

        public void encode(w writer, InstallCustomFilterFromStringRequest value) {
            writer.g(value.unknownFields());
            q.STRING.encodeWithTag(writer, 7, value.custom_description);
            q.STRING.encodeWithTag(writer, 6, value.custom_title);
            if (!value.filter_body.isEmpty()) {
                q.STRING.encodeWithTag(writer, 5, value.filter_body);
            }
            if (value.is_trusted) {
                q.BOOL.encodeWithTag(writer, 4, value.is_trusted);
            }
            if (value.is_enabled) {
                q.BOOL.encodeWithTag(writer, 3, value.is_enabled);
            }
            if (value.last_download_time != 0L) {
                q.INT64.encodeWithTag(writer, 2, value.last_download_time);
            }
            if (!value.download_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.download_url);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((InstallCustomFilterFromStringRequest) value);
        }

        public InstallCustomFilterFromStringRequest redact(InstallCustomFilterFromStringRequest value) {
            return value.copy(
                    value.download_url,
                    value.last_download_time,
                    value.is_enabled,
                    value.is_trusted,
                    value.filter_body,
                    value.custom_title,
                    value.custom_description,
                    e.l);
        }
    }
}
