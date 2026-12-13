package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p131N0.PlusState;
import p234X3.JsonSerializable2;
import p234X3.JsonSerializer2;
import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.M, reason: use source file name */
/* JADX INFO: compiled from: PlusSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR.\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\r\u0010\u0012\"\u0004\b\u000b\u0010\u0013¨\u0006\u0015"}, m34209d2 = {"LE1/M;", "LE1/L;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;LX3/c;)V", "LN0/k;", DateTokenConverter.CONVERTER_KEY, "(LN0/k;)LN0/k;", "a", "Lo4/b;", "b", "LX3/c;", "value", "c", "LN0/k;", "()LN0/k;", "(LN0/k;)V", "cachedState", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PlusSettingsStorageImpl implements PlusSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusState cachedState;

    /* JADX INFO: renamed from: E1.M$a */
    /* JADX INFO: compiled from: PlusSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "LN0/k;", "a", "(Ljava/lang/String;)LN0/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, PlusState> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PlusState invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (PlusState) PlusSettingsStorageImpl.this.jsonSerializer.mo13517b(it, PlusState.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: E1.M$b */
    /* JADX INFO: compiled from: PlusSettingsStorageImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<JsonSerializable2, String> {
        public b(Object obj) {
            super(1, obj, JsonSerializer2.class, "serialize", "serialize(Lcom/adguard/mobile/multikit/common/serialization/json/JsonSerializable;)Ljava/lang/String;", 0);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            return ((JsonSerializer2) this.receiver).mo13518c(p10);
        }
    }

    public PlusSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p042E1.PlusSettingsStorage
    /* JADX INFO: renamed from: a */
    public void mo2338a(PlusState plusState) {
        PlusState plusStateM2341d = plusState != null ? m2341d(plusState) : null;
        String strMo13518c = plusStateM2341d != null ? this.jsonSerializer.mo13518c(plusStateM2341d) : null;
        PreferencesAdapter preferencesAdapter = this.prefsAdapter;
        StorageKey2 storageKey2 = StorageKey2.PlusCachedState;
        if (Intrinsics3.m34262b(preferencesAdapter.mo9392n(storageKey2, null), strMo13518c)) {
            return;
        }
        this.prefsAdapter.mo9387i(storageKey2, plusStateM2341d, new b(this.jsonSerializer));
    }

    @Override // p042E1.PlusSettingsStorage
    /* JADX INFO: renamed from: b */
    public PlusState mo2339b() {
        return (PlusState) this.prefsAdapter.mo9381c(StorageKey2.PlusCachedState, this.cachedState, new a());
    }

    /* JADX INFO: renamed from: d */
    public final PlusState m2341d(PlusState plusState) {
        PlusState cachedPaid;
        if ((plusState instanceof PlusState.d) || (plusState instanceof PlusState.Free) || (plusState instanceof PlusState.ExpiredTrial) || (plusState instanceof PlusState.ExpiredLicense)) {
            return PlusState.d.f7213e;
        }
        if (plusState instanceof PlusState.Trial) {
            cachedPaid = new PlusState.CachedTrial(((PlusState.Trial) plusState).getExpirationDate());
        } else if (plusState instanceof PlusState.CachedTrial) {
            cachedPaid = new PlusState.CachedTrial(((PlusState.CachedTrial) plusState).getExpirationDate());
        } else if (plusState instanceof PlusState.PastDueSubscription) {
            cachedPaid = new PlusState.CachedPaid(((PlusState.PastDueSubscription) plusState).getLicenseKey());
        } else if (plusState instanceof PlusState.PaidSubscription) {
            cachedPaid = new PlusState.CachedPaid(((PlusState.PaidSubscription) plusState).getLicenseKey());
        } else if (plusState instanceof PlusState.PaidLicense) {
            cachedPaid = new PlusState.CachedPaid(((PlusState.PaidLicense) plusState).getLicenseKey());
        } else {
            if (!(plusState instanceof PlusState.CachedPaid)) {
                return PlusState.t.f7274e;
            }
            cachedPaid = new PlusState.CachedPaid(((PlusState.CachedPaid) plusState).getLicenseKey());
        }
        return cachedPaid;
    }
}
