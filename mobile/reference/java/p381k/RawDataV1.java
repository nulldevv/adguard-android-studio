package p381k;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p392l.CustomFilterMeta;
import p392l.DnsFilterMeta;
import p392l.PreSetFilterMeta;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: k.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: RawData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\bC\b\u0086\b\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0001\\B\u00ad\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010'\"\u0004\b1\u00102R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00104\u001a\u0004\b>\u00106\"\u0004\b?\u00108R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00109\u001a\u0004\bA\u0010;\"\u0004\bB\u0010=R*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u00109\u001a\u0004\bD\u0010;\"\u0004\bE\u0010=R$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00104\u001a\u0004\b@\u00106\"\u0004\bF\u00108R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\b.\u0010I\"\u0004\bJ\u0010KR$\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010H\u001a\u0004\bL\u0010I\"\u0004\bM\u0010KR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u00109\u001a\u0004\bO\u0010;\"\u0004\bP\u0010=R$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u00104\u001a\u0004\bQ\u00106\"\u0004\bR\u00108R$\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u00104\u001a\u0004\bG\u00106\"\u0004\bT\u00108R*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u00109\u001a\u0004\bS\u0010;\"\u0004\bV\u0010=R$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u00104\u001a\u0004\bC\u00106\"\u0004\bX\u00108R*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u00109\u001a\u0004\b3\u0010;\"\u0004\bZ\u0010=R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u00109\u001a\u0004\b\\\u0010;\"\u0004\b]\u0010=R$\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u00104\u001a\u0004\b_\u00106\"\u0004\b`\u00108R$\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u00104\u001a\u0004\bb\u00106\"\u0004\bc\u00108R$\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u00104\u001a\u0004\be\u00106\"\u0004\bf\u00108R$\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u00104\u001a\u0004\bh\u00106\"\u0004\bi\u00108R$\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u00104\u001a\u0004\bN\u00106\"\u0004\bk\u00108¨\u0006m"}, m34209d2 = {"Lk/b;", "Lk/a;", "LX3/b;", "", "license", "", "overridePreSetFilters", "", "Ll/c;", "preSetFilters", "overrideCustomFilters", "Ll/a;", "customFilters", "Ll/b;", "dnsFilters", "overrideDnsFilters", "", "dnsServerId", "stealthModeLevel", "disabledApps", "browsingSecurityEnabled", "overrideUserRules", "userRules", "overrideDnsUserRules", "dnsUserRules", "allowListRules", "disableYoutubePlayer", "disableIntegration", "disableSecurityRelatedFeatures", "disablePauseProtection", "simplifiedUiMode", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "j", "Ljava/lang/String;", "l", "setLicense", "(Ljava/lang/String;)V", "k", "Ljava/lang/Boolean;", "p", "()Ljava/lang/Boolean;", "setOverridePreSetFilters", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "r", "()Ljava/util/List;", "setPreSetFilters", "(Ljava/util/List;)V", "m", "setOverrideCustomFilters", "n", "c", "setCustomFilters", "o", IntegerTokenConverter.CONVERTER_KEY, "setDnsFilters", "setOverrideDnsFilters", "q", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "setDnsServerId", "(Ljava/lang/Integer;)V", "t", "setStealthModeLevel", "s", "h", "setDisabledApps", "b", "setBrowsingSecurityEnabled", "u", "setOverrideUserRules", "v", "setUserRules", "w", "setOverrideDnsUserRules", "x", "setDnsUserRules", "y", "a", "setAllowListRules", "z", "g", "setDisableYoutubePlayer", "A", DateTokenConverter.CONVERTER_KEY, "setDisableIntegration", "B", "f", "setDisableSecurityRelatedFeatures", "C", "e", "setDisablePauseProtection", "D", "setSimplifiedUiMode", "E", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class RawDataV1 extends RawData implements JsonSerializable2 {

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    public Boolean disableIntegration;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    public Boolean disableSecurityRelatedFeatures;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public Boolean disablePauseProtection;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public Boolean simplifiedUiMode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public String license;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public Boolean overridePreSetFilters;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public List<PreSetFilterMeta> preSetFilters;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public Boolean overrideCustomFilters;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public List<CustomFilterMeta> customFilters;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public List<DnsFilterMeta> dnsFilters;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public Boolean overrideDnsFilters;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public Integer dnsServerId;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public Integer stealthModeLevel;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public List<String> disabledApps;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public Boolean browsingSecurityEnabled;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public Boolean overrideUserRules;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public List<String> userRules;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public Boolean overrideDnsUserRules;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public List<String> dnsUserRules;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public List<String> allowListRules;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    public Boolean disableYoutubePlayer;

    /* JADX INFO: renamed from: k.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RawData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lk/b$a;", "LX3/a;", "Lk/b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lk/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<RawDataV1> {

        /* JADX INFO: renamed from: k.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RawData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11598a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C11598a f36166e = new C11598a();

            public C11598a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                return it.mo13967e();
            }
        }

        /* JADX INFO: renamed from: k.b$a$b */
        /* JADX INFO: compiled from: RawData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "Ll/a;", "a", "(Lc4/a;)Ll/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, CustomFilterMeta> {

            /* JADX INFO: renamed from: e */
            public static final b f36167e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CustomFilterMeta invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                return (CustomFilterMeta) it.mo13977o(CustomFilterMeta.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: k.b$a$c */
        /* JADX INFO: compiled from: RawData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final c f36168e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                return it.mo13967e();
            }
        }

        /* JADX INFO: renamed from: k.b$a$d */
        /* JADX INFO: compiled from: RawData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "Ll/b;", "a", "(Lc4/a;)Ll/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DeserializedJsonView, DnsFilterMeta> {

            /* JADX INFO: renamed from: e */
            public static final d f36169e = new d();

            public d() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsFilterMeta invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                return (DnsFilterMeta) it.mo13977o(DnsFilterMeta.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: k.b$a$e */
        /* JADX INFO: compiled from: RawData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final e f36170e = new e();

            public e() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                return it.mo13967e();
            }
        }

        /* JADX INFO: renamed from: k.b$a$f */
        /* JADX INFO: compiled from: RawData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "Ll/c;", "a", "(Lc4/a;)Ll/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<DeserializedJsonView, PreSetFilterMeta> {

            /* JADX INFO: renamed from: e */
            public static final f f36171e = new f();

            public f() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PreSetFilterMeta invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                return (PreSetFilterMeta) it.mo13977o(PreSetFilterMeta.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: k.b$a$g */
        /* JADX INFO: compiled from: RawData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final g f36172e = new g();

            public g() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                return it.mo13967e();
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RawDataV1 mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List listMo13975m = view.mo13975m("cb_filter_default", f.f36171e);
            List listM28211i0 = listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null;
            List listMo13975m2 = view.mo13975m("cb_filter_custom", b.f36167e);
            List listM28211i1 = listMo13975m2 != null ? _Collections.m28211i0(listMo13975m2) : null;
            List listMo13975m3 = view.mo13975m("dns_filter_list", d.f36169e);
            List listM28211i2 = listMo13975m3 != null ? _Collections.m28211i0(listMo13975m3) : null;
            List listMo13975m4 = view.mo13975m("disabled_apps", c.f36168e);
            List listM28211i3 = listMo13975m4 != null ? _Collections.m28211i0(listMo13975m4) : null;
            List listMo13975m5 = view.mo13975m("user_rules", g.f36172e);
            List listM28211i4 = listMo13975m5 != null ? _Collections.m28211i0(listMo13975m5) : null;
            List listMo13975m6 = view.mo13975m("dns_user_rules", e.f36170e);
            List listM28211i5 = listMo13975m6 != null ? _Collections.m28211i0(listMo13975m6) : null;
            List listMo13975m7 = view.mo13975m("allowlist_rules", C11598a.f36166e);
            return new RawDataV1(view.mo13978p("license"), view.mo13969g("cb_filter_default_override"), listM28211i0, view.mo13969g("cb_filter_custom_override"), listM28211i1, listM28211i2, view.mo13969g("dns_filter_list_override"), view.mo13964b("dns_server_id"), view.mo13964b("stealth_mode"), listM28211i3, view.mo13969g("browsing_security"), view.mo13969g("user_rules_override"), listM28211i4, view.mo13969g("dns_user_rules_override"), listM28211i5, listMo13975m7 != null ? _Collections.m28211i0(listMo13975m7) : null, view.mo13969g("disable_youtube_feature"), view.mo13969g("disable_integration_feature"), view.mo13969g("disable_security_related_features"), view.mo13969g("disable_pause_protection_feature"), view.mo13969g("simplified_ui_mode"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: k.b$b */
    /* JADX INFO: compiled from: RawData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arr", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f36173e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m33252a(SerializedJsonView arr, String item) {
            Intrinsics3.m34267g(arr, "arr");
            Intrinsics3.m34267g(item, "item");
            arr.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m33252a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k.b$c */
    /* JADX INFO: compiled from: RawData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arr", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f36174e = new c();

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m33253a(SerializedJsonView arr, String item) {
            Intrinsics3.m34267g(arr, "arr");
            Intrinsics3.m34267g(item, "item");
            arr.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m33253a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k.b$d */
    /* JADX INFO: compiled from: RawData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arr", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f36175e = new d();

        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m33254a(SerializedJsonView arr, String item) {
            Intrinsics3.m34267g(arr, "arr");
            Intrinsics3.m34267g(item, "item");
            arr.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m33254a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k.b$e */
    /* JADX INFO: compiled from: RawData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arr", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f36176e = new e();

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m33255a(SerializedJsonView arr, String item) {
            Intrinsics3.m34267g(arr, "arr");
            Intrinsics3.m34267g(item, "item");
            arr.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m33255a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    public RawDataV1() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    /* JADX INFO: renamed from: a */
    public final List<String> m33223a() {
        return this.allowListRules;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getBrowsingSecurityEnabled() {
        return this.browsingSecurityEnabled;
    }

    /* JADX INFO: renamed from: c */
    public final List<CustomFilterMeta> m33225c() {
        return this.customFilters;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getDisableIntegration() {
        return this.disableIntegration;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getDisablePauseProtection() {
        return this.disablePauseProtection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawDataV1)) {
            return false;
        }
        RawDataV1 rawDataV1 = (RawDataV1) other;
        return Intrinsics3.m34262b(this.license, rawDataV1.license) && Intrinsics3.m34262b(this.overridePreSetFilters, rawDataV1.overridePreSetFilters) && Intrinsics3.m34262b(this.preSetFilters, rawDataV1.preSetFilters) && Intrinsics3.m34262b(this.overrideCustomFilters, rawDataV1.overrideCustomFilters) && Intrinsics3.m34262b(this.customFilters, rawDataV1.customFilters) && Intrinsics3.m34262b(this.dnsFilters, rawDataV1.dnsFilters) && Intrinsics3.m34262b(this.overrideDnsFilters, rawDataV1.overrideDnsFilters) && Intrinsics3.m34262b(this.dnsServerId, rawDataV1.dnsServerId) && Intrinsics3.m34262b(this.stealthModeLevel, rawDataV1.stealthModeLevel) && Intrinsics3.m34262b(this.disabledApps, rawDataV1.disabledApps) && Intrinsics3.m34262b(this.browsingSecurityEnabled, rawDataV1.browsingSecurityEnabled) && Intrinsics3.m34262b(this.overrideUserRules, rawDataV1.overrideUserRules) && Intrinsics3.m34262b(this.userRules, rawDataV1.userRules) && Intrinsics3.m34262b(this.overrideDnsUserRules, rawDataV1.overrideDnsUserRules) && Intrinsics3.m34262b(this.dnsUserRules, rawDataV1.dnsUserRules) && Intrinsics3.m34262b(this.allowListRules, rawDataV1.allowListRules) && Intrinsics3.m34262b(this.disableYoutubePlayer, rawDataV1.disableYoutubePlayer) && Intrinsics3.m34262b(this.disableIntegration, rawDataV1.disableIntegration) && Intrinsics3.m34262b(this.disableSecurityRelatedFeatures, rawDataV1.disableSecurityRelatedFeatures) && Intrinsics3.m34262b(this.disablePauseProtection, rawDataV1.disablePauseProtection) && Intrinsics3.m34262b(this.simplifiedUiMode, rawDataV1.simplifiedUiMode);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getDisableSecurityRelatedFeatures() {
        return this.disableSecurityRelatedFeatures;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getDisableYoutubePlayer() {
        return this.disableYoutubePlayer;
    }

    /* JADX INFO: renamed from: h */
    public final List<String> m33230h() {
        return this.disabledApps;
    }

    public int hashCode() {
        String str = this.license;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.overridePreSetFilters;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<PreSetFilterMeta> list = this.preSetFilters;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.overrideCustomFilters;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<CustomFilterMeta> list2 = this.customFilters;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<DnsFilterMeta> list3 = this.dnsFilters;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool3 = this.overrideDnsFilters;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.dnsServerId;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.stealthModeLevel;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list4 = this.disabledApps;
        int iHashCode10 = (iHashCode9 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Boolean bool4 = this.browsingSecurityEnabled;
        int iHashCode11 = (iHashCode10 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.overrideUserRules;
        int iHashCode12 = (iHashCode11 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        List<String> list5 = this.userRules;
        int iHashCode13 = (iHashCode12 + (list5 == null ? 0 : list5.hashCode())) * 31;
        Boolean bool6 = this.overrideDnsUserRules;
        int iHashCode14 = (iHashCode13 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        List<String> list6 = this.dnsUserRules;
        int iHashCode15 = (iHashCode14 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<String> list7 = this.allowListRules;
        int iHashCode16 = (iHashCode15 + (list7 == null ? 0 : list7.hashCode())) * 31;
        Boolean bool7 = this.disableYoutubePlayer;
        int iHashCode17 = (iHashCode16 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.disableIntegration;
        int iHashCode18 = (iHashCode17 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.disableSecurityRelatedFeatures;
        int iHashCode19 = (iHashCode18 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Boolean bool10 = this.disablePauseProtection;
        int iHashCode20 = (iHashCode19 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Boolean bool11 = this.simplifiedUiMode;
        return iHashCode20 + (bool11 != null ? bool11.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final List<DnsFilterMeta> m33231i() {
        return this.dnsFilters;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Integer getDnsServerId() {
        return this.dnsServerId;
    }

    /* JADX INFO: renamed from: k */
    public final List<String> m33233k() {
        return this.dnsUserRules;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getLicense() {
        return this.license;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getOverrideCustomFilters() {
        return this.overrideCustomFilters;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Boolean getOverrideDnsFilters() {
        return this.overrideDnsFilters;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getOverrideDnsUserRules() {
        return this.overrideDnsUserRules;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Boolean getOverridePreSetFilters() {
        return this.overridePreSetFilters;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Boolean getOverrideUserRules() {
        return this.overrideUserRules;
    }

    /* JADX INFO: renamed from: r */
    public final List<PreSetFilterMeta> m33240r() {
        return this.preSetFilters;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Boolean getSimplifiedUiMode() {
        return this.simplifiedUiMode;
    }

    @Override // p381k.RawData, p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        super.serialize(view);
        String str = this.license;
        if (str != null) {
            view.mo13997e("license", str);
        }
        Boolean bool = this.overridePreSetFilters;
        if (bool != null) {
            view.mo14007o("cb_filter_default_override", bool);
        }
        List<PreSetFilterMeta> list = this.preSetFilters;
        if (list != null) {
            view.mo14008p("cb_filter_default", list);
        }
        Boolean bool2 = this.overrideCustomFilters;
        if (bool2 != null) {
            view.mo14007o("cb_filter_custom_override", bool2);
        }
        List<CustomFilterMeta> list2 = this.customFilters;
        if (list2 != null) {
            view.mo14008p("cb_filter_custom", list2);
        }
        List<DnsFilterMeta> list3 = this.dnsFilters;
        if (list3 != null) {
            view.mo14008p("dns_filter_list", list3);
        }
        Boolean bool3 = this.overrideDnsFilters;
        if (bool3 != null) {
            view.mo14007o("dns_filter_list_override", bool3);
        }
        Integer num = this.dnsServerId;
        if (num != null) {
            view.mo14002j("dns_server_id", Integer.valueOf(num.intValue()));
        }
        Integer num2 = this.stealthModeLevel;
        if (num2 != null) {
            view.mo14002j("stealth_mode", Integer.valueOf(num2.intValue()));
        }
        List<String> list4 = this.disabledApps;
        if (list4 != null) {
            view.mo14000h("disabled_apps", list4, b.f36173e);
        }
        Boolean bool4 = this.browsingSecurityEnabled;
        if (bool4 != null) {
            view.mo14007o("browsing_security", bool4);
        }
        Boolean bool5 = this.overrideUserRules;
        if (bool5 != null) {
            view.mo14007o("user_rules_override", bool5);
        }
        List<String> list5 = this.userRules;
        if (list5 != null) {
            view.mo14000h("user_rules", list5, c.f36174e);
        }
        Boolean bool6 = this.overrideDnsUserRules;
        if (bool6 != null) {
            view.mo14007o("dns_user_rules_override", bool6);
        }
        List<String> list6 = this.dnsUserRules;
        if (list6 != null) {
            view.mo14000h("dns_user_rules", list6, d.f36175e);
        }
        List<String> list7 = this.allowListRules;
        if (list7 != null) {
            view.mo14000h("allowlist_rules", list7, e.f36176e);
        }
        Boolean bool7 = this.disableYoutubePlayer;
        if (bool7 != null) {
            view.mo14007o("disable_youtube_feature", bool7);
        }
        Boolean bool8 = this.disableIntegration;
        if (bool8 != null) {
            view.mo14007o("disable_integration_feature", bool8);
        }
        Boolean bool9 = this.disableSecurityRelatedFeatures;
        if (bool9 != null) {
            view.mo14007o("disable_security_related_features", bool9);
        }
        Boolean bool10 = this.disablePauseProtection;
        if (bool10 != null) {
            view.mo14007o("disable_pause_protection_feature", bool10);
        }
        Boolean bool11 = this.simplifiedUiMode;
        if (bool11 != null) {
            view.mo14007o("simplified_ui_mode", bool11);
        }
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Integer getStealthModeLevel() {
        return this.stealthModeLevel;
    }

    public String toString() {
        return "RawDataV1(license=" + this.license + ", overridePreSetFilters=" + this.overridePreSetFilters + ", preSetFilters=" + this.preSetFilters + ", overrideCustomFilters=" + this.overrideCustomFilters + ", customFilters=" + this.customFilters + ", dnsFilters=" + this.dnsFilters + ", overrideDnsFilters=" + this.overrideDnsFilters + ", dnsServerId=" + this.dnsServerId + ", stealthModeLevel=" + this.stealthModeLevel + ", disabledApps=" + this.disabledApps + ", browsingSecurityEnabled=" + this.browsingSecurityEnabled + ", overrideUserRules=" + this.overrideUserRules + ", userRules=" + this.userRules + ", overrideDnsUserRules=" + this.overrideDnsUserRules + ", dnsUserRules=" + this.dnsUserRules + ", allowListRules=" + this.allowListRules + ", disableYoutubePlayer=" + this.disableYoutubePlayer + ", disableIntegration=" + this.disableIntegration + ", disableSecurityRelatedFeatures=" + this.disableSecurityRelatedFeatures + ", disablePauseProtection=" + this.disablePauseProtection + ", simplifiedUiMode=" + this.simplifiedUiMode + ")";
    }

    /* JADX INFO: renamed from: u */
    public final List<String> m33243u() {
        return this.userRules;
    }

    public /* synthetic */ RawDataV1(String str, Boolean bool, List list, Boolean bool2, List list2, List list3, Boolean bool3, Integer num, Integer num2, List list4, Boolean bool4, Boolean bool5, List list5, Boolean bool6, List list6, List list7, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : bool2, (i10 & 16) != 0 ? null : list2, (i10 & 32) != 0 ? null : list3, (i10 & 64) != 0 ? null : bool3, (i10 & 128) != 0 ? null : num, (i10 & 256) != 0 ? null : num2, (i10 & 512) != 0 ? null : list4, (i10 & 1024) != 0 ? null : bool4, (i10 & 2048) != 0 ? null : bool5, (i10 & 4096) != 0 ? null : list5, (i10 & 8192) != 0 ? null : bool6, (i10 & 16384) != 0 ? null : list6, (i10 & 32768) != 0 ? null : list7, (i10 & 65536) != 0 ? null : bool7, (i10 & 131072) != 0 ? null : bool8, (i10 & 262144) != 0 ? null : bool9, (i10 & 524288) != 0 ? null : bool10, (i10 & 1048576) != 0 ? null : bool11);
    }

    public RawDataV1(String str, Boolean bool, List<PreSetFilterMeta> list, Boolean bool2, List<CustomFilterMeta> list2, List<DnsFilterMeta> list3, Boolean bool3, Integer num, Integer num2, List<String> list4, Boolean bool4, Boolean bool5, List<String> list5, Boolean bool6, List<String> list6, List<String> list7, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11) {
        super(1, null);
        this.license = str;
        this.overridePreSetFilters = bool;
        this.preSetFilters = list;
        this.overrideCustomFilters = bool2;
        this.customFilters = list2;
        this.dnsFilters = list3;
        this.overrideDnsFilters = bool3;
        this.dnsServerId = num;
        this.stealthModeLevel = num2;
        this.disabledApps = list4;
        this.browsingSecurityEnabled = bool4;
        this.overrideUserRules = bool5;
        this.userRules = list5;
        this.overrideDnsUserRules = bool6;
        this.dnsUserRules = list6;
        this.allowListRules = list7;
        this.disableYoutubePlayer = bool7;
        this.disableIntegration = bool8;
        this.disableSecurityRelatedFeatures = bool9;
        this.disablePauseProtection = bool10;
        this.simplifiedUiMode = bool11;
    }
}
