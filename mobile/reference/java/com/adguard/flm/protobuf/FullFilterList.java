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
import java.util.List;
import p047E6.C0482d;
import p259Z8.ByteString;
import p334f7.Collections4;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: FullFilterList.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b&\u0018\u0000 J2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001JBñ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t\u0012\b\b\u0002\u0010\u001b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u0010\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0002H\u0017¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010%H\u0096\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0003H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010,J÷\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\t2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b0\u0010*R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b1\u0010*R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u00104R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b5\u00104R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b7\u0010,R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00106\u001a\u0004\b8\u0010,R\u001a\u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b9\u0010,R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b:\u0010*R\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b;\u0010,R\u001a\u0010\u000f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b<\u0010,R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010/\u001a\u0004\b=\u0010*R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010>\u001a\u0004\b\u0015\u0010?R\u001a\u0010\u0016\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010>\u001a\u0004\b\u0016\u0010?R\u001a\u0010\u0017\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010>\u001a\u0004\b\u0017\u0010?R\u001a\u0010\u0018\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010>\u001a\u0004\b\u0018\u0010?R\u001a\u0010\u0019\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00106\u001a\u0004\b@\u0010,R\u001a\u0010\u001a\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u00106\u001a\u0004\bA\u0010,R\u001a\u0010\u001b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u00106\u001a\u0004\bB\u0010,R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010C\u001a\u0004\bD\u0010ER \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010F\u001a\u0004\bG\u0010HR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010F\u001a\u0004\bI\u0010H¨\u0006K"}, m34209d2 = {"Lcom/adguard/flm/protobuf/FullFilterList;", "Lcom/squareup/wire/m;", "", "", "id", "group_id", "", "time_updated", "last_download_time", "", "title", "description", "version", "display_number", "download_url", "subscription_url", "", "Lcom/adguard/flm/protobuf/FilterTag;", "tags", "expires", "", "is_trusted", "is_custom", "is_enabled", "is_installed", "homepage", "license", "checksum", "languages", "Lcom/adguard/flm/protobuf/FilterListRules;", "rules", "LZ8/e;", "unknownFields", "<init>", "(IIJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;IZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/adguard/flm/protobuf/FilterListRules;LZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(IIJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;IZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/adguard/flm/protobuf/FilterListRules;LZ8/e;)Lcom/adguard/flm/protobuf/FullFilterList;", "I", "getId", "getGroup_id", "J", "getTime_updated", "()J", "getLast_download_time", "Ljava/lang/String;", "getTitle", "getDescription", "getVersion", "getDisplay_number", "getDownload_url", "getSubscription_url", "getExpires", "Z", "()Z", "getHomepage", "getLicense", "getChecksum", "Lcom/adguard/flm/protobuf/FilterListRules;", "getRules", "()Lcom/adguard/flm/protobuf/FilterListRules;", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "getLanguages", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FullFilterList extends Message2 {
    public static final AbstractC7871q<FullFilterList> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 18, tag = 19)
    private final String checksum;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "displayNumber", label = WireField.a.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int display_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "downloadUrl", label = WireField.a.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final String download_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.a.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final int expires;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "groupId", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final String homepage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isCustom", label = WireField.a.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean is_custom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isEnabled", label = WireField.a.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final boolean is_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isInstalled", label = WireField.a.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final boolean is_installed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted", label = WireField.a.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final boolean is_trusted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.REPEATED, schemaIndex = 19, tag = 20)
    private final List<String> languages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "lastDownloadTime", label = WireField.a.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final long last_download_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final String license;

    @WireField(adapter = "com.adguard.flm.protobuf.FilterListRules#ADAPTER", schemaIndex = 20, tag = 21)
    private final FilterListRules rules;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subscriptionUrl", label = WireField.a.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final String subscription_url;

    @WireField(adapter = "com.adguard.flm.protobuf.FilterTag#ADAPTER", label = WireField.a.REPEATED, schemaIndex = 10, tag = 11)
    private final List<FilterTag> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "timeUpdated", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final long time_updated;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final String version;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(FullFilterList.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<FullFilterList>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.FullFilterList$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public FullFilterList decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                long jM26265e = reader.m26265e();
                int iIntValue = 0;
                int iIntValue2 = 0;
                int iIntValue3 = 0;
                boolean zBooleanValue = false;
                boolean zBooleanValue2 = false;
                boolean zBooleanValue3 = false;
                boolean zBooleanValue4 = false;
                long jLongValue = 0;
                String strDecode = "";
                String strDecode2 = strDecode;
                String strDecode3 = strDecode2;
                String strDecode4 = strDecode3;
                String strDecode5 = strDecode4;
                String strDecode6 = strDecode5;
                String strDecode7 = strDecode6;
                FilterListRules filterListRulesDecode = null;
                String strDecode8 = strDecode7;
                long jLongValue2 = 0;
                int iIntValue4 = 0;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new FullFilterList(iIntValue, iIntValue4, jLongValue2, jLongValue, strDecode8, strDecode, strDecode2, iIntValue2, strDecode3, strDecode4, arrayList, iIntValue3, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, strDecode5, strDecode6, strDecode7, arrayList2, filterListRulesDecode, reader.m26266f(jM26265e));
                    }
                    switch (iM26270j) {
                        case 1:
                            iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                            break;
                        case 2:
                            iIntValue4 = AbstractC7871q.INT32.decode(reader).intValue();
                            break;
                        case 3:
                            jLongValue2 = AbstractC7871q.INT64.decode(reader).longValue();
                            break;
                        case 4:
                            jLongValue = AbstractC7871q.INT64.decode(reader).longValue();
                            break;
                        case 5:
                            strDecode8 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 6:
                            strDecode = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 7:
                            strDecode2 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 8:
                            iIntValue2 = AbstractC7871q.INT32.decode(reader).intValue();
                            break;
                        case 9:
                            strDecode3 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 10:
                            strDecode4 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 11:
                            arrayList.add(FilterTag.ADAPTER.decode(reader));
                            break;
                        case 12:
                            iIntValue3 = AbstractC7871q.INT32.decode(reader).intValue();
                            break;
                        case 13:
                            zBooleanValue = AbstractC7871q.BOOL.decode(reader).booleanValue();
                            break;
                        case 14:
                            zBooleanValue2 = AbstractC7871q.BOOL.decode(reader).booleanValue();
                            break;
                        case 15:
                            zBooleanValue3 = AbstractC7871q.BOOL.decode(reader).booleanValue();
                            break;
                        case 16:
                            zBooleanValue4 = AbstractC7871q.BOOL.decode(reader).booleanValue();
                            break;
                        case 17:
                            strDecode5 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 18:
                            strDecode6 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 19:
                            strDecode7 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 20:
                            arrayList2.add(AbstractC7871q.STRING.decode(reader));
                            break;
                        case 21:
                            filterListRulesDecode = FilterListRules.ADAPTER.decode(reader);
                            break;
                        default:
                            reader.m26276p(iM26270j);
                            break;
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(FullFilterList value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (value.getId() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getId()));
                }
                if (value.getGroup_id() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(2, Integer.valueOf(value.getGroup_id()));
                }
                if (value.getTime_updated() != 0) {
                    iM14179u += AbstractC7871q.INT64.encodedSizeWithTag(3, Long.valueOf(value.getTime_updated()));
                }
                if (value.getLast_download_time() != 0) {
                    iM14179u += AbstractC7871q.INT64.encodedSizeWithTag(4, Long.valueOf(value.getLast_download_time()));
                }
                if (!Intrinsics3.m34262b(value.getTitle(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(5, value.getTitle());
                }
                if (!Intrinsics3.m34262b(value.getDescription(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(6, value.getDescription());
                }
                if (!Intrinsics3.m34262b(value.getVersion(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(7, value.getVersion());
                }
                if (value.getDisplay_number() != 0) {
                    iM14179u += AbstractC7871q.INT32.encodedSizeWithTag(8, Integer.valueOf(value.getDisplay_number()));
                }
                if (!Intrinsics3.m34262b(value.getDownload_url(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(9, value.getDownload_url());
                }
                if (!Intrinsics3.m34262b(value.getSubscription_url(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(10, value.getSubscription_url());
                }
                int iEncodedSizeWithTag = iM14179u + FilterTag.ADAPTER.asRepeated().encodedSizeWithTag(11, value.getTags());
                if (value.getExpires() != 0) {
                    iEncodedSizeWithTag += AbstractC7871q.INT32.encodedSizeWithTag(12, Integer.valueOf(value.getExpires()));
                }
                if (value.getIs_trusted()) {
                    iEncodedSizeWithTag += AbstractC7871q.BOOL.encodedSizeWithTag(13, Boolean.valueOf(value.getIs_trusted()));
                }
                if (value.getIs_custom()) {
                    iEncodedSizeWithTag += AbstractC7871q.BOOL.encodedSizeWithTag(14, Boolean.valueOf(value.getIs_custom()));
                }
                if (value.getIs_enabled()) {
                    iEncodedSizeWithTag += AbstractC7871q.BOOL.encodedSizeWithTag(15, Boolean.valueOf(value.getIs_enabled()));
                }
                if (value.getIs_installed()) {
                    iEncodedSizeWithTag += AbstractC7871q.BOOL.encodedSizeWithTag(16, Boolean.valueOf(value.getIs_installed()));
                }
                if (!Intrinsics3.m34262b(value.getHomepage(), "")) {
                    iEncodedSizeWithTag += AbstractC7871q.STRING.encodedSizeWithTag(17, value.getHomepage());
                }
                if (!Intrinsics3.m34262b(value.getLicense(), "")) {
                    iEncodedSizeWithTag += AbstractC7871q.STRING.encodedSizeWithTag(18, value.getLicense());
                }
                if (!Intrinsics3.m34262b(value.getChecksum(), "")) {
                    iEncodedSizeWithTag += AbstractC7871q.STRING.encodedSizeWithTag(19, value.getChecksum());
                }
                return iEncodedSizeWithTag + AbstractC7871q.STRING.asRepeated().encodedSizeWithTag(20, value.getLanguages()) + FilterListRules.ADAPTER.encodedSizeWithTag(21, value.getRules());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public FullFilterList redact(FullFilterList value) {
                Intrinsics3.m34267g(value, "value");
                List listM2949a = C0482d.m2949a(value.getTags(), FilterTag.ADAPTER);
                FilterListRules rules = value.getRules();
                return value.copy((1047551 & 1) != 0 ? value.id : 0, (1047551 & 2) != 0 ? value.group_id : 0, (1047551 & 4) != 0 ? value.time_updated : 0L, (1047551 & 8) != 0 ? value.last_download_time : 0L, (1047551 & 16) != 0 ? value.title : null, (1047551 & 32) != 0 ? value.description : null, (1047551 & 64) != 0 ? value.version : null, (1047551 & 128) != 0 ? value.display_number : 0, (1047551 & 256) != 0 ? value.download_url : null, (1047551 & 512) != 0 ? value.subscription_url : null, (1047551 & 1024) != 0 ? value.tags : listM2949a, (1047551 & 2048) != 0 ? value.expires : 0, (1047551 & 4096) != 0 ? value.is_trusted : false, (1047551 & 8192) != 0 ? value.is_custom : false, (1047551 & 16384) != 0 ? value.is_enabled : false, (1047551 & 32768) != 0 ? value.is_installed : false, (1047551 & 65536) != 0 ? value.homepage : null, (1047551 & 131072) != 0 ? value.license : null, (1047551 & 262144) != 0 ? value.checksum : null, (1047551 & 524288) != 0 ? value.languages : null, (1047551 & 1048576) != 0 ? value.rules : rules != null ? FilterListRules.ADAPTER.redact(rules) : null, (1047551 & 2097152) != 0 ? value.unknownFields() : ByteString.f12757l);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, FullFilterList value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (value.getId() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getId()));
                }
                if (value.getGroup_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getGroup_id()));
                }
                if (value.getTime_updated() != 0) {
                    AbstractC7871q.INT64.encodeWithTag(writer, 3, Long.valueOf(value.getTime_updated()));
                }
                if (value.getLast_download_time() != 0) {
                    AbstractC7871q.INT64.encodeWithTag(writer, 4, Long.valueOf(value.getLast_download_time()));
                }
                if (!Intrinsics3.m34262b(value.getTitle(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 5, value.getTitle());
                }
                if (!Intrinsics3.m34262b(value.getDescription(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 6, value.getDescription());
                }
                if (!Intrinsics3.m34262b(value.getVersion(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 7, value.getVersion());
                }
                if (value.getDisplay_number() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 8, Integer.valueOf(value.getDisplay_number()));
                }
                if (!Intrinsics3.m34262b(value.getDownload_url(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 9, value.getDownload_url());
                }
                if (!Intrinsics3.m34262b(value.getSubscription_url(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 10, value.getSubscription_url());
                }
                FilterTag.ADAPTER.asRepeated().encodeWithTag(writer, 11, value.getTags());
                if (value.getExpires() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 12, Integer.valueOf(value.getExpires()));
                }
                if (value.getIs_trusted()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 13, Boolean.valueOf(value.getIs_trusted()));
                }
                if (value.getIs_custom()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 14, Boolean.valueOf(value.getIs_custom()));
                }
                if (value.getIs_enabled()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 15, Boolean.valueOf(value.getIs_enabled()));
                }
                if (value.getIs_installed()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 16, Boolean.valueOf(value.getIs_installed()));
                }
                if (!Intrinsics3.m34262b(value.getHomepage(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 17, value.getHomepage());
                }
                if (!Intrinsics3.m34262b(value.getLicense(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 18, value.getLicense());
                }
                if (!Intrinsics3.m34262b(value.getChecksum(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 19, value.getChecksum());
                }
                AbstractC7871q.STRING.asRepeated().encodeWithTag(writer, 20, value.getLanguages());
                FilterListRules.ADAPTER.encodeWithTag(writer, 21, value.getRules());
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, FullFilterList value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                FilterListRules.ADAPTER.encodeWithTag(writer, 21, value.getRules());
                AbstractC7871q<String> abstractC7871q = AbstractC7871q.STRING;
                abstractC7871q.asRepeated().encodeWithTag(writer, 20, value.getLanguages());
                if (!Intrinsics3.m34262b(value.getChecksum(), "")) {
                    abstractC7871q.encodeWithTag(writer, 19, value.getChecksum());
                }
                if (!Intrinsics3.m34262b(value.getLicense(), "")) {
                    abstractC7871q.encodeWithTag(writer, 18, value.getLicense());
                }
                if (!Intrinsics3.m34262b(value.getHomepage(), "")) {
                    abstractC7871q.encodeWithTag(writer, 17, value.getHomepage());
                }
                if (value.getIs_installed()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 16, Boolean.valueOf(value.getIs_installed()));
                }
                if (value.getIs_enabled()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 15, Boolean.valueOf(value.getIs_enabled()));
                }
                if (value.getIs_custom()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 14, Boolean.valueOf(value.getIs_custom()));
                }
                if (value.getIs_trusted()) {
                    AbstractC7871q.BOOL.encodeWithTag(writer, 13, Boolean.valueOf(value.getIs_trusted()));
                }
                if (value.getExpires() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 12, Integer.valueOf(value.getExpires()));
                }
                FilterTag.ADAPTER.asRepeated().encodeWithTag(writer, 11, value.getTags());
                if (!Intrinsics3.m34262b(value.getSubscription_url(), "")) {
                    abstractC7871q.encodeWithTag(writer, 10, value.getSubscription_url());
                }
                if (!Intrinsics3.m34262b(value.getDownload_url(), "")) {
                    abstractC7871q.encodeWithTag(writer, 9, value.getDownload_url());
                }
                if (value.getDisplay_number() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 8, Integer.valueOf(value.getDisplay_number()));
                }
                if (!Intrinsics3.m34262b(value.getVersion(), "")) {
                    abstractC7871q.encodeWithTag(writer, 7, value.getVersion());
                }
                if (!Intrinsics3.m34262b(value.getDescription(), "")) {
                    abstractC7871q.encodeWithTag(writer, 6, value.getDescription());
                }
                if (!Intrinsics3.m34262b(value.getTitle(), "")) {
                    abstractC7871q.encodeWithTag(writer, 5, value.getTitle());
                }
                if (value.getLast_download_time() != 0) {
                    AbstractC7871q.INT64.encodeWithTag(writer, 4, Long.valueOf(value.getLast_download_time()));
                }
                if (value.getTime_updated() != 0) {
                    AbstractC7871q.INT64.encodeWithTag(writer, 3, Long.valueOf(value.getTime_updated()));
                }
                if (value.getGroup_id() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(value.getGroup_id()));
                }
                if (value.getId() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getId()));
                }
            }
        };
    }

    public FullFilterList() {
        this(0, 0, 0L, 0L, null, null, null, 0, null, null, null, 0, false, false, false, false, null, null, null, null, null, null, 4194303, null);
    }

    public final FullFilterList copy(int id, int group_id, long time_updated, long last_download_time, String title, String description, String version, int display_number, String download_url, String subscription_url, List<FilterTag> tags, int expires, boolean is_trusted, boolean is_custom, boolean is_enabled, boolean is_installed, String homepage, String license, String checksum, List<String> languages, FilterListRules rules, ByteString unknownFields) {
        Intrinsics3.m34267g(title, "title");
        Intrinsics3.m34267g(description, "description");
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(download_url, "download_url");
        Intrinsics3.m34267g(subscription_url, "subscription_url");
        Intrinsics3.m34267g(tags, "tags");
        Intrinsics3.m34267g(homepage, "homepage");
        Intrinsics3.m34267g(license, "license");
        Intrinsics3.m34267g(checksum, "checksum");
        Intrinsics3.m34267g(languages, "languages");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new FullFilterList(id, group_id, time_updated, last_download_time, title, description, version, display_number, download_url, subscription_url, tags, expires, is_trusted, is_custom, is_enabled, is_installed, homepage, license, checksum, languages, rules, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof FullFilterList)) {
            return false;
        }
        FullFilterList fullFilterList = (FullFilterList) other;
        return Intrinsics3.m34262b(unknownFields(), fullFilterList.unknownFields()) && this.id == fullFilterList.id && this.group_id == fullFilterList.group_id && this.time_updated == fullFilterList.time_updated && this.last_download_time == fullFilterList.last_download_time && Intrinsics3.m34262b(this.title, fullFilterList.title) && Intrinsics3.m34262b(this.description, fullFilterList.description) && Intrinsics3.m34262b(this.version, fullFilterList.version) && this.display_number == fullFilterList.display_number && Intrinsics3.m34262b(this.download_url, fullFilterList.download_url) && Intrinsics3.m34262b(this.subscription_url, fullFilterList.subscription_url) && Intrinsics3.m34262b(this.tags, fullFilterList.tags) && this.expires == fullFilterList.expires && this.is_trusted == fullFilterList.is_trusted && this.is_custom == fullFilterList.is_custom && this.is_enabled == fullFilterList.is_enabled && this.is_installed == fullFilterList.is_installed && Intrinsics3.m34262b(this.homepage, fullFilterList.homepage) && Intrinsics3.m34262b(this.license, fullFilterList.license) && Intrinsics3.m34262b(this.checksum, fullFilterList.checksum) && Intrinsics3.m34262b(this.languages, fullFilterList.languages) && Intrinsics3.m34262b(this.rules, fullFilterList.rules);
    }

    public final String getChecksum() {
        return this.checksum;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDisplay_number() {
        return this.display_number;
    }

    public final String getDownload_url() {
        return this.download_url;
    }

    public final int getExpires() {
        return this.expires;
    }

    public final int getGroup_id() {
        return this.group_id;
    }

    public final String getHomepage() {
        return this.homepage;
    }

    public final int getId() {
        return this.id;
    }

    public final List<String> getLanguages() {
        return this.languages;
    }

    public final long getLast_download_time() {
        return this.last_download_time;
    }

    public final String getLicense() {
        return this.license;
    }

    public final FilterListRules getRules() {
        return this.rules;
    }

    public final String getSubscription_url() {
        return this.subscription_url;
    }

    public final List<FilterTag> getTags() {
        return this.tags;
    }

    public final long getTime_updated() {
        return this.time_updated;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((unknownFields().hashCode() * 37) + Integer.hashCode(this.id)) * 37) + Integer.hashCode(this.group_id)) * 37) + Long.hashCode(this.time_updated)) * 37) + Long.hashCode(this.last_download_time)) * 37) + this.title.hashCode()) * 37) + this.description.hashCode()) * 37) + this.version.hashCode()) * 37) + Integer.hashCode(this.display_number)) * 37) + this.download_url.hashCode()) * 37) + this.subscription_url.hashCode()) * 37) + this.tags.hashCode()) * 37) + Integer.hashCode(this.expires)) * 37) + Boolean.hashCode(this.is_trusted)) * 37) + Boolean.hashCode(this.is_custom)) * 37) + Boolean.hashCode(this.is_enabled)) * 37) + Boolean.hashCode(this.is_installed)) * 37) + this.homepage.hashCode()) * 37) + this.license.hashCode()) * 37) + this.checksum.hashCode()) * 37) + this.languages.hashCode()) * 37;
        FilterListRules filterListRules = this.rules;
        int iHashCode2 = iHashCode + (filterListRules != null ? filterListRules.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_custom, reason: from getter */
    public final boolean getIs_custom() {
        return this.is_custom;
    }

    /* JADX INFO: renamed from: is_enabled, reason: from getter */
    public final boolean getIs_enabled() {
        return this.is_enabled;
    }

    /* JADX INFO: renamed from: is_installed, reason: from getter */
    public final boolean getIs_installed() {
        return this.is_installed;
    }

    /* JADX INFO: renamed from: is_trusted, reason: from getter */
    public final boolean getIs_trusted() {
        return this.is_trusted;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40963newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("id=" + this.id);
        arrayList.add("group_id=" + this.group_id);
        arrayList.add("time_updated=" + this.time_updated);
        arrayList.add("last_download_time=" + this.last_download_time);
        arrayList.add("title=" + C0482d.m2954f(this.title));
        arrayList.add("description=" + C0482d.m2954f(this.description));
        arrayList.add("version=" + C0482d.m2954f(this.version));
        arrayList.add("display_number=" + this.display_number);
        arrayList.add("download_url=" + C0482d.m2954f(this.download_url));
        arrayList.add("subscription_url=" + C0482d.m2954f(this.subscription_url));
        if (!this.tags.isEmpty()) {
            arrayList.add("tags=" + this.tags);
        }
        arrayList.add("expires=" + this.expires);
        arrayList.add("is_trusted=" + this.is_trusted);
        arrayList.add("is_custom=" + this.is_custom);
        arrayList.add("is_enabled=" + this.is_enabled);
        arrayList.add("is_installed=" + this.is_installed);
        arrayList.add("homepage=" + C0482d.m2954f(this.homepage));
        arrayList.add("license=" + C0482d.m2954f(this.license));
        arrayList.add("checksum=" + C0482d.m2954f(this.checksum));
        if (!this.languages.isEmpty()) {
            arrayList.add("languages=" + C0482d.m2955g(this.languages));
        }
        FilterListRules filterListRules = this.rules;
        if (filterListRules != null) {
            arrayList.add("rules=" + filterListRules);
        }
        return _Collections.m28223u0(arrayList, ", ", "FullFilterList{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ FullFilterList(int i10, int i11, long j10, long j11, String str, String str2, String str3, int i12, String str4, String str5, List list, int i13, boolean z9, boolean z10, boolean z11, boolean z12, String str6, String str7, String str8, List list2, FilterListRules filterListRules, ByteString byteString, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 0 : i10, (i14 & 2) != 0 ? 0 : i11, (i14 & 4) != 0 ? 0L : j10, (i14 & 8) == 0 ? j11 : 0L, (i14 & 16) != 0 ? "" : str, (i14 & 32) != 0 ? "" : str2, (i14 & 64) != 0 ? "" : str3, (i14 & 128) != 0 ? 0 : i12, (i14 & 256) != 0 ? "" : str4, (i14 & 512) != 0 ? "" : str5, (i14 & 1024) != 0 ? Collections4.m28624m() : list, (i14 & 2048) != 0 ? 0 : i13, (i14 & 4096) != 0 ? false : z9, (i14 & 8192) != 0 ? false : z10, (i14 & 16384) != 0 ? false : z11, (i14 & 32768) != 0 ? false : z12, (i14 & 65536) != 0 ? "" : str6, (i14 & 131072) != 0 ? "" : str7, (i14 & 262144) != 0 ? "" : str8, (i14 & 524288) != 0 ? Collections4.m28624m() : list2, (i14 & 1048576) != 0 ? null : filterListRules, (i14 & 2097152) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40963newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullFilterList(int i10, int i11, long j10, long j11, String title, String description, String version, int i12, String download_url, String subscription_url, List<FilterTag> tags, int i13, boolean z9, boolean z10, boolean z11, boolean z12, String homepage, String license, String checksum, List<String> languages, FilterListRules filterListRules, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(title, "title");
        Intrinsics3.m34267g(description, "description");
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(download_url, "download_url");
        Intrinsics3.m34267g(subscription_url, "subscription_url");
        Intrinsics3.m34267g(tags, "tags");
        Intrinsics3.m34267g(homepage, "homepage");
        Intrinsics3.m34267g(license, "license");
        Intrinsics3.m34267g(checksum, "checksum");
        Intrinsics3.m34267g(languages, "languages");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.id = i10;
        this.group_id = i11;
        this.time_updated = j10;
        this.last_download_time = j11;
        this.title = title;
        this.description = description;
        this.version = version;
        this.display_number = i12;
        this.download_url = download_url;
        this.subscription_url = subscription_url;
        this.expires = i13;
        this.is_trusted = z9;
        this.is_custom = z10;
        this.is_enabled = z11;
        this.is_installed = z12;
        this.homepage = homepage;
        this.license = license;
        this.checksum = checksum;
        this.rules = filterListRules;
        this.tags = C0482d.m2953e("tags", tags);
        this.languages = C0482d.m2953e("languages", languages);
    }
}
