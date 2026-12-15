package H8;

import kotlin.jvm.internal.p;

/** ArrayMap.kt */
public final class d$b extends f7.b {
    public int j;
    public final d k;

    public d$b(d value) {
        this.k = value;
        this.j = -1;
    }

    public void a() {
        int number;
        do {
            number = this.j + 1;
            this.j = number;
        } while (number < d.c(this.k).length && d.c(this.k)[this.j] == null);

        if (this.j >= d.c(this.k).length) {
            this.b();
        } else {
            Object value = d.c(this.k)[this.j];
            p.e(value, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            this.c(value);
        }
    }
}
