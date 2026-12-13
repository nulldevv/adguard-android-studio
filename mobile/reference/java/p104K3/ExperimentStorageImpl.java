package p104K3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p139N8.Strings2;
import p320e4.StorageKey;
import p320e4.StorageKeyImpl;
import p430o4.PreferencesAdapter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K3.f, reason: use source file name */
/* JADX INFO: compiled from: ExperimentStorageImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00072\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LK3/f;", "LK3/e;", "Lo4/b;", "preferences", "<init>", "(Lo4/b;)V", "", "b", "()I", "version", "Le7/E;", "c", "(I)V", "slot", "LK3/a;", DateTokenConverter.CONVERTER_KEY, "(I)LK3/a;", "assignment", "a", "(LK3/a;)V", "e", "()V", "Lo4/b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExperimentStorageImpl implements ExperimentStorage {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final StorageKey f6101c = new StorageKeyImpl("ab_slot_config_version");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter preferences;

    /* JADX INFO: renamed from: K3.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExperimentStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LK3/f$a;", "", "<init>", "()V", "", "slot", "Le4/c;", "b", "(I)Le4/c;", "", "KEY_ASSIGNMENT_PREFIX", "Ljava/lang/String;", "KEY_SLOT_CONFIG_VERSION", "Le4/c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final StorageKey m7175b(int slot) {
            return new StorageKeyImpl("ab_assignment_" + slot);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ExperimentStorageImpl(PreferencesAdapter preferences) {
        Intrinsics3.m34267g(preferences, "preferences");
        this.preferences = preferences;
    }

    @Override // p104K3.ExperimentStorage
    /* JADX INFO: renamed from: a */
    public void mo7169a(ExperimentAssignment assignment) {
        Intrinsics3.m34267g(assignment, "assignment");
        this.preferences.mo9388j(INSTANCE.m7175b(assignment.getSlot()), assignment.getExperimentName() + "|" + assignment.getVersionName());
    }

    @Override // p104K3.ExperimentStorage
    /* JADX INFO: renamed from: b */
    public int mo7170b() {
        Integer numMo9386h = this.preferences.mo9386h(f6101c, -1);
        if (numMo9386h != null) {
            return numMo9386h.intValue();
        }
        return -1;
    }

    @Override // p104K3.ExperimentStorage
    /* JADX INFO: renamed from: c */
    public void mo7171c(int version) {
        this.preferences.mo9398t(f6101c, Integer.valueOf(version));
    }

    @Override // p104K3.ExperimentStorage
    /* JADX INFO: renamed from: d */
    public ExperimentAssignment mo7172d(int slot) {
        String strMo9392n = this.preferences.mo9392n(INSTANCE.m7175b(slot), null);
        if (strMo9392n == null) {
            return null;
        }
        List listM9002D0 = Strings2.m9002D0(strMo9392n, new String[]{"|"}, false, 2, 2, null);
        if (listM9002D0.size() != 2) {
            return null;
        }
        return new ExperimentAssignment((String) listM9002D0.get(0), (String) listM9002D0.get(1), slot);
    }

    @Override // p104K3.ExperimentStorage
    /* JADX INFO: renamed from: e */
    public void mo7173e() {
        for (int i10 = 1; i10 < 4; i10++) {
            this.preferences.mo9388j(INSTANCE.m7175b(i10), null);
        }
    }
}
