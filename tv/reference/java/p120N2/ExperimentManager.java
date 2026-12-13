package p120N2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p070H6._Ranges;
import p197V7.Strings2;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N2.b, reason: use source file name */
/* JADX INFO: compiled from: ExperimentManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\"\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"¨\u0006$"}, m19802d2 = {"LN2/b;", "LN2/d;", "LN2/c;", "config", "LN2/e;", "storage", "<init>", "(LN2/c;LN2/e;)V", "", "slot", "", "a", "(I)Ljava/lang/String;", "", "c", "()Ljava/util/Map;", "LN2/i;", "response", "Lm6/E;", "b", "(LN2/i;)V", "experimentName", "variantName", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;)Z", "e", "()V", "LN2/c;", "LN2/e;", "LN2/a;", "Ljava/util/Map;", "assignments", "", "Ljava/util/Set;", "forcePinned", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ExperimentManager implements ExperimentSource {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f3773f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ExperimentManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ExperimentSlotConfig config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ExperimentStorage storage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public volatile Map<String, ExperimentAssignment> assignments;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Set<String> forcePinned;

    public ExperimentManager(ExperimentSlotConfig config, ExperimentStorage storage) {
        Intrinsics.m19859f(config, "config");
        Intrinsics.m19859f(storage, "storage");
        this.config = config;
        this.storage = storage;
        this.assignments = Maps2.m21986h();
        this.forcePinned = new LinkedHashSet();
        int iMo4522a = storage.mo4522a();
        if (iMo4522a == config.getVersion()) {
            m4516e();
            return;
        }
        f3773f.info("Slot config version changed (" + iMo4522a + " -> " + config.getVersion() + "), clearing assignments");
        storage.mo4526e();
        storage.mo4523b(config.getVersion());
    }

    @Override // p120N2.ExperimentSource
    /* JADX INFO: renamed from: a */
    public String mo4512a(int slot) {
        ExperimentAssignment experimentAssignment;
        ProductExperiment productExperimentM4517a = this.config.m4517a(slot);
        if (productExperimentM4517a == null || (experimentAssignment = this.assignments.get(productExperimentM4517a.getExperimentName())) == null) {
            return null;
        }
        return experimentAssignment.getVersionName();
    }

    @Override // p120N2.ExperimentSource
    /* JADX INFO: renamed from: b */
    public void mo4513b(SessionStartResponse response) {
        Intrinsics.m19859f(response, "response");
        Map<String, ExperimentAssignment> map = this.assignments;
        List<ProductExperiment> listM4518b = this.config.m4518b();
        ArrayList<ProductExperiment> arrayList = new ArrayList();
        for (Object obj : listM4518b) {
            ProductExperiment productExperiment = (ProductExperiment) obj;
            if (!map.containsKey(productExperiment.getExperimentName()) && !this.forcePinned.contains(productExperiment.getExperimentName())) {
                arrayList.add(obj);
            }
        }
        Map<String, ExperimentAssignment> mapM22001w = Maps2.m22001w(map);
        for (ProductExperiment productExperiment2 : arrayList) {
            int iM4519c = this.config.m4519c(productExperiment2.getExperimentName());
            String strM4521a = ExperimentSlotConfig.INSTANCE.m4521a(iM4519c);
            SessionStartVersionInfo sessionStartVersionInfo = response.m4535a().get(strM4521a);
            if (sessionStartVersionInfo == null) {
                f3773f.debug("No assignment for " + productExperiment2.getExperimentName() + " (slot " + strM4521a + "), using default");
            } else if (Intrinsics.m19854a(sessionStartVersionInfo.getExperimentName(), productExperiment2.getExperimentName())) {
                String strM7211s0 = Strings2.m7211s0(sessionStartVersionInfo.getVersionName(), productExperiment2.getExperimentName() + "-");
                if (productExperiment2.mo4530b(strM7211s0) == null) {
                    f3773f.warn("Unknown variant '" + strM7211s0 + "' (version_name='" + sessionStartVersionInfo.getVersionName() + "') for " + productExperiment2.getExperimentName() + ", not pinning");
                } else {
                    ExperimentAssignment experimentAssignment = new ExperimentAssignment(productExperiment2.getExperimentName(), sessionStartVersionInfo.getVersionName(), iM4519c);
                    mapM22001w.put(productExperiment2.getExperimentName(), experimentAssignment);
                    this.storage.mo4524c(experimentAssignment);
                    f3773f.info("Pinned " + productExperiment2.getExperimentName() + " -> " + sessionStartVersionInfo.getVersionName() + " (slot " + strM4521a + ")");
                }
            } else {
                f3773f.warn("Experiment name mismatch for " + strM4521a + ": expected " + productExperiment2.getExperimentName() + ", got " + sessionStartVersionInfo.getExperimentName());
            }
        }
        this.assignments = mapM22001w;
    }

    @Override // p120N2.ExperimentSource
    /* JADX INFO: renamed from: c */
    public Map<String, String> mo4514c() {
        List<ProductExperiment> listM4518b = this.config.m4518b();
        ArrayList<ProductExperiment> arrayList = new ArrayList();
        for (Object obj : listM4518b) {
            if (!this.assignments.containsKey(((ProductExperiment) obj).getExperimentName())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return Maps2.m21986h();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(arrayList, 10)), 16));
        for (ProductExperiment productExperiment : arrayList) {
            Tuples tuplesM21624a = Tuples3.m21624a(ExperimentSlotConfig.INSTANCE.m4521a(this.config.m4519c(productExperiment.getExperimentName())), productExperiment.getExperimentName());
            linkedHashMap.put(tuplesM21624a.m21610c(), tuplesM21624a.m21611d());
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4515d(String experimentName, String variantName) {
        Intrinsics.m19859f(experimentName, "experimentName");
        Intrinsics.m19859f(variantName, "variantName");
        int iM4519c = this.config.m4519c(experimentName);
        if (iM4519c < 0) {
            f3773f.warn("Cannot force-pin: experiment '" + experimentName + "' not found in slot config");
            return false;
        }
        String str = experimentName + "-" + variantName;
        ExperimentAssignment experimentAssignment = new ExperimentAssignment(experimentName, str, iM4519c);
        this.storage.mo4524c(experimentAssignment);
        this.forcePinned.add(experimentName);
        this.assignments = Maps2.m21994p(this.assignments, Tuples3.m21624a(experimentName, experimentAssignment));
        f3773f.info("Force-pinned " + experimentName + " -> " + str + " (slot " + iM4519c + ")");
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m4516e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ProductExperiment productExperiment : this.config.m4518b()) {
            ExperimentAssignment experimentAssignmentMo4525d = this.storage.mo4525d(this.config.m4519c(productExperiment.getExperimentName()));
            if (experimentAssignmentMo4525d != null && Intrinsics.m19854a(experimentAssignmentMo4525d.getExperimentName(), productExperiment.getExperimentName())) {
                linkedHashMap.put(experimentAssignmentMo4525d.getExperimentName(), experimentAssignmentMo4525d);
                f3773f.debug("Loaded pinned assignment: " + experimentAssignmentMo4525d.getExperimentName() + " -> " + experimentAssignmentMo4525d.getVersionName());
            }
        }
        this.assignments = linkedHashMap;
    }
}
