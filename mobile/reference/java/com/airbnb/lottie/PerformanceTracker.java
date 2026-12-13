package com.airbnb.lottie;

import androidx.collection.ArraySet;
import androidx.core.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p246Y5.MeanCalculator;

/* JADX INFO: renamed from: com.airbnb.lottie.M, reason: use source file name */
/* JADX INFO: compiled from: PerformanceTracker.java */
/* JADX INFO: loaded from: classes2.dex */
public class PerformanceTracker {

    /* JADX INFO: renamed from: a */
    public boolean f25773a = false;

    /* JADX INFO: renamed from: b */
    public final Set<b> f25774b = new ArraySet();

    /* JADX INFO: renamed from: c */
    public final Map<String, MeanCalculator> f25775c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Comparator<Pair<String, Float>> f25776d = new a();

    /* JADX INFO: renamed from: com.airbnb.lottie.M$a */
    /* JADX INFO: compiled from: PerformanceTracker.java */
    public class a implements Comparator<Pair<String, Float>> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float fFloatValue = pair.second.floatValue();
            float fFloatValue2 = pair2.second.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.M$b */
    /* JADX INFO: compiled from: PerformanceTracker.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void m24611a(float f10);
    }

    /* JADX INFO: renamed from: a */
    public void m24608a(String str, float f10) {
        if (this.f25773a) {
            MeanCalculator meanCalculator = this.f25775c.get(str);
            if (meanCalculator == null) {
                meanCalculator = new MeanCalculator();
                this.f25775c.put(str, meanCalculator);
            }
            meanCalculator.m13849a(f10);
            if (str.equals("__container")) {
                Iterator<b> it = this.f25774b.iterator();
                while (it.hasNext()) {
                    it.next().m24611a(f10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24609b(boolean z9) {
        this.f25773a = z9;
    }
}
