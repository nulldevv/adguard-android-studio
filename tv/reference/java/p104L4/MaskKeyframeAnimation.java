package p104L4;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p140P4.Mask;
import p140P4.ShapeData;

/* JADX INFO: renamed from: L4.h, reason: use source file name */
/* JADX INFO: compiled from: MaskKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class MaskKeyframeAnimation {

    /* JADX INFO: renamed from: a */
    public final List<BaseKeyframeAnimation<ShapeData, Path>> f2970a;

    /* JADX INFO: renamed from: b */
    public final List<BaseKeyframeAnimation<Integer, Integer>> f2971b;

    /* JADX INFO: renamed from: c */
    public final List<Mask> f2972c;

    public MaskKeyframeAnimation(List<Mask> list) {
        this.f2972c = list;
        this.f2970a = new ArrayList(list.size());
        this.f2971b = new ArrayList(list.size());
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.f2970a.add(list.get(i9).m5162b().mo4731m());
            this.f2971b.add(list.get(i9).m5163c().mo4731m());
        }
    }

    /* JADX INFO: renamed from: a */
    public List<BaseKeyframeAnimation<ShapeData, Path>> m3638a() {
        return this.f2970a;
    }

    /* JADX INFO: renamed from: b */
    public List<Mask> m3639b() {
        return this.f2972c;
    }

    /* JADX INFO: renamed from: c */
    public List<BaseKeyframeAnimation<Integer, Integer>> m3640c() {
        return this.f2971b;
    }
}
