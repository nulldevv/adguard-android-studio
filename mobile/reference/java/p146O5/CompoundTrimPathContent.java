package p146O5;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p246Y5.Utils2;

/* JADX INFO: renamed from: O5.b, reason: use source file name */
/* JADX INFO: compiled from: CompoundTrimPathContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class CompoundTrimPathContent {

    /* JADX INFO: renamed from: a */
    public final List<TrimPathContent> f7817a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public void m9247a(TrimPathContent trimPathContent) {
        this.f7817a.add(trimPathContent);
    }

    /* JADX INFO: renamed from: b */
    public void m9248b(Path path) {
        for (int size = this.f7817a.size() - 1; size >= 0; size--) {
            Utils2.m13862b(path, this.f7817a.get(size));
        }
    }
}
