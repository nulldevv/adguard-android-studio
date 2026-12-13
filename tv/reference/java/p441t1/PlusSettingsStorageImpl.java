package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p064H0.PlusState;
import p238a3.JsonSerializable2;
import p238a3.JsonSerializer2;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.M, reason: use source file name */
/* JADX INFO: compiled from: PlusSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR.\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\r\u0010\u0012\"\u0004\b\u000b\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"Lt1/M;", "Lt1/L;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;La3/c;)V", "LH0/i;", DateTokenConverter.CONVERTER_KEY, "(LH0/i;)LH0/i;", "a", "Lr3/b;", "b", "La3/c;", "value", "c", "LH0/i;", "()LH0/i;", "(LH0/i;)V", "cachedState", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PlusSettingsStorageImpl implements PlusSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusState cachedState;

    /* JADX INFO: renamed from: t1.M$a */
    /* JADX INFO: compiled from: PlusSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "LH0/i;", "a", "(Ljava/lang/String;)LH0/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, PlusState> {
        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PlusState invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (PlusState) PlusSettingsStorageImpl.this.jsonSerializer.mo8706a(it, PlusState.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: t1.M$b */
    /* JADX INFO: compiled from: PlusSettingsStorageImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<JsonSerializable2, String> {
        public b(Object obj) {
            super(1, obj, JsonSerializer2.class, "serialize", "serialize(Lcom/adguard/mobile/multikit/common/serialization/json/JsonSerializable;)Ljava/lang/String;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 p9) {
            Intrinsics.m19859f(p9, "p0");
            return ((JsonSerializer2) this.receiver).mo8708c(p9);
        }
    }

    public PlusSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p441t1.PlusSettingsStorage
    /* JADX INFO: renamed from: a */
    public void mo24365a(PlusState plusState) {
        PlusState plusStateM24368d = plusState != null ? m24368d(plusState) : null;
        String strMo8708c = plusStateM24368d != null ? this.jsonSerializer.mo8708c(plusStateM24368d) : null;
        PreferencesAdapter preferencesAdapter = this.prefsAdapter;
        StorageKey2 storageKey2 = StorageKey2.PlusCachedState;
        if (Intrinsics.m19854a(preferencesAdapter.mo18782c(storageKey2, null), strMo8708c)) {
            return;
        }
        this.prefsAdapter.mo18798s(storageKey2, plusStateM24368d, new b(this.jsonSerializer));
    }

    @Override // p441t1.PlusSettingsStorage
    /* JADX INFO: renamed from: b */
    public PlusState mo24366b() {
        return (PlusState) this.prefsAdapter.mo18794o(StorageKey2.PlusCachedState, this.cachedState, new a());
    }

    /* JADX INFO: renamed from: d */
    public final PlusState m24368d(PlusState plusState) {
        PlusState cachedPaid;
        if ((plusState instanceof PlusState.d) || (plusState instanceof PlusState.Free) || (plusState instanceof PlusState.ExpiredTrial) || (plusState instanceof PlusState.ExpiredLicense)) {
            return PlusState.d.f1793e;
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
                return PlusState.t.f1854e;
            }
            cachedPaid = new PlusState.CachedPaid(((PlusState.CachedPaid) plusState).getLicenseKey());
        }
        return cachedPaid;
    }
}
