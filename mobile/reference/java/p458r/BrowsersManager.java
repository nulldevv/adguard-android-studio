package p458r;

import java.util.List;
import p334f7.Collections4;
import p334f7._Collections;
import p530x5.AssetsProvider;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: r.a, reason: use source file name */
/* JADX INFO: compiled from: BrowsersManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, m34209d2 = {"Lr/a;", "", "<init>", "()V", "", "packageName", "", "a", "(Ljava/lang/String;)Z", "", "Ljava/util/List;", "packageNames", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BrowsersManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<String> packageNames;

    public BrowsersManager() {
        List<String> listM39881e = AssetsProvider.f41761a.m39881e("/preset/browsers.txt", true);
        this.packageNames = listM39881e != null ? _Collections.m28183Q0(listM39881e) : null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m37695a(String packageName) {
        List<String> list;
        return (packageName == null || (list = this.packageNames) == null || Collections4.m28623l(list, packageName, 0, 0, 6, null) < 0) ? false : true;
    }
}
