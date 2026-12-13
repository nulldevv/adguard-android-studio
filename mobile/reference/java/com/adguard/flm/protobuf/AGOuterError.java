package com.adguard.flm.protobuf;

import com.squareup.wire.AbstractC7871q;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message2;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import p047E6.C0482d;
import p259Z8.ByteString;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: AGOuterError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bC\u0018\u0000 x2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001xBÿ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\b\b\u0002\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0002H\u0017¢\u0006\u0004\b/\u00100J\u001a\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u000101H\u0096\u0002¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0003H\u0016¢\u0006\u0004\b9\u0010:J\u0085\u0002\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010,\u001a\u00020+¢\u0006\u0004\b;\u0010<R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010=\u001a\u0004\b>\u0010:R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010B\u001a\u0004\bC\u0010DR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010E\u001a\u0004\bF\u0010GR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010H\u001a\u0004\bI\u0010JR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010K\u001a\u0004\bL\u0010MR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010N\u001a\u0004\bO\u0010PR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010Q\u001a\u0004\bR\u0010SR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010T\u001a\u0004\bU\u0010VR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010W\u001a\u0004\bX\u0010YR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010Z\u001a\u0004\b[\u0010\\R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010]\u001a\u0004\b^\u0010_R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010`\u001a\u0004\ba\u0010bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010c\u001a\u0004\bd\u0010eR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010f\u001a\u0004\bg\u0010hR\u001c\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010i\u001a\u0004\bj\u0010kR\u001c\u0010$\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010l\u001a\u0004\bm\u0010nR\u001c\u0010&\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010o\u001a\u0004\bp\u0010qR\u001c\u0010(\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010r\u001a\u0004\bs\u0010tR\u001c\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010u\u001a\u0004\bv\u0010w¨\u0006y"}, m34209d2 = {"Lcom/adguard/flm/protobuf/AGOuterError;", "Lcom/squareup/wire/m;", "", "", "message", "Lcom/adguard/flm/protobuf/CannotOpenDatabase;", "cannot_open_database", "Lcom/adguard/flm/protobuf/NotADatabase;", "not_a_database", "Lcom/adguard/flm/protobuf/DatabaseBusy;", "database_busy", "Lcom/adguard/flm/protobuf/DiskFull;", "disk_full", "Lcom/adguard/flm/protobuf/EntityNotFound;", "entity_not_found", "Lcom/adguard/flm/protobuf/PathNotFound;", "path_not_found", "Lcom/adguard/flm/protobuf/PathHasDeniedPermission;", "path_has_denied_permission", "Lcom/adguard/flm/protobuf/PathAlreadyExists;", "path_already_exists", "Lcom/adguard/flm/protobuf/TimedOut;", "timed_out", "Lcom/adguard/flm/protobuf/HttpClientNetworkError;", "http_client_network_error", "Lcom/adguard/flm/protobuf/HttpStrict200Response;", "http_strict_200_response", "Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;", "http_client_body_recovery_failed", "Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;", "filter_content_is_likely_not_a_filter", "Lcom/adguard/flm/protobuf/FilterParserError;", "filter_parser_error", "Lcom/adguard/flm/protobuf/FieldIsEmpty;", "field_is_empty", "Lcom/adguard/flm/protobuf/Mutex;", "mutex", "Lcom/adguard/flm/protobuf/InvalidConfiguration;", "invalid_configuration", "Lcom/adguard/flm/protobuf/Other;", "other", "Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;", "filter_integrity_check_failed", "LZ8/e;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/adguard/flm/protobuf/CannotOpenDatabase;Lcom/adguard/flm/protobuf/NotADatabase;Lcom/adguard/flm/protobuf/DatabaseBusy;Lcom/adguard/flm/protobuf/DiskFull;Lcom/adguard/flm/protobuf/EntityNotFound;Lcom/adguard/flm/protobuf/PathNotFound;Lcom/adguard/flm/protobuf/PathHasDeniedPermission;Lcom/adguard/flm/protobuf/PathAlreadyExists;Lcom/adguard/flm/protobuf/TimedOut;Lcom/adguard/flm/protobuf/HttpClientNetworkError;Lcom/adguard/flm/protobuf/HttpStrict200Response;Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;Lcom/adguard/flm/protobuf/FilterParserError;Lcom/adguard/flm/protobuf/FieldIsEmpty;Lcom/adguard/flm/protobuf/Mutex;Lcom/adguard/flm/protobuf/InvalidConfiguration;Lcom/adguard/flm/protobuf/Other;Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other_", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Lcom/adguard/flm/protobuf/CannotOpenDatabase;Lcom/adguard/flm/protobuf/NotADatabase;Lcom/adguard/flm/protobuf/DatabaseBusy;Lcom/adguard/flm/protobuf/DiskFull;Lcom/adguard/flm/protobuf/EntityNotFound;Lcom/adguard/flm/protobuf/PathNotFound;Lcom/adguard/flm/protobuf/PathHasDeniedPermission;Lcom/adguard/flm/protobuf/PathAlreadyExists;Lcom/adguard/flm/protobuf/TimedOut;Lcom/adguard/flm/protobuf/HttpClientNetworkError;Lcom/adguard/flm/protobuf/HttpStrict200Response;Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;Lcom/adguard/flm/protobuf/FilterParserError;Lcom/adguard/flm/protobuf/FieldIsEmpty;Lcom/adguard/flm/protobuf/Mutex;Lcom/adguard/flm/protobuf/InvalidConfiguration;Lcom/adguard/flm/protobuf/Other;Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;LZ8/e;)Lcom/adguard/flm/protobuf/AGOuterError;", "Ljava/lang/String;", "getMessage", "Lcom/adguard/flm/protobuf/CannotOpenDatabase;", "getCannot_open_database", "()Lcom/adguard/flm/protobuf/CannotOpenDatabase;", "Lcom/adguard/flm/protobuf/NotADatabase;", "getNot_a_database", "()Lcom/adguard/flm/protobuf/NotADatabase;", "Lcom/adguard/flm/protobuf/DatabaseBusy;", "getDatabase_busy", "()Lcom/adguard/flm/protobuf/DatabaseBusy;", "Lcom/adguard/flm/protobuf/DiskFull;", "getDisk_full", "()Lcom/adguard/flm/protobuf/DiskFull;", "Lcom/adguard/flm/protobuf/EntityNotFound;", "getEntity_not_found", "()Lcom/adguard/flm/protobuf/EntityNotFound;", "Lcom/adguard/flm/protobuf/PathNotFound;", "getPath_not_found", "()Lcom/adguard/flm/protobuf/PathNotFound;", "Lcom/adguard/flm/protobuf/PathHasDeniedPermission;", "getPath_has_denied_permission", "()Lcom/adguard/flm/protobuf/PathHasDeniedPermission;", "Lcom/adguard/flm/protobuf/PathAlreadyExists;", "getPath_already_exists", "()Lcom/adguard/flm/protobuf/PathAlreadyExists;", "Lcom/adguard/flm/protobuf/TimedOut;", "getTimed_out", "()Lcom/adguard/flm/protobuf/TimedOut;", "Lcom/adguard/flm/protobuf/HttpClientNetworkError;", "getHttp_client_network_error", "()Lcom/adguard/flm/protobuf/HttpClientNetworkError;", "Lcom/adguard/flm/protobuf/HttpStrict200Response;", "getHttp_strict_200_response", "()Lcom/adguard/flm/protobuf/HttpStrict200Response;", "Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;", "getHttp_client_body_recovery_failed", "()Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;", "Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;", "getFilter_content_is_likely_not_a_filter", "()Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;", "Lcom/adguard/flm/protobuf/FilterParserError;", "getFilter_parser_error", "()Lcom/adguard/flm/protobuf/FilterParserError;", "Lcom/adguard/flm/protobuf/FieldIsEmpty;", "getField_is_empty", "()Lcom/adguard/flm/protobuf/FieldIsEmpty;", "Lcom/adguard/flm/protobuf/Mutex;", "getMutex", "()Lcom/adguard/flm/protobuf/Mutex;", "Lcom/adguard/flm/protobuf/InvalidConfiguration;", "getInvalid_configuration", "()Lcom/adguard/flm/protobuf/InvalidConfiguration;", "Lcom/adguard/flm/protobuf/Other;", "getOther", "()Lcom/adguard/flm/protobuf/Other;", "Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;", "getFilter_integrity_check_failed", "()Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AGOuterError extends Message2 {
    public static final AbstractC7871q<AGOuterError> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.adguard.flm.protobuf.CannotOpenDatabase#ADAPTER", jsonName = "cannotOpenDatabase", oneofName = "error", schemaIndex = 1, tag = 2)
    private final CannotOpenDatabase cannot_open_database;

    @WireField(adapter = "com.adguard.flm.protobuf.DatabaseBusy#ADAPTER", jsonName = "databaseBusy", oneofName = "error", schemaIndex = 3, tag = 4)
    private final DatabaseBusy database_busy;

    @WireField(adapter = "com.adguard.flm.protobuf.DiskFull#ADAPTER", jsonName = "diskFull", oneofName = "error", schemaIndex = 4, tag = 5)
    private final DiskFull disk_full;

    @WireField(adapter = "com.adguard.flm.protobuf.EntityNotFound#ADAPTER", jsonName = "entityNotFound", oneofName = "error", schemaIndex = 5, tag = 6)
    private final EntityNotFound entity_not_found;

    @WireField(adapter = "com.adguard.flm.protobuf.FieldIsEmpty#ADAPTER", jsonName = "fieldIsEmpty", oneofName = "error", schemaIndex = 15, tag = 16)
    private final FieldIsEmpty field_is_empty;

    @WireField(adapter = "com.adguard.flm.protobuf.FilterContentIsLikelyNotAFilter#ADAPTER", jsonName = "filterContentIsLikelyNotAFilter", oneofName = "error", schemaIndex = 13, tag = 14)
    private final FilterContentIsLikelyNotAFilter filter_content_is_likely_not_a_filter;

    @WireField(adapter = "com.adguard.flm.protobuf.FilterIntegrityCheckFailed#ADAPTER", jsonName = "filterIntegrityCheckFailed", oneofName = "error", schemaIndex = 19, tag = 20)
    private final FilterIntegrityCheckFailed filter_integrity_check_failed;

    @WireField(adapter = "com.adguard.flm.protobuf.FilterParserError#ADAPTER", jsonName = "filterParserError", oneofName = "error", schemaIndex = 14, tag = 15)
    private final FilterParserError filter_parser_error;

    @WireField(adapter = "com.adguard.flm.protobuf.HttpClientBodyRecoveryFailed#ADAPTER", jsonName = "httpClientBodyRecoveryFailed", oneofName = "error", schemaIndex = 12, tag = 13)
    private final HttpClientBodyRecoveryFailed http_client_body_recovery_failed;

    @WireField(adapter = "com.adguard.flm.protobuf.HttpClientNetworkError#ADAPTER", jsonName = "httpClientNetworkError", oneofName = "error", schemaIndex = 10, tag = 11)
    private final HttpClientNetworkError http_client_network_error;

    @WireField(adapter = "com.adguard.flm.protobuf.HttpStrict200Response#ADAPTER", jsonName = "httpStrict200Response", oneofName = "error", schemaIndex = 11, tag = 12)
    private final HttpStrict200Response http_strict_200_response;

    @WireField(adapter = "com.adguard.flm.protobuf.InvalidConfiguration#ADAPTER", jsonName = "invalidConfiguration", oneofName = "error", schemaIndex = 17, tag = 18)
    private final InvalidConfiguration invalid_configuration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final String message;

    @WireField(adapter = "com.adguard.flm.protobuf.Mutex#ADAPTER", oneofName = "error", schemaIndex = 16, tag = 17)
    private final Mutex mutex;

    @WireField(adapter = "com.adguard.flm.protobuf.NotADatabase#ADAPTER", jsonName = "notADatabase", oneofName = "error", schemaIndex = 2, tag = 3)
    private final NotADatabase not_a_database;

    @WireField(adapter = "com.adguard.flm.protobuf.Other#ADAPTER", oneofName = "error", schemaIndex = 18, tag = 19)
    private final Other other;

    @WireField(adapter = "com.adguard.flm.protobuf.PathAlreadyExists#ADAPTER", jsonName = "pathAlreadyExists", oneofName = "error", schemaIndex = 8, tag = 9)
    private final PathAlreadyExists path_already_exists;

    @WireField(adapter = "com.adguard.flm.protobuf.PathHasDeniedPermission#ADAPTER", jsonName = "pathHasDeniedPermission", oneofName = "error", schemaIndex = 7, tag = 8)
    private final PathHasDeniedPermission path_has_denied_permission;

    @WireField(adapter = "com.adguard.flm.protobuf.PathNotFound#ADAPTER", jsonName = "pathNotFound", oneofName = "error", schemaIndex = 6, tag = 7)
    private final PathNotFound path_not_found;

    @WireField(adapter = "com.adguard.flm.protobuf.TimedOut#ADAPTER", jsonName = "timedOut", oneofName = "error", schemaIndex = 9, tag = 10)
    private final TimedOut timed_out;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(AGOuterError.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<AGOuterError>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.AGOuterError$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public AGOuterError decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                String strDecode = "";
                CannotOpenDatabase cannotOpenDatabaseDecode = null;
                NotADatabase notADatabaseDecode = null;
                DatabaseBusy databaseBusyDecode = null;
                DiskFull diskFullDecode = null;
                EntityNotFound entityNotFoundDecode = null;
                PathNotFound pathNotFoundDecode = null;
                PathHasDeniedPermission pathHasDeniedPermissionDecode = null;
                PathAlreadyExists pathAlreadyExistsDecode = null;
                TimedOut timedOutDecode = null;
                HttpClientNetworkError httpClientNetworkErrorDecode = null;
                HttpStrict200Response httpStrict200ResponseDecode = null;
                FilterContentIsLikelyNotAFilter filterContentIsLikelyNotAFilterDecode = null;
                FilterParserError filterParserErrorDecode = null;
                FieldIsEmpty fieldIsEmptyDecode = null;
                Mutex mutexDecode = null;
                InvalidConfiguration invalidConfigurationDecode = null;
                Other otherDecode = null;
                FilterIntegrityCheckFailed filterIntegrityCheckFailedDecode = null;
                HttpClientBodyRecoveryFailed httpClientBodyRecoveryFailedDecode = null;
                while (true) {
                    int iM26270j = reader.m26270j();
                    HttpStrict200Response httpStrict200Response = httpStrict200ResponseDecode;
                    if (iM26270j == -1) {
                        return new AGOuterError(strDecode, cannotOpenDatabaseDecode, notADatabaseDecode, databaseBusyDecode, diskFullDecode, entityNotFoundDecode, pathNotFoundDecode, pathHasDeniedPermissionDecode, pathAlreadyExistsDecode, timedOutDecode, httpClientNetworkErrorDecode, httpStrict200Response, httpClientBodyRecoveryFailedDecode, filterContentIsLikelyNotAFilterDecode, filterParserErrorDecode, fieldIsEmptyDecode, mutexDecode, invalidConfigurationDecode, otherDecode, filterIntegrityCheckFailedDecode, reader.m26266f(jM26265e));
                    }
                    switch (iM26270j) {
                        case 1:
                            strDecode = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 2:
                            cannotOpenDatabaseDecode = CannotOpenDatabase.ADAPTER.decode(reader);
                            break;
                        case 3:
                            notADatabaseDecode = NotADatabase.ADAPTER.decode(reader);
                            break;
                        case 4:
                            databaseBusyDecode = DatabaseBusy.ADAPTER.decode(reader);
                            break;
                        case 5:
                            diskFullDecode = DiskFull.ADAPTER.decode(reader);
                            break;
                        case 6:
                            entityNotFoundDecode = EntityNotFound.ADAPTER.decode(reader);
                            break;
                        case 7:
                            pathNotFoundDecode = PathNotFound.ADAPTER.decode(reader);
                            break;
                        case 8:
                            pathHasDeniedPermissionDecode = PathHasDeniedPermission.ADAPTER.decode(reader);
                            break;
                        case 9:
                            pathAlreadyExistsDecode = PathAlreadyExists.ADAPTER.decode(reader);
                            break;
                        case 10:
                            timedOutDecode = TimedOut.ADAPTER.decode(reader);
                            break;
                        case 11:
                            httpClientNetworkErrorDecode = HttpClientNetworkError.ADAPTER.decode(reader);
                            break;
                        case 12:
                            httpStrict200ResponseDecode = HttpStrict200Response.ADAPTER.decode(reader);
                            continue;
                        case 13:
                            httpClientBodyRecoveryFailedDecode = HttpClientBodyRecoveryFailed.ADAPTER.decode(reader);
                            break;
                        case 14:
                            filterContentIsLikelyNotAFilterDecode = FilterContentIsLikelyNotAFilter.ADAPTER.decode(reader);
                            break;
                        case 15:
                            filterParserErrorDecode = FilterParserError.ADAPTER.decode(reader);
                            break;
                        case 16:
                            fieldIsEmptyDecode = FieldIsEmpty.ADAPTER.decode(reader);
                            break;
                        case 17:
                            mutexDecode = Mutex.ADAPTER.decode(reader);
                            break;
                        case 18:
                            invalidConfigurationDecode = InvalidConfiguration.ADAPTER.decode(reader);
                            break;
                        case 19:
                            otherDecode = Other.ADAPTER.decode(reader);
                            break;
                        case 20:
                            filterIntegrityCheckFailedDecode = FilterIntegrityCheckFailed.ADAPTER.decode(reader);
                            break;
                        default:
                            reader.m26276p(iM26270j);
                            break;
                    }
                    httpStrict200ResponseDecode = httpStrict200Response;
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(AGOuterError value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (!Intrinsics3.m34262b(value.getMessage(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(1, value.getMessage());
                }
                return iM14179u + CannotOpenDatabase.ADAPTER.encodedSizeWithTag(2, value.getCannot_open_database()) + NotADatabase.ADAPTER.encodedSizeWithTag(3, value.getNot_a_database()) + DatabaseBusy.ADAPTER.encodedSizeWithTag(4, value.getDatabase_busy()) + DiskFull.ADAPTER.encodedSizeWithTag(5, value.getDisk_full()) + EntityNotFound.ADAPTER.encodedSizeWithTag(6, value.getEntity_not_found()) + PathNotFound.ADAPTER.encodedSizeWithTag(7, value.getPath_not_found()) + PathHasDeniedPermission.ADAPTER.encodedSizeWithTag(8, value.getPath_has_denied_permission()) + PathAlreadyExists.ADAPTER.encodedSizeWithTag(9, value.getPath_already_exists()) + TimedOut.ADAPTER.encodedSizeWithTag(10, value.getTimed_out()) + HttpClientNetworkError.ADAPTER.encodedSizeWithTag(11, value.getHttp_client_network_error()) + HttpStrict200Response.ADAPTER.encodedSizeWithTag(12, value.getHttp_strict_200_response()) + HttpClientBodyRecoveryFailed.ADAPTER.encodedSizeWithTag(13, value.getHttp_client_body_recovery_failed()) + FilterContentIsLikelyNotAFilter.ADAPTER.encodedSizeWithTag(14, value.getFilter_content_is_likely_not_a_filter()) + FilterParserError.ADAPTER.encodedSizeWithTag(15, value.getFilter_parser_error()) + FieldIsEmpty.ADAPTER.encodedSizeWithTag(16, value.getField_is_empty()) + Mutex.ADAPTER.encodedSizeWithTag(17, value.getMutex()) + InvalidConfiguration.ADAPTER.encodedSizeWithTag(18, value.getInvalid_configuration()) + Other.ADAPTER.encodedSizeWithTag(19, value.getOther()) + FilterIntegrityCheckFailed.ADAPTER.encodedSizeWithTag(20, value.getFilter_integrity_check_failed());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public AGOuterError redact(AGOuterError value) {
                Intrinsics3.m34267g(value, "value");
                CannotOpenDatabase cannot_open_database = value.getCannot_open_database();
                CannotOpenDatabase cannotOpenDatabaseRedact = cannot_open_database != null ? CannotOpenDatabase.ADAPTER.redact(cannot_open_database) : null;
                NotADatabase not_a_database = value.getNot_a_database();
                NotADatabase notADatabaseRedact = not_a_database != null ? NotADatabase.ADAPTER.redact(not_a_database) : null;
                DatabaseBusy database_busy = value.getDatabase_busy();
                DatabaseBusy databaseBusyRedact = database_busy != null ? DatabaseBusy.ADAPTER.redact(database_busy) : null;
                DiskFull disk_full = value.getDisk_full();
                DiskFull diskFullRedact = disk_full != null ? DiskFull.ADAPTER.redact(disk_full) : null;
                EntityNotFound entity_not_found = value.getEntity_not_found();
                EntityNotFound entityNotFoundRedact = entity_not_found != null ? EntityNotFound.ADAPTER.redact(entity_not_found) : null;
                PathNotFound path_not_found = value.getPath_not_found();
                PathNotFound pathNotFoundRedact = path_not_found != null ? PathNotFound.ADAPTER.redact(path_not_found) : null;
                PathHasDeniedPermission path_has_denied_permission = value.getPath_has_denied_permission();
                PathHasDeniedPermission pathHasDeniedPermissionRedact = path_has_denied_permission != null ? PathHasDeniedPermission.ADAPTER.redact(path_has_denied_permission) : null;
                PathAlreadyExists path_already_exists = value.getPath_already_exists();
                PathAlreadyExists pathAlreadyExistsRedact = path_already_exists != null ? PathAlreadyExists.ADAPTER.redact(path_already_exists) : null;
                TimedOut timed_out = value.getTimed_out();
                TimedOut timedOutRedact = timed_out != null ? TimedOut.ADAPTER.redact(timed_out) : null;
                HttpClientNetworkError http_client_network_error = value.getHttp_client_network_error();
                HttpClientNetworkError httpClientNetworkErrorRedact = http_client_network_error != null ? HttpClientNetworkError.ADAPTER.redact(http_client_network_error) : null;
                HttpStrict200Response http_strict_200_response = value.getHttp_strict_200_response();
                HttpStrict200Response httpStrict200ResponseRedact = http_strict_200_response != null ? HttpStrict200Response.ADAPTER.redact(http_strict_200_response) : null;
                HttpClientBodyRecoveryFailed http_client_body_recovery_failed = value.getHttp_client_body_recovery_failed();
                HttpClientBodyRecoveryFailed httpClientBodyRecoveryFailedRedact = http_client_body_recovery_failed != null ? HttpClientBodyRecoveryFailed.ADAPTER.redact(http_client_body_recovery_failed) : null;
                FilterContentIsLikelyNotAFilter filter_content_is_likely_not_a_filter = value.getFilter_content_is_likely_not_a_filter();
                FilterContentIsLikelyNotAFilter filterContentIsLikelyNotAFilterRedact = filter_content_is_likely_not_a_filter != null ? FilterContentIsLikelyNotAFilter.ADAPTER.redact(filter_content_is_likely_not_a_filter) : null;
                FilterParserError filter_parser_error = value.getFilter_parser_error();
                FilterParserError filterParserErrorRedact = filter_parser_error != null ? FilterParserError.ADAPTER.redact(filter_parser_error) : null;
                FieldIsEmpty field_is_empty = value.getField_is_empty();
                FieldIsEmpty fieldIsEmptyRedact = field_is_empty != null ? FieldIsEmpty.ADAPTER.redact(field_is_empty) : null;
                Mutex mutex = value.getMutex();
                Mutex mutexRedact = mutex != null ? Mutex.ADAPTER.redact(mutex) : null;
                InvalidConfiguration invalid_configuration = value.getInvalid_configuration();
                InvalidConfiguration invalidConfigurationRedact = invalid_configuration != null ? InvalidConfiguration.ADAPTER.redact(invalid_configuration) : null;
                Other other = value.getOther();
                Other otherRedact = other != null ? Other.ADAPTER.redact(other) : null;
                FilterIntegrityCheckFailed filter_integrity_check_failed = value.getFilter_integrity_check_failed();
                return value.copy((1 & 1) != 0 ? value.message : null, (1 & 2) != 0 ? value.cannot_open_database : cannotOpenDatabaseRedact, (1 & 4) != 0 ? value.not_a_database : notADatabaseRedact, (1 & 8) != 0 ? value.database_busy : databaseBusyRedact, (1 & 16) != 0 ? value.disk_full : diskFullRedact, (1 & 32) != 0 ? value.entity_not_found : entityNotFoundRedact, (1 & 64) != 0 ? value.path_not_found : pathNotFoundRedact, (1 & 128) != 0 ? value.path_has_denied_permission : pathHasDeniedPermissionRedact, (1 & 256) != 0 ? value.path_already_exists : pathAlreadyExistsRedact, (1 & 512) != 0 ? value.timed_out : timedOutRedact, (1 & 1024) != 0 ? value.http_client_network_error : httpClientNetworkErrorRedact, (1 & 2048) != 0 ? value.http_strict_200_response : httpStrict200ResponseRedact, (1 & 4096) != 0 ? value.http_client_body_recovery_failed : httpClientBodyRecoveryFailedRedact, (1 & 8192) != 0 ? value.filter_content_is_likely_not_a_filter : filterContentIsLikelyNotAFilterRedact, (1 & 16384) != 0 ? value.filter_parser_error : filterParserErrorRedact, (1 & 32768) != 0 ? value.field_is_empty : fieldIsEmptyRedact, (1 & 65536) != 0 ? value.mutex : mutexRedact, (1 & 131072) != 0 ? value.invalid_configuration : invalidConfigurationRedact, (1 & 262144) != 0 ? value.other : otherRedact, (1 & 524288) != 0 ? value.filter_integrity_check_failed : filter_integrity_check_failed != null ? FilterIntegrityCheckFailed.ADAPTER.redact(filter_integrity_check_failed) : null, (1 & 1048576) != 0 ? value.unknownFields() : ByteString.f12757l);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, AGOuterError value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (!Intrinsics3.m34262b(value.getMessage(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 1, value.getMessage());
                }
                CannotOpenDatabase.ADAPTER.encodeWithTag(writer, 2, value.getCannot_open_database());
                NotADatabase.ADAPTER.encodeWithTag(writer, 3, value.getNot_a_database());
                DatabaseBusy.ADAPTER.encodeWithTag(writer, 4, value.getDatabase_busy());
                DiskFull.ADAPTER.encodeWithTag(writer, 5, value.getDisk_full());
                EntityNotFound.ADAPTER.encodeWithTag(writer, 6, value.getEntity_not_found());
                PathNotFound.ADAPTER.encodeWithTag(writer, 7, value.getPath_not_found());
                PathHasDeniedPermission.ADAPTER.encodeWithTag(writer, 8, value.getPath_has_denied_permission());
                PathAlreadyExists.ADAPTER.encodeWithTag(writer, 9, value.getPath_already_exists());
                TimedOut.ADAPTER.encodeWithTag(writer, 10, value.getTimed_out());
                HttpClientNetworkError.ADAPTER.encodeWithTag(writer, 11, value.getHttp_client_network_error());
                HttpStrict200Response.ADAPTER.encodeWithTag(writer, 12, value.getHttp_strict_200_response());
                HttpClientBodyRecoveryFailed.ADAPTER.encodeWithTag(writer, 13, value.getHttp_client_body_recovery_failed());
                FilterContentIsLikelyNotAFilter.ADAPTER.encodeWithTag(writer, 14, value.getFilter_content_is_likely_not_a_filter());
                FilterParserError.ADAPTER.encodeWithTag(writer, 15, value.getFilter_parser_error());
                FieldIsEmpty.ADAPTER.encodeWithTag(writer, 16, value.getField_is_empty());
                Mutex.ADAPTER.encodeWithTag(writer, 17, value.getMutex());
                InvalidConfiguration.ADAPTER.encodeWithTag(writer, 18, value.getInvalid_configuration());
                Other.ADAPTER.encodeWithTag(writer, 19, value.getOther());
                FilterIntegrityCheckFailed.ADAPTER.encodeWithTag(writer, 20, value.getFilter_integrity_check_failed());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, AGOuterError value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                FilterIntegrityCheckFailed.ADAPTER.encodeWithTag(writer, 20, value.getFilter_integrity_check_failed());
                Other.ADAPTER.encodeWithTag(writer, 19, value.getOther());
                InvalidConfiguration.ADAPTER.encodeWithTag(writer, 18, value.getInvalid_configuration());
                Mutex.ADAPTER.encodeWithTag(writer, 17, value.getMutex());
                FieldIsEmpty.ADAPTER.encodeWithTag(writer, 16, value.getField_is_empty());
                FilterParserError.ADAPTER.encodeWithTag(writer, 15, value.getFilter_parser_error());
                FilterContentIsLikelyNotAFilter.ADAPTER.encodeWithTag(writer, 14, value.getFilter_content_is_likely_not_a_filter());
                HttpClientBodyRecoveryFailed.ADAPTER.encodeWithTag(writer, 13, value.getHttp_client_body_recovery_failed());
                HttpStrict200Response.ADAPTER.encodeWithTag(writer, 12, value.getHttp_strict_200_response());
                HttpClientNetworkError.ADAPTER.encodeWithTag(writer, 11, value.getHttp_client_network_error());
                TimedOut.ADAPTER.encodeWithTag(writer, 10, value.getTimed_out());
                PathAlreadyExists.ADAPTER.encodeWithTag(writer, 9, value.getPath_already_exists());
                PathHasDeniedPermission.ADAPTER.encodeWithTag(writer, 8, value.getPath_has_denied_permission());
                PathNotFound.ADAPTER.encodeWithTag(writer, 7, value.getPath_not_found());
                EntityNotFound.ADAPTER.encodeWithTag(writer, 6, value.getEntity_not_found());
                DiskFull.ADAPTER.encodeWithTag(writer, 5, value.getDisk_full());
                DatabaseBusy.ADAPTER.encodeWithTag(writer, 4, value.getDatabase_busy());
                NotADatabase.ADAPTER.encodeWithTag(writer, 3, value.getNot_a_database());
                CannotOpenDatabase.ADAPTER.encodeWithTag(writer, 2, value.getCannot_open_database());
                if (Intrinsics3.m34262b(value.getMessage(), "")) {
                    return;
                }
                AbstractC7871q.STRING.encodeWithTag(writer, 1, value.getMessage());
            }
        };
    }

    public AGOuterError() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    public final AGOuterError copy(String message, CannotOpenDatabase cannot_open_database, NotADatabase not_a_database, DatabaseBusy database_busy, DiskFull disk_full, EntityNotFound entity_not_found, PathNotFound path_not_found, PathHasDeniedPermission path_has_denied_permission, PathAlreadyExists path_already_exists, TimedOut timed_out, HttpClientNetworkError http_client_network_error, HttpStrict200Response http_strict_200_response, HttpClientBodyRecoveryFailed http_client_body_recovery_failed, FilterContentIsLikelyNotAFilter filter_content_is_likely_not_a_filter, FilterParserError filter_parser_error, FieldIsEmpty field_is_empty, Mutex mutex, InvalidConfiguration invalid_configuration, Other other, FilterIntegrityCheckFailed filter_integrity_check_failed, ByteString unknownFields) {
        Intrinsics3.m34267g(message, "message");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new AGOuterError(message, cannot_open_database, not_a_database, database_busy, disk_full, entity_not_found, path_not_found, path_has_denied_permission, path_already_exists, timed_out, http_client_network_error, http_strict_200_response, http_client_body_recovery_failed, filter_content_is_likely_not_a_filter, filter_parser_error, field_is_empty, mutex, invalid_configuration, other, filter_integrity_check_failed, unknownFields);
    }

    public boolean equals(Object other_) {
        if (other_ == this) {
            return true;
        }
        if (!(other_ instanceof AGOuterError)) {
            return false;
        }
        AGOuterError aGOuterError = (AGOuterError) other_;
        return Intrinsics3.m34262b(unknownFields(), aGOuterError.unknownFields()) && Intrinsics3.m34262b(this.message, aGOuterError.message) && Intrinsics3.m34262b(this.cannot_open_database, aGOuterError.cannot_open_database) && Intrinsics3.m34262b(this.not_a_database, aGOuterError.not_a_database) && Intrinsics3.m34262b(this.database_busy, aGOuterError.database_busy) && Intrinsics3.m34262b(this.disk_full, aGOuterError.disk_full) && Intrinsics3.m34262b(this.entity_not_found, aGOuterError.entity_not_found) && Intrinsics3.m34262b(this.path_not_found, aGOuterError.path_not_found) && Intrinsics3.m34262b(this.path_has_denied_permission, aGOuterError.path_has_denied_permission) && Intrinsics3.m34262b(this.path_already_exists, aGOuterError.path_already_exists) && Intrinsics3.m34262b(this.timed_out, aGOuterError.timed_out) && Intrinsics3.m34262b(this.http_client_network_error, aGOuterError.http_client_network_error) && Intrinsics3.m34262b(this.http_strict_200_response, aGOuterError.http_strict_200_response) && Intrinsics3.m34262b(this.http_client_body_recovery_failed, aGOuterError.http_client_body_recovery_failed) && Intrinsics3.m34262b(this.filter_content_is_likely_not_a_filter, aGOuterError.filter_content_is_likely_not_a_filter) && Intrinsics3.m34262b(this.filter_parser_error, aGOuterError.filter_parser_error) && Intrinsics3.m34262b(this.field_is_empty, aGOuterError.field_is_empty) && Intrinsics3.m34262b(this.mutex, aGOuterError.mutex) && Intrinsics3.m34262b(this.invalid_configuration, aGOuterError.invalid_configuration) && Intrinsics3.m34262b(this.other, aGOuterError.other) && Intrinsics3.m34262b(this.filter_integrity_check_failed, aGOuterError.filter_integrity_check_failed);
    }

    public final CannotOpenDatabase getCannot_open_database() {
        return this.cannot_open_database;
    }

    public final DatabaseBusy getDatabase_busy() {
        return this.database_busy;
    }

    public final DiskFull getDisk_full() {
        return this.disk_full;
    }

    public final EntityNotFound getEntity_not_found() {
        return this.entity_not_found;
    }

    public final FieldIsEmpty getField_is_empty() {
        return this.field_is_empty;
    }

    public final FilterContentIsLikelyNotAFilter getFilter_content_is_likely_not_a_filter() {
        return this.filter_content_is_likely_not_a_filter;
    }

    public final FilterIntegrityCheckFailed getFilter_integrity_check_failed() {
        return this.filter_integrity_check_failed;
    }

    public final FilterParserError getFilter_parser_error() {
        return this.filter_parser_error;
    }

    public final HttpClientBodyRecoveryFailed getHttp_client_body_recovery_failed() {
        return this.http_client_body_recovery_failed;
    }

    public final HttpClientNetworkError getHttp_client_network_error() {
        return this.http_client_network_error;
    }

    public final HttpStrict200Response getHttp_strict_200_response() {
        return this.http_strict_200_response;
    }

    public final InvalidConfiguration getInvalid_configuration() {
        return this.invalid_configuration;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Mutex getMutex() {
        return this.mutex;
    }

    public final NotADatabase getNot_a_database() {
        return this.not_a_database;
    }

    public final Other getOther() {
        return this.other;
    }

    public final PathAlreadyExists getPath_already_exists() {
        return this.path_already_exists;
    }

    public final PathHasDeniedPermission getPath_has_denied_permission() {
        return this.path_has_denied_permission;
    }

    public final PathNotFound getPath_not_found() {
        return this.path_not_found;
    }

    public final TimedOut getTimed_out() {
        return this.timed_out;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((unknownFields().hashCode() * 37) + this.message.hashCode()) * 37;
        CannotOpenDatabase cannotOpenDatabase = this.cannot_open_database;
        int iHashCode2 = (iHashCode + (cannotOpenDatabase != null ? cannotOpenDatabase.hashCode() : 0)) * 37;
        NotADatabase notADatabase = this.not_a_database;
        int iHashCode3 = (iHashCode2 + (notADatabase != null ? notADatabase.hashCode() : 0)) * 37;
        DatabaseBusy databaseBusy = this.database_busy;
        int iHashCode4 = (iHashCode3 + (databaseBusy != null ? databaseBusy.hashCode() : 0)) * 37;
        DiskFull diskFull = this.disk_full;
        int iHashCode5 = (iHashCode4 + (diskFull != null ? diskFull.hashCode() : 0)) * 37;
        EntityNotFound entityNotFound = this.entity_not_found;
        int iHashCode6 = (iHashCode5 + (entityNotFound != null ? entityNotFound.hashCode() : 0)) * 37;
        PathNotFound pathNotFound = this.path_not_found;
        int iHashCode7 = (iHashCode6 + (pathNotFound != null ? pathNotFound.hashCode() : 0)) * 37;
        PathHasDeniedPermission pathHasDeniedPermission = this.path_has_denied_permission;
        int iHashCode8 = (iHashCode7 + (pathHasDeniedPermission != null ? pathHasDeniedPermission.hashCode() : 0)) * 37;
        PathAlreadyExists pathAlreadyExists = this.path_already_exists;
        int iHashCode9 = (iHashCode8 + (pathAlreadyExists != null ? pathAlreadyExists.hashCode() : 0)) * 37;
        TimedOut timedOut = this.timed_out;
        int iHashCode10 = (iHashCode9 + (timedOut != null ? timedOut.hashCode() : 0)) * 37;
        HttpClientNetworkError httpClientNetworkError = this.http_client_network_error;
        int iHashCode11 = (iHashCode10 + (httpClientNetworkError != null ? httpClientNetworkError.hashCode() : 0)) * 37;
        HttpStrict200Response httpStrict200Response = this.http_strict_200_response;
        int iHashCode12 = (iHashCode11 + (httpStrict200Response != null ? httpStrict200Response.hashCode() : 0)) * 37;
        HttpClientBodyRecoveryFailed httpClientBodyRecoveryFailed = this.http_client_body_recovery_failed;
        int iHashCode13 = (iHashCode12 + (httpClientBodyRecoveryFailed != null ? httpClientBodyRecoveryFailed.hashCode() : 0)) * 37;
        FilterContentIsLikelyNotAFilter filterContentIsLikelyNotAFilter = this.filter_content_is_likely_not_a_filter;
        int iHashCode14 = (iHashCode13 + (filterContentIsLikelyNotAFilter != null ? filterContentIsLikelyNotAFilter.hashCode() : 0)) * 37;
        FilterParserError filterParserError = this.filter_parser_error;
        int iHashCode15 = (iHashCode14 + (filterParserError != null ? filterParserError.hashCode() : 0)) * 37;
        FieldIsEmpty fieldIsEmpty = this.field_is_empty;
        int iHashCode16 = (iHashCode15 + (fieldIsEmpty != null ? fieldIsEmpty.hashCode() : 0)) * 37;
        Mutex mutex = this.mutex;
        int iHashCode17 = (iHashCode16 + (mutex != null ? mutex.hashCode() : 0)) * 37;
        InvalidConfiguration invalidConfiguration = this.invalid_configuration;
        int iHashCode18 = (iHashCode17 + (invalidConfiguration != null ? invalidConfiguration.hashCode() : 0)) * 37;
        Other other = this.other;
        int iHashCode19 = (iHashCode18 + (other != null ? other.hashCode() : 0)) * 37;
        FilterIntegrityCheckFailed filterIntegrityCheckFailed = this.filter_integrity_check_failed;
        int iHashCode20 = iHashCode19 + (filterIntegrityCheckFailed != null ? filterIntegrityCheckFailed.hashCode() : 0);
        this.hashCode = iHashCode20;
        return iHashCode20;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40929newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("message=" + C0482d.m2954f(this.message));
        CannotOpenDatabase cannotOpenDatabase = this.cannot_open_database;
        if (cannotOpenDatabase != null) {
            arrayList.add("cannot_open_database=" + cannotOpenDatabase);
        }
        NotADatabase notADatabase = this.not_a_database;
        if (notADatabase != null) {
            arrayList.add("not_a_database=" + notADatabase);
        }
        DatabaseBusy databaseBusy = this.database_busy;
        if (databaseBusy != null) {
            arrayList.add("database_busy=" + databaseBusy);
        }
        DiskFull diskFull = this.disk_full;
        if (diskFull != null) {
            arrayList.add("disk_full=" + diskFull);
        }
        EntityNotFound entityNotFound = this.entity_not_found;
        if (entityNotFound != null) {
            arrayList.add("entity_not_found=" + entityNotFound);
        }
        PathNotFound pathNotFound = this.path_not_found;
        if (pathNotFound != null) {
            arrayList.add("path_not_found=" + pathNotFound);
        }
        PathHasDeniedPermission pathHasDeniedPermission = this.path_has_denied_permission;
        if (pathHasDeniedPermission != null) {
            arrayList.add("path_has_denied_permission=" + pathHasDeniedPermission);
        }
        PathAlreadyExists pathAlreadyExists = this.path_already_exists;
        if (pathAlreadyExists != null) {
            arrayList.add("path_already_exists=" + pathAlreadyExists);
        }
        TimedOut timedOut = this.timed_out;
        if (timedOut != null) {
            arrayList.add("timed_out=" + timedOut);
        }
        HttpClientNetworkError httpClientNetworkError = this.http_client_network_error;
        if (httpClientNetworkError != null) {
            arrayList.add("http_client_network_error=" + httpClientNetworkError);
        }
        HttpStrict200Response httpStrict200Response = this.http_strict_200_response;
        if (httpStrict200Response != null) {
            arrayList.add("http_strict_200_response=" + httpStrict200Response);
        }
        HttpClientBodyRecoveryFailed httpClientBodyRecoveryFailed = this.http_client_body_recovery_failed;
        if (httpClientBodyRecoveryFailed != null) {
            arrayList.add("http_client_body_recovery_failed=" + httpClientBodyRecoveryFailed);
        }
        FilterContentIsLikelyNotAFilter filterContentIsLikelyNotAFilter = this.filter_content_is_likely_not_a_filter;
        if (filterContentIsLikelyNotAFilter != null) {
            arrayList.add("filter_content_is_likely_not_a_filter=" + filterContentIsLikelyNotAFilter);
        }
        FilterParserError filterParserError = this.filter_parser_error;
        if (filterParserError != null) {
            arrayList.add("filter_parser_error=" + filterParserError);
        }
        FieldIsEmpty fieldIsEmpty = this.field_is_empty;
        if (fieldIsEmpty != null) {
            arrayList.add("field_is_empty=" + fieldIsEmpty);
        }
        Mutex mutex = this.mutex;
        if (mutex != null) {
            arrayList.add("mutex=" + mutex);
        }
        InvalidConfiguration invalidConfiguration = this.invalid_configuration;
        if (invalidConfiguration != null) {
            arrayList.add("invalid_configuration=" + invalidConfiguration);
        }
        Other other = this.other;
        if (other != null) {
            arrayList.add("other=" + other);
        }
        FilterIntegrityCheckFailed filterIntegrityCheckFailed = this.filter_integrity_check_failed;
        if (filterIntegrityCheckFailed != null) {
            arrayList.add("filter_integrity_check_failed=" + filterIntegrityCheckFailed);
        }
        return _Collections.m28223u0(arrayList, ", ", "AGOuterError{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ AGOuterError(String str, CannotOpenDatabase cannotOpenDatabase, NotADatabase notADatabase, DatabaseBusy databaseBusy, DiskFull diskFull, EntityNotFound entityNotFound, PathNotFound pathNotFound, PathHasDeniedPermission pathHasDeniedPermission, PathAlreadyExists pathAlreadyExists, TimedOut timedOut, HttpClientNetworkError httpClientNetworkError, HttpStrict200Response httpStrict200Response, HttpClientBodyRecoveryFailed httpClientBodyRecoveryFailed, FilterContentIsLikelyNotAFilter filterContentIsLikelyNotAFilter, FilterParserError filterParserError, FieldIsEmpty fieldIsEmpty, Mutex mutex, InvalidConfiguration invalidConfiguration, Other other, FilterIntegrityCheckFailed filterIntegrityCheckFailed, ByteString byteString, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : cannotOpenDatabase, (i10 & 4) != 0 ? null : notADatabase, (i10 & 8) != 0 ? null : databaseBusy, (i10 & 16) != 0 ? null : diskFull, (i10 & 32) != 0 ? null : entityNotFound, (i10 & 64) != 0 ? null : pathNotFound, (i10 & 128) != 0 ? null : pathHasDeniedPermission, (i10 & 256) != 0 ? null : pathAlreadyExists, (i10 & 512) != 0 ? null : timedOut, (i10 & 1024) != 0 ? null : httpClientNetworkError, (i10 & 2048) != 0 ? null : httpStrict200Response, (i10 & 4096) != 0 ? null : httpClientBodyRecoveryFailed, (i10 & 8192) != 0 ? null : filterContentIsLikelyNotAFilter, (i10 & 16384) != 0 ? null : filterParserError, (i10 & 32768) != 0 ? null : fieldIsEmpty, (i10 & 65536) != 0 ? null : mutex, (i10 & 131072) != 0 ? null : invalidConfiguration, (i10 & 262144) != 0 ? null : other, (i10 & 524288) != 0 ? null : filterIntegrityCheckFailed, (i10 & 1048576) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40929newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AGOuterError(String message, CannotOpenDatabase cannotOpenDatabase, NotADatabase notADatabase, DatabaseBusy databaseBusy, DiskFull diskFull, EntityNotFound entityNotFound, PathNotFound pathNotFound, PathHasDeniedPermission pathHasDeniedPermission, PathAlreadyExists pathAlreadyExists, TimedOut timedOut, HttpClientNetworkError httpClientNetworkError, HttpStrict200Response httpStrict200Response, HttpClientBodyRecoveryFailed httpClientBodyRecoveryFailed, FilterContentIsLikelyNotAFilter filterContentIsLikelyNotAFilter, FilterParserError filterParserError, FieldIsEmpty fieldIsEmpty, Mutex mutex, InvalidConfiguration invalidConfiguration, Other other, FilterIntegrityCheckFailed filterIntegrityCheckFailed, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(message, "message");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.message = message;
        this.cannot_open_database = cannotOpenDatabase;
        this.not_a_database = notADatabase;
        this.database_busy = databaseBusy;
        this.disk_full = diskFull;
        this.entity_not_found = entityNotFound;
        this.path_not_found = pathNotFound;
        this.path_has_denied_permission = pathHasDeniedPermission;
        this.path_already_exists = pathAlreadyExists;
        this.timed_out = timedOut;
        this.http_client_network_error = httpClientNetworkError;
        this.http_strict_200_response = httpStrict200Response;
        this.http_client_body_recovery_failed = httpClientBodyRecoveryFailed;
        this.filter_content_is_likely_not_a_filter = filterContentIsLikelyNotAFilter;
        this.filter_parser_error = filterParserError;
        this.field_is_empty = fieldIsEmpty;
        this.mutex = mutex;
        this.invalid_configuration = invalidConfiguration;
        this.other = other;
        this.filter_integrity_check_failed = filterIntegrityCheckFailed;
        if (C0482d.m2951c(cannotOpenDatabase, notADatabase, databaseBusy, diskFull, entityNotFound, pathNotFound, pathHasDeniedPermission, pathAlreadyExists, timedOut, httpClientNetworkError, httpStrict200Response, httpClientBodyRecoveryFailed, filterContentIsLikelyNotAFilter, filterParserError, fieldIsEmpty, mutex, invalidConfiguration, other, filterIntegrityCheckFailed) > 1) {
            throw new IllegalArgumentException("At most one of cannot_open_database, not_a_database, database_busy, disk_full, entity_not_found, path_not_found, path_has_denied_permission, path_already_exists, timed_out, http_client_network_error, http_strict_200_response, http_client_body_recovery_failed, filter_content_is_likely_not_a_filter, filter_parser_error, field_is_empty, mutex, invalid_configuration, other, filter_integrity_check_failed may be non-null".toString());
        }
    }
}
