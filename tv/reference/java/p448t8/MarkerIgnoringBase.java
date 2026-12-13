package p448t8;

import p428r8.Logger4;

/* JADX INFO: renamed from: t8.d, reason: use source file name */
/* JADX INFO: compiled from: MarkerIgnoringBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MarkerIgnoringBase extends NamedLoggerBase implements Logger4 {
    @Override // p448t8.NamedLoggerBase, p428r8.Logger4
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    public String toString() {
        return getClass().getName() + "(" + getName() + ")";
    }
}
