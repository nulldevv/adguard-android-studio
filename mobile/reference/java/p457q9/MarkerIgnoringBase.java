package p457q9;

import p435o9.Logger4;

/* JADX INFO: renamed from: q9.d, reason: use source file name */
/* JADX INFO: compiled from: MarkerIgnoringBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MarkerIgnoringBase extends NamedLoggerBase implements Logger4 {
    @Override // p457q9.NamedLoggerBase, p435o9.Logger4
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    public String toString() {
        return getClass().getName() + "(" + getName() + ")";
    }
}
