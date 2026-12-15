package l6;

import X5.f;
import androidx.lifecycle.e;
import java.util.concurrent.atomic.AtomicReference;

/** PublishSubject.java */
public final class a extends c {
    public static final l6.a$a[] j = new l6.a$a[0];
    public static final l6.a$a[] k = new l6.a$a[0];
    public final AtomicReference e = new AtomicReference(k);
    public Throwable i;

    public static a l() {
        return new a();
    }

    public void a() {
        Object value = this.e.get();
        l6.a$a[] values = j;
        if (value != values) {
            values = (l6.a$a[])this.e.getAndSet(values);
            int number = values.length;

            for (int index = 0; index < number; index++) {
                values[index].b();
            }
        }
    }

    public void b(Y5.b value) {
        if (this.e.get() == j) {
            value.dispose();
        }
    }

    public void c(Object value) {
        h6.a.b(value, "onNext called with a null value.");
        l6.a$a[] values = (l6.a$a[])this.e.get();
        int number = values.length;

        for (int index = 0; index < number; index++) {
            values[index].f(value);
        }
    }

    public void j(f value) {
        l6.a$a value2 = new l6.a$a(value, this);
        value.b(value2);
        if (this.k(value2)) {
            if (value2.a()) {
                this.m(value2);
            }
        } else {
            Throwable error = this.i;
            if (error != null) {
                value.onError(error);
            } else {
                value.a();
            }
        }
    }

    public boolean k(l6.a$a value) {
        l6.a$a[] values;
        l6.a$a[] values2;
        do {
            values2 = (l6.a$a[])this.e.get();
            if (values2 == j) {
                return false;
            }

            int number = values2.length;
            values = new l6.a$a[number + 1];
            System.arraycopy(values2, 0, values, 0, number);
            values[number] = value;
        } while (!androidx.lifecycle.e.a(this.e, values2, values));

        return true;
    }

    public void m(l6.a$a value) {
        while (true) {
            l6.a$a[] values = (l6.a$a[])this.e.get();
            if (values != j && values != k) {
                int number = values.length;
                int number2 = 0;

                while (true) {
                    if (number2 >= number) {
                        number2 = -1;
                        break;
                    }

                    if (values[number2] == value) {
                        break;
                    }

                    number2++;
                }

                if (number2 < 0) {
                    return;
                }

                l6.a$a[] values2;
                if (number == 1) {
                    values2 = k;
                } else {
                    values2 = new l6.a$a[number - 1];
                    System.arraycopy(values, 0, values2, 0, number2);
                    System.arraycopy(values, number2 + 1, values2, number2, number - number2 - 1);
                }

                if (!androidx.lifecycle.e.a(this.e, values, values2)) {
                    continue;
                }
            }

            return;
        }
    }

    public void onError(Throwable error) {
        h6.a.b(error, "onError called with a null Throwable.");
        Object value = this.e.get();
        l6.a$a[] values = j;
        if (value == values) {
            j6.a.k(error);
        } else {
            this.i = error;
            values = (l6.a$a[])this.e.getAndSet(values);
            int number = values.length;

            for (int index = 0; index < number; index++) {
                values[index].c(error);
            }
        }
    }
}
