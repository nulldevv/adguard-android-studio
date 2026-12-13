package p131O4;

import android.graphics.Path;
import java.util.List;
import p104L4.ShapeKeyframeAnimation;
import p140P4.ShapeData;
import p194V4.Keyframe;

/* JADX INFO: renamed from: O4.h, reason: use source file name */
/* JADX INFO: compiled from: AnimatableShapeValue.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableShapeValue extends BaseAnimatableValue<ShapeData, Path> {
    public AnimatableShapeValue(List<Keyframe<ShapeData>> list) {
        super(list);
    }

    @Override // p131O4.AnimatableValue
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShapeKeyframeAnimation mo4731m() {
        return new ShapeKeyframeAnimation(this.f3959a);
    }

    @Override // p131O4.BaseAnimatableValue, p131O4.AnimatableValue
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ boolean mo4730l() {
        return super.mo4730l();
    }

    @Override // p131O4.BaseAnimatableValue, p131O4.AnimatableValue
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ List mo4732n() {
        return super.mo4732n();
    }

    @Override // p131O4.BaseAnimatableValue
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
