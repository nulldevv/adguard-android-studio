package io.sentry.android.core.internal.threaddump;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.sentry.android.core.internal.threaddump.b, reason: use source file name */
/* JADX INFO: compiled from: Lines.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Lines {

    /* JADX INFO: renamed from: a */
    public final ArrayList<? extends Line> f14689a;

    /* JADX INFO: renamed from: b */
    public final int f14690b = 0;

    /* JADX INFO: renamed from: c */
    public final int f14691c;

    /* JADX INFO: renamed from: d */
    public int f14692d;

    public Lines(ArrayList<? extends Line> arrayList) {
        this.f14689a = arrayList;
        this.f14691c = arrayList.size();
    }

    /* JADX INFO: renamed from: c */
    public static Lines m16792c(BufferedReader bufferedReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return new Lines(arrayList);
            }
            i9++;
            arrayList.add(new Line(i9, line));
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m16793a() {
        return this.f14692d < this.f14691c;
    }

    /* JADX INFO: renamed from: b */
    public Line m16794b() {
        int i9 = this.f14692d;
        if (i9 < this.f14690b || i9 >= this.f14691c) {
            return null;
        }
        ArrayList<? extends Line> arrayList = this.f14689a;
        this.f14692d = i9 + 1;
        return arrayList.get(i9);
    }

    /* JADX INFO: renamed from: d */
    public void m16795d() {
        this.f14692d--;
    }
}
