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

/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b)\u0018\u0000 I2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001IBÍ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010(JÓ\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u000f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b/\u0010(R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b0\u0010(R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b4\u00105R\u001a\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b6\u0010(R\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b7\u0010(R\u001a\u0010\u000e\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b8\u0010&R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010.\u001a\u0004\b?\u0010(R\u001a\u0010\u0014\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b@\u0010(R\u001a\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\bA\u0010(R\u001a\u0010\u0016\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00109\u001a\u0004\bB\u0010;R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010.\u001a\u0004\bC\u0010(R\u001a\u0010\u0018\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00101\u001a\u0004\bD\u0010&R\u001a\u0010\u0019\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00101\u001a\u0004\bE\u0010&R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010F\u001a\u0004\bG\u0010H¨\u0006J"}, m34209d2 = {"Lcom/adguard/flm/protobuf/Configuration;", "Lcom/squareup/wire/m;", "", "Lcom/adguard/flm/protobuf/FilterListType;", "filter_list_type", "", "working_directory", "locale", "", "default_filter_list_expires_period_sec", "Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;", "filters_compilation_policy", "metadata_url", "metadata_locales_url", "request_timeout_ms", "", "auto_lift_up_database", "Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "request_proxy_mode", "request_custom_proxy_addr", "app_name", "version", "should_ignore_expires_for_local_urls", "integrity_key", "filter_update_concurrency", "filter_update_dispatch_delay_ms", "always_compare_filters_hashes_on_update", "LZ8/e;", "unknownFields", "<init>", "(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;)Lcom/adguard/flm/protobuf/Configuration;", "Lcom/adguard/flm/protobuf/FilterListType;", "getFilter_list_type", "()Lcom/adguard/flm/protobuf/FilterListType;", "Ljava/lang/String;", "getWorking_directory", "getLocale", "I", "getDefault_filter_list_expires_period_sec", "Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;", "getFilters_compilation_policy", "()Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;", "getMetadata_url", "getMetadata_locales_url", "getRequest_timeout_ms", "Z", "getAuto_lift_up_database", "()Z", "Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "getRequest_proxy_mode", "()Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "getRequest_custom_proxy_addr", "getApp_name", "getVersion", "getShould_ignore_expires_for_local_urls", "getIntegrity_key", "getFilter_update_concurrency", "getFilter_update_dispatch_delay_ms", "Ljava/lang/Boolean;", "getAlways_compare_filters_hashes_on_update", "()Ljava/lang/Boolean;", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Configuration extends Message2 {
    public static final AbstractC7871q<Configuration> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "alwaysCompareFiltersHashesOnUpdate", schemaIndex = 17, tag = 18)
    private final Boolean always_compare_filters_hashes_on_update;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "appName", label = WireField.a.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final String app_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "autoLiftUpDatabase", label = WireField.a.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean auto_lift_up_database;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "defaultFilterListExpiresPeriodSec", label = WireField.a.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int default_filter_list_expires_period_sec;

    @WireField(adapter = "com.adguard.flm.protobuf.FilterListType#ADAPTER", jsonName = "filterListType", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final FilterListType filter_list_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterUpdateConcurrency", label = WireField.a.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final int filter_update_concurrency;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterUpdateDispatchDelayMs", label = WireField.a.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final int filter_update_dispatch_delay_ms;

    @WireField(adapter = "com.adguard.flm.protobuf.FiltersCompilationPolicy#ADAPTER", jsonName = "filtersCompilationPolicy", schemaIndex = 4, tag = 5)
    private final FiltersCompilationPolicy filters_compilation_policy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "integrityKey", schemaIndex = 14, tag = 15)
    private final String integrity_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final String locale;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "metadataLocalesUrl", label = WireField.a.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final String metadata_locales_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "metadataUrl", label = WireField.a.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final String metadata_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "requestCustomProxyAddr", label = WireField.a.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final String request_custom_proxy_addr;

    @WireField(adapter = "com.adguard.flm.protobuf.RawRequestProxyMode#ADAPTER", jsonName = "requestProxyMode", label = WireField.a.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final RawRequestProxyMode request_proxy_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "requestTimeoutMs", label = WireField.a.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int request_timeout_ms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "shouldIgnoreExpiresForLocalUrls", label = WireField.a.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean should_ignore_expires_for_local_urls;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final String version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "workingDirectory", schemaIndex = 1, tag = 2)
    private final String working_directory;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(Configuration.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<Configuration>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.Configuration$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public Configuration decode(ProtoReader reader) {
                String str;
                String str2;
                String str3;
                Intrinsics3.m34267g(reader, "reader");
                FilterListType filterListType = FilterListType.STANDARD;
                RawRequestProxyMode rawRequestProxyMode = RawRequestProxyMode.USE_SYSTEM_PROXY;
                long jM26265e = reader.m26265e();
                String strDecode = null;
                Boolean boolDecode = null;
                String strDecode2 = "";
                String strDecode3 = strDecode2;
                String strDecode4 = strDecode3;
                String strDecode5 = strDecode4;
                String strDecode6 = strDecode5;
                String strDecode7 = strDecode6;
                int iIntValue = 0;
                int iIntValue2 = 0;
                boolean zBooleanValue = false;
                boolean zBooleanValue2 = false;
                int iIntValue3 = 0;
                int iIntValue4 = 0;
                RawRequestProxyMode rawRequestProxyModeDecode = rawRequestProxyMode;
                String strDecode8 = null;
                FiltersCompilationPolicy filtersCompilationPolicyDecode = null;
                FilterListType filterListTypeDecode = filterListType;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new Configuration(filterListTypeDecode, strDecode8, strDecode2, iIntValue, filtersCompilationPolicyDecode, strDecode3, strDecode4, iIntValue2, zBooleanValue, rawRequestProxyModeDecode, strDecode5, strDecode6, strDecode7, zBooleanValue2, strDecode, iIntValue3, iIntValue4, boolDecode, reader.m26266f(jM26265e));
                    }
                    switch (iM26270j) {
                        case 1:
                            str = strDecode;
                            str2 = strDecode6;
                            str3 = strDecode7;
                            try {
                                filterListTypeDecode = FilterListType.ADAPTER.decode(reader);
                            } catch (AbstractC7871q.b e10) {
                                reader.m26261a(iM26270j, FieldEncoding.VARINT, Long.valueOf(e10.value));
                            }
                            break;
                        case 2:
                            strDecode8 = AbstractC7871q.STRING.decode(reader);
                            continue;
                        case 3:
                            strDecode2 = AbstractC7871q.STRING.decode(reader);
                            continue;
                        case 4:
                            iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                            continue;
                        case 5:
                            filtersCompilationPolicyDecode = FiltersCompilationPolicy.ADAPTER.decode(reader);
                            continue;
                        case 6:
                            strDecode3 = AbstractC7871q.STRING.decode(reader);
                            continue;
                        case 7:
                            strDecode4 = AbstractC7871q.STRING.decode(reader);
                            continue;
                        case 8:
                            iIntValue2 = AbstractC7871q.INT32.decode(reader).intValue();
                            continue;
                        case 9:
                            zBooleanValue = AbstractC7871q.BOOL.decode(reader).booleanValue();
                            continue;
                        case 10:
                            try {
                                rawRequestProxyModeDecode = RawRequestProxyMode.ADAPTER.decode(reader);
                                continue;
                            } catch (AbstractC7871q.b e11) {
                                str = strDecode;
                                str2 = strDecode6;
                                str3 = strDecode7;
                                reader.m26261a(iM26270j, FieldEncoding.VARINT, Long.valueOf(e11.value));
                                strDecode6 = str2;
                                strDecode7 = str3;
                                strDecode = str;
                            }
                            break;
                        case 11:
                            strDecode5 = AbstractC7871q.STRING.decode(reader);
                            continue;
                        case 12:
                            strDecode6 = AbstractC7871q.STRING.decode(reader);
                            continue;
                        case 13:
                            strDecode7 = AbstractC7871q.STRING.decode(reader);
                            continue;
                        case 14:
                            zBooleanValue2 = AbstractC7871q.BOOL.decode(reader).booleanValue();
                            continue;
                        case 15:
                            strDecode = AbstractC7871q.STRING.decode(reader);
                            continue;
                        case 16:
                            iIntValue3 = AbstractC7871q.INT32.decode(reader).intValue();
                            continue;
                        case 17:
                            iIntValue4 = AbstractC7871q.INT32.decode(reader).intValue();
                            continue;
                        case 18:
                            boolDecode = AbstractC7871q.BOOL.decode(reader);
                            continue;
                        default:
                            reader.m26276p(iM26270j);
                            str = strDecode;
                            str2 = strDecode6;
                            str3 = strDecode7;
                            break;
                    }
                    strDecode6 = str2;
                    strDecode7 = str3;
                    strDecode = str;
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(Configuration value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getFilter_list_type() != FilterListType.STANDARD) {
                    iM14179u += FilterListType.ADAPTER.encodedSizeWithTag(1, value.getFilter_list_type());
                }
                AbstractC7871q<String> abstractC7871q = AbstractC7871q.STRING;
                int iEncodedSizeWithTag = iM14179u + abstractC7871q.encodedSizeWithTag(2, value.getWorking_directory());
                if (!Intrinsics3.m34262b(value.getLocale(), "")) {
                    iEncodedSizeWithTag += abstractC7871q.encodedSizeWithTag(3, value.getLocale());
                }
                if (value.getDefault_filter_list_expires_period_sec() != 0) {
                    iEncodedSizeWithTag += AbstractC7871q.INT32.encodedSizeWithTag(4, Integer.valueOf(value.getDefault_filter_list_expires_period_sec()));
                }
                int iEncodedSizeWithTag2 = iEncodedSizeWithTag + FiltersCompilationPolicy.ADAPTER.encodedSizeWithTag(5, value.getFilters_compilation_policy());
                if (!Intrinsics3.m34262b(value.getMetadata_url(), "")) {
                    iEncodedSizeWithTag2 += abstractC7871q.encodedSizeWithTag(6, value.getMetadata_url());
                }
                if (!Intrinsics3.m34262b(value.getMetadata_locales_url(), "")) {
                    iEncodedSizeWithTag2 += abstractC7871q.encodedSizeWithTag(7, value.getMetadata_locales_url());
                }
                if (value.getRequest_timeout_ms() != 0) {
                    iEncodedSizeWithTag2 += AbstractC7871q.INT32.encodedSizeWithTag(8, Integer.valueOf(value.getRequest_timeout_ms()));
                }
                if (value.getAuto_lift_up_database()) {
                    iEncodedSizeWithTag2 += AbstractC7871q.BOOL.encodedSizeWithTag(9, Boolean.valueOf(value.getAuto_lift_up_database()));
                }
                if (value.getRequest_proxy_mode() != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                    iEncodedSizeWithTag2 += RawRequestProxyMode.ADAPTER.encodedSizeWithTag(10, value.getRequest_proxy_mode());
                }
                if (!Intrinsics3.m34262b(value.getRequest_custom_proxy_addr(), "")) {
                    iEncodedSizeWithTag2 += abstractC7871q.encodedSizeWithTag(11, value.getRequest_custom_proxy_addr());
                }
                if (!Intrinsics3.m34262b(value.getApp_name(), "")) {
                    iEncodedSizeWithTag2 += abstractC7871q.encodedSizeWithTag(12, value.getApp_name());
                }
                if (!Intrinsics3.m34262b(value.getVersion(), "")) {
                    iEncodedSizeWithTag2 += abstractC7871q.encodedSizeWithTag(13, value.getVersion());
                }
                if (value.getShould_ignore_expires_for_local_urls()) {
                    iEncodedSizeWithTag2 += AbstractC7871q.BOOL.encodedSizeWithTag(14, Boolean.valueOf(value.getShould_ignore_expires_for_local_urls()));
                }
                int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + abstractC7871q.encodedSizeWithTag(15, value.getIntegrity_key());
                if (value.getFilter_update_concurrency() != 0) {
                    iEncodedSizeWithTag3 += AbstractC7871q.INT32.encodedSizeWithTag(16, Integer.valueOf(value.getFilter_update_concurrency()));
                }
                if (value.getFilter_update_dispatch_delay_ms() != 0) {
                    iEncodedSizeWithTag3 += AbstractC7871q.INT32.encodedSizeWithTag(17, Integer.valueOf(value.getFilter_update_dispatch_delay_ms()));
                }
                return iEncodedSizeWithTag3 + AbstractC7871q.BOOL.encodedSizeWithTag(18, value.getAlways_compare_filters_hashes_on_update());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public Configuration redact(Configuration value) {
                Intrinsics3.m34267g(value, "value");
                FiltersCompilationPolicy filters_compilation_policy = value.getFilters_compilation_policy();
                return value.copy((262127 & 1) != 0 ? value.filter_list_type : null, (262127 & 2) != 0 ? value.working_directory : null, (262127 & 4) != 0 ? value.locale : null, (262127 & 8) != 0 ? value.default_filter_list_expires_period_sec : 0, (262127 & 16) != 0 ? value.filters_compilation_policy : filters_compilation_policy != null ? FiltersCompilationPolicy.ADAPTER.redact(filters_compilation_policy) : null, (262127 & 32) != 0 ? value.metadata_url : null, (262127 & 64) != 0 ? value.metadata_locales_url : null, (262127 & 128) != 0 ? value.request_timeout_ms : 0, (262127 & 256) != 0 ? value.auto_lift_up_database : false, (262127 & 512) != 0 ? value.request_proxy_mode : null, (262127 & 1024) != 0 ? value.request_custom_proxy_addr : null, (262127 & 2048) != 0 ? value.app_name : null, (262127 & 4096) != 0 ? value.version : null, (262127 & 8192) != 0 ? value.should_ignore_expires_for_local_urls : false, (262127 & 16384) != 0 ? value.integrity_key : null, (262127 & 32768) != 0 ? value.filter_update_concurrency : 0, (262127 & 65536) != 0 ? value.filter_update_dispatch_delay_ms : 0, (262127 & 131072) != 0 ? value.always_compare_filters_hashes_on_update : null, (262127 & 262144) != 0 ? value.unknownFields() : ByteString.f12757l);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, Configuration value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getFilter_list_type() != FilterListType.STANDARD) {
                    FilterListType.ADAPTER.encodeWithTag(writer, 1, value.getFilter_list_type());
                }
                AbstractC7871q<String> abstractC7871q = AbstractC7871q.STRING;
                abstractC7871q.encodeWithTag(writer, 2, value.getWorking_directory());
                if (!Intrinsics3.m34262b(value.getLocale(), "")) {
                    abstractC7871q.encodeWithTag(writer, 3, value.getLocale());
                }
                if (value.getDefault_filter_list_expires_period_sec() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 4, Integer.valueOf(value.getDefault_filter_list_expires_period_sec()));
                }
                FiltersCompilationPolicy.ADAPTER.encodeWithTag(writer, 5, value.getFilters_compilation_policy());
                if (!Intrinsics3.m34262b(value.getMetadata_url(), "")) {
                    abstractC7871q.encodeWithTag(writer, 6, value.getMetadata_url());
                }
                if (!Intrinsics3.m34262b(value.getMetadata_locales_url(), "")) {
                    abstractC7871q.encodeWithTag(writer, 7, value.getMetadata_locales_url());
                }
                if (value.getRequest_timeout_ms() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 8, Integer.valueOf(value.getRequest_timeout_ms()));
                }
                if (value.getAuto_lift_up_database()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 9, Boolean.valueOf(value.getAuto_lift_up_database()));
                }
                if (value.getRequest_proxy_mode() != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                    RawRequestProxyMode.ADAPTER.encodeWithTag(writer, 10, value.getRequest_proxy_mode());
                }
                if (!Intrinsics3.m34262b(value.getRequest_custom_proxy_addr(), "")) {
                    abstractC7871q.encodeWithTag(writer, 11, value.getRequest_custom_proxy_addr());
                }
                if (!Intrinsics3.m34262b(value.getApp_name(), "")) {
                    abstractC7871q.encodeWithTag(writer, 12, value.getApp_name());
                }
                if (!Intrinsics3.m34262b(value.getVersion(), "")) {
                    abstractC7871q.encodeWithTag(writer, 13, value.getVersion());
                }
                if (value.getShould_ignore_expires_for_local_urls()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 14, Boolean.valueOf(value.getShould_ignore_expires_for_local_urls()));
                }
                abstractC7871q.encodeWithTag(writer, 15, value.getIntegrity_key());
                if (value.getFilter_update_concurrency() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 16, Integer.valueOf(value.getFilter_update_concurrency()));
                }
                if (value.getFilter_update_dispatch_delay_ms() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 17, Integer.valueOf(value.getFilter_update_dispatch_delay_ms()));
                }
                AbstractC7871q.BOOL.encodeWithTag(writer, 18, value.getAlways_compare_filters_hashes_on_update());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, Configuration value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                AbstractC7871q<Boolean> abstractC7871q = AbstractC7871q.BOOL;
                abstractC7871q.encodeWithTag(writer, 18, value.getAlways_compare_filters_hashes_on_update());
                if (value.getFilter_update_dispatch_delay_ms() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 17, Integer.valueOf(value.getFilter_update_dispatch_delay_ms()));
                }
                if (value.getFilter_update_concurrency() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 16, Integer.valueOf(value.getFilter_update_concurrency()));
                }
                AbstractC7871q<String> abstractC7871q2 = AbstractC7871q.STRING;
                abstractC7871q2.encodeWithTag(writer, 15, value.getIntegrity_key());
                if (value.getShould_ignore_expires_for_local_urls()) {
                    abstractC7871q.encodeWithTag(writer, 14, Boolean.valueOf(value.getShould_ignore_expires_for_local_urls()));
                }
                if (!Intrinsics3.m34262b(value.getVersion(), "")) {
                    abstractC7871q2.encodeWithTag(writer, 13, value.getVersion());
                }
                if (!Intrinsics3.m34262b(value.getApp_name(), "")) {
                    abstractC7871q2.encodeWithTag(writer, 12, value.getApp_name());
                }
                if (!Intrinsics3.m34262b(value.getRequest_custom_proxy_addr(), "")) {
                    abstractC7871q2.encodeWithTag(writer, 11, value.getRequest_custom_proxy_addr());
                }
                if (value.getRequest_proxy_mode() != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                    RawRequestProxyMode.ADAPTER.encodeWithTag(writer, 10, value.getRequest_proxy_mode());
                }
                if (value.getAuto_lift_up_database()) {
                    abstractC7871q.encodeWithTag(writer, 9, Boolean.valueOf(value.getAuto_lift_up_database()));
                }
                if (value.getRequest_timeout_ms() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 8, Integer.valueOf(value.getRequest_timeout_ms()));
                }
                if (!Intrinsics3.m34262b(value.getMetadata_locales_url(), "")) {
                    abstractC7871q2.encodeWithTag(writer, 7, value.getMetadata_locales_url());
                }
                if (!Intrinsics3.m34262b(value.getMetadata_url(), "")) {
                    abstractC7871q2.encodeWithTag(writer, 6, value.getMetadata_url());
                }
                FiltersCompilationPolicy.ADAPTER.encodeWithTag(writer, 5, value.getFilters_compilation_policy());
                if (value.getDefault_filter_list_expires_period_sec() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 4, Integer.valueOf(value.getDefault_filter_list_expires_period_sec()));
                }
                if (!Intrinsics3.m34262b(value.getLocale(), "")) {
                    abstractC7871q2.encodeWithTag(writer, 3, value.getLocale());
                }
                abstractC7871q2.encodeWithTag(writer, 2, value.getWorking_directory());
                if (value.getFilter_list_type() != FilterListType.STANDARD) {
                    FilterListType.ADAPTER.encodeWithTag(writer, 1, value.getFilter_list_type());
                }
            }
        };
    }

    public Configuration() {
        this(null, null, null, 0, null, null, null, 0, false, null, null, null, null, false, null, 0, 0, null, null, 524287, null);
    }

    public final Configuration copy(FilterListType filter_list_type, String working_directory, String locale, int default_filter_list_expires_period_sec, FiltersCompilationPolicy filters_compilation_policy, String metadata_url, String metadata_locales_url, int request_timeout_ms, boolean auto_lift_up_database, RawRequestProxyMode request_proxy_mode, String request_custom_proxy_addr, String app_name, String version, boolean should_ignore_expires_for_local_urls, String integrity_key, int filter_update_concurrency, int filter_update_dispatch_delay_ms, Boolean always_compare_filters_hashes_on_update, ByteString unknownFields) {
        Intrinsics3.m34267g(filter_list_type, "filter_list_type");
        Intrinsics3.m34267g(locale, "locale");
        Intrinsics3.m34267g(metadata_url, "metadata_url");
        Intrinsics3.m34267g(metadata_locales_url, "metadata_locales_url");
        Intrinsics3.m34267g(request_proxy_mode, "request_proxy_mode");
        Intrinsics3.m34267g(request_custom_proxy_addr, "request_custom_proxy_addr");
        Intrinsics3.m34267g(app_name, "app_name");
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new Configuration(filter_list_type, working_directory, locale, default_filter_list_expires_period_sec, filters_compilation_policy, metadata_url, metadata_locales_url, request_timeout_ms, auto_lift_up_database, request_proxy_mode, request_custom_proxy_addr, app_name, version, should_ignore_expires_for_local_urls, integrity_key, filter_update_concurrency, filter_update_dispatch_delay_ms, always_compare_filters_hashes_on_update, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        Configuration configuration = (Configuration) other;
        return Intrinsics3.m34262b(unknownFields(), configuration.unknownFields()) && this.filter_list_type == configuration.filter_list_type && Intrinsics3.m34262b(this.working_directory, configuration.working_directory) && Intrinsics3.m34262b(this.locale, configuration.locale) && this.default_filter_list_expires_period_sec == configuration.default_filter_list_expires_period_sec && Intrinsics3.m34262b(this.filters_compilation_policy, configuration.filters_compilation_policy) && Intrinsics3.m34262b(this.metadata_url, configuration.metadata_url) && Intrinsics3.m34262b(this.metadata_locales_url, configuration.metadata_locales_url) && this.request_timeout_ms == configuration.request_timeout_ms && this.auto_lift_up_database == configuration.auto_lift_up_database && this.request_proxy_mode == configuration.request_proxy_mode && Intrinsics3.m34262b(this.request_custom_proxy_addr, configuration.request_custom_proxy_addr) && Intrinsics3.m34262b(this.app_name, configuration.app_name) && Intrinsics3.m34262b(this.version, configuration.version) && this.should_ignore_expires_for_local_urls == configuration.should_ignore_expires_for_local_urls && Intrinsics3.m34262b(this.integrity_key, configuration.integrity_key) && this.filter_update_concurrency == configuration.filter_update_concurrency && this.filter_update_dispatch_delay_ms == configuration.filter_update_dispatch_delay_ms && Intrinsics3.m34262b(this.always_compare_filters_hashes_on_update, configuration.always_compare_filters_hashes_on_update);
    }

    public final Boolean getAlways_compare_filters_hashes_on_update() {
        return this.always_compare_filters_hashes_on_update;
    }

    public final String getApp_name() {
        return this.app_name;
    }

    public final boolean getAuto_lift_up_database() {
        return this.auto_lift_up_database;
    }

    public final int getDefault_filter_list_expires_period_sec() {
        return this.default_filter_list_expires_period_sec;
    }

    public final FilterListType getFilter_list_type() {
        return this.filter_list_type;
    }

    public final int getFilter_update_concurrency() {
        return this.filter_update_concurrency;
    }

    public final int getFilter_update_dispatch_delay_ms() {
        return this.filter_update_dispatch_delay_ms;
    }

    public final FiltersCompilationPolicy getFilters_compilation_policy() {
        return this.filters_compilation_policy;
    }

    public final String getIntegrity_key() {
        return this.integrity_key;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getMetadata_locales_url() {
        return this.metadata_locales_url;
    }

    public final String getMetadata_url() {
        return this.metadata_url;
    }

    public final String getRequest_custom_proxy_addr() {
        return this.request_custom_proxy_addr;
    }

    public final RawRequestProxyMode getRequest_proxy_mode() {
        return this.request_proxy_mode;
    }

    public final int getRequest_timeout_ms() {
        return this.request_timeout_ms;
    }

    public final boolean getShould_ignore_expires_for_local_urls() {
        return this.should_ignore_expires_for_local_urls;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getWorking_directory() {
        return this.working_directory;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((unknownFields().hashCode() * 37) + this.filter_list_type.hashCode()) * 37;
        String str = this.working_directory;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 37) + this.locale.hashCode()) * 37) + Integer.hashCode(this.default_filter_list_expires_period_sec)) * 37;
        FiltersCompilationPolicy filtersCompilationPolicy = this.filters_compilation_policy;
        int iHashCode3 = (((((((((((((((((((iHashCode2 + (filtersCompilationPolicy != null ? filtersCompilationPolicy.hashCode() : 0)) * 37) + this.metadata_url.hashCode()) * 37) + this.metadata_locales_url.hashCode()) * 37) + Integer.hashCode(this.request_timeout_ms)) * 37) + Boolean.hashCode(this.auto_lift_up_database)) * 37) + this.request_proxy_mode.hashCode()) * 37) + this.request_custom_proxy_addr.hashCode()) * 37) + this.app_name.hashCode()) * 37) + this.version.hashCode()) * 37) + Boolean.hashCode(this.should_ignore_expires_for_local_urls)) * 37;
        String str2 = this.integrity_key;
        int iHashCode4 = (((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 37) + Integer.hashCode(this.filter_update_concurrency)) * 37) + Integer.hashCode(this.filter_update_dispatch_delay_ms)) * 37;
        Boolean bool = this.always_compare_filters_hashes_on_update;
        int iHashCode5 = iHashCode4 + (bool != null ? bool.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40935newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("filter_list_type=" + this.filter_list_type);
        String str = this.working_directory;
        if (str != null) {
            arrayList.add("working_directory=" + C0482d.m2954f(str));
        }
        arrayList.add("locale=" + C0482d.m2954f(this.locale));
        arrayList.add("default_filter_list_expires_period_sec=" + this.default_filter_list_expires_period_sec);
        FiltersCompilationPolicy filtersCompilationPolicy = this.filters_compilation_policy;
        if (filtersCompilationPolicy != null) {
            arrayList.add("filters_compilation_policy=" + filtersCompilationPolicy);
        }
        arrayList.add("metadata_url=" + C0482d.m2954f(this.metadata_url));
        arrayList.add("metadata_locales_url=" + C0482d.m2954f(this.metadata_locales_url));
        arrayList.add("request_timeout_ms=" + this.request_timeout_ms);
        arrayList.add("auto_lift_up_database=" + this.auto_lift_up_database);
        arrayList.add("request_proxy_mode=" + this.request_proxy_mode);
        arrayList.add("request_custom_proxy_addr=" + C0482d.m2954f(this.request_custom_proxy_addr));
        arrayList.add("app_name=" + C0482d.m2954f(this.app_name));
        arrayList.add("version=" + C0482d.m2954f(this.version));
        arrayList.add("should_ignore_expires_for_local_urls=" + this.should_ignore_expires_for_local_urls);
        String str2 = this.integrity_key;
        if (str2 != null) {
            arrayList.add("integrity_key=" + C0482d.m2954f(str2));
        }
        arrayList.add("filter_update_concurrency=" + this.filter_update_concurrency);
        arrayList.add("filter_update_dispatch_delay_ms=" + this.filter_update_dispatch_delay_ms);
        Boolean bool = this.always_compare_filters_hashes_on_update;
        if (bool != null) {
            arrayList.add("always_compare_filters_hashes_on_update=" + bool);
        }
        return _Collections.m28223u0(arrayList, ", ", "Configuration{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ Configuration(FilterListType filterListType, String str, String str2, int i10, FiltersCompilationPolicy filtersCompilationPolicy, String str3, String str4, int i11, boolean z9, RawRequestProxyMode rawRequestProxyMode, String str5, String str6, String str7, boolean z10, String str8, int i12, int i13, Boolean bool, ByteString byteString, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? FilterListType.STANDARD : filterListType, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? "" : str2, (i14 & 8) != 0 ? 0 : i10, (i14 & 16) != 0 ? null : filtersCompilationPolicy, (i14 & 32) != 0 ? "" : str3, (i14 & 64) != 0 ? "" : str4, (i14 & 128) != 0 ? 0 : i11, (i14 & 256) != 0 ? false : z9, (i14 & 512) != 0 ? RawRequestProxyMode.USE_SYSTEM_PROXY : rawRequestProxyMode, (i14 & 1024) != 0 ? "" : str5, (i14 & 2048) != 0 ? "" : str6, (i14 & 4096) == 0 ? str7 : "", (i14 & 8192) != 0 ? false : z10, (i14 & 16384) != 0 ? null : str8, (i14 & 32768) != 0 ? 0 : i12, (i14 & 65536) != 0 ? 0 : i13, (i14 & 131072) != 0 ? null : bool, (i14 & 262144) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40935newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Configuration(FilterListType filter_list_type, String str, String locale, int i10, FiltersCompilationPolicy filtersCompilationPolicy, String metadata_url, String metadata_locales_url, int i11, boolean z9, RawRequestProxyMode request_proxy_mode, String request_custom_proxy_addr, String app_name, String version, boolean z10, String str2, int i12, int i13, Boolean bool, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(filter_list_type, "filter_list_type");
        Intrinsics3.m34267g(locale, "locale");
        Intrinsics3.m34267g(metadata_url, "metadata_url");
        Intrinsics3.m34267g(metadata_locales_url, "metadata_locales_url");
        Intrinsics3.m34267g(request_proxy_mode, "request_proxy_mode");
        Intrinsics3.m34267g(request_custom_proxy_addr, "request_custom_proxy_addr");
        Intrinsics3.m34267g(app_name, "app_name");
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.filter_list_type = filter_list_type;
        this.working_directory = str;
        this.locale = locale;
        this.default_filter_list_expires_period_sec = i10;
        this.filters_compilation_policy = filtersCompilationPolicy;
        this.metadata_url = metadata_url;
        this.metadata_locales_url = metadata_locales_url;
        this.request_timeout_ms = i11;
        this.auto_lift_up_database = z9;
        this.request_proxy_mode = request_proxy_mode;
        this.request_custom_proxy_addr = request_custom_proxy_addr;
        this.app_name = app_name;
        this.version = version;
        this.should_ignore_expires_for_local_urls = z10;
        this.integrity_key = str2;
        this.filter_update_concurrency = i12;
        this.filter_update_dispatch_delay_ms = i13;
        this.always_compare_filters_hashes_on_update = bool;
    }
}
