package com.airbnb.lottie;

import Q4.e;
import U4.d;
import U4.g;
import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.M;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/** LottieComposition.java */
public class h {
    public final M a = new M();
    public final HashSet b = new HashSet();
    public Map c;
    public Map d;
    public Map e;
    public List f;
    public SparseArrayCompat g;
    public LongSparseArray h;
    public List i;
    public Rect j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public int o = 0;

    public void a(String string2) {
        U4.d.c((String)string2);
        this.b.add(string2);
    }

    public Rect b() {
        return this.j;
    }

    public SparseArrayCompat c() {
        return this.g;
    }

    public float d() {
        return (long)(this.e() / this.m * 1000.0f);
    }

    public float e() {
        return this.l - this.k;
    }

    public float f() {
        return this.l;
    }

    public Map g() {
        return this.e;
    }

    public float h(float f3) {
        return U4.g.i(this.k, this.l, f3);
    }

    public float i() {
        return this.m;
    }

    public Map j() {
        return this.d;
    }

    public List k() {
        return this.i;
    }

    public N4.h l(String string2) {
        int n2 = this.f.size();
        for (int i3 = 0; i3 < n2; ++i3) {
            N4.h h3 = (N4.h)this.f.get(i3);
            if (!h3.a(string2)) continue;
            return h3;
        }
        return null;
    }

    public int m() {
        return this.o;
    }

    public M n() {
        return this.a;
    }

    public List o(String string2) {
        return (List)this.c.get(string2);
    }

    public float p() {
        return this.k;
    }

    public boolean q() {
        return this.n;
    }

    public void r(int n2) {
        this.o += n2;
    }

    public void s(Rect rect, float f3, float f4, float f5, List list, LongSparseArray longSparseArray, Map map2, Map map3, SparseArrayCompat sparseArrayCompat, Map map4, List list2) {
        this.j = rect;
        this.k = f3;
        this.l = f4;
        this.m = f5;
        this.i = list;
        this.h = longSparseArray;
        this.c = map2;
        this.d = map3;
        this.g = sparseArrayCompat;
        this.e = map4;
        this.f = list2;
    }

    public e t(long l2) {
        return (e)this.h.get(l2);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("LottieComposition:\n");
        Iterator iterator2 = this.i.iterator();
        while (iterator2.hasNext()) {
            stringBuilder.append(((e)iterator2.next()).y("\t"));
        }
        return stringBuilder.toString();
    }

    public void u(boolean bl) {
        this.n = bl;
    }

    public void v(boolean bl) {
        this.a.b(bl);
    }
}
