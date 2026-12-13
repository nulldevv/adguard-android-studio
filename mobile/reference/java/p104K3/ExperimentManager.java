package p104K3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K3.b, reason: use source file name */
/* JADX INFO: compiled from: ExperimentManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 R\"\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020!0\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010%¨\u0006'"}, m34209d2 = {"LK3/b;", "LK3/d;", "LK3/c;", "config", "LK3/e;", "storage", "<init>", "(LK3/c;LK3/e;)V", "", "experimentName", "LK3/h;", "e", "(Ljava/lang/String;)LK3/h;", "", "slot", "a", "(I)Ljava/lang/String;", "", "b", "()Ljava/util/Map;", "LK3/i;", "response", "Le7/E;", "c", "(LK3/i;)V", "variantName", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;)Z", "f", "()V", "LK3/c;", "LK3/e;", "LK3/a;", "Ljava/util/Map;", "assignments", "", "Ljava/util/Set;", "forcePinned", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExperimentManager implements ExperimentSource {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f6089f = LoggerFactory.f756a.m1215b(Reflection.m34216b(ExperimentManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ExperimentSlotConfig config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ExperimentStorage storage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public volatile Map<String, ExperimentAssignment> assignments;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Set<String> forcePinned;

    public ExperimentManager(ExperimentSlotConfig config, ExperimentStorage storage) {
        Intrinsics3.m34267g(config, "config");
        Intrinsics3.m34267g(storage, "storage");
        this.config = config;
        this.storage = storage;
        this.assignments = Maps2.m28278h();
        this.forcePinned = new LinkedHashSet();
        int iMo7170b = storage.mo7170b();
        if (iMo7170b == config.getVersion()) {
            m7162f();
            return;
        }
        f6089f.info("Slot config version changed (" + iMo7170b + " -> " + config.getVersion() + "), clearing assignments");
        storage.mo7173e();
        storage.mo7171c(config.getVersion());
    }

    @Override // p104K3.ExperimentSource
    /* JADX INFO: renamed from: a */
    public String mo7157a(int slot) {
        ExperimentAssignment experimentAssignment;
        ProductExperiment productExperimentM7164b = this.config.m7164b(slot);
        if (productExperimentM7164b == null || (experimentAssignment = this.assignments.get(productExperimentM7164b.getExperimentName())) == null) {
            return null;
        }
        return experimentAssignment.getVersionName();
    }

    @Override // p104K3.ExperimentSource
    /* JADX INFO: renamed from: b */
    public Map<String, String> mo7158b() {
        List<ProductExperiment> listM7165c = this.config.m7165c();
        ArrayList<ProductExperiment> arrayList = new ArrayList();
        for (Object obj : listM7165c) {
            if (!this.assignments.containsKey(((ProductExperiment) obj).getExperimentName())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return Maps2.m28278h();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(arrayList, 10)), 16));
        for (ProductExperiment productExperiment : arrayList) {
            Tuples tuplesM27680a = Tuples3.m27680a(ExperimentSlotConfig.INSTANCE.m7168a(this.config.m7166d(productExperiment.getExperimentName())), productExperiment.getExperimentName());
            linkedHashMap.put(tuplesM27680a.m27666c(), tuplesM27680a.m27667d());
        }
        return linkedHashMap;
    }

    @Override // p104K3.ExperimentSource
    /* JADX INFO: renamed from: c */
    public void mo7159c(SessionStartResponse response) {
        Intrinsics3.m34267g(response, "response");
        Map<String, ExperimentAssignment> map = this.assignments;
        List<ProductExperiment> listM7165c = this.config.m7165c();
        ArrayList<ProductExperiment> arrayList = new ArrayList();
        for (Object obj : listM7165c) {
            ProductExperiment productExperiment = (ProductExperiment) obj;
            if (!map.containsKey(productExperiment.getExperimentName()) && !this.forcePinned.contains(productExperiment.getExperimentName())) {
                arrayList.add(obj);
            }
        }
        Map<String, ExperimentAssignment> mapM28293w = Maps2.m28293w(map);
        for (ProductExperiment productExperiment2 : arrayList) {
            int iM7166d = this.config.m7166d(productExperiment2.getExperimentName());
            String strM7168a = ExperimentSlotConfig.INSTANCE.m7168a(iM7166d);
            SessionStartVersionInfo sessionStartVersionInfo = response.m7178a().get(strM7168a);
            if (sessionStartVersionInfo == null) {
                f6089f.debug("No assignment for " + productExperiment2.getExperimentName() + " (slot " + strM7168a + "), using default");
            } else if (Intrinsics3.m34262b(sessionStartVersionInfo.getExperimentName(), productExperiment2.getExperimentName())) {
                String strM9065s0 = Strings2.m9065s0(sessionStartVersionInfo.getVersionName(), productExperiment2.getExperimentName() + "-");
                if (productExperiment2.mo614b(strM9065s0) == null) {
                    f6089f.warn("Unknown variant '" + strM9065s0 + "' (version_name='" + sessionStartVersionInfo.getVersionName() + "') for " + productExperiment2.getExperimentName() + ", not pinning");
                } else {
                    ExperimentAssignment experimentAssignment = new ExperimentAssignment(productExperiment2.getExperimentName(), sessionStartVersionInfo.getVersionName(), iM7166d);
                    mapM28293w.put(productExperiment2.getExperimentName(), experimentAssignment);
                    this.storage.mo7169a(experimentAssignment);
                    f6089f.info("Pinned " + productExperiment2.getExperimentName() + " -> " + sessionStartVersionInfo.getVersionName() + " (slot " + strM7168a + ")");
                }
            } else {
                f6089f.warn("Experiment name mismatch for " + strM7168a + ": expected " + productExperiment2.getExperimentName() + ", got " + sessionStartVersionInfo.getExperimentName());
            }
        }
        this.assignments = mapM28293w;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m7160d(String experimentName, String variantName) {
        Intrinsics3.m34267g(experimentName, "experimentName");
        Intrinsics3.m34267g(variantName, "variantName");
        int iM7166d = this.config.m7166d(experimentName);
        if (iM7166d < 0) {
            f6089f.warn("Cannot force-pin: experiment '" + experimentName + "' not found in slot config");
            return false;
        }
        String str = experimentName + "-" + variantName;
        ExperimentAssignment experimentAssignment = new ExperimentAssignment(experimentName, str, iM7166d);
        this.storage.mo7169a(experimentAssignment);
        this.forcePinned.add(experimentName);
        this.assignments = Maps2.m28284n(this.assignments, Tuples3.m27680a(experimentName, experimentAssignment));
        f6089f.info("Force-pinned " + experimentName + " -> " + str + " (slot " + iM7166d + ")");
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final ProductExperimentVariant m7161e(String experimentName) {
        ProductExperiment productExperimentM7163a;
        Intrinsics3.m34267g(experimentName, "experimentName");
        ExperimentAssignment experimentAssignment = this.assignments.get(experimentName);
        if (experimentAssignment == null || (productExperimentM7163a = this.config.m7163a(experimentName)) == null) {
            return null;
        }
        return productExperimentM7163a.mo614b(Strings2.m9065s0(experimentAssignment.getVersionName(), experimentName + "-"));
    }

    /* JADX INFO: renamed from: f */
    public final void m7162f() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ProductExperiment productExperiment : this.config.m7165c()) {
            ExperimentAssignment experimentAssignmentMo7172d = this.storage.mo7172d(this.config.m7166d(productExperiment.getExperimentName()));
            if (experimentAssignmentMo7172d != null && Intrinsics3.m34262b(experimentAssignmentMo7172d.getExperimentName(), productExperiment.getExperimentName())) {
                linkedHashMap.put(experimentAssignmentMo7172d.getExperimentName(), experimentAssignmentMo7172d);
                f6089f.debug("Loaded pinned assignment: " + experimentAssignmentMo7172d.getExperimentName() + " -> " + experimentAssignmentMo7172d.getVersionName());
            }
        }
        this.assignments = linkedHashMap;
    }
}
