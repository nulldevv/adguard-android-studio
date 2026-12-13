package p196T5;

import p186S5.AnimatableIntegerValue;
import p186S5.AnimatableShapeValue;

/* JADX INFO: renamed from: T5.h, reason: use source file name */
/* JADX INFO: compiled from: Mask.java */
/* JADX INFO: loaded from: classes2.dex */
public class Mask {

    /* JADX INFO: renamed from: a */
    public final a f10052a;

    /* JADX INFO: renamed from: b */
    public final AnimatableShapeValue f10053b;

    /* JADX INFO: renamed from: c */
    public final AnimatableIntegerValue f10054c;

    /* JADX INFO: renamed from: d */
    public final boolean f10055d;

    /* JADX INFO: renamed from: T5.h$a */
    /* JADX INFO: compiled from: Mask.java */
    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(a aVar, AnimatableShapeValue animatableShapeValue, AnimatableIntegerValue animatableIntegerValue, boolean z9) {
        this.f10052a = aVar;
        this.f10053b = animatableShapeValue;
        this.f10054c = animatableIntegerValue;
        this.f10055d = z9;
    }

    /* JADX INFO: renamed from: a */
    public a m11564a() {
        return this.f10052a;
    }

    /* JADX INFO: renamed from: b */
    public AnimatableShapeValue m11565b() {
        return this.f10053b;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableIntegerValue m11566c() {
        return this.f10054c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m11567d() {
        return this.f10055d;
    }
}
