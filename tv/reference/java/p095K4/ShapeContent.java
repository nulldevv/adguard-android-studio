package p095K4;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;
import p104L4.BaseKeyframeAnimation;
import p104L4.ShapeKeyframeAnimation;
import p140P4.ShapePath2;
import p140P4.ShapeTrimPath;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: K4.r, reason: use source file name */
/* JADX INFO: compiled from: ShapeContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeContent implements PathContent, BaseKeyframeAnimation.b {

    /* JADX INFO: renamed from: b */
    public final String f2757b;

    /* JADX INFO: renamed from: c */
    public final boolean f2758c;

    /* JADX INFO: renamed from: d */
    public final LottieDrawable f2759d;

    /* JADX INFO: renamed from: e */
    public final ShapeKeyframeAnimation f2760e;

    /* JADX INFO: renamed from: f */
    public boolean f2761f;

    /* JADX INFO: renamed from: a */
    public final Path f2756a = new Path();

    /* JADX INFO: renamed from: g */
    public final CompoundTrimPathContent f2762g = new CompoundTrimPathContent();

    public ShapeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapePath2 shapePath2) {
        this.f2757b = shapePath2.m5205b();
        this.f2758c = shapePath2.m5207d();
        this.f2759d = lottieDrawable;
        ShapeKeyframeAnimation shapeKeyframeAnimationMo4731m = shapePath2.m5206c().mo4731m();
        this.f2760e = shapeKeyframeAnimationMo4731m;
        baseLayer.m5458i(shapeKeyframeAnimationMo4731m);
        shapeKeyframeAnimationMo4731m.m3600a(this);
    }

    /* JADX INFO: renamed from: c */
    private void m3362c() {
        this.f2761f = false;
        this.f2759d.invalidateSelf();
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        m3362c();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[SYNTHETIC] */
    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
        ArrayList arrayList = null;
        for (int i9 = 0; i9 < list.size(); i9++) {
            Content content = list.get(i9);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m3367j() == ShapeTrimPath.a.SIMULTANEOUSLY) {
                    this.f2762g.m3334a(trimPathContent);
                    trimPathContent.m3363c(this);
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
        this.f2760e.m3648q(arrayList);
    }

    @Override // p095K4.PathContent
    public Path getPath() {
        if (this.f2761f) {
            return this.f2756a;
        }
        this.f2756a.reset();
        if (this.f2758c) {
            this.f2761f = true;
            return this.f2756a;
        }
        Path pathMo3607h = this.f2760e.mo3607h();
        if (pathMo3607h == null) {
            return this.f2756a;
        }
        this.f2756a.set(pathMo3607h);
        this.f2756a.setFillType(Path.FillType.EVEN_ODD);
        this.f2762g.m3335b(this.f2756a);
        this.f2761f = true;
        return this.f2756a;
    }
}
