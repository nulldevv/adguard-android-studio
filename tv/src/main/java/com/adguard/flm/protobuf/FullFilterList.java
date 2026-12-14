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
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class FullFilterList extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(FullFilterList.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int id;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "groupId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final int group_id;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "timeUpdated",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 2, tag = 3)
    private final long time_updated;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "lastDownloadTime",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 3, tag = 4)
    private final long last_download_time;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 4, tag = 5)
    private final String title;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 5, tag = 6)
    private final String description;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 6, tag = 7)
    private final String version;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "displayNumber",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 7, tag = 8)
    private final int display_number;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "downloadUrl",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 8, tag = 9)
    private final String download_url;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subscriptionUrl",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 9, tag = 10)
    private final String subscription_url;

    @A(adapter = "com.adguard.flm.protobuf.FilterTag#ADAPTER",
            label = A.a.REPEATED,
            schemaIndex = 10, tag = 11)
    private final List<FilterTag> tags;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 11, tag = 12)
    private final int expires;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 12, tag = 13)
    private final boolean is_trusted;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isCustom",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 13, tag = 14)
    private final boolean is_custom;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isEnabled",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 14, tag = 15)
    private final boolean is_enabled;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isInstalled",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 15, tag = 16)
    private final boolean is_installed;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 16, tag = 17)
    private final String homepage;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 17, tag = 18)
    private final String license;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 18, tag = 19)
    private final String checksum;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.REPEATED,
            schemaIndex = 19, tag = 20)
    private final List<String> languages;

    @A(adapter = "com.adguard.flm.protobuf.FilterListRules#ADAPTER",
            schemaIndex = 20, tag = 21)
    private final FilterListRules rules;

    public FullFilterList() {
        this(
                0,
                0,
                0L,
                0L,
                "",
                "",
                "",
                0,
                "",
                "",
                Collections.emptyList(),
                0,
                false,
                false,
                false,
                false,
                "",
                "",
                "",
                Collections.emptyList(),
                null,
                e.l);
    }

    public FullFilterList(
            int id,
            int group_id,
            long time_updated,
            long last_download_time,
            String title,
            String description,
            String version,
            int display_number,
            String download_url,
            String subscription_url,
            List<FilterTag> tags,
            int expires,
            boolean is_trusted,
            boolean is_custom,
            boolean is_enabled,
            boolean is_installed,
            String homepage,
            String license,
            String checksum,
            List<String> languages,
            FilterListRules rules,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.id = id;
        this.group_id = group_id;
        this.time_updated = time_updated;
        this.last_download_time = last_download_time;
        this.title = Objects.requireNonNull(title, "title");
        this.description = Objects.requireNonNull(description, "description");
        this.version = Objects.requireNonNull(version, "version");
        this.display_number = display_number;
        this.download_url = Objects.requireNonNull(download_url, "download_url");
        this.subscription_url = Objects.requireNonNull(subscription_url, "subscription_url");
        this.tags = M5.d.e("tags", tags);
        this.expires = expires;
        this.is_trusted = is_trusted;
        this.is_custom = is_custom;
        this.is_enabled = is_enabled;
        this.is_installed = is_installed;
        this.homepage = Objects.requireNonNull(homepage, "homepage");
        this.license = Objects.requireNonNull(license, "license");
        this.checksum = Objects.requireNonNull(checksum, "checksum");
        this.languages = M5.d.e("languages", languages);
        this.rules = rules;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public FullFilterList(
            int id,
            int group_id,
            long time_updated,
            long last_download_time,
            String title,
            String description,
            String version,
            int display_number,
            String download_url,
            String subscription_url,
            List<FilterTag> tags,
            int expires,
            boolean is_trusted,
            boolean is_custom,
            boolean is_enabled,
            boolean is_installed,
            String homepage,
            String license,
            String checksum,
            List<String> languages,
            FilterListRules rules,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? 0 : id,
                (mask & 2) != 0 ? 0 : group_id,
                (mask & 4) != 0 ? 0L : time_updated,
                (mask & 8) != 0 ? 0L : last_download_time,
                (mask & 16) != 0 ? "" : title,
                (mask & 32) != 0 ? "" : description,
                (mask & 64) != 0 ? "" : version,
                (mask & 128) != 0 ? 0 : display_number,
                (mask & 256) != 0 ? "" : download_url,
                (mask & 512) != 0 ? "" : subscription_url,
                (mask & 1024) != 0 ? Collections.emptyList() : tags,
                (mask & 2048) != 0 ? 0 : expires,
                (mask & 4096) != 0 ? false : is_trusted,
                (mask & 8192) != 0 ? false : is_custom,
                (mask & 16384) != 0 ? false : is_enabled,
                (mask & 32768) != 0 ? false : is_installed,
                (mask & 65536) != 0 ? "" : homepage,
                (mask & 131072) != 0 ? "" : license,
                (mask & 262144) != 0 ? "" : checksum,
                (mask & 524288) != 0 ? Collections.emptyList() : languages,
                (mask & 1048576) != 0 ? null : rules,
                (mask & 2097152) != 0 ? e.l : unknownFields);
    }

    public final int getId() {
        return id;
    }

    public final int getGroup_id() {
        return group_id;
    }

    public final long getTime_updated() {
        return time_updated;
    }

    public final long getLast_download_time() {
        return last_download_time;
    }

    public final String getTitle() {
        return title;
    }

    public final String getDescription() {
        return description;
    }

    public final String getVersion() {
        return version;
    }

    public final int getDisplay_number() {
        return display_number;
    }

    public final String getDownload_url() {
        return download_url;
    }

    public final String getSubscription_url() {
        return subscription_url;
    }

    public final List<FilterTag> getTags() {
        return tags;
    }

    public final int getExpires() {
        return expires;
    }

    public final boolean is_trusted() {
        return is_trusted;
    }

    public final boolean is_custom() {
        return is_custom;
    }

    public final boolean is_enabled() {
        return is_enabled;
    }

    public final boolean is_installed() {
        return is_installed;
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

    public final List<String> getLanguages() {
        return languages;
    }

    public final FilterListRules getRules() {
        return rules;
    }

    public final FullFilterList copy(
            int id,
            int group_id,
            long time_updated,
            long last_download_time,
            String title,
            String description,
            String version,
            int display_number,
            String download_url,
            String subscription_url,
            List<FilterTag> tags,
            int expires,
            boolean is_trusted,
            boolean is_custom,
            boolean is_enabled,
            boolean is_installed,
            String homepage,
            String license,
            String checksum,
            List<String> languages,
            FilterListRules rules,
            e unknownFields) {
        return new FullFilterList(
                id,
                group_id,
                time_updated,
                last_download_time,
                title,
                description,
                version,
                display_number,
                download_url,
                subscription_url,
                tags,
                expires,
                is_trusted,
                is_custom,
                is_enabled,
                is_installed,
                homepage,
                license,
                checksum,
                languages,
                rules,
                unknownFields);
    }

    public static FullFilterList copy$default(
            FullFilterList source,
            int id,
            int group_id,
            long time_updated,
            long last_download_time,
            String title,
            String description,
            String version,
            int display_number,
            String download_url,
            String subscription_url,
            List<FilterTag> tags,
            int expires,
            boolean is_trusted,
            boolean is_custom,
            boolean is_enabled,
            boolean is_installed,
            String homepage,
            String license,
            String checksum,
            List<String> languages,
            FilterListRules rules,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.id : id,
                (mask & 2) != 0 ? source.group_id : group_id,
                (mask & 4) != 0 ? source.time_updated : time_updated,
                (mask & 8) != 0 ? source.last_download_time : last_download_time,
                (mask & 16) != 0 ? source.title : title,
                (mask & 32) != 0 ? source.description : description,
                (mask & 64) != 0 ? source.version : version,
                (mask & 128) != 0 ? source.display_number : display_number,
                (mask & 256) != 0 ? source.download_url : download_url,
                (mask & 512) != 0 ? source.subscription_url : subscription_url,
                (mask & 1024) != 0 ? source.tags : tags,
                (mask & 2048) != 0 ? source.expires : expires,
                (mask & 4096) != 0 ? source.is_trusted : is_trusted,
                (mask & 8192) != 0 ? source.is_custom : is_custom,
                (mask & 16384) != 0 ? source.is_enabled : is_enabled,
                (mask & 32768) != 0 ? source.is_installed : is_installed,
                (mask & 65536) != 0 ? source.homepage : homepage,
                (mask & 131072) != 0 ? source.license : license,
                (mask & 262144) != 0 ? source.checksum : checksum,
                (mask & 524288) != 0 ? source.languages : languages,
                (mask & 1048576) != 0 ? source.rules : rules,
                (mask & 2097152) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FullFilterList)) return false;
        FullFilterList that = (FullFilterList) other;
        return unknownFields().equals(that.unknownFields())
                && this.id == that.id
                && this.group_id == that.group_id
                && this.time_updated == that.time_updated
                && this.last_download_time == that.last_download_time
                && Objects.equals(this.title, that.title)
                && Objects.equals(this.description, that.description)
                && Objects.equals(this.version, that.version)
                && this.display_number == that.display_number
                && Objects.equals(this.download_url, that.download_url)
                && Objects.equals(this.subscription_url, that.subscription_url)
                && Objects.equals(this.tags, that.tags)
                && this.expires == that.expires
                && this.is_trusted == that.is_trusted
                && this.is_custom == that.is_custom
                && this.is_enabled == that.is_enabled
                && this.is_installed == that.is_installed
                && Objects.equals(this.homepage, that.homepage)
                && Objects.equals(this.license, that.license)
                && Objects.equals(this.checksum, that.checksum)
                && Objects.equals(this.languages, that.languages)
                && Objects.equals(this.rules, that.rules);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.id);
        hash = 37 * hash + Integer.hashCode(this.group_id);
        hash = 37 * hash + Long.hashCode(this.time_updated);
        hash = 37 * hash + Long.hashCode(this.last_download_time);
        hash = 37 * hash + Objects.hashCode(this.title);
        hash = 37 * hash + Objects.hashCode(this.description);
        hash = 37 * hash + Objects.hashCode(this.version);
        hash = 37 * hash + Integer.hashCode(this.display_number);
        hash = 37 * hash + Objects.hashCode(this.download_url);
        hash = 37 * hash + Objects.hashCode(this.subscription_url);
        hash = 37 * hash + Objects.hashCode(this.tags);
        hash = 37 * hash + Integer.hashCode(this.expires);
        hash = 37 * hash + Boolean.hashCode(this.is_trusted);
        hash = 37 * hash + Boolean.hashCode(this.is_custom);
        hash = 37 * hash + Boolean.hashCode(this.is_enabled);
        hash = 37 * hash + Boolean.hashCode(this.is_installed);
        hash = 37 * hash + Objects.hashCode(this.homepage);
        hash = 37 * hash + Objects.hashCode(this.license);
        hash = 37 * hash + Objects.hashCode(this.checksum);
        hash = 37 * hash + Objects.hashCode(this.languages);
        hash = 37 * hash + Objects.hashCode(this.rules);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("id=" + this.id);
        parts.add("group_id=" + this.group_id);
        parts.add("time_updated=" + this.time_updated);
        parts.add("last_download_time=" + this.last_download_time);
        parts.add("title=" + M5.d.f(this.title));
        parts.add("description=" + M5.d.f(this.description));
        parts.add("version=" + M5.d.f(this.version));
        parts.add("display_number=" + this.display_number);
        parts.add("download_url=" + M5.d.f(this.download_url));
        parts.add("subscription_url=" + M5.d.f(this.subscription_url));
        if (!this.tags.isEmpty()) {
            parts.add("tags=" + this.tags);
        }
        parts.add("expires=" + this.expires);
        parts.add("is_trusted=" + this.is_trusted);
        parts.add("is_custom=" + this.is_custom);
        parts.add("is_enabled=" + this.is_enabled);
        parts.add("is_installed=" + this.is_installed);
        parts.add("homepage=" + M5.d.f(this.homepage));
        parts.add("license=" + M5.d.f(this.license));
        parts.add("checksum=" + M5.d.f(this.checksum));
        if (!this.languages.isEmpty()) {
            parts.add("languages=" + M5.d.g(this.languages));
        }
        if (this.rules != null) {
            parts.add("rules=" + this.rules);
        }
        return "FullFilterList{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.FullFilterList",
                    syntax, null, "filters.proto");
        }

        @Override
        public FullFilterList decode(t reader) {
            long token = reader.e();
            int id = 0;
            int group_id = 0;
            long time_updated = 0L;
            long last_download_time = 0L;
            String title = "";
            String description = "";
            String version = "";
            int display_number = 0;
            String download_url = "";
            String subscription_url = "";
            List<FilterTag> tags = new ArrayList<>();
            int expires = 0;
            boolean is_trusted = false;
            boolean is_custom = false;
            boolean is_enabled = false;
            boolean is_installed = false;
            String homepage = "";
            String license = "";
            String checksum = "";
            List<String> languages = new ArrayList<>();
            FilterListRules rules = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        id = (Integer) q.INT32.decode(reader);
                        break;
                    case 2:
                        group_id = (Integer) q.INT32.decode(reader);
                        break;
                    case 3:
                        time_updated = (Long) q.INT64.decode(reader);
                        break;
                    case 4:
                        last_download_time = (Long) q.INT64.decode(reader);
                        break;
                    case 5:
                        title = (String) q.STRING.decode(reader);
                        break;
                    case 6:
                        description = (String) q.STRING.decode(reader);
                        break;
                    case 7:
                        version = (String) q.STRING.decode(reader);
                        break;
                    case 8:
                        display_number = (Integer) q.INT32.decode(reader);
                        break;
                    case 9:
                        download_url = (String) q.STRING.decode(reader);
                        break;
                    case 10:
                        subscription_url = (String) q.STRING.decode(reader);
                        break;
                    case 11:
                        tags.add((FilterTag) FilterTag.ADAPTER.decode(reader));
                        break;
                    case 12:
                        expires = (Integer) q.INT32.decode(reader);
                        break;
                    case 13:
                        is_trusted = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 14:
                        is_custom = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 15:
                        is_enabled = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 16:
                        is_installed = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 17:
                        homepage = (String) q.STRING.decode(reader);
                        break;
                    case 18:
                        license = (String) q.STRING.decode(reader);
                        break;
                    case 19:
                        checksum = (String) q.STRING.decode(reader);
                        break;
                    case 20:
                        languages.add((String) q.STRING.decode(reader));
                        break;
                    case 21:
                        rules = (FilterListRules) FilterListRules.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new FullFilterList(
                    id,
                    group_id,
                    time_updated,
                    last_download_time,
                    title,
                    description,
                    version,
                    display_number,
                    download_url,
                    subscription_url,
                    tags,
                    expires,
                    is_trusted,
                    is_custom,
                    is_enabled,
                    is_installed,
                    homepage,
                    license,
                    checksum,
                    languages,
                    rules,
                    reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((FullFilterList) value);
        }

        public int encodedSize(FullFilterList value) {
            int size = value.unknownFields().u();
            if (value.id != 0) {
                size += q.INT32.encodedSizeWithTag(1, value.id);
            }
            if (value.group_id != 0) {
                size += q.INT32.encodedSizeWithTag(2, value.group_id);
            }
            if (value.time_updated != 0L) {
                size += q.INT64.encodedSizeWithTag(3, value.time_updated);
            }
            if (value.last_download_time != 0L) {
                size += q.INT64.encodedSizeWithTag(4, value.last_download_time);
            }
            if (!value.title.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(5, value.title);
            }
            if (!value.description.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(6, value.description);
            }
            if (!value.version.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(7, value.version);
            }
            if (value.display_number != 0) {
                size += q.INT32.encodedSizeWithTag(8, value.display_number);
            }
            if (!value.download_url.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(9, value.download_url);
            }
            if (!value.subscription_url.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(10, value.subscription_url);
            }
            size += FilterTag.ADAPTER.asRepeated().encodedSizeWithTag(11, value.tags);
            if (value.expires != 0) {
                size += q.INT32.encodedSizeWithTag(12, value.expires);
            }
            if (value.is_trusted) {
                size += q.BOOL.encodedSizeWithTag(13, value.is_trusted);
            }
            if (value.is_custom) {
                size += q.BOOL.encodedSizeWithTag(14, value.is_custom);
            }
            if (value.is_enabled) {
                size += q.BOOL.encodedSizeWithTag(15, value.is_enabled);
            }
            if (value.is_installed) {
                size += q.BOOL.encodedSizeWithTag(16, value.is_installed);
            }
            if (!value.homepage.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(17, value.homepage);
            }
            if (!value.license.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(18, value.license);
            }
            if (!value.checksum.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(19, value.checksum);
            }
            size += q.STRING.asRepeated().encodedSizeWithTag(20, value.languages);
            size += FilterListRules.ADAPTER.encodedSizeWithTag(21, value.rules);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (FullFilterList) value);
        }

        public void encode(u writer, FullFilterList value) {
            if (value.id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.id);
            }
            if (value.group_id != 0) {
                q.INT32.encodeWithTag(writer, 2, value.group_id);
            }
            if (value.time_updated != 0L) {
                q.INT64.encodeWithTag(writer, 3, value.time_updated);
            }
            if (value.last_download_time != 0L) {
                q.INT64.encodeWithTag(writer, 4, value.last_download_time);
            }
            if (!value.title.isEmpty()) {
                q.STRING.encodeWithTag(writer, 5, value.title);
            }
            if (!value.description.isEmpty()) {
                q.STRING.encodeWithTag(writer, 6, value.description);
            }
            if (!value.version.isEmpty()) {
                q.STRING.encodeWithTag(writer, 7, value.version);
            }
            if (value.display_number != 0) {
                q.INT32.encodeWithTag(writer, 8, value.display_number);
            }
            if (!value.download_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 9, value.download_url);
            }
            if (!value.subscription_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 10, value.subscription_url);
            }
            FilterTag.ADAPTER.asRepeated().encodeWithTag(writer, 11, value.tags);
            if (value.expires != 0) {
                q.INT32.encodeWithTag(writer, 12, value.expires);
            }
            if (value.is_trusted) {
                q.BOOL.encodeWithTag(writer, 13, value.is_trusted);
            }
            if (value.is_custom) {
                q.BOOL.encodeWithTag(writer, 14, value.is_custom);
            }
            if (value.is_enabled) {
                q.BOOL.encodeWithTag(writer, 15, value.is_enabled);
            }
            if (value.is_installed) {
                q.BOOL.encodeWithTag(writer, 16, value.is_installed);
            }
            if (!value.homepage.isEmpty()) {
                q.STRING.encodeWithTag(writer, 17, value.homepage);
            }
            if (!value.license.isEmpty()) {
                q.STRING.encodeWithTag(writer, 18, value.license);
            }
            if (!value.checksum.isEmpty()) {
                q.STRING.encodeWithTag(writer, 19, value.checksum);
            }
            q.STRING.asRepeated().encodeWithTag(writer, 20, value.languages);
            FilterListRules.ADAPTER.encodeWithTag(writer, 21, value.rules);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (FullFilterList) value);
        }

        public void encode(w writer, FullFilterList value) {
            writer.g(value.unknownFields());
            FilterListRules.ADAPTER.encodeWithTag(writer, 21, value.rules);
            q.STRING.asRepeated().encodeWithTag(writer, 20, value.languages);
            if (!value.checksum.isEmpty()) {
                q.STRING.encodeWithTag(writer, 19, value.checksum);
            }
            if (!value.license.isEmpty()) {
                q.STRING.encodeWithTag(writer, 18, value.license);
            }
            if (!value.homepage.isEmpty()) {
                q.STRING.encodeWithTag(writer, 17, value.homepage);
            }
            if (value.is_installed) {
                q.BOOL.encodeWithTag(writer, 16, value.is_installed);
            }
            if (value.is_enabled) {
                q.BOOL.encodeWithTag(writer, 15, value.is_enabled);
            }
            if (value.is_custom) {
                q.BOOL.encodeWithTag(writer, 14, value.is_custom);
            }
            if (value.is_trusted) {
                q.BOOL.encodeWithTag(writer, 13, value.is_trusted);
            }
            if (value.expires != 0) {
                q.INT32.encodeWithTag(writer, 12, value.expires);
            }
            FilterTag.ADAPTER.asRepeated().encodeWithTag(writer, 11, value.tags);
            if (!value.subscription_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 10, value.subscription_url);
            }
            if (!value.download_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 9, value.download_url);
            }
            if (value.display_number != 0) {
                q.INT32.encodeWithTag(writer, 8, value.display_number);
            }
            if (!value.version.isEmpty()) {
                q.STRING.encodeWithTag(writer, 7, value.version);
            }
            if (!value.description.isEmpty()) {
                q.STRING.encodeWithTag(writer, 6, value.description);
            }
            if (!value.title.isEmpty()) {
                q.STRING.encodeWithTag(writer, 5, value.title);
            }
            if (value.last_download_time != 0L) {
                q.INT64.encodeWithTag(writer, 4, value.last_download_time);
            }
            if (value.time_updated != 0L) {
                q.INT64.encodeWithTag(writer, 3, value.time_updated);
            }
            if (value.group_id != 0) {
                q.INT32.encodeWithTag(writer, 2, value.group_id);
            }
            if (value.id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((FullFilterList) value);
        }

        public FullFilterList redact(FullFilterList value) {
            return value.copy(
                    value.id,
                    value.group_id,
                    value.time_updated,
                    value.last_download_time,
                    value.title,
                    value.description,
                    value.version,
                    value.display_number,
                    value.download_url,
                    value.subscription_url,
                    M5.d.a(value.tags, FilterTag.ADAPTER),
                    value.expires,
                    value.is_trusted,
                    value.is_custom,
                    value.is_enabled,
                    value.is_installed,
                    value.homepage,
                    value.license,
                    value.checksum,
                    value.languages,
                    value.rules == null ? null : (FilterListRules) FilterListRules.ADAPTER.redact(value.rules),
                    e.l);
        }
    }
}
