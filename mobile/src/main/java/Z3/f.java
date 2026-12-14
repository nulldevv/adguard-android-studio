package Z3;

import com.adguard.mobile.multikit.common.serialization.json.driver.SerializedJsonViewDriver;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;

/** SerializedJsonViewImpl.kt */
public final class f implements c4.b {
    public final SerializedJsonViewDriver a;

    public f(SerializedJsonViewDriver driver) {
        p.g(driver, "driver");
        this.a = driver;
    }

    @Override
    public void a(X3.b serializable) {
        p.g(serializable, "serializable");
        SerializedJsonViewDriver child = this.a.f();
        serializable.serialize(new f(child));
        child.a();
    }

    @Override
    public void b(String key, Function1 block) {
        p.g(key, "key");
        p.g(block, "block");
        SerializedJsonViewDriver child = this.a.n(key);
        block.invoke(new f(child));
        child.a();
    }

    @Override
    public void c(String key, X3.b serializable) {
        p.g(key, "key");
        p.g(serializable, "serializable");
        SerializedJsonViewDriver child = this.a.n(key);
        serializable.serialize(new f(child));
        child.a();
    }

    @Override
    public <T> void d(Iterable<? extends T> values, Function2 iterator) {
        p.g(values, "values");
        p.g(iterator, "iterator");
        this.a.p();
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            iterator.invoke(this, it.next());
        }
    }

    @Override
    public void e(String key, String value) {
        p.g(key, "key");
        if (value == null) {
            this.a.m(key);
        } else {
            this.a.j(key, value);
        }
    }

    @Override
    public void f(String key, Long value) {
        p.g(key, "key");
        if (value == null) {
            this.a.m(key);
        } else {
            this.a.i(key, value.longValue());
        }
    }

    @Override
    public void g(String value) {
        if (value == null) {
            this.a.e();
        } else {
            this.a.d(value);
        }
    }

    @Override
    public <T> void h(String key, Iterable<? extends T> values, Function2 iterator) {
        p.g(key, "key");
        p.g(values, "values");
        p.g(iterator, "iterator");
        SerializedJsonViewDriver child = this.a.l(key);
        f array = new f(child);
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            iterator.invoke(array, it.next());
        }
        child.a();
    }

    @Override
    public void i(Integer value) {
        if (value == null) {
            this.a.e();
        } else {
            this.a.c(value.intValue());
        }
    }

    @Override
    public void j(String key, Integer value) {
        p.g(key, "key");
        if (value == null) {
            this.a.m(key);
        } else {
            this.a.h(key, value.intValue());
        }
    }

    @Override
    public void k(String value) {
        if (value == null) {
            this.a.q();
        } else {
            this.a.o(value);
        }
    }

    @Override
    public void l(String key, Double value) {
        p.g(key, "key");
        if (value == null) {
            this.a.m(key);
        } else {
            this.a.g(key, value.doubleValue());
        }
    }

    @Override
    public <T extends X3.b> void m(Iterable<? extends T> values) {
        p.g(values, "values");
        this.a.p();
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    @Override
    public void n(Function1 block) {
        p.g(block, "block");
        SerializedJsonViewDriver child = this.a.f();
        block.invoke(new f(child));
        child.a();
    }

    @Override
    public void o(String key, Boolean value) {
        p.g(key, "key");
        if (value == null) {
            this.a.m(key);
        } else {
            this.a.k(key, value.booleanValue());
        }
    }

    @Override
    public <T extends X3.b> void p(String key, Iterable<? extends T> values) {
        p.g(key, "key");
        p.g(values, "values");
        SerializedJsonViewDriver child = this.a.l(key);
        f array = new f(child);
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            array.a(it.next());
        }
        child.a();
    }
}
