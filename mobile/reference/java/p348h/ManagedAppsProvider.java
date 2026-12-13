package p348h;

import java.util.List;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: h.l, reason: use source file name */
/* JADX INFO: compiled from: ManagedAppsProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Lh/l;", "", "", "withAdGuard", "", "Lh/d$d;", "a", "(Z)Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ManagedAppsProvider {

    /* JADX INFO: renamed from: h.l$a */
    /* JADX INFO: compiled from: ManagedAppsProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ List m29432a(ManagedAppsProvider managedAppsProvider, boolean z9, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideManagedAppsSync");
            }
            if ((i10 & 1) != 0) {
                z9 = true;
            }
            return managedAppsProvider.mo29372a(z9);
        }
    }

    /* JADX INFO: renamed from: a */
    List<AppsProvider.d> mo29372a(boolean withAdGuard);
}
