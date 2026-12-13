package p186S5;

import android.graphics.Path;
import java.util.List;
import p156P5.ShapeKeyframeAnimation;
import p196T5.ShapeData;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: S5.h, reason: use source file name */
/* JADX INFO: compiled from: AnimatableShapeValue.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableShapeValue extends BaseAnimatableValue<ShapeData, Path> {
    public AnimatableShapeValue(List<Keyframe<ShapeData>> list) {
        super(list);
    }

    @Override // p186S5.AnimatableValue
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShapeKeyframeAnimation mo10827m() {
        return new ShapeKeyframeAnimation(this.f9400a);
    }

    @Override // p186S5.BaseAnimatableValue, p186S5.AnimatableValue
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ boolean mo10826l() {
        return super.mo10826l();
    }

    @Override // p186S5.BaseAnimatableValue, p186S5.AnimatableValue
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ List mo10828n() {
        return super.mo10828n();
    }

    @Override // p186S5.BaseAnimatableValue
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
