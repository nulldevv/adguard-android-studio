package p042E1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.StringNumberConversions;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializer2;
import p280b4.ObjectValueMapDeserializers2;
import p280b4.ObjectValueMapSerializer;
import p320e4.StorageKey;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p430o4.PreferencesAdapter;
import p449q1.LocalizationInfo;
import p488t7.InterfaceC10177a;
import p528x3.MapExtensions;
import p546z1.LocalizationsStorageKey;
import p546z1.LocalizationsStorageKey2;
import p546z1.LocalizationsStorageKey3;
import p546z1.StorageKey2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E1.I, reason: use source file name */
/* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0011\u0018\u0000 <2\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0004\u0018\u0001`\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0004\u0018\u0001`\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ+\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0004\u0018\u0001`\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ/\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0004\u0018\u0001`\r0\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0004\u0018\u0001`\r0\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J3\u0010\u0017\u001a\u00020\u00162\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r0\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u0019\u001a\u00020\u00162\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r0\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J3\u0010\u001a\u001a\u00020\u00162\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r0\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0018J3\u0010\u001b\u001a\u00020\u00162\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r0\nH\u0016¢\u0006\u0004\b\u001b\u0010\u0018J3\u0010\u001c\u001a\u00020\u00162\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r0\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0018J-\u0010\u001d\u001a \u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001d\u0010\u0013J-\u0010\u001e\u001a \u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001e\u0010\u0013J\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u001fH\u0002¢\u0006\u0004\b\"\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&RP\u0010+\u001a>\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r0'j\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R.\u00108\u001a\u0004\u0018\u00010\b2\b\u00102\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R.\u0010;\u001a\u0004\u0018\u00010\b2\b\u00102\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b \u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107¨\u0006="}, m34209d2 = {"LE1/I;", "LE1/F;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;LX3/c;)V", "", "id", "", "", "Lq1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "P0", "(I)Ljava/util/Map;", "j0", "W2", "Y2", "()Ljava/util/Map;", "a3", "newLocalizations", "Le7/E;", "i3", "(Ljava/util/Map;)V", "Z2", "d3", "f3", "g3", "X2", "b3", "", "g", "()Ljava/util/List;", "f", "a", "Lo4/b;", "b", "LX3/c;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "c", "Ljava/util/HashMap;", "prefsLocalizationsCache", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "filtersSynchronizer", "e", "tagsSynchronizer", "value", "Ljava/lang/Integer;", "h3", "()Ljava/lang/Integer;", "j3", "(Ljava/lang/Integer;)V", "localizationUpdateCounter", "e3", "c3", "dnsLocalizationUpdateCounter", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LocalizationSettingsStorageImpl implements LocalizationSettingsStorage {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f1464i = LoggerFactory.f756a.m1215b(Reflection.m34216b(LocalizationSettingsStorage.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HashMap<String, Map<String, LocalizationInfo>> prefsLocalizationsCache;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Object filtersSynchronizer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Object tagsSynchronizer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Integer localizationUpdateCounter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Integer dnsLocalizationUpdateCounter;

    /* JADX INFO: renamed from: E1.I$b */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "it", "", "Lq1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "a", "(Ljava/lang/String;)Ljava/util/Map;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, Map<String, ? extends LocalizationInfo>> {

        /* JADX INFO: renamed from: E1.I$b$a */
        /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "Lq1/a;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo>> {

            /* JADX INFO: renamed from: e */
            public static final a f1473e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<LocalizationInfo> invoke() {
                return LocalizationInfo.INSTANCE;
            }
        }

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, LocalizationInfo> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (Map) LocalizationSettingsStorageImpl.this.jsonSerializer.mo13517b(it, new ObjectValueMapDeserializers2(a.f1473e));
        }
    }

    /* JADX INFO: renamed from: E1.I$c */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "it", "", "Lq1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "a", "(Ljava/lang/String;)Ljava/util/Map;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, Map<String, ? extends LocalizationInfo>> {

        /* JADX INFO: renamed from: E1.I$c$a */
        /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "Lq1/a;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo>> {

            /* JADX INFO: renamed from: e */
            public static final a f1475e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<LocalizationInfo> invoke() {
                return LocalizationInfo.INSTANCE;
            }
        }

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, LocalizationInfo> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (Map) LocalizationSettingsStorageImpl.this.jsonSerializer.mo13517b(it, new ObjectValueMapDeserializers2(a.f1475e));
        }
    }

    /* JADX INFO: renamed from: E1.I$d */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "json", "", "Lq1/a;", "a", "(Ljava/lang/String;)Ljava/util/Map;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, Map<String, ? extends LocalizationInfo>> {

        /* JADX INFO: renamed from: E1.I$d$a */
        /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "Lq1/a;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo>> {

            /* JADX INFO: renamed from: e */
            public static final a f1477e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<LocalizationInfo> invoke() {
                return LocalizationInfo.INSTANCE;
            }
        }

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, LocalizationInfo> invoke(String json) {
            Intrinsics3.m34267g(json, "json");
            return (Map) LocalizationSettingsStorageImpl.this.jsonSerializer.mo13517b(json, new ObjectValueMapDeserializers2(a.f1477e));
        }
    }

    /* JADX INFO: renamed from: E1.I$e */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "json", "", "Lq1/a;", "a", "(Ljava/lang/String;)Ljava/util/Map;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, Map<String, ? extends LocalizationInfo>> {

        /* JADX INFO: renamed from: E1.I$e$a */
        /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "Lq1/a;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo>> {

            /* JADX INFO: renamed from: e */
            public static final a f1479e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<LocalizationInfo> invoke() {
                return LocalizationInfo.INSTANCE;
            }
        }

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, LocalizationInfo> invoke(String json) {
            Intrinsics3.m34267g(json, "json");
            return (Map) LocalizationSettingsStorageImpl.this.jsonSerializer.mo13517b(json, new ObjectValueMapDeserializers2(a.f1479e));
        }
    }

    /* JADX INFO: renamed from: E1.I$f */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "it", "", "Lq1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "a", "(Ljava/lang/String;)Ljava/util/Map;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, Map<String, ? extends LocalizationInfo>> {

        /* JADX INFO: renamed from: E1.I$f$a */
        /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "Lq1/a;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo>> {

            /* JADX INFO: renamed from: e */
            public static final a f1481e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<LocalizationInfo> invoke() {
                return LocalizationInfo.INSTANCE;
            }
        }

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, LocalizationInfo> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (Map) LocalizationSettingsStorageImpl.this.jsonSerializer.mo13517b(it, new ObjectValueMapDeserializers2(a.f1481e));
        }
    }

    /* JADX INFO: renamed from: E1.I$g */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"", Action.KEY_ATTRIBUTE, "", "", "Lq1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "info", "Le7/E;", "a", "(Ljava/lang/Integer;Ljava/util/Map;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<Integer, Map<String, ? extends LocalizationInfo>, Unit> {

        /* JADX INFO: renamed from: E1.I$g$a */
        /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "Lq1/a;", "info", "a", "(Ljava/util/Map;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Map<String, ? extends LocalizationInfo>, String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LocalizationSettingsStorageImpl f1483e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LocalizationSettingsStorageImpl localizationSettingsStorageImpl) {
                super(1);
                this.f1483e = localizationSettingsStorageImpl;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(Map<String, LocalizationInfo> info) {
                Intrinsics3.m34267g(info, "info");
                return this.f1483e.jsonSerializer.mo13518c(new ObjectValueMapSerializer(info));
            }
        }

        public g() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m2318a(Integer key, Map<String, LocalizationInfo> info) {
            Intrinsics3.m34267g(key, "key");
            Intrinsics3.m34267g(info, "info");
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(info.size()));
            Iterator<T> it = info.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(StringsJVM.m8982E((String) entry.getKey(), "_", "-", false, 4, null), entry.getValue());
            }
            LocalizationsStorageKey localizationsStorageKey = new LocalizationsStorageKey(key.intValue());
            LocalizationSettingsStorageImpl localizationSettingsStorageImpl = LocalizationSettingsStorageImpl.this;
            localizationSettingsStorageImpl.prefsAdapter.mo9387i(localizationsStorageKey, linkedHashMap, new a(localizationSettingsStorageImpl));
            localizationSettingsStorageImpl.prefsLocalizationsCache.put(localizationsStorageKey.getValue(), linkedHashMap);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Map<String, ? extends LocalizationInfo> map) {
            m2318a(num, map);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: E1.I$h */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "Lq1/a;", "info", "a", "(Ljava/util/Map;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<Map<String, ? extends LocalizationInfo>, String> {
        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Map<String, LocalizationInfo> info) {
            Intrinsics3.m34267g(info, "info");
            return LocalizationSettingsStorageImpl.this.jsonSerializer.mo13518c(new ObjectValueMapSerializer(info));
        }
    }

    /* JADX INFO: renamed from: E1.I$i */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"", Action.KEY_ATTRIBUTE, "", "", "Lq1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "info", "Le7/E;", "a", "(Ljava/lang/Integer;Ljava/util/Map;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<Integer, Map<String, ? extends LocalizationInfo>, Unit> {

        /* JADX INFO: renamed from: E1.I$i$a */
        /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "Lq1/a;", "info", "a", "(Ljava/util/Map;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Map<String, ? extends LocalizationInfo>, String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LocalizationSettingsStorageImpl f1486e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LocalizationSettingsStorageImpl localizationSettingsStorageImpl) {
                super(1);
                this.f1486e = localizationSettingsStorageImpl;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(Map<String, LocalizationInfo> info) {
                Intrinsics3.m34267g(info, "info");
                return this.f1486e.jsonSerializer.mo13518c(new ObjectValueMapSerializer(info));
            }
        }

        public i() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m2321a(Integer key, Map<String, LocalizationInfo> info) {
            Intrinsics3.m34267g(key, "key");
            Intrinsics3.m34267g(info, "info");
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(info.size()));
            Iterator<T> it = info.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(StringsJVM.m8982E((String) entry.getKey(), "_", "-", false, 4, null), entry.getValue());
            }
            LocalizationsStorageKey3 localizationsStorageKey3 = new LocalizationsStorageKey3(key.intValue());
            LocalizationSettingsStorageImpl localizationSettingsStorageImpl = LocalizationSettingsStorageImpl.this;
            localizationSettingsStorageImpl.prefsAdapter.mo9387i(localizationsStorageKey3, linkedHashMap, new a(localizationSettingsStorageImpl));
            localizationSettingsStorageImpl.prefsLocalizationsCache.put(localizationsStorageKey3.getValue(), linkedHashMap);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Map<String, ? extends LocalizationInfo> map) {
            m2321a(num, map);
            return Unit.f31232a;
        }
    }

    public LocalizationSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
        this.prefsLocalizationsCache = new HashMap<>();
        this.filtersSynchronizer = new Object();
        this.tagsSynchronizer = new Object();
    }

    /* JADX INFO: renamed from: h */
    public static final void m2304h(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics3.m34267g(tmp0, "$tmp0");
        tmp0.mo40893invoke(obj, obj2);
    }

    /* JADX INFO: renamed from: i */
    public static final void m2305i(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics3.m34267g(tmp0, "$tmp0");
        tmp0.mo40893invoke(obj, obj2);
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: P0 */
    public Map<String, LocalizationInfo> mo2283P0(int id) {
        LocalizationsStorageKey2 localizationsStorageKey2 = new LocalizationsStorageKey2(id);
        Map<String, LocalizationInfo> map = (Map) this.prefsAdapter.mo9381c(localizationsStorageKey2, this.prefsLocalizationsCache.get(localizationsStorageKey2.getValue()), new c());
        if (map == null) {
            return null;
        }
        this.prefsLocalizationsCache.put(localizationsStorageKey2.getValue(), map);
        return map;
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: W2 */
    public Map<String, LocalizationInfo> mo2284W2(int id) {
        LocalizationsStorageKey localizationsStorageKey = new LocalizationsStorageKey(id);
        Map<String, LocalizationInfo> map = (Map) this.prefsAdapter.mo9381c(localizationsStorageKey, this.prefsLocalizationsCache.get(localizationsStorageKey.getValue()), new b());
        if (map == null) {
            return null;
        }
        this.prefsLocalizationsCache.put(localizationsStorageKey.getValue(), map);
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0038 A[SYNTHETIC] */
    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: X2 */
    public Map<Integer, Map<String, LocalizationInfo>> mo2285X2() {
        Tuples tuplesM27680a;
        Set<StorageKey> setMo9384f = this.prefsAdapter.mo9384f();
        ArrayList<StorageKey> arrayList = new ArrayList();
        for (Object obj : setMo9384f) {
            if (StringsJVM.m8988K(((StorageKey) obj).getValue(), "filter_", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (StorageKey storageKey : arrayList) {
            Integer numM8974m = StringNumberConversions.m8974m(Strings2.m9021Q0(storageKey.getValue(), "filter_", null, 2, null));
            if (numM8974m != null) {
                Map map = (Map) this.prefsAdapter.mo9381c(storageKey, null, new d());
                if (map == null) {
                    f1464i.error("Failed to get filters language localization info " + storageKey);
                } else {
                    tuplesM27680a = Tuples3.m27680a(numM8974m, map);
                }
                if (tuplesM27680a != null) {
                    arrayList2.add(tuplesM27680a);
                }
            } else {
                f1464i.error("Failed to get filters localization info ID " + storageKey);
            }
            tuplesM27680a = null;
            if (tuplesM27680a != null) {
                arrayList2.add(tuplesM27680a);
            }
        }
        return MapExtensions.m39828b(Maps2.m28289s(arrayList2));
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: Y2 */
    public Map<Integer, Map<String, LocalizationInfo>> mo2286Y2() {
        LinkedHashMap linkedHashMap;
        synchronized (this.filtersSynchronizer) {
            List<Integer> listM2306f = m2306f();
            linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listM2306f, 10)), 16));
            for (Object obj : listM2306f) {
                linkedHashMap.put(obj, mo2283P0(((Number) obj).intValue()));
            }
        }
        return linkedHashMap;
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: Z2 */
    public void mo2287Z2(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations) {
        Intrinsics3.m34267g(newLocalizations, "newLocalizations");
        synchronized (this.tagsSynchronizer) {
            final i iVar = new i();
            newLocalizations.forEach(new BiConsumer() { // from class: E1.H
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    LocalizationSettingsStorageImpl.m2305i(iVar, obj, obj2);
                }
            });
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: a3 */
    public Map<Integer, Map<String, LocalizationInfo>> mo2288a3() {
        LinkedHashMap linkedHashMap;
        synchronized (this.tagsSynchronizer) {
            List<Integer> listM2307g = m2307g();
            linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listM2307g, 10)), 16));
            for (Object obj : listM2307g) {
                linkedHashMap.put(obj, mo2283P0(((Number) obj).intValue()));
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0038 A[SYNTHETIC] */
    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: b3 */
    public Map<Integer, Map<String, LocalizationInfo>> mo2289b3() {
        Tuples tuplesM27680a;
        Set<StorageKey> setMo9384f = this.prefsAdapter.mo9384f();
        ArrayList<StorageKey> arrayList = new ArrayList();
        for (Object obj : setMo9384f) {
            if (StringsJVM.m8988K(((StorageKey) obj).getValue(), "tag_", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (StorageKey storageKey : arrayList) {
            Integer numM8974m = StringNumberConversions.m8974m(Strings2.m9021Q0(storageKey.getValue(), "tag_", null, 2, null));
            if (numM8974m != null) {
                Map map = (Map) this.prefsAdapter.mo9381c(storageKey, null, new e());
                if (map == null) {
                    f1464i.error("Failed to get tags localization info " + storageKey);
                } else {
                    tuplesM27680a = Tuples3.m27680a(numM8974m, map);
                }
                if (tuplesM27680a != null) {
                    arrayList2.add(tuplesM27680a);
                }
            } else {
                f1464i.error("Failed to get tags localization info ID " + storageKey);
            }
            tuplesM27680a = null;
            if (tuplesM27680a != null) {
                arrayList2.add(tuplesM27680a);
            }
        }
        return MapExtensions.m39828b(Maps2.m28289s(arrayList2));
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: c3 */
    public void mo2290c3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.DnsLocalizationUpdateCounter, num);
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: d3 */
    public void mo2291d3(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations) {
        Intrinsics3.m34267g(newLocalizations, "newLocalizations");
        synchronized (this.tagsSynchronizer) {
            final g gVar = new g();
            newLocalizations.forEach(new BiConsumer() { // from class: E1.G
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    LocalizationSettingsStorageImpl.m2304h(gVar, obj, obj2);
                }
            });
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: e3 */
    public Integer mo2292e3() {
        return this.prefsAdapter.mo9386h(StorageKey2.DnsLocalizationUpdateCounter, this.dnsLocalizationUpdateCounter);
    }

    /* JADX INFO: renamed from: f */
    public final List<Integer> m2306f() {
        Set<StorageKey> setMo9384f = this.prefsAdapter.mo9384f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setMo9384f) {
            if (StringsJVM.m8988K(((StorageKey) obj).getValue(), "filter_", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer numM8974m = StringNumberConversions.m8974m(Strings2.m9021Q0(((StorageKey) it.next()).getValue(), "filter_", null, 2, null));
            if (numM8974m != null) {
                arrayList2.add(numM8974m);
            }
        }
        return arrayList2;
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: f3 */
    public void mo2293f3(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations) {
        Intrinsics3.m34267g(newLocalizations, "newLocalizations");
        synchronized (this.filtersSynchronizer) {
            try {
                Iterator<T> it = m2306f().iterator();
                while (it.hasNext()) {
                    this.prefsLocalizationsCache.remove(new LocalizationsStorageKey2(((Number) it.next()).intValue()).getValue());
                }
                mo2296i3(newLocalizations);
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final List<Integer> m2307g() {
        Set<StorageKey> setMo9384f = this.prefsAdapter.mo9384f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setMo9384f) {
            if (StringsJVM.m8988K(((StorageKey) obj).getValue(), "tag_", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer numM8974m = StringNumberConversions.m8974m(Strings2.m9021Q0(((StorageKey) it.next()).getValue(), "tag_", null, 2, null));
            if (numM8974m != null) {
                arrayList2.add(numM8974m);
            }
        }
        return arrayList2;
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: g3 */
    public void mo2294g3(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations) {
        Intrinsics3.m34267g(newLocalizations, "newLocalizations");
        synchronized (this.tagsSynchronizer) {
            try {
                List<Integer> listM2307g = m2307g();
                if (listM2307g != null) {
                    Iterator<T> it = listM2307g.iterator();
                    while (it.hasNext()) {
                        this.prefsLocalizationsCache.remove(new LocalizationsStorageKey3(((Number) it.next()).intValue()).getValue());
                    }
                }
                mo2287Z2(newLocalizations);
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: h3 */
    public Integer mo2295h3() {
        return this.prefsAdapter.mo9386h(StorageKey2.LocalizationUpdateCounter, this.localizationUpdateCounter);
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: i3 */
    public void mo2296i3(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations) {
        Intrinsics3.m34267g(newLocalizations, "newLocalizations");
        synchronized (this.filtersSynchronizer) {
            try {
                for (Map.Entry<Integer, ? extends Map<String, LocalizationInfo>> entry : newLocalizations.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    Map<String, LocalizationInfo> value = entry.getValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(value.size()));
                    for (Object obj : value.entrySet()) {
                        linkedHashMap.put(StringsJVM.m8982E((String) ((Map.Entry) obj).getKey(), "_", "-", false, 4, null), ((Map.Entry) obj).getValue());
                    }
                    LocalizationsStorageKey2 localizationsStorageKey2 = new LocalizationsStorageKey2(iIntValue);
                    this.prefsAdapter.mo9387i(localizationsStorageKey2, linkedHashMap, new h());
                    this.prefsLocalizationsCache.put(localizationsStorageKey2.getValue(), linkedHashMap);
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: j0 */
    public Map<String, LocalizationInfo> mo2297j0(int id) {
        LocalizationsStorageKey3 localizationsStorageKey3 = new LocalizationsStorageKey3(id);
        Map<String, LocalizationInfo> map = (Map) this.prefsAdapter.mo9381c(localizationsStorageKey3, this.prefsLocalizationsCache.get(localizationsStorageKey3.getValue()), new f());
        if (map == null) {
            return null;
        }
        this.prefsLocalizationsCache.put(localizationsStorageKey3.getValue(), map);
        return map;
    }

    @Override // p042E1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: j3 */
    public void mo2298j3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.LocalizationUpdateCounter, num);
    }
}
