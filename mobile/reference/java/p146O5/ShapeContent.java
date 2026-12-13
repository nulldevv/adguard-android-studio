package p146O5;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;
import p156P5.BaseKeyframeAnimation;
import p156P5.ShapeKeyframeAnimation;
import p196T5.ShapePath2;
import p196T5.ShapeTrimPath;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: O5.r, reason: use source file name */
/* JADX INFO: compiled from: ShapeContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeContent implements PathContent, BaseKeyframeAnimation.b {

    /* JADX INFO: renamed from: b */
    public final String f7931b;

    /* JADX INFO: renamed from: c */
    public final boolean f7932c;

    /* JADX INFO: renamed from: d */
    public final LottieDrawable f7933d;

    /* JADX INFO: renamed from: e */
    public final ShapeKeyframeAnimation f7934e;

    /* JADX INFO: renamed from: f */
    public boolean f7935f;

    /* JADX INFO: renamed from: a */
    public final Path f7930a = new Path();

    /* JADX INFO: renamed from: g */
    public final CompoundTrimPathContent f7936g = new CompoundTrimPathContent();

    public ShapeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapePath2 shapePath2) {
        this.f7931b = shapePath2.m11608b();
        this.f7932c = shapePath2.m11610d();
        this.f7933d = lottieDrawable;
        ShapeKeyframeAnimation shapeKeyframeAnimationMo10827m = shapePath2.m11609c().mo10827m();
        this.f7934e = shapeKeyframeAnimationMo10827m;
        baseLayer.m11806i(shapeKeyframeAnimationMo10827m);
        shapeKeyframeAnimationMo10827m.m9613a(this);
    }

    /* JADX INFO: renamed from: c */
    private void m9275c() {
        this.f7935f = false;
        this.f7933d.invalidateSelf();
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        m9275c();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[SYNTHETIC] */
    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            Content content = list.get(i10);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m9280j() == ShapeTrimPath.a.SIMULTANEOUSLY) {
                    this.f7936g.m9247a(trimPathContent);
                    trimPathContent.m9276c(this);
                } else if (!(content instanceof ShapeModifierContent)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((ShapeModifierContent) content);
                }
            } else if (!(content instanceof ShapeModifierContent)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((ShapeModifierContent) content);
            }
        }
        this.f7934e.m9661q(arrayList);
    }

    @Override // p146O5.PathContent
    public Path getPath() {
        if (this.f7935f) {
            return this.f7930a;
        }
        this.f7930a.reset();
        if (this.f7932c) {
            this.f7935f = true;
            return this.f7930a;
        }
        Path pathMo9620h = this.f7934e.mo9620h();
        if (pathMo9620h == null) {
            return this.f7930a;
        }
        this.f7930a.set(pathMo9620h);
        this.f7930a.setFillType(Path.FillType.EVEN_ODD);
        this.f7936g.m9248b(this.f7930a);
        this.f7935f = true;
        return this.f7930a;
    }
}
