package p156P5;

import android.graphics.Path;
import androidx.annotation.Nullable;
import java.util.List;
import p146O5.ShapeModifierContent;
import p196T5.ShapeData;
import p246Y5.MiscUtils;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: P5.m, reason: use source file name */
/* JADX INFO: compiled from: ShapeKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeKeyframeAnimation extends BaseKeyframeAnimation<ShapeData, Path> {

    /* JADX INFO: renamed from: i */
    public final ShapeData f8366i;

    /* JADX INFO: renamed from: j */
    public final Path f8367j;

    /* JADX INFO: renamed from: k */
    public List<ShapeModifierContent> f8368k;

    public ShapeKeyframeAnimation(List<Keyframe<ShapeData>> list) {
        super(list);
        this.f8366i = new ShapeData();
        this.f8367j = new Path();
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Path mo9621i(Keyframe<ShapeData> keyframe, float f10) {
        this.f8366i.m11596c(keyframe.f12708b, keyframe.f12709c, f10);
        ShapeData shapeDataMo9272d = this.f8366i;
        List<ShapeModifierContent> list = this.f8368k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                shapeDataMo9272d = this.f8368k.get(size).mo9272d(shapeDataMo9272d);
            }
        }
        MiscUtils.m13857h(shapeDataMo9272d, this.f8367j);
        return this.f8367j;
    }

    /* JADX INFO: renamed from: q */
    public void m9661q(@Nullable List<ShapeModifierContent> list) {
        this.f8368k = list;
    }
}
