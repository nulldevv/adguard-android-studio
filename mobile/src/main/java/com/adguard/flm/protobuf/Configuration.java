package com.adguard.flm.protobuf;

import Z8.e;
import com.squareup.wire.A;
import com.squareup.wire.d;
import com.squareup.wire.m;
import com.squareup.wire.m$a;
import com.squareup.wire.q;
import com.squareup.wire.q$b;
import com.squareup.wire.t;
import com.squareup.wire.u;
import com.squareup.wire.w;
import com.squareup.wire.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class Configuration extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(Configuration.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.FilterListType#ADAPTER", jsonName = "filterListType",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final FilterListType filter_list_type;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "workingDirectory",
            schemaIndex = 1, tag = 2)
    private final String working_directory;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 2, tag = 3)
    private final String locale;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "defaultFilterListExpiresPeriodSec",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 3, tag = 4)
    private final int default_filter_list_expires_period_sec;

    @A(adapter = "com.adguard.flm.protobuf.FiltersCompilationPolicy#ADAPTER", jsonName = "filtersCompilationPolicy",
            schemaIndex = 4, tag = 5)
    private final FiltersCompilationPolicy filters_compilation_policy;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "metadataUrl",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 5, tag = 6)
    private final String metadata_url;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "metadataLocalesUrl",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 6, tag = 7)
    private final String metadata_locales_url;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "requestTimeoutMs",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 7, tag = 8)
    private final int request_timeout_ms;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "autoLiftUpDatabase",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 8, tag = 9)
    private final boolean auto_lift_up_database;

    @A(adapter = "com.adguard.flm.protobuf.RawRequestProxyMode#ADAPTER", jsonName = "requestProxyMode",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 9, tag = 10)
    private final RawRequestProxyMode request_proxy_mode;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "requestCustomProxyAddr",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 10, tag = 11)
    private final String request_custom_proxy_addr;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "appName",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 11, tag = 12)
    private final String app_name;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 12, tag = 13)
    private final String version;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "shouldIgnoreExpiresForLocalUrls",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 13, tag = 14)
    private final boolean should_ignore_expires_for_local_urls;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "integrityKey",
            schemaIndex = 14, tag = 15)
    private final String integrity_key;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterUpdateConcurrency",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 15, tag = 16)
    private final int filter_update_concurrency;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterUpdateDispatchDelayMs",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 16, tag = 17)
    private final int filter_update_dispatch_delay_ms;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "alwaysCompareFiltersHashesOnUpdate",
            schemaIndex = 17, tag = 18)
    private final Boolean always_compare_filters_hashes_on_update;

    public Configuration() {
        this(
                FilterListType.STANDARD,
                null,
                "",
                0,
                null,
                "",
                "",
                0,
                false,
                RawRequestProxyMode.USE_SYSTEM_PROXY,
                "",
                "",
                "",
                false,
                null,
                0,
                0,
                null,
                e.l);
    }

    public Configuration(
            FilterListType filter_list_type,
            String working_directory,
            String locale,
            int default_filter_list_expires_period_sec,
            FiltersCompilationPolicy filters_compilation_policy,
            String metadata_url,
            String metadata_locales_url,
            int request_timeout_ms,
            boolean auto_lift_up_database,
            RawRequestProxyMode request_proxy_mode,
            String request_custom_proxy_addr,
            String app_name,
            String version,
            boolean should_ignore_expires_for_local_urls,
            String integrity_key,
            int filter_update_concurrency,
            int filter_update_dispatch_delay_ms,
            Boolean always_compare_filters_hashes_on_update,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.filter_list_type = Objects.requireNonNull(filter_list_type, "filter_list_type");
        this.working_directory = working_directory;
        this.locale = Objects.requireNonNull(locale, "locale");
        this.default_filter_list_expires_period_sec = default_filter_list_expires_period_sec;
        this.filters_compilation_policy = filters_compilation_policy;
        this.metadata_url = Objects.requireNonNull(metadata_url, "metadata_url");
        this.metadata_locales_url = Objects.requireNonNull(metadata_locales_url, "metadata_locales_url");
        this.request_timeout_ms = request_timeout_ms;
        this.auto_lift_up_database = auto_lift_up_database;
        this.request_proxy_mode = Objects.requireNonNull(request_proxy_mode, "request_proxy_mode");
        this.request_custom_proxy_addr = Objects.requireNonNull(request_custom_proxy_addr, "request_custom_proxy_addr");
        this.app_name = Objects.requireNonNull(app_name, "app_name");
        this.version = Objects.requireNonNull(version, "version");
        this.should_ignore_expires_for_local_urls = should_ignore_expires_for_local_urls;
        this.integrity_key = integrity_key;
        this.filter_update_concurrency = filter_update_concurrency;
        this.filter_update_dispatch_delay_ms = filter_update_dispatch_delay_ms;
        this.always_compare_filters_hashes_on_update = always_compare_filters_hashes_on_update;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public Configuration(
            FilterListType filter_list_type,
            String working_directory,
            String locale,
            int default_filter_list_expires_period_sec,
            FiltersCompilationPolicy filters_compilation_policy,
            String metadata_url,
            String metadata_locales_url,
            int request_timeout_ms,
            boolean auto_lift_up_database,
            RawRequestProxyMode request_proxy_mode,
            String request_custom_proxy_addr,
            String app_name,
            String version,
            boolean should_ignore_expires_for_local_urls,
            String integrity_key,
            int filter_update_concurrency,
            int filter_update_dispatch_delay_ms,
            Boolean always_compare_filters_hashes_on_update,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? FilterListType.STANDARD : filter_list_type,
                (mask & 2) != 0 ? null : working_directory,
                (mask & 4) != 0 ? "" : locale,
                (mask & 8) != 0 ? 0 : default_filter_list_expires_period_sec,
                (mask & 16) != 0 ? null : filters_compilation_policy,
                (mask & 32) != 0 ? "" : metadata_url,
                (mask & 64) != 0 ? "" : metadata_locales_url,
                (mask & 128) != 0 ? 0 : request_timeout_ms,
                (mask & 256) != 0 ? false : auto_lift_up_database,
                (mask & 512) != 0 ? RawRequestProxyMode.USE_SYSTEM_PROXY : request_proxy_mode,
                (mask & 1024) != 0 ? "" : request_custom_proxy_addr,
                (mask & 2048) != 0 ? "" : app_name,
                (mask & 4096) != 0 ? "" : version,
                (mask & 8192) != 0 ? false : should_ignore_expires_for_local_urls,
                (mask & 16384) != 0 ? null : integrity_key,
                (mask & 32768) != 0 ? 0 : filter_update_concurrency,
                (mask & 65536) != 0 ? 0 : filter_update_dispatch_delay_ms,
                (mask & 131072) != 0 ? null : always_compare_filters_hashes_on_update,
                (mask & 262144) != 0 ? e.l : unknownFields);
    }

    public final FilterListType getFilter_list_type() {
        return filter_list_type;
    }

    public final String getWorking_directory() {
        return working_directory;
    }

    public final String getLocale() {
        return locale;
    }

    public final int getDefault_filter_list_expires_period_sec() {
        return default_filter_list_expires_period_sec;
    }

    public final FiltersCompilationPolicy getFilters_compilation_policy() {
        return filters_compilation_policy;
    }

    public final String getMetadata_url() {
        return metadata_url;
    }

    public final String getMetadata_locales_url() {
        return metadata_locales_url;
    }

    public final int getRequest_timeout_ms() {
        return request_timeout_ms;
    }

    public final boolean getAuto_lift_up_database() {
        return auto_lift_up_database;
    }

    public final RawRequestProxyMode getRequest_proxy_mode() {
        return request_proxy_mode;
    }

    public final String getRequest_custom_proxy_addr() {
        return request_custom_proxy_addr;
    }

    public final String getApp_name() {
        return app_name;
    }

    public final String getVersion() {
        return version;
    }

    public final boolean getShould_ignore_expires_for_local_urls() {
        return should_ignore_expires_for_local_urls;
    }

    public final String getIntegrity_key() {
        return integrity_key;
    }

    public final int getFilter_update_concurrency() {
        return filter_update_concurrency;
    }

    public final int getFilter_update_dispatch_delay_ms() {
        return filter_update_dispatch_delay_ms;
    }

    public final Boolean getAlways_compare_filters_hashes_on_update() {
        return always_compare_filters_hashes_on_update;
    }

    public final Configuration copy(
            FilterListType filter_list_type,
            String working_directory,
            String locale,
            int default_filter_list_expires_period_sec,
            FiltersCompilationPolicy filters_compilation_policy,
            String metadata_url,
            String metadata_locales_url,
            int request_timeout_ms,
            boolean auto_lift_up_database,
            RawRequestProxyMode request_proxy_mode,
            String request_custom_proxy_addr,
            String app_name,
            String version,
            boolean should_ignore_expires_for_local_urls,
            String integrity_key,
            int filter_update_concurrency,
            int filter_update_dispatch_delay_ms,
            Boolean always_compare_filters_hashes_on_update,
            e unknownFields) {
        return new Configuration(
                filter_list_type,
                working_directory,
                locale,
                default_filter_list_expires_period_sec,
                filters_compilation_policy,
                metadata_url,
                metadata_locales_url,
                request_timeout_ms,
                auto_lift_up_database,
                request_proxy_mode,
                request_custom_proxy_addr,
                app_name,
                version,
                should_ignore_expires_for_local_urls,
                integrity_key,
                filter_update_concurrency,
                filter_update_dispatch_delay_ms,
                always_compare_filters_hashes_on_update,
                unknownFields);
    }

    public static Configuration copy$default(
            Configuration source,
            FilterListType filter_list_type,
            String working_directory,
            String locale,
            int default_filter_list_expires_period_sec,
            FiltersCompilationPolicy filters_compilation_policy,
            String metadata_url,
            String metadata_locales_url,
            int request_timeout_ms,
            boolean auto_lift_up_database,
            RawRequestProxyMode request_proxy_mode,
            String request_custom_proxy_addr,
            String app_name,
            String version,
            boolean should_ignore_expires_for_local_urls,
            String integrity_key,
            int filter_update_concurrency,
            int filter_update_dispatch_delay_ms,
            Boolean always_compare_filters_hashes_on_update,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.filter_list_type : filter_list_type,
                (mask & 2) != 0 ? source.working_directory : working_directory,
                (mask & 4) != 0 ? source.locale : locale,
                (mask & 8) != 0 ? source.default_filter_list_expires_period_sec : default_filter_list_expires_period_sec,
                (mask & 16) != 0 ? source.filters_compilation_policy : filters_compilation_policy,
                (mask & 32) != 0 ? source.metadata_url : metadata_url,
                (mask & 64) != 0 ? source.metadata_locales_url : metadata_locales_url,
                (mask & 128) != 0 ? source.request_timeout_ms : request_timeout_ms,
                (mask & 256) != 0 ? source.auto_lift_up_database : auto_lift_up_database,
                (mask & 512) != 0 ? source.request_proxy_mode : request_proxy_mode,
                (mask & 1024) != 0 ? source.request_custom_proxy_addr : request_custom_proxy_addr,
                (mask & 2048) != 0 ? source.app_name : app_name,
                (mask & 4096) != 0 ? source.version : version,
                (mask & 8192) != 0 ? source.should_ignore_expires_for_local_urls : should_ignore_expires_for_local_urls,
                (mask & 16384) != 0 ? source.integrity_key : integrity_key,
                (mask & 32768) != 0 ? source.filter_update_concurrency : filter_update_concurrency,
                (mask & 65536) != 0 ? source.filter_update_dispatch_delay_ms : filter_update_dispatch_delay_ms,
                (mask & 131072) != 0 ? source.always_compare_filters_hashes_on_update : always_compare_filters_hashes_on_update,
                (mask & 262144) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Configuration)) return false;
        Configuration that = (Configuration) other;
        return unknownFields().equals(that.unknownFields())
                && this.filter_list_type == that.filter_list_type
                && Objects.equals(this.working_directory, that.working_directory)
                && Objects.equals(this.locale, that.locale)
                && this.default_filter_list_expires_period_sec == that.default_filter_list_expires_period_sec
                && Objects.equals(this.filters_compilation_policy, that.filters_compilation_policy)
                && Objects.equals(this.metadata_url, that.metadata_url)
                && Objects.equals(this.metadata_locales_url, that.metadata_locales_url)
                && this.request_timeout_ms == that.request_timeout_ms
                && this.auto_lift_up_database == that.auto_lift_up_database
                && this.request_proxy_mode == that.request_proxy_mode
                && Objects.equals(this.request_custom_proxy_addr, that.request_custom_proxy_addr)
                && Objects.equals(this.app_name, that.app_name)
                && Objects.equals(this.version, that.version)
                && this.should_ignore_expires_for_local_urls == that.should_ignore_expires_for_local_urls
                && Objects.equals(this.integrity_key, that.integrity_key)
                && this.filter_update_concurrency == that.filter_update_concurrency
                && this.filter_update_dispatch_delay_ms == that.filter_update_dispatch_delay_ms
                && Objects.equals(this.always_compare_filters_hashes_on_update, that.always_compare_filters_hashes_on_update);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.filter_list_type);
        hash = 37 * hash + Objects.hashCode(this.working_directory);
        hash = 37 * hash + Objects.hashCode(this.locale);
        hash = 37 * hash + Integer.hashCode(this.default_filter_list_expires_period_sec);
        hash = 37 * hash + Objects.hashCode(this.filters_compilation_policy);
        hash = 37 * hash + Objects.hashCode(this.metadata_url);
        hash = 37 * hash + Objects.hashCode(this.metadata_locales_url);
        hash = 37 * hash + Integer.hashCode(this.request_timeout_ms);
        hash = 37 * hash + Boolean.hashCode(this.auto_lift_up_database);
        hash = 37 * hash + Objects.hashCode(this.request_proxy_mode);
        hash = 37 * hash + Objects.hashCode(this.request_custom_proxy_addr);
        hash = 37 * hash + Objects.hashCode(this.app_name);
        hash = 37 * hash + Objects.hashCode(this.version);
        hash = 37 * hash + Boolean.hashCode(this.should_ignore_expires_for_local_urls);
        hash = 37 * hash + Objects.hashCode(this.integrity_key);
        hash = 37 * hash + Integer.hashCode(this.filter_update_concurrency);
        hash = 37 * hash + Integer.hashCode(this.filter_update_dispatch_delay_ms);
        hash = 37 * hash + Objects.hashCode(this.always_compare_filters_hashes_on_update);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("filter_list_type=" + this.filter_list_type);
        if (this.working_directory != null) {
            parts.add("working_directory=" + E6.d.f(this.working_directory));
        }
        parts.add("locale=" + E6.d.f(this.locale));
        parts.add("default_filter_list_expires_period_sec=" + this.default_filter_list_expires_period_sec);
        if (this.filters_compilation_policy != null) {
            parts.add("filters_compilation_policy=" + this.filters_compilation_policy);
        }
        parts.add("metadata_url=" + E6.d.f(this.metadata_url));
        parts.add("metadata_locales_url=" + E6.d.f(this.metadata_locales_url));
        parts.add("request_timeout_ms=" + this.request_timeout_ms);
        parts.add("auto_lift_up_database=" + this.auto_lift_up_database);
        parts.add("request_proxy_mode=" + this.request_proxy_mode);
        parts.add("request_custom_proxy_addr=" + E6.d.f(this.request_custom_proxy_addr));
        parts.add("app_name=" + E6.d.f(this.app_name));
        parts.add("version=" + E6.d.f(this.version));
        parts.add("should_ignore_expires_for_local_urls=" + this.should_ignore_expires_for_local_urls);
        if (this.integrity_key != null) {
            parts.add("integrity_key=" + E6.d.f(this.integrity_key));
        }
        parts.add("filter_update_concurrency=" + this.filter_update_concurrency);
        parts.add("filter_update_dispatch_delay_ms=" + this.filter_update_dispatch_delay_ms);
        if (this.always_compare_filters_hashes_on_update != null) {
            parts.add("always_compare_filters_hashes_on_update=" + this.always_compare_filters_hashes_on_update);
        }
        return "Configuration{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.Configuration",
                    syntax, null, "configuration.proto");
        }

        @Override
        public Configuration decode(t reader) {
            long token = reader.e();
            FilterListType filter_list_type = FilterListType.STANDARD;
            String working_directory = null;
            String locale = "";
            int default_filter_list_expires_period_sec = 0;
            FiltersCompilationPolicy filters_compilation_policy = null;
            String metadata_url = "";
            String metadata_locales_url = "";
            int request_timeout_ms = 0;
            boolean auto_lift_up_database = false;
            RawRequestProxyMode request_proxy_mode = RawRequestProxyMode.USE_SYSTEM_PROXY;
            String request_custom_proxy_addr = "";
            String app_name = "";
            String version = "";
            boolean should_ignore_expires_for_local_urls = false;
            String integrity_key = null;
            int filter_update_concurrency = 0;
            int filter_update_dispatch_delay_ms = 0;
            Boolean always_compare_filters_hashes_on_update = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        try {
                            filter_list_type = (FilterListType) FilterListType.ADAPTER.decode(reader);
                        } catch (q$b unknown) {
                            reader.a(tag, d.VARINT, (long) unknown.e);
                        }
                        break;
                    case 2:
                        working_directory = (String) q.STRING.decode(reader);
                        break;
                    case 3:
                        locale = (String) q.STRING.decode(reader);
                        break;
                    case 4:
                        default_filter_list_expires_period_sec = (Integer) q.INT32.decode(reader);
                        break;
                    case 5:
                        filters_compilation_policy = (FiltersCompilationPolicy) FiltersCompilationPolicy.ADAPTER.decode(reader);
                        break;
                    case 6:
                        metadata_url = (String) q.STRING.decode(reader);
                        break;
                    case 7:
                        metadata_locales_url = (String) q.STRING.decode(reader);
                        break;
                    case 8:
                        request_timeout_ms = (Integer) q.INT32.decode(reader);
                        break;
                    case 9:
                        auto_lift_up_database = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 10:
                        try {
                            request_proxy_mode = (RawRequestProxyMode) RawRequestProxyMode.ADAPTER.decode(reader);
                        } catch (q$b unknown) {
                            reader.a(tag, d.VARINT, (long) unknown.e);
                        }
                        break;
                    case 11:
                        request_custom_proxy_addr = (String) q.STRING.decode(reader);
                        break;
                    case 12:
                        app_name = (String) q.STRING.decode(reader);
                        break;
                    case 13:
                        version = (String) q.STRING.decode(reader);
                        break;
                    case 14:
                        should_ignore_expires_for_local_urls = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 15:
                        integrity_key = (String) q.STRING.decode(reader);
                        break;
                    case 16:
                        filter_update_concurrency = (Integer) q.INT32.decode(reader);
                        break;
                    case 17:
                        filter_update_dispatch_delay_ms = (Integer) q.INT32.decode(reader);
                        break;
                    case 18:
                        always_compare_filters_hashes_on_update = (Boolean) q.BOOL.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new Configuration(
                    filter_list_type,
                    working_directory,
                    locale,
                    default_filter_list_expires_period_sec,
                    filters_compilation_policy,
                    metadata_url,
                    metadata_locales_url,
                    request_timeout_ms,
                    auto_lift_up_database,
                    request_proxy_mode,
                    request_custom_proxy_addr,
                    app_name,
                    version,
                    should_ignore_expires_for_local_urls,
                    integrity_key,
                    filter_update_concurrency,
                    filter_update_dispatch_delay_ms,
                    always_compare_filters_hashes_on_update,
                    reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((Configuration) value);
        }

        public int encodedSize(Configuration value) {
            int size = value.unknownFields().u();
            if (value.filter_list_type != FilterListType.STANDARD) {
                size += FilterListType.ADAPTER.encodedSizeWithTag(1, value.filter_list_type);
            }
            size += q.STRING.encodedSizeWithTag(2, value.working_directory);
            if (!value.locale.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(3, value.locale);
            }
            if (value.default_filter_list_expires_period_sec != 0) {
                size += q.INT32.encodedSizeWithTag(4, value.default_filter_list_expires_period_sec);
            }
            size += FiltersCompilationPolicy.ADAPTER.encodedSizeWithTag(5, value.filters_compilation_policy);
            if (!value.metadata_url.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(6, value.metadata_url);
            }
            if (!value.metadata_locales_url.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(7, value.metadata_locales_url);
            }
            if (value.request_timeout_ms != 0) {
                size += q.INT32.encodedSizeWithTag(8, value.request_timeout_ms);
            }
            if (value.auto_lift_up_database) {
                size += q.BOOL.encodedSizeWithTag(9, value.auto_lift_up_database);
            }
            if (value.request_proxy_mode != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                size += RawRequestProxyMode.ADAPTER.encodedSizeWithTag(10, value.request_proxy_mode);
            }
            if (!value.request_custom_proxy_addr.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(11, value.request_custom_proxy_addr);
            }
            if (!value.app_name.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(12, value.app_name);
            }
            if (!value.version.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(13, value.version);
            }
            if (value.should_ignore_expires_for_local_urls) {
                size += q.BOOL.encodedSizeWithTag(14, value.should_ignore_expires_for_local_urls);
            }
            size += q.STRING.encodedSizeWithTag(15, value.integrity_key);
            if (value.filter_update_concurrency != 0) {
                size += q.INT32.encodedSizeWithTag(16, value.filter_update_concurrency);
            }
            if (value.filter_update_dispatch_delay_ms != 0) {
                size += q.INT32.encodedSizeWithTag(17, value.filter_update_dispatch_delay_ms);
            }
            size += q.BOOL.encodedSizeWithTag(18, value.always_compare_filters_hashes_on_update);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (Configuration) value);
        }

        public void encode(u writer, Configuration value) {
            if (value.filter_list_type != FilterListType.STANDARD) {
                FilterListType.ADAPTER.encodeWithTag(writer, 1, value.filter_list_type);
            }
            q.STRING.encodeWithTag(writer, 2, value.working_directory);
            if (!value.locale.isEmpty()) {
                q.STRING.encodeWithTag(writer, 3, value.locale);
            }
            if (value.default_filter_list_expires_period_sec != 0) {
                q.INT32.encodeWithTag(writer, 4, value.default_filter_list_expires_period_sec);
            }
            FiltersCompilationPolicy.ADAPTER.encodeWithTag(writer, 5, value.filters_compilation_policy);
            if (!value.metadata_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 6, value.metadata_url);
            }
            if (!value.metadata_locales_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 7, value.metadata_locales_url);
            }
            if (value.request_timeout_ms != 0) {
                q.INT32.encodeWithTag(writer, 8, value.request_timeout_ms);
            }
            if (value.auto_lift_up_database) {
                q.BOOL.encodeWithTag(writer, 9, value.auto_lift_up_database);
            }
            if (value.request_proxy_mode != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                RawRequestProxyMode.ADAPTER.encodeWithTag(writer, 10, value.request_proxy_mode);
            }
            if (!value.request_custom_proxy_addr.isEmpty()) {
                q.STRING.encodeWithTag(writer, 11, value.request_custom_proxy_addr);
            }
            if (!value.app_name.isEmpty()) {
                q.STRING.encodeWithTag(writer, 12, value.app_name);
            }
            if (!value.version.isEmpty()) {
                q.STRING.encodeWithTag(writer, 13, value.version);
            }
            if (value.should_ignore_expires_for_local_urls) {
                q.BOOL.encodeWithTag(writer, 14, value.should_ignore_expires_for_local_urls);
            }
            q.STRING.encodeWithTag(writer, 15, value.integrity_key);
            if (value.filter_update_concurrency != 0) {
                q.INT32.encodeWithTag(writer, 16, value.filter_update_concurrency);
            }
            if (value.filter_update_dispatch_delay_ms != 0) {
                q.INT32.encodeWithTag(writer, 17, value.filter_update_dispatch_delay_ms);
            }
            q.BOOL.encodeWithTag(writer, 18, value.always_compare_filters_hashes_on_update);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (Configuration) value);
        }

        public void encode(w writer, Configuration value) {
            writer.g(value.unknownFields());
            q.BOOL.encodeWithTag(writer, 18, value.always_compare_filters_hashes_on_update);
            if (value.filter_update_dispatch_delay_ms != 0) {
                q.INT32.encodeWithTag(writer, 17, value.filter_update_dispatch_delay_ms);
            }
            if (value.filter_update_concurrency != 0) {
                q.INT32.encodeWithTag(writer, 16, value.filter_update_concurrency);
            }
            q.STRING.encodeWithTag(writer, 15, value.integrity_key);
            if (value.should_ignore_expires_for_local_urls) {
                q.BOOL.encodeWithTag(writer, 14, value.should_ignore_expires_for_local_urls);
            }
            if (!value.version.isEmpty()) {
                q.STRING.encodeWithTag(writer, 13, value.version);
            }
            if (!value.app_name.isEmpty()) {
                q.STRING.encodeWithTag(writer, 12, value.app_name);
            }
            if (!value.request_custom_proxy_addr.isEmpty()) {
                q.STRING.encodeWithTag(writer, 11, value.request_custom_proxy_addr);
            }
            if (value.request_proxy_mode != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                RawRequestProxyMode.ADAPTER.encodeWithTag(writer, 10, value.request_proxy_mode);
            }
            if (value.auto_lift_up_database) {
                q.BOOL.encodeWithTag(writer, 9, value.auto_lift_up_database);
            }
            if (value.request_timeout_ms != 0) {
                q.INT32.encodeWithTag(writer, 8, value.request_timeout_ms);
            }
            if (!value.metadata_locales_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 7, value.metadata_locales_url);
            }
            if (!value.metadata_url.isEmpty()) {
                q.STRING.encodeWithTag(writer, 6, value.metadata_url);
            }
            FiltersCompilationPolicy.ADAPTER.encodeWithTag(writer, 5, value.filters_compilation_policy);
            if (value.default_filter_list_expires_period_sec != 0) {
                q.INT32.encodeWithTag(writer, 4, value.default_filter_list_expires_period_sec);
            }
            if (!value.locale.isEmpty()) {
                q.STRING.encodeWithTag(writer, 3, value.locale);
            }
            q.STRING.encodeWithTag(writer, 2, value.working_directory);
            if (value.filter_list_type != FilterListType.STANDARD) {
                FilterListType.ADAPTER.encodeWithTag(writer, 1, value.filter_list_type);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((Configuration) value);
        }

        public Configuration redact(Configuration value) {
            return value.copy(
                    value.filter_list_type,
                    value.working_directory,
                    value.locale,
                    value.default_filter_list_expires_period_sec,
                    value.filters_compilation_policy == null ? null : (FiltersCompilationPolicy) FiltersCompilationPolicy.ADAPTER.redact(value.filters_compilation_policy),
                    value.metadata_url,
                    value.metadata_locales_url,
                    value.request_timeout_ms,
                    value.auto_lift_up_database,
                    value.request_proxy_mode,
                    value.request_custom_proxy_addr,
                    value.app_name,
                    value.version,
                    value.should_ignore_expires_for_local_urls,
                    value.integrity_key,
                    value.filter_update_concurrency,
                    value.filter_update_dispatch_delay_ms,
                    value.always_compare_filters_hashes_on_update,
                    e.l);
        }
    }
}
