package com.adguard.flm.protobuf;

import androidx.core.app.FrameMetricsAggregator;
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

/* JADX INFO: compiled from: FilterListMetadata.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u0000 *2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*Bk\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJq\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b!\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b\"\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b#\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b$\u0010\u001cR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b%\u0010\u001cR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b&\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b'\u0010\u001cR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010\u001a¨\u0006+"}, m34209d2 = {"Lcom/adguard/flm/protobuf/FilterListMetadata;", "Lcom/squareup/wire/m;", "", "", "title", "description", "time_updated", "version", "homepage", "license", "checksum", "url", "", "rules_count", "LZ8/e;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILZ8/e;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILZ8/e;)Lcom/adguard/flm/protobuf/FilterListMetadata;", "Ljava/lang/String;", "getTitle", "getDescription", "getTime_updated", "getVersion", "getHomepage", "getLicense", "getChecksum", "getUrl", "I", "getRules_count", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterListMetadata extends Message2 {
    public static final AbstractC7871q<FilterListMetadata> ADAPTER;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final String checksum;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final String homepage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final String license;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "rulesCount", label = WireField.a.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final int rules_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "timeUpdated", label = WireField.a.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final String time_updated;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.a.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final String version;

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass kClassM34216b = Reflection.m34216b(FilterListMetadata.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new AbstractC7871q<FilterListMetadata>(fieldEncoding, kClassM34216b, syntax) { // from class: com.adguard.flm.protobuf.FilterListMetadata$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.AbstractC7871q
            public FilterListMetadata decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                long jM26265e = reader.m26265e();
                String strDecode = "";
                String strDecode2 = "";
                String strDecode3 = strDecode2;
                String strDecode4 = strDecode3;
                String strDecode5 = strDecode4;
                String strDecode6 = strDecode5;
                String strDecode7 = strDecode6;
                int iIntValue = 0;
                String strDecode8 = strDecode7;
                while (true) {
                    int iM26270j = reader.m26270j();
                    if (iM26270j == -1) {
                        return new FilterListMetadata(strDecode, strDecode8, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, iIntValue, reader.m26266f(jM26265e));
                    }
                    switch (iM26270j) {
                        case 1:
                            strDecode = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 2:
                            strDecode8 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 3:
                            strDecode2 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 4:
                            strDecode3 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 5:
                            strDecode4 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 6:
                            strDecode5 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 7:
                            strDecode6 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 8:
                            strDecode7 = AbstractC7871q.STRING.decode(reader);
                            break;
                        case 9:
                            iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                            break;
                        default:
                            reader.m26276p(iM26270j);
                            break;
                    }
                }
            }

            @Override // com.squareup.wire.AbstractC7871q
            public int encodedSize(FilterListMetadata value) {
                Intrinsics3.m34267g(value, "value");
                int iM14179u = value.unknownFields().m14179u();
                if (!Intrinsics3.m34262b(value.getTitle(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(1, value.getTitle());
                }
                if (!Intrinsics3.m34262b(value.getDescription(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(2, value.getDescription());
                }
                if (!Intrinsics3.m34262b(value.getTime_updated(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(3, value.getTime_updated());
                }
                if (!Intrinsics3.m34262b(value.getVersion(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(4, value.getVersion());
                }
                if (!Intrinsics3.m34262b(value.getHomepage(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(5, value.getHomepage());
                }
                if (!Intrinsics3.m34262b(value.getLicense(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(6, value.getLicense());
                }
                if (!Intrinsics3.m34262b(value.getChecksum(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(7, value.getChecksum());
                }
                if (!Intrinsics3.m34262b(value.getUrl(), "")) {
                    iM14179u += AbstractC7871q.STRING.encodedSizeWithTag(8, value.getUrl());
                }
                return value.getRules_count() != 0 ? iM14179u + AbstractC7871q.INT32.encodedSizeWithTag(9, Integer.valueOf(value.getRules_count())) : iM14179u;
            }

            @Override // com.squareup.wire.AbstractC7871q
            public FilterListMetadata redact(FilterListMetadata value) {
                Intrinsics3.m34267g(value, "value");
                return value.copy((FrameMetricsAggregator.EVERY_DURATION & 1) != 0 ? value.title : null, (FrameMetricsAggregator.EVERY_DURATION & 2) != 0 ? value.description : null, (FrameMetricsAggregator.EVERY_DURATION & 4) != 0 ? value.time_updated : null, (FrameMetricsAggregator.EVERY_DURATION & 8) != 0 ? value.version : null, (FrameMetricsAggregator.EVERY_DURATION & 16) != 0 ? value.homepage : null, (FrameMetricsAggregator.EVERY_DURATION & 32) != 0 ? value.license : null, (FrameMetricsAggregator.EVERY_DURATION & 64) != 0 ? value.checksum : null, (FrameMetricsAggregator.EVERY_DURATION & 128) != 0 ? value.url : null, (FrameMetricsAggregator.EVERY_DURATION & 256) != 0 ? value.rules_count : 0, (FrameMetricsAggregator.EVERY_DURATION & 512) != 0 ? value.unknownFields() : ByteString.f12757l);
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ProtoWriter writer, FilterListMetadata value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                if (!Intrinsics3.m34262b(value.getTitle(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 1, value.getTitle());
                }
                if (!Intrinsics3.m34262b(value.getDescription(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getDescription());
                }
                if (!Intrinsics3.m34262b(value.getTime_updated(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 3, value.getTime_updated());
                }
                if (!Intrinsics3.m34262b(value.getVersion(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 4, value.getVersion());
                }
                if (!Intrinsics3.m34262b(value.getHomepage(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 5, value.getHomepage());
                }
                if (!Intrinsics3.m34262b(value.getLicense(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 6, value.getLicense());
                }
                if (!Intrinsics3.m34262b(value.getChecksum(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 7, value.getChecksum());
                }
                if (!Intrinsics3.m34262b(value.getUrl(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 8, value.getUrl());
                }
                if (value.getRules_count() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 9, Integer.valueOf(value.getRules_count()));
                }
                writer.m26281a(value.unknownFields());
            }

            @Override // com.squareup.wire.AbstractC7871q
            public void encode(ReverseProtoWriter writer, FilterListMetadata value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                writer.m26312g(value.unknownFields());
                if (value.getRules_count() != 0) {
                    AbstractC7871q.INT32.encodeWithTag(writer, 9, Integer.valueOf(value.getRules_count()));
                }
                if (!Intrinsics3.m34262b(value.getUrl(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 8, value.getUrl());
                }
                if (!Intrinsics3.m34262b(value.getChecksum(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 7, value.getChecksum());
                }
                if (!Intrinsics3.m34262b(value.getLicense(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 6, value.getLicense());
                }
                if (!Intrinsics3.m34262b(value.getHomepage(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 5, value.getHomepage());
                }
                if (!Intrinsics3.m34262b(value.getVersion(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 4, value.getVersion());
                }
                if (!Intrinsics3.m34262b(value.getTime_updated(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 3, value.getTime_updated());
                }
                if (!Intrinsics3.m34262b(value.getDescription(), "")) {
                    AbstractC7871q.STRING.encodeWithTag(writer, 2, value.getDescription());
                }
                if (Intrinsics3.m34262b(value.getTitle(), "")) {
                    return;
                }
                AbstractC7871q.STRING.encodeWithTag(writer, 1, value.getTitle());
            }
        };
    }

    public FilterListMetadata() {
        this(null, null, null, null, null, null, null, null, 0, null, 1023, null);
    }

    public final FilterListMetadata copy(String title, String description, String time_updated, String version, String homepage, String license, String checksum, String url, int rules_count, ByteString unknownFields) {
        Intrinsics3.m34267g(title, "title");
        Intrinsics3.m34267g(description, "description");
        Intrinsics3.m34267g(time_updated, "time_updated");
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(homepage, "homepage");
        Intrinsics3.m34267g(license, "license");
        Intrinsics3.m34267g(checksum, "checksum");
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        return new FilterListMetadata(title, description, time_updated, version, homepage, license, checksum, url, rules_count, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof FilterListMetadata)) {
            return false;
        }
        FilterListMetadata filterListMetadata = (FilterListMetadata) other;
        return Intrinsics3.m34262b(unknownFields(), filterListMetadata.unknownFields()) && Intrinsics3.m34262b(this.title, filterListMetadata.title) && Intrinsics3.m34262b(this.description, filterListMetadata.description) && Intrinsics3.m34262b(this.time_updated, filterListMetadata.time_updated) && Intrinsics3.m34262b(this.version, filterListMetadata.version) && Intrinsics3.m34262b(this.homepage, filterListMetadata.homepage) && Intrinsics3.m34262b(this.license, filterListMetadata.license) && Intrinsics3.m34262b(this.checksum, filterListMetadata.checksum) && Intrinsics3.m34262b(this.url, filterListMetadata.url) && this.rules_count == filterListMetadata.rules_count;
    }

    public final String getChecksum() {
        return this.checksum;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getHomepage() {
        return this.homepage;
    }

    public final String getLicense() {
        return this.license;
    }

    public final int getRules_count() {
        return this.rules_count;
    }

    public final String getTime_updated() {
        return this.time_updated;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((((((((((((((((unknownFields().hashCode() * 37) + this.title.hashCode()) * 37) + this.description.hashCode()) * 37) + this.time_updated.hashCode()) * 37) + this.version.hashCode()) * 37) + this.homepage.hashCode()) * 37) + this.license.hashCode()) * 37) + this.checksum.hashCode()) * 37) + this.url.hashCode()) * 37) + Integer.hashCode(this.rules_count);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message2
    public /* bridge */ /* synthetic */ Message2.a newBuilder() {
        return (Message2.a) m40954newBuilder();
    }

    @Override // com.squareup.wire.Message2
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("title=" + C0482d.m2954f(this.title));
        arrayList.add("description=" + C0482d.m2954f(this.description));
        arrayList.add("time_updated=" + C0482d.m2954f(this.time_updated));
        arrayList.add("version=" + C0482d.m2954f(this.version));
        arrayList.add("homepage=" + C0482d.m2954f(this.homepage));
        arrayList.add("license=" + C0482d.m2954f(this.license));
        arrayList.add("checksum=" + C0482d.m2954f(this.checksum));
        arrayList.add("url=" + C0482d.m2954f(this.url));
        arrayList.add("rules_count=" + this.rules_count);
        return _Collections.m28223u0(arrayList, ", ", "FilterListMetadata{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ FilterListMetadata(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, ByteString byteString, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5, (i11 & 32) != 0 ? "" : str6, (i11 & 64) != 0 ? "" : str7, (i11 & 128) == 0 ? str8 : "", (i11 & 256) != 0 ? 0 : i10, (i11 & 512) != 0 ? ByteString.f12757l : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m40954newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterListMetadata(String title, String description, String time_updated, String version, String homepage, String license, String checksum, String url, int i10, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics3.m34267g(title, "title");
        Intrinsics3.m34267g(description, "description");
        Intrinsics3.m34267g(time_updated, "time_updated");
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(homepage, "homepage");
        Intrinsics3.m34267g(license, "license");
        Intrinsics3.m34267g(checksum, "checksum");
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(unknownFields, "unknownFields");
        this.title = title;
        this.description = description;
        this.time_updated = time_updated;
        this.version = version;
        this.homepage = homepage;
        this.license = license;
        this.checksum = checksum;
        this.url = url;
        this.rules_count = i10;
    }
}
