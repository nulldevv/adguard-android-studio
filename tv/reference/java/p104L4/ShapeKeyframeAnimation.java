package p104L4;

import android.graphics.Path;
import androidx.annotation.Nullable;
import java.util.List;
import p095K4.ShapeModifierContent;
import p140P4.ShapeData;
import p185U4.MiscUtils;
import p194V4.Keyframe;

/* JADX INFO: renamed from: L4.m, reason: use source file name */
/* JADX INFO: compiled from: ShapeKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeKeyframeAnimation extends BaseKeyframeAnimation<ShapeData, Path> {

    /* JADX INFO: renamed from: i */
    public final ShapeData f2981i;

    /* JADX INFO: renamed from: j */
    public final Path f2982j;

    /* JADX INFO: renamed from: k */
    public List<ShapeModifierContent> f2983k;

    public ShapeKeyframeAnimation(List<Keyframe<ShapeData>> list) {
        super(list);
        this.f2981i = new ShapeData();
        this.f2982j = new Path();
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Path mo3608i(Keyframe<ShapeData> keyframe, float f9) {
        this.f2981i.m5193c(keyframe.f5921b, keyframe.f5922c, f9);
        ShapeData shapeDataMo3359d = this.f2981i;
        List<ShapeModifierContent> list = this.f2983k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                shapeDataMo3359d = this.f2983k.get(size).mo3359d(shapeDataMo3359d);
            }
        }
        MiscUtils.m6566h(shapeDataMo3359d, this.f2982j);
        return this.f2982j;
    }

    /* JADX INFO: renamed from: q */
    public void m3648q(@Nullable List<ShapeModifierContent> list) {
        this.f2983k = list;
    }
}
