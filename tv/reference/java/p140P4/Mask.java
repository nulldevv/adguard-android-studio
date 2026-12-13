package p140P4;

import p131O4.AnimatableIntegerValue;
import p131O4.AnimatableShapeValue;

/* JADX INFO: renamed from: P4.h, reason: use source file name */
/* JADX INFO: compiled from: Mask.java */
/* JADX INFO: loaded from: classes2.dex */
public class Mask {

    /* JADX INFO: renamed from: a */
    public final a f4384a;

    /* JADX INFO: renamed from: b */
    public final AnimatableShapeValue f4385b;

    /* JADX INFO: renamed from: c */
    public final AnimatableIntegerValue f4386c;

    /* JADX INFO: renamed from: d */
    public final boolean f4387d;

    /* JADX INFO: renamed from: P4.h$a */
    /* JADX INFO: compiled from: Mask.java */
    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(a aVar, AnimatableShapeValue animatableShapeValue, AnimatableIntegerValue animatableIntegerValue, boolean z9) {
        this.f4384a = aVar;
        this.f4385b = animatableShapeValue;
        this.f4386c = animatableIntegerValue;
        this.f4387d = z9;
    }

    /* JADX INFO: renamed from: a */
    public a m5161a() {
        return this.f4384a;
    }

    /* JADX INFO: renamed from: b */
    public AnimatableShapeValue m5162b() {
        return this.f4385b;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableIntegerValue m5163c() {
        return this.f4386c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m5164d() {
        return this.f4387d;
    }
}
