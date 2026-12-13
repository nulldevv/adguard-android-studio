package p095K4;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p185U4.Utils2;

/* JADX INFO: renamed from: K4.b, reason: use source file name */
/* JADX INFO: compiled from: CompoundTrimPathContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class CompoundTrimPathContent {

    /* JADX INFO: renamed from: a */
    public final List<TrimPathContent> f2643a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public void m3334a(TrimPathContent trimPathContent) {
        this.f2643a.add(trimPathContent);
    }

    /* JADX INFO: renamed from: b */
    public void m3335b(Path path) {
        for (int size = this.f2643a.size() - 1; size >= 0; size--) {
            Utils2.m6571b(path, this.f2643a.get(size));
        }
    }
}
