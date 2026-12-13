package io.sentry.android.core.internal.threaddump;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.sentry.android.core.internal.threaddump.b, reason: use source file name */
/* JADX INFO: compiled from: Lines.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Lines {

    /* JADX INFO: renamed from: a */
    public final ArrayList<? extends Line> f34541a;

    /* JADX INFO: renamed from: b */
    public final int f34542b = 0;

    /* JADX INFO: renamed from: c */
    public final int f34543c;

    /* JADX INFO: renamed from: d */
    public int f34544d;

    public Lines(ArrayList<? extends Line> arrayList) {
        this.f34541a = arrayList;
        this.f34543c = arrayList.size();
    }

    /* JADX INFO: renamed from: c */
    public static Lines m30972c(BufferedReader bufferedReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return new Lines(arrayList);
            }
            i10++;
            arrayList.add(new Line(i10, line));
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m30973a() {
        return this.f34544d < this.f34543c;
    }

    /* JADX INFO: renamed from: b */
    public Line m30974b() {
        int i10 = this.f34544d;
        if (i10 < this.f34542b || i10 >= this.f34543c) {
            return null;
        }
        ArrayList<? extends Line> arrayList = this.f34541a;
        this.f34544d = i10 + 1;
        return arrayList.get(i10);
    }

    /* JADX INFO: renamed from: d */
    public void m30975d() {
        this.f34544d--;
    }
}
