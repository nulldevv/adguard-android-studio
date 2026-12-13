package p120N2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p197V7.Strings2;
import p323h3.StorageKey;
import p323h3.StorageKeyImpl;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N2.f, reason: use source file name */
/* JADX INFO: compiled from: ExperimentStorageImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"LN2/f;", "LN2/e;", "Lr3/b;", "preferences", "<init>", "(Lr3/b;)V", "", "a", "()I", "version", "Lm6/E;", "b", "(I)V", "slot", "LN2/a;", DateTokenConverter.CONVERTER_KEY, "(I)LN2/a;", "assignment", "c", "(LN2/a;)V", "e", "()V", "Lr3/b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ExperimentStorageImpl implements ExperimentStorage {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final StorageKey f3785c = new StorageKeyImpl("ab_slot_config_version");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter preferences;

    /* JADX INFO: renamed from: N2.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExperimentStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"LN2/f$a;", "", "<init>", "()V", "", "slot", "Lh3/c;", "b", "(I)Lh3/c;", "", "KEY_ASSIGNMENT_PREFIX", "Ljava/lang/String;", "KEY_SLOT_CONFIG_VERSION", "Lh3/c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final StorageKey m4528b(int slot) {
            return new StorageKeyImpl("ab_assignment_" + slot);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ExperimentStorageImpl(PreferencesAdapter preferences) {
        Intrinsics.m19859f(preferences, "preferences");
        this.preferences = preferences;
    }

    @Override // p120N2.ExperimentStorage
    /* JADX INFO: renamed from: a */
    public int mo4522a() {
        Integer numMo18795p = this.preferences.mo18795p(f3785c, -1);
        if (numMo18795p != null) {
            return numMo18795p.intValue();
        }
        return -1;
    }

    @Override // p120N2.ExperimentStorage
    /* JADX INFO: renamed from: b */
    public void mo4523b(int version) {
        this.preferences.mo18793n(f3785c, Integer.valueOf(version));
    }

    @Override // p120N2.ExperimentStorage
    /* JADX INFO: renamed from: c */
    public void mo4524c(ExperimentAssignment assignment) {
        Intrinsics.m19859f(assignment, "assignment");
        this.preferences.mo18797r(INSTANCE.m4528b(assignment.getSlot()), assignment.getExperimentName() + "|" + assignment.getVersionName());
    }

    @Override // p120N2.ExperimentStorage
    /* JADX INFO: renamed from: d */
    public ExperimentAssignment mo4525d(int slot) {
        String strMo18782c = this.preferences.mo18782c(INSTANCE.m4528b(slot), null);
        if (strMo18782c == null) {
            return null;
        }
        List listM7148D0 = Strings2.m7148D0(strMo18782c, new String[]{"|"}, false, 2, 2, null);
        if (listM7148D0.size() != 2) {
            return null;
        }
        return new ExperimentAssignment((String) listM7148D0.get(0), (String) listM7148D0.get(1), slot);
    }

    @Override // p120N2.ExperimentStorage
    /* JADX INFO: renamed from: e */
    public void mo4526e() {
        for (int i9 = 1; i9 < 4; i9++) {
            this.preferences.mo18797r(INSTANCE.m4528b(i9), null);
        }
    }
}
