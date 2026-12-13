package p156P5;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p196T5.Mask;
import p196T5.ShapeData;

/* JADX INFO: renamed from: P5.h, reason: use source file name */
/* JADX INFO: compiled from: MaskKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class MaskKeyframeAnimation {

    /* JADX INFO: renamed from: a */
    public final List<BaseKeyframeAnimation<ShapeData, Path>> f8355a;

    /* JADX INFO: renamed from: b */
    public final List<BaseKeyframeAnimation<Integer, Integer>> f8356b;

    /* JADX INFO: renamed from: c */
    public final List<Mask> f8357c;

    public MaskKeyframeAnimation(List<Mask> list) {
        this.f8357c = list;
        this.f8355a = new ArrayList(list.size());
        this.f8356b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f8355a.add(list.get(i10).m11565b().mo10827m());
            this.f8356b.add(list.get(i10).m11566c().mo10827m());
        }
    }

    /* JADX INFO: renamed from: a */
    public List<BaseKeyframeAnimation<ShapeData, Path>> m9651a() {
        return this.f8355a;
    }

    /* JADX INFO: renamed from: b */
    public List<Mask> m9652b() {
        return this.f8357c;
    }

    /* JADX INFO: renamed from: c */
    public List<BaseKeyframeAnimation<Integer, Integer>> m9653c() {
        return this.f8356b;
    }
}
