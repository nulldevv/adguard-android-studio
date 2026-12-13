package p042E1;

import java.util.Map;
import p234X3.JsonSerializer2;
import p280b4.PrimitiveValueMapDeserializer;
import p280b4.PrimitiveValueMapSerializer;
import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.b0, reason: use source file name */
/* JADX INFO: compiled from: WidgetSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bRF\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\b\u0010\u0011\"\u0004\b\n\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"LE1/b0;", "LE1/a0;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;LX3/c;)V", "a", "Lo4/b;", "b", "LX3/c;", "", "", "value", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "widgetAlpha", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class WidgetSettingsStorageImpl implements WidgetSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Map<Integer, Integer> widgetAlpha;

    /* JADX INFO: renamed from: E1.b0$a */
    /* JADX INFO: compiled from: WidgetSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "", "a", "(Ljava/lang/String;)Ljava/util/Map;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, Map<Integer, ? extends Integer>> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, Integer> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (Map) WidgetSettingsStorageImpl.this.jsonSerializer.mo13517b(it, PrimitiveValueMapDeserializer.INSTANCE.m15536b());
        }
    }

    /* JADX INFO: renamed from: E1.b0$b */
    /* JADX INFO: compiled from: WidgetSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "map", "", "a", "(Ljava/util/Map;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Map<Integer, ? extends Integer>, String> {
        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Map<Integer, Integer> map) {
            Intrinsics3.m34267g(map, "map");
            return WidgetSettingsStorageImpl.this.jsonSerializer.mo13518c(PrimitiveValueMapSerializer.INSTANCE.m15546a(map));
        }
    }

    public WidgetSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p042E1.WidgetSettingsStorage
    /* JADX INFO: renamed from: a */
    public Map<Integer, Integer> mo2524a() {
        return (Map) this.prefsAdapter.mo9381c(StorageKey2.WidgetAlpha, this.widgetAlpha, new a());
    }

    @Override // p042E1.WidgetSettingsStorage
    /* JADX INFO: renamed from: b */
    public void mo2525b(Map<Integer, Integer> map) {
        this.prefsAdapter.mo9387i(StorageKey2.WidgetAlpha, map, new b());
    }
}
