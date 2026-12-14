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

public final class AGOuterError extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(AGOuterError.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final String message;

    @A(adapter = "com.adguard.flm.protobuf.CannotOpenDatabase#ADAPTER", jsonName = "cannotOpenDatabase", oneofName = "error",
            schemaIndex = 1, tag = 2)
    private final CannotOpenDatabase cannot_open_database;

    @A(adapter = "com.adguard.flm.protobuf.NotADatabase#ADAPTER", jsonName = "notADatabase", oneofName = "error",
            schemaIndex = 2, tag = 3)
    private final NotADatabase not_a_database;

    @A(adapter = "com.adguard.flm.protobuf.DatabaseBusy#ADAPTER", jsonName = "databaseBusy", oneofName = "error",
            schemaIndex = 3, tag = 4)
    private final DatabaseBusy database_busy;

    @A(adapter = "com.adguard.flm.protobuf.DiskFull#ADAPTER", jsonName = "diskFull", oneofName = "error",
            schemaIndex = 4, tag = 5)
    private final DiskFull disk_full;

    @A(adapter = "com.adguard.flm.protobuf.EntityNotFound#ADAPTER", jsonName = "entityNotFound", oneofName = "error",
            schemaIndex = 5, tag = 6)
    private final EntityNotFound entity_not_found;

    @A(adapter = "com.adguard.flm.protobuf.PathNotFound#ADAPTER", jsonName = "pathNotFound", oneofName = "error",
            schemaIndex = 6, tag = 7)
    private final PathNotFound path_not_found;

    @A(adapter = "com.adguard.flm.protobuf.PathHasDeniedPermission#ADAPTER", jsonName = "pathHasDeniedPermission", oneofName = "error",
            schemaIndex = 7, tag = 8)
    private final PathHasDeniedPermission path_has_denied_permission;

    @A(adapter = "com.adguard.flm.protobuf.PathAlreadyExists#ADAPTER", jsonName = "pathAlreadyExists", oneofName = "error",
            schemaIndex = 8, tag = 9)
    private final PathAlreadyExists path_already_exists;

    @A(adapter = "com.adguard.flm.protobuf.TimedOut#ADAPTER", jsonName = "timedOut", oneofName = "error",
            schemaIndex = 9, tag = 10)
    private final TimedOut timed_out;

    @A(adapter = "com.adguard.flm.protobuf.HttpClientNetworkError#ADAPTER", jsonName = "httpClientNetworkError", oneofName = "error",
            schemaIndex = 10, tag = 11)
    private final HttpClientNetworkError http_client_network_error;

    @A(adapter = "com.adguard.flm.protobuf.HttpStrict200Response#ADAPTER", jsonName = "httpStrict200Response", oneofName = "error",
            schemaIndex = 11, tag = 12)
    private final HttpStrict200Response http_strict_200_response;

    @A(adapter = "com.adguard.flm.protobuf.HttpClientBodyRecoveryFailed#ADAPTER", jsonName = "httpClientBodyRecoveryFailed", oneofName = "error",
            schemaIndex = 12, tag = 13)
    private final HttpClientBodyRecoveryFailed http_client_body_recovery_failed;

    @A(adapter = "com.adguard.flm.protobuf.FilterContentIsLikelyNotAFilter#ADAPTER", jsonName = "filterContentIsLikelyNotAFilter", oneofName = "error",
            schemaIndex = 13, tag = 14)
    private final FilterContentIsLikelyNotAFilter filter_content_is_likely_not_a_filter;

    @A(adapter = "com.adguard.flm.protobuf.FilterParserError#ADAPTER", jsonName = "filterParserError", oneofName = "error",
            schemaIndex = 14, tag = 15)
    private final FilterParserError filter_parser_error;

    @A(adapter = "com.adguard.flm.protobuf.FieldIsEmpty#ADAPTER", jsonName = "fieldIsEmpty", oneofName = "error",
            schemaIndex = 15, tag = 16)
    private final FieldIsEmpty field_is_empty;

    @A(adapter = "com.adguard.flm.protobuf.Mutex#ADAPTER", oneofName = "error",
            schemaIndex = 16, tag = 17)
    private final Mutex mutex;

    @A(adapter = "com.adguard.flm.protobuf.InvalidConfiguration#ADAPTER", jsonName = "invalidConfiguration", oneofName = "error",
            schemaIndex = 17, tag = 18)
    private final InvalidConfiguration invalid_configuration;

    @A(adapter = "com.adguard.flm.protobuf.Other#ADAPTER", oneofName = "error",
            schemaIndex = 18, tag = 19)
    private final Other other;

    @A(adapter = "com.adguard.flm.protobuf.FilterIntegrityCheckFailed#ADAPTER", jsonName = "filterIntegrityCheckFailed", oneofName = "error",
            schemaIndex = 19, tag = 20)
    private final FilterIntegrityCheckFailed filter_integrity_check_failed;

    public AGOuterError() {
        this(
                "",
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                e.l);
    }

    public AGOuterError(
            String message,
            CannotOpenDatabase cannot_open_database,
            NotADatabase not_a_database,
            DatabaseBusy database_busy,
            DiskFull disk_full,
            EntityNotFound entity_not_found,
            PathNotFound path_not_found,
            PathHasDeniedPermission path_has_denied_permission,
            PathAlreadyExists path_already_exists,
            TimedOut timed_out,
            HttpClientNetworkError http_client_network_error,
            HttpStrict200Response http_strict_200_response,
            HttpClientBodyRecoveryFailed http_client_body_recovery_failed,
            FilterContentIsLikelyNotAFilter filter_content_is_likely_not_a_filter,
            FilterParserError filter_parser_error,
            FieldIsEmpty field_is_empty,
            Mutex mutex,
            InvalidConfiguration invalid_configuration,
            Other other,
            FilterIntegrityCheckFailed filter_integrity_check_failed,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.message = Objects.requireNonNull(message, "message");
        this.cannot_open_database = cannot_open_database;
        this.not_a_database = not_a_database;
        this.database_busy = database_busy;
        this.disk_full = disk_full;
        this.entity_not_found = entity_not_found;
        this.path_not_found = path_not_found;
        this.path_has_denied_permission = path_has_denied_permission;
        this.path_already_exists = path_already_exists;
        this.timed_out = timed_out;
        this.http_client_network_error = http_client_network_error;
        this.http_strict_200_response = http_strict_200_response;
        this.http_client_body_recovery_failed = http_client_body_recovery_failed;
        this.filter_content_is_likely_not_a_filter = filter_content_is_likely_not_a_filter;
        this.filter_parser_error = filter_parser_error;
        this.field_is_empty = field_is_empty;
        this.mutex = mutex;
        this.invalid_configuration = invalid_configuration;
        this.other = other;
        this.filter_integrity_check_failed = filter_integrity_check_failed;
        if (M5.d.c(
                cannot_open_database,
                not_a_database,
                database_busy,
                disk_full,
                entity_not_found,
                path_not_found,
                path_has_denied_permission,
                path_already_exists,
                timed_out,
                http_client_network_error,
                http_strict_200_response,
                http_client_body_recovery_failed,
                filter_content_is_likely_not_a_filter,
                filter_parser_error,
                field_is_empty,
                mutex,
                invalid_configuration,
                other,
                filter_integrity_check_failed) > 1) {
            throw new IllegalArgumentException("At most one of cannot_open_database, not_a_database, database_busy, disk_full, entity_not_found, path_not_found, path_has_denied_permission, path_already_exists, timed_out, http_client_network_error, http_strict_200_response, http_client_body_recovery_failed, filter_content_is_likely_not_a_filter, filter_parser_error, field_is_empty, mutex, invalid_configuration, other, filter_integrity_check_failed may be non-null");
        }
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public AGOuterError(
            String message,
            CannotOpenDatabase cannot_open_database,
            NotADatabase not_a_database,
            DatabaseBusy database_busy,
            DiskFull disk_full,
            EntityNotFound entity_not_found,
            PathNotFound path_not_found,
            PathHasDeniedPermission path_has_denied_permission,
            PathAlreadyExists path_already_exists,
            TimedOut timed_out,
            HttpClientNetworkError http_client_network_error,
            HttpStrict200Response http_strict_200_response,
            HttpClientBodyRecoveryFailed http_client_body_recovery_failed,
            FilterContentIsLikelyNotAFilter filter_content_is_likely_not_a_filter,
            FilterParserError filter_parser_error,
            FieldIsEmpty field_is_empty,
            Mutex mutex,
            InvalidConfiguration invalid_configuration,
            Other other,
            FilterIntegrityCheckFailed filter_integrity_check_failed,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? "" : message,
                (mask & 2) != 0 ? null : cannot_open_database,
                (mask & 4) != 0 ? null : not_a_database,
                (mask & 8) != 0 ? null : database_busy,
                (mask & 16) != 0 ? null : disk_full,
                (mask & 32) != 0 ? null : entity_not_found,
                (mask & 64) != 0 ? null : path_not_found,
                (mask & 128) != 0 ? null : path_has_denied_permission,
                (mask & 256) != 0 ? null : path_already_exists,
                (mask & 512) != 0 ? null : timed_out,
                (mask & 1024) != 0 ? null : http_client_network_error,
                (mask & 2048) != 0 ? null : http_strict_200_response,
                (mask & 4096) != 0 ? null : http_client_body_recovery_failed,
                (mask & 8192) != 0 ? null : filter_content_is_likely_not_a_filter,
                (mask & 16384) != 0 ? null : filter_parser_error,
                (mask & 32768) != 0 ? null : field_is_empty,
                (mask & 65536) != 0 ? null : mutex,
                (mask & 131072) != 0 ? null : invalid_configuration,
                (mask & 262144) != 0 ? null : other,
                (mask & 524288) != 0 ? null : filter_integrity_check_failed,
                (mask & 1048576) != 0 ? e.l : unknownFields);
    }

    public final String getMessage() {
        return message;
    }

    public final CannotOpenDatabase getCannot_open_database() {
        return cannot_open_database;
    }

    public final NotADatabase getNot_a_database() {
        return not_a_database;
    }

    public final DatabaseBusy getDatabase_busy() {
        return database_busy;
    }

    public final DiskFull getDisk_full() {
        return disk_full;
    }

    public final EntityNotFound getEntity_not_found() {
        return entity_not_found;
    }

    public final PathNotFound getPath_not_found() {
        return path_not_found;
    }

    public final PathHasDeniedPermission getPath_has_denied_permission() {
        return path_has_denied_permission;
    }

    public final PathAlreadyExists getPath_already_exists() {
        return path_already_exists;
    }

    public final TimedOut getTimed_out() {
        return timed_out;
    }

    public final HttpClientNetworkError getHttp_client_network_error() {
        return http_client_network_error;
    }

    public final HttpStrict200Response getHttp_strict_200_response() {
        return http_strict_200_response;
    }

    public final HttpClientBodyRecoveryFailed getHttp_client_body_recovery_failed() {
        return http_client_body_recovery_failed;
    }

    public final FilterContentIsLikelyNotAFilter getFilter_content_is_likely_not_a_filter() {
        return filter_content_is_likely_not_a_filter;
    }

    public final FilterParserError getFilter_parser_error() {
        return filter_parser_error;
    }

    public final FieldIsEmpty getField_is_empty() {
        return field_is_empty;
    }

    public final Mutex getMutex() {
        return mutex;
    }

    public final InvalidConfiguration getInvalid_configuration() {
        return invalid_configuration;
    }

    public final Other getOther() {
        return other;
    }

    public final FilterIntegrityCheckFailed getFilter_integrity_check_failed() {
        return filter_integrity_check_failed;
    }

    public final AGOuterError copy(
            String message,
            CannotOpenDatabase cannot_open_database,
            NotADatabase not_a_database,
            DatabaseBusy database_busy,
            DiskFull disk_full,
            EntityNotFound entity_not_found,
            PathNotFound path_not_found,
            PathHasDeniedPermission path_has_denied_permission,
            PathAlreadyExists path_already_exists,
            TimedOut timed_out,
            HttpClientNetworkError http_client_network_error,
            HttpStrict200Response http_strict_200_response,
            HttpClientBodyRecoveryFailed http_client_body_recovery_failed,
            FilterContentIsLikelyNotAFilter filter_content_is_likely_not_a_filter,
            FilterParserError filter_parser_error,
            FieldIsEmpty field_is_empty,
            Mutex mutex,
            InvalidConfiguration invalid_configuration,
            Other other,
            FilterIntegrityCheckFailed filter_integrity_check_failed,
            e unknownFields) {
        return new AGOuterError(
                message,
                cannot_open_database,
                not_a_database,
                database_busy,
                disk_full,
                entity_not_found,
                path_not_found,
                path_has_denied_permission,
                path_already_exists,
                timed_out,
                http_client_network_error,
                http_strict_200_response,
                http_client_body_recovery_failed,
                filter_content_is_likely_not_a_filter,
                filter_parser_error,
                field_is_empty,
                mutex,
                invalid_configuration,
                other,
                filter_integrity_check_failed,
                unknownFields);
    }

    public static AGOuterError copy$default(
            AGOuterError source,
            String message,
            CannotOpenDatabase cannot_open_database,
            NotADatabase not_a_database,
            DatabaseBusy database_busy,
            DiskFull disk_full,
            EntityNotFound entity_not_found,
            PathNotFound path_not_found,
            PathHasDeniedPermission path_has_denied_permission,
            PathAlreadyExists path_already_exists,
            TimedOut timed_out,
            HttpClientNetworkError http_client_network_error,
            HttpStrict200Response http_strict_200_response,
            HttpClientBodyRecoveryFailed http_client_body_recovery_failed,
            FilterContentIsLikelyNotAFilter filter_content_is_likely_not_a_filter,
            FilterParserError filter_parser_error,
            FieldIsEmpty field_is_empty,
            Mutex mutex,
            InvalidConfiguration invalid_configuration,
            Other other,
            FilterIntegrityCheckFailed filter_integrity_check_failed,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.message : message,
                (mask & 2) != 0 ? source.cannot_open_database : cannot_open_database,
                (mask & 4) != 0 ? source.not_a_database : not_a_database,
                (mask & 8) != 0 ? source.database_busy : database_busy,
                (mask & 16) != 0 ? source.disk_full : disk_full,
                (mask & 32) != 0 ? source.entity_not_found : entity_not_found,
                (mask & 64) != 0 ? source.path_not_found : path_not_found,
                (mask & 128) != 0 ? source.path_has_denied_permission : path_has_denied_permission,
                (mask & 256) != 0 ? source.path_already_exists : path_already_exists,
                (mask & 512) != 0 ? source.timed_out : timed_out,
                (mask & 1024) != 0 ? source.http_client_network_error : http_client_network_error,
                (mask & 2048) != 0 ? source.http_strict_200_response : http_strict_200_response,
                (mask & 4096) != 0 ? source.http_client_body_recovery_failed : http_client_body_recovery_failed,
                (mask & 8192) != 0 ? source.filter_content_is_likely_not_a_filter : filter_content_is_likely_not_a_filter,
                (mask & 16384) != 0 ? source.filter_parser_error : filter_parser_error,
                (mask & 32768) != 0 ? source.field_is_empty : field_is_empty,
                (mask & 65536) != 0 ? source.mutex : mutex,
                (mask & 131072) != 0 ? source.invalid_configuration : invalid_configuration,
                (mask & 262144) != 0 ? source.other : other,
                (mask & 524288) != 0 ? source.filter_integrity_check_failed : filter_integrity_check_failed,
                (mask & 1048576) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof AGOuterError)) return false;
        AGOuterError that = (AGOuterError) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.message, that.message)
                && Objects.equals(this.cannot_open_database, that.cannot_open_database)
                && Objects.equals(this.not_a_database, that.not_a_database)
                && Objects.equals(this.database_busy, that.database_busy)
                && Objects.equals(this.disk_full, that.disk_full)
                && Objects.equals(this.entity_not_found, that.entity_not_found)
                && Objects.equals(this.path_not_found, that.path_not_found)
                && Objects.equals(this.path_has_denied_permission, that.path_has_denied_permission)
                && Objects.equals(this.path_already_exists, that.path_already_exists)
                && Objects.equals(this.timed_out, that.timed_out)
                && Objects.equals(this.http_client_network_error, that.http_client_network_error)
                && Objects.equals(this.http_strict_200_response, that.http_strict_200_response)
                && Objects.equals(this.http_client_body_recovery_failed, that.http_client_body_recovery_failed)
                && Objects.equals(this.filter_content_is_likely_not_a_filter, that.filter_content_is_likely_not_a_filter)
                && Objects.equals(this.filter_parser_error, that.filter_parser_error)
                && Objects.equals(this.field_is_empty, that.field_is_empty)
                && Objects.equals(this.mutex, that.mutex)
                && Objects.equals(this.invalid_configuration, that.invalid_configuration)
                && Objects.equals(this.other, that.other)
                && Objects.equals(this.filter_integrity_check_failed, that.filter_integrity_check_failed);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.message);
        hash = 37 * hash + Objects.hashCode(this.cannot_open_database);
        hash = 37 * hash + Objects.hashCode(this.not_a_database);
        hash = 37 * hash + Objects.hashCode(this.database_busy);
        hash = 37 * hash + Objects.hashCode(this.disk_full);
        hash = 37 * hash + Objects.hashCode(this.entity_not_found);
        hash = 37 * hash + Objects.hashCode(this.path_not_found);
        hash = 37 * hash + Objects.hashCode(this.path_has_denied_permission);
        hash = 37 * hash + Objects.hashCode(this.path_already_exists);
        hash = 37 * hash + Objects.hashCode(this.timed_out);
        hash = 37 * hash + Objects.hashCode(this.http_client_network_error);
        hash = 37 * hash + Objects.hashCode(this.http_strict_200_response);
        hash = 37 * hash + Objects.hashCode(this.http_client_body_recovery_failed);
        hash = 37 * hash + Objects.hashCode(this.filter_content_is_likely_not_a_filter);
        hash = 37 * hash + Objects.hashCode(this.filter_parser_error);
        hash = 37 * hash + Objects.hashCode(this.field_is_empty);
        hash = 37 * hash + Objects.hashCode(this.mutex);
        hash = 37 * hash + Objects.hashCode(this.invalid_configuration);
        hash = 37 * hash + Objects.hashCode(this.other);
        hash = 37 * hash + Objects.hashCode(this.filter_integrity_check_failed);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("message=" + M5.d.f(this.message));
        if (this.cannot_open_database != null) {
            parts.add("cannot_open_database=" + this.cannot_open_database);
        }
        if (this.not_a_database != null) {
            parts.add("not_a_database=" + this.not_a_database);
        }
        if (this.database_busy != null) {
            parts.add("database_busy=" + this.database_busy);
        }
        if (this.disk_full != null) {
            parts.add("disk_full=" + this.disk_full);
        }
        if (this.entity_not_found != null) {
            parts.add("entity_not_found=" + this.entity_not_found);
        }
        if (this.path_not_found != null) {
            parts.add("path_not_found=" + this.path_not_found);
        }
        if (this.path_has_denied_permission != null) {
            parts.add("path_has_denied_permission=" + this.path_has_denied_permission);
        }
        if (this.path_already_exists != null) {
            parts.add("path_already_exists=" + this.path_already_exists);
        }
        if (this.timed_out != null) {
            parts.add("timed_out=" + this.timed_out);
        }
        if (this.http_client_network_error != null) {
            parts.add("http_client_network_error=" + this.http_client_network_error);
        }
        if (this.http_strict_200_response != null) {
            parts.add("http_strict_200_response=" + this.http_strict_200_response);
        }
        if (this.http_client_body_recovery_failed != null) {
            parts.add("http_client_body_recovery_failed=" + this.http_client_body_recovery_failed);
        }
        if (this.filter_content_is_likely_not_a_filter != null) {
            parts.add("filter_content_is_likely_not_a_filter=" + this.filter_content_is_likely_not_a_filter);
        }
        if (this.filter_parser_error != null) {
            parts.add("filter_parser_error=" + this.filter_parser_error);
        }
        if (this.field_is_empty != null) {
            parts.add("field_is_empty=" + this.field_is_empty);
        }
        if (this.mutex != null) {
            parts.add("mutex=" + this.mutex);
        }
        if (this.invalid_configuration != null) {
            parts.add("invalid_configuration=" + this.invalid_configuration);
        }
        if (this.other != null) {
            parts.add("other=" + this.other);
        }
        if (this.filter_integrity_check_failed != null) {
            parts.add("filter_integrity_check_failed=" + this.filter_integrity_check_failed);
        }
        return "AGOuterError{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.AGOuterError",
                    syntax, null, "outer_error.proto");
        }

        @Override
        public AGOuterError decode(t reader) {
            long token = reader.e();
            String message = "";
            CannotOpenDatabase cannot_open_database = null;
            NotADatabase not_a_database = null;
            DatabaseBusy database_busy = null;
            DiskFull disk_full = null;
            EntityNotFound entity_not_found = null;
            PathNotFound path_not_found = null;
            PathHasDeniedPermission path_has_denied_permission = null;
            PathAlreadyExists path_already_exists = null;
            TimedOut timed_out = null;
            HttpClientNetworkError http_client_network_error = null;
            HttpStrict200Response http_strict_200_response = null;
            HttpClientBodyRecoveryFailed http_client_body_recovery_failed = null;
            FilterContentIsLikelyNotAFilter filter_content_is_likely_not_a_filter = null;
            FilterParserError filter_parser_error = null;
            FieldIsEmpty field_is_empty = null;
            Mutex mutex = null;
            InvalidConfiguration invalid_configuration = null;
            Other other = null;
            FilterIntegrityCheckFailed filter_integrity_check_failed = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        message = (String) q.STRING.decode(reader);
                        break;
                    case 2:
                        cannot_open_database = (CannotOpenDatabase) CannotOpenDatabase.ADAPTER.decode(reader);
                        break;
                    case 3:
                        not_a_database = (NotADatabase) NotADatabase.ADAPTER.decode(reader);
                        break;
                    case 4:
                        database_busy = (DatabaseBusy) DatabaseBusy.ADAPTER.decode(reader);
                        break;
                    case 5:
                        disk_full = (DiskFull) DiskFull.ADAPTER.decode(reader);
                        break;
                    case 6:
                        entity_not_found = (EntityNotFound) EntityNotFound.ADAPTER.decode(reader);
                        break;
                    case 7:
                        path_not_found = (PathNotFound) PathNotFound.ADAPTER.decode(reader);
                        break;
                    case 8:
                        path_has_denied_permission = (PathHasDeniedPermission) PathHasDeniedPermission.ADAPTER.decode(reader);
                        break;
                    case 9:
                        path_already_exists = (PathAlreadyExists) PathAlreadyExists.ADAPTER.decode(reader);
                        break;
                    case 10:
                        timed_out = (TimedOut) TimedOut.ADAPTER.decode(reader);
                        break;
                    case 11:
                        http_client_network_error = (HttpClientNetworkError) HttpClientNetworkError.ADAPTER.decode(reader);
                        break;
                    case 12:
                        http_strict_200_response = (HttpStrict200Response) HttpStrict200Response.ADAPTER.decode(reader);
                        break;
                    case 13:
                        http_client_body_recovery_failed = (HttpClientBodyRecoveryFailed) HttpClientBodyRecoveryFailed.ADAPTER.decode(reader);
                        break;
                    case 14:
                        filter_content_is_likely_not_a_filter = (FilterContentIsLikelyNotAFilter) FilterContentIsLikelyNotAFilter.ADAPTER.decode(reader);
                        break;
                    case 15:
                        filter_parser_error = (FilterParserError) FilterParserError.ADAPTER.decode(reader);
                        break;
                    case 16:
                        field_is_empty = (FieldIsEmpty) FieldIsEmpty.ADAPTER.decode(reader);
                        break;
                    case 17:
                        mutex = (Mutex) Mutex.ADAPTER.decode(reader);
                        break;
                    case 18:
                        invalid_configuration = (InvalidConfiguration) InvalidConfiguration.ADAPTER.decode(reader);
                        break;
                    case 19:
                        other = (Other) Other.ADAPTER.decode(reader);
                        break;
                    case 20:
                        filter_integrity_check_failed = (FilterIntegrityCheckFailed) FilterIntegrityCheckFailed.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new AGOuterError(
                    message,
                    cannot_open_database,
                    not_a_database,
                    database_busy,
                    disk_full,
                    entity_not_found,
                    path_not_found,
                    path_has_denied_permission,
                    path_already_exists,
                    timed_out,
                    http_client_network_error,
                    http_strict_200_response,
                    http_client_body_recovery_failed,
                    filter_content_is_likely_not_a_filter,
                    filter_parser_error,
                    field_is_empty,
                    mutex,
                    invalid_configuration,
                    other,
                    filter_integrity_check_failed,
                    reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((AGOuterError) value);
        }

        public int encodedSize(AGOuterError value) {
            int size = value.unknownFields().u();
            if (!value.message.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(1, value.message);
            }
            size += CannotOpenDatabase.ADAPTER.encodedSizeWithTag(2, value.cannot_open_database);
            size += NotADatabase.ADAPTER.encodedSizeWithTag(3, value.not_a_database);
            size += DatabaseBusy.ADAPTER.encodedSizeWithTag(4, value.database_busy);
            size += DiskFull.ADAPTER.encodedSizeWithTag(5, value.disk_full);
            size += EntityNotFound.ADAPTER.encodedSizeWithTag(6, value.entity_not_found);
            size += PathNotFound.ADAPTER.encodedSizeWithTag(7, value.path_not_found);
            size += PathHasDeniedPermission.ADAPTER.encodedSizeWithTag(8, value.path_has_denied_permission);
            size += PathAlreadyExists.ADAPTER.encodedSizeWithTag(9, value.path_already_exists);
            size += TimedOut.ADAPTER.encodedSizeWithTag(10, value.timed_out);
            size += HttpClientNetworkError.ADAPTER.encodedSizeWithTag(11, value.http_client_network_error);
            size += HttpStrict200Response.ADAPTER.encodedSizeWithTag(12, value.http_strict_200_response);
            size += HttpClientBodyRecoveryFailed.ADAPTER.encodedSizeWithTag(13, value.http_client_body_recovery_failed);
            size += FilterContentIsLikelyNotAFilter.ADAPTER.encodedSizeWithTag(14, value.filter_content_is_likely_not_a_filter);
            size += FilterParserError.ADAPTER.encodedSizeWithTag(15, value.filter_parser_error);
            size += FieldIsEmpty.ADAPTER.encodedSizeWithTag(16, value.field_is_empty);
            size += Mutex.ADAPTER.encodedSizeWithTag(17, value.mutex);
            size += InvalidConfiguration.ADAPTER.encodedSizeWithTag(18, value.invalid_configuration);
            size += Other.ADAPTER.encodedSizeWithTag(19, value.other);
            size += FilterIntegrityCheckFailed.ADAPTER.encodedSizeWithTag(20, value.filter_integrity_check_failed);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (AGOuterError) value);
        }

        public void encode(u writer, AGOuterError value) {
            if (!value.message.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.message);
            }
            CannotOpenDatabase.ADAPTER.encodeWithTag(writer, 2, value.cannot_open_database);
            NotADatabase.ADAPTER.encodeWithTag(writer, 3, value.not_a_database);
            DatabaseBusy.ADAPTER.encodeWithTag(writer, 4, value.database_busy);
            DiskFull.ADAPTER.encodeWithTag(writer, 5, value.disk_full);
            EntityNotFound.ADAPTER.encodeWithTag(writer, 6, value.entity_not_found);
            PathNotFound.ADAPTER.encodeWithTag(writer, 7, value.path_not_found);
            PathHasDeniedPermission.ADAPTER.encodeWithTag(writer, 8, value.path_has_denied_permission);
            PathAlreadyExists.ADAPTER.encodeWithTag(writer, 9, value.path_already_exists);
            TimedOut.ADAPTER.encodeWithTag(writer, 10, value.timed_out);
            HttpClientNetworkError.ADAPTER.encodeWithTag(writer, 11, value.http_client_network_error);
            HttpStrict200Response.ADAPTER.encodeWithTag(writer, 12, value.http_strict_200_response);
            HttpClientBodyRecoveryFailed.ADAPTER.encodeWithTag(writer, 13, value.http_client_body_recovery_failed);
            FilterContentIsLikelyNotAFilter.ADAPTER.encodeWithTag(writer, 14, value.filter_content_is_likely_not_a_filter);
            FilterParserError.ADAPTER.encodeWithTag(writer, 15, value.filter_parser_error);
            FieldIsEmpty.ADAPTER.encodeWithTag(writer, 16, value.field_is_empty);
            Mutex.ADAPTER.encodeWithTag(writer, 17, value.mutex);
            InvalidConfiguration.ADAPTER.encodeWithTag(writer, 18, value.invalid_configuration);
            Other.ADAPTER.encodeWithTag(writer, 19, value.other);
            FilterIntegrityCheckFailed.ADAPTER.encodeWithTag(writer, 20, value.filter_integrity_check_failed);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (AGOuterError) value);
        }

        public void encode(w writer, AGOuterError value) {
            writer.g(value.unknownFields());
            FilterIntegrityCheckFailed.ADAPTER.encodeWithTag(writer, 20, value.filter_integrity_check_failed);
            Other.ADAPTER.encodeWithTag(writer, 19, value.other);
            InvalidConfiguration.ADAPTER.encodeWithTag(writer, 18, value.invalid_configuration);
            Mutex.ADAPTER.encodeWithTag(writer, 17, value.mutex);
            FieldIsEmpty.ADAPTER.encodeWithTag(writer, 16, value.field_is_empty);
            FilterParserError.ADAPTER.encodeWithTag(writer, 15, value.filter_parser_error);
            FilterContentIsLikelyNotAFilter.ADAPTER.encodeWithTag(writer, 14, value.filter_content_is_likely_not_a_filter);
            HttpClientBodyRecoveryFailed.ADAPTER.encodeWithTag(writer, 13, value.http_client_body_recovery_failed);
            HttpStrict200Response.ADAPTER.encodeWithTag(writer, 12, value.http_strict_200_response);
            HttpClientNetworkError.ADAPTER.encodeWithTag(writer, 11, value.http_client_network_error);
            TimedOut.ADAPTER.encodeWithTag(writer, 10, value.timed_out);
            PathAlreadyExists.ADAPTER.encodeWithTag(writer, 9, value.path_already_exists);
            PathHasDeniedPermission.ADAPTER.encodeWithTag(writer, 8, value.path_has_denied_permission);
            PathNotFound.ADAPTER.encodeWithTag(writer, 7, value.path_not_found);
            EntityNotFound.ADAPTER.encodeWithTag(writer, 6, value.entity_not_found);
            DiskFull.ADAPTER.encodeWithTag(writer, 5, value.disk_full);
            DatabaseBusy.ADAPTER.encodeWithTag(writer, 4, value.database_busy);
            NotADatabase.ADAPTER.encodeWithTag(writer, 3, value.not_a_database);
            CannotOpenDatabase.ADAPTER.encodeWithTag(writer, 2, value.cannot_open_database);
            if (!value.message.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.message);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((AGOuterError) value);
        }

        public AGOuterError redact(AGOuterError value) {
            return value.copy(
                    value.message,
                    value.cannot_open_database == null ? null : (CannotOpenDatabase) CannotOpenDatabase.ADAPTER.redact(value.cannot_open_database),
                    value.not_a_database == null ? null : (NotADatabase) NotADatabase.ADAPTER.redact(value.not_a_database),
                    value.database_busy == null ? null : (DatabaseBusy) DatabaseBusy.ADAPTER.redact(value.database_busy),
                    value.disk_full == null ? null : (DiskFull) DiskFull.ADAPTER.redact(value.disk_full),
                    value.entity_not_found == null ? null : (EntityNotFound) EntityNotFound.ADAPTER.redact(value.entity_not_found),
                    value.path_not_found == null ? null : (PathNotFound) PathNotFound.ADAPTER.redact(value.path_not_found),
                    value.path_has_denied_permission == null ? null : (PathHasDeniedPermission) PathHasDeniedPermission.ADAPTER.redact(value.path_has_denied_permission),
                    value.path_already_exists == null ? null : (PathAlreadyExists) PathAlreadyExists.ADAPTER.redact(value.path_already_exists),
                    value.timed_out == null ? null : (TimedOut) TimedOut.ADAPTER.redact(value.timed_out),
                    value.http_client_network_error == null ? null : (HttpClientNetworkError) HttpClientNetworkError.ADAPTER.redact(value.http_client_network_error),
                    value.http_strict_200_response == null ? null : (HttpStrict200Response) HttpStrict200Response.ADAPTER.redact(value.http_strict_200_response),
                    value.http_client_body_recovery_failed == null ? null : (HttpClientBodyRecoveryFailed) HttpClientBodyRecoveryFailed.ADAPTER.redact(value.http_client_body_recovery_failed),
                    value.filter_content_is_likely_not_a_filter == null ? null : (FilterContentIsLikelyNotAFilter) FilterContentIsLikelyNotAFilter.ADAPTER.redact(value.filter_content_is_likely_not_a_filter),
                    value.filter_parser_error == null ? null : (FilterParserError) FilterParserError.ADAPTER.redact(value.filter_parser_error),
                    value.field_is_empty == null ? null : (FieldIsEmpty) FieldIsEmpty.ADAPTER.redact(value.field_is_empty),
                    value.mutex == null ? null : (Mutex) Mutex.ADAPTER.redact(value.mutex),
                    value.invalid_configuration == null ? null : (InvalidConfiguration) InvalidConfiguration.ADAPTER.redact(value.invalid_configuration),
                    value.other == null ? null : (Other) Other.ADAPTER.redact(value.other),
                    value.filter_integrity_check_failed == null ? null : (FilterIntegrityCheckFailed) FilterIntegrityCheckFailed.ADAPTER.redact(value.filter_integrity_check_failed),
                    e.l);
        }
    }
}
