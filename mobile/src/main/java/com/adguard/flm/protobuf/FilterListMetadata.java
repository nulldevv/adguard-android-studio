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

public final class FilterListMetadata extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(FilterListMetadata.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final String title;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final String description;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "timeUpdated",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 2, tag = 3)
    private final String time_updated;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 3, tag = 4)
    private final String version;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 4, tag = 5)
    private final String homepage;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 5, tag = 6)
    private final String license;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 6, tag = 7)
    private final String checksum;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 7, tag = 8)
    private final String url;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "rulesCount",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 8, tag = 9)
    private final int rules_count;

    public FilterListMetadata() {
        this("", "", "", "", "", "", "", "", 0, e.l);
    }

    public FilterListMetadata(
            String title,
            String description,
            String time_updated,
            String version,
            String homepage,
            String license,
            String checksum,
            String url,
            int rules_count,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.title = Objects.requireNonNull(title, "title");
        this.description = Objects.requireNonNull(description, "description");
        this.time_updated = Objects.requireNonNull(time_updated, "time_updated");
        this.version = Objects.requireNonNull(version, "version");
        this.homepage = Objects.requireNonNull(homepage, "homepage");
        this.license = Objects.requireNonNull(license, "license");
        this.checksum = Objects.requireNonNull(checksum, "checksum");
        this.url = Objects.requireNonNull(url, "url");
        this.rules_count = rules_count;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public FilterListMetadata(
            String title,
            String description,
            String time_updated,
            String version,
            String homepage,
            String license,
            String checksum,
            String url,
            int rules_count,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? "" : title,
                (mask & 2) != 0 ? "" : description,
                (mask & 4) != 0 ? "" : time_updated,
                (mask & 8) != 0 ? "" : version,
                (mask & 16) != 0 ? "" : homepage,
                (mask & 32) != 0 ? "" : license,
                (mask & 64) != 0 ? "" : checksum,
                (mask & 128) != 0 ? "" : url,
                (mask & 256) != 0 ? 0 : rules_count,
                (mask & 512) != 0 ? e.l : unknownFields);
    }

    public final String getTitle() {
        return title;
    }

    public final String getDescription() {
        return description;
    }

    public final String getTime_updated() {
        return time_updated;
    }

    public final String getVersion() {
        return version;
    }

    public final String getHomepage() {
        return homepage;
    }

    public final String getLicense() {
        return license;
    }

    public final String getChecksum() {
        return checksum;
    }

    public final String getUrl() {
        return url;
    }

    public final int getRules_count() {
        return rules_count;
    }

    public final FilterListMetadata copy(
            String title,
            String description,
            String time_updated,
            String version,
            String homepage,
            String license,
            String checksum,
            String url,
            int rules_count,
            e unknownFields) {
        return new FilterListMetadata(
                title,
                description,
                time_updated,
                version,
                homepage,
                license,
                checksum,
                url,
                rules_count,
                unknownFields);
    }

    public static FilterListMetadata copy$default(
            FilterListMetadata source,
            String title,
            String description,
            String time_updated,
            String version,
            String homepage,
            String license,
            String checksum,
            String url,
            int rules_count,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.title : title,
                (mask & 2) != 0 ? source.description : description,
                (mask & 4) != 0 ? source.time_updated : time_updated,
                (mask & 8) != 0 ? source.version : version,
                (mask & 16) != 0 ? source.homepage : homepage,
                (mask & 32) != 0 ? source.license : license,
                (mask & 64) != 0 ? source.checksum : checksum,
                (mask & 128) != 0 ? source.url : url,
                (mask & 256) != 0 ? source.rules_count : rules_count,
                (mask & 512) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FilterListMetadata)) return false;
        FilterListMetadata that = (FilterListMetadata) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.title, that.title)
                && Objects.equals(this.description, that.description)
                && Objects.equals(this.time_updated, that.time_updated)
                && Objects.equals(this.version, that.version)
                && Objects.equals(this.homepage, that.homepage)
                && Objects.equals(this.license, that.license)
                && Objects.equals(this.checksum, that.checksum)
                && Objects.equals(this.url, that.url)
                && this.rules_count == that.rules_count;
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.title);
        hash = 37 * hash + Objects.hashCode(this.description);
        hash = 37 * hash + Objects.hashCode(this.time_updated);
        hash = 37 * hash + Objects.hashCode(this.version);
        hash = 37 * hash + Objects.hashCode(this.homepage);
        hash = 37 * hash + Objects.hashCode(this.license);
        hash = 37 * hash + Objects.hashCode(this.checksum);
        hash = 37 * hash + Objects.hashCode(this.url);
        hash = 37 * hash + Integer.hashCode(this.rules_count);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("title=" + E6.d.f(this.title));
        parts.add("description=" + E6.d.f(this.description));
        parts.add("time_updated=" + E6.d.f(this.time_updated));
        parts.add("version=" + E6.d.f(this.version));
        parts.add("homepage=" + E6.d.f(this.homepage));
        parts.add("license=" + E6.d.f(this.license));
        parts.add("checksum=" + E6.d.f(this.checksum));
        parts.add("url=" + E6.d.f(this.url));
        parts.add("rules_count=" + this.rules_count);
        return "FilterListMetadata{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.FilterListMetadata",
                    syntax, null, "filters.proto");
        }

        @Override
        public FilterListMetadata decode(t reader) {
            long token = reader.e();
            String title = "";
            String description = "";
            String time_updated = "";
            String version = "";
            String homepage = "";
            String license = "";
            String checksum = "";
            String url = "";
            int rules_count = 0;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        title = (String) q.STRING.decode(reader);
                        break;
                    case 2:
                        description = (String) q.STRING.decode(reader);
                        break;
                    case 3:
                        time_updated = (String) q.STRING.decode(reader);
                        break;
                    case 4:
                        version = (String) q.STRING.decode(reader);
                        break;
                    case 5:
                        homepage = (String) q.STRING.decode(reader);
                        break;
                    case 6:
                        license = (String) q.STRING.decode(reader);
                        break;
                    case 7:
                        checksum = (String) q.STRING.decode(reader);
                        break;
                    case 8:
                        url = (String) q.STRING.decode(reader);
                        break;
                    case 9:
                        rules_count = (Integer) q.INT32.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new FilterListMetadata(
                    title,
                    description,
                    time_updated,
                    version,
                    homepage,
                    license,
                    checksum,
                    url,
                    rules_count,
                    reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((FilterListMetadata) value);
        }

        public int encodedSize(FilterListMetadata value) {
            int size = value.unknownFields().u();
            if (!value.title.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(1, value.title);
            }
            if (!value.description.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(2, value.description);
            }
            if (!value.time_updated.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(3, value.time_updated);
            }
            if (!value.version.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(4, value.version);
            }
            if (!value.homepage.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(5, value.homepage);
            }
            if (!value.license.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(6, value.license);
            }
            if (!value.checksum.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(7, value.checksum);
            }
            if (!value.url.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(8, value.url);
            }
            if (value.rules_count != 0) {
                size += q.INT32.encodedSizeWithTag(9, value.rules_count);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (FilterListMetadata) value);
        }

        public void encode(u writer, FilterListMetadata value) {
            if (!value.title.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.title);
            }
            if (!value.description.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.description);
            }
            if (!value.time_updated.isEmpty()) {
                q.STRING.encodeWithTag(writer, 3, value.time_updated);
            }
            if (!value.version.isEmpty()) {
                q.STRING.encodeWithTag(writer, 4, value.version);
            }
            if (!value.homepage.isEmpty()) {
                q.STRING.encodeWithTag(writer, 5, value.homepage);
            }
            if (!value.license.isEmpty()) {
                q.STRING.encodeWithTag(writer, 6, value.license);
            }
            if (!value.checksum.isEmpty()) {
                q.STRING.encodeWithTag(writer, 7, value.checksum);
            }
            if (!value.url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 8, value.url);
            }
            if (value.rules_count != 0) {
                q.INT32.encodeWithTag(writer, 9, value.rules_count);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (FilterListMetadata) value);
        }

        public void encode(w writer, FilterListMetadata value) {
            writer.g(value.unknownFields());
            if (value.rules_count != 0) {
                q.INT32.encodeWithTag(writer, 9, value.rules_count);
            }
            if (!value.url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 8, value.url);
            }
            if (!value.checksum.isEmpty()) {
                q.STRING.encodeWithTag(writer, 7, value.checksum);
            }
            if (!value.license.isEmpty()) {
                q.STRING.encodeWithTag(writer, 6, value.license);
            }
            if (!value.homepage.isEmpty()) {
                q.STRING.encodeWithTag(writer, 5, value.homepage);
            }
            if (!value.version.isEmpty()) {
                q.STRING.encodeWithTag(writer, 4, value.version);
            }
            if (!value.time_updated.isEmpty()) {
                q.STRING.encodeWithTag(writer, 3, value.time_updated);
            }
            if (!value.description.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.description);
            }
            if (!value.title.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.title);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((FilterListMetadata) value);
        }

        public FilterListMetadata redact(FilterListMetadata value) {
            return value.copy(
                    value.title,
                    value.description,
                    value.time_updated,
                    value.version,
                    value.homepage,
                    value.license,
                    value.checksum,
                    value.url,
                    value.rules_count,
                    e.l);
        }
    }
}
