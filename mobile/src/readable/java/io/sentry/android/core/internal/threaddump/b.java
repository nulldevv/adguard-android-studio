package io.sentry.android.core.internal.threaddump;

import java.io.BufferedReader;
import java.util.ArrayList;

/** Lines.java */
public final class b {
    public final ArrayList a;
    public final int b;
    public final int c;
    public int d;

    public b(ArrayList arrayList) {
        this.a = arrayList;
        this.b = 0;
        this.c = arrayList.size();
    }

    public static b c(BufferedReader bufferedReader) throws java.io.IOException {
        ArrayList arrayList = new ArrayList();
        int number = 0;

        while (true) {
            String text = bufferedReader.readLine();
            if (text == null) {
                return new b(arrayList);
            }

            arrayList.add(new a(++number, text));
        }
    }

    public boolean a() {
        boolean flag = this.d < this.c;

        return flag;
    }

    public a b() {
        int number = this.d;
        if (number >= this.b && number < this.c) {
            ArrayList arrayList = this.a;
            this.d = number + 1;
            return (a)arrayList.get(number);
        } else {
            return null;
        }
    }

    public void d() {
        this.d--;
    }
}
