package c3;

import com.adguard.mobile.multikit.common.serialization.json.driver.SerializedJsonViewDriver;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;

/** SerializedJsonViewImpl.kt */
public final class f implements f3.b {
    public final SerializedJsonViewDriver a;

    public f(SerializedJsonViewDriver driver) {
        p.f(driver, "driver");
        this.a = driver;
    }

    @Override
    public void a(String key, Function1 block) {
        p.f(key, "key");
        p.f(block, "block");
        SerializedJsonViewDriver child = this.a.n(key);
        block.invoke(new f(child));
        child.a();
    }

    @Override
    public void b(String key, String value) {
        p.f(key, "key");
        if (value == null) {
            this.a.m(key);
        } else {
            this.a.j(key, value);
        }
    }

    @Override
    public void c(String key, Long value) {
        p.f(key, "key");
        if (value == null) {
            this.a.m(key);
        } else {
            this.a.i(key, value.longValue());
        }
    }

    @Override
    public void d(String value) {
        if (value == null) {
            this.a.e();
        } else {
            this.a.d(value);
        }
    }

    @Override
    public <T> void e(String key, Iterable<? extends T> values, Function2 iterator) {
        p.f(key, "key");
        p.f(values, "values");
        p.f(iterator, "iterator");
        SerializedJsonViewDriver child = this.a.l(key);
        f array = new f(child);
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            iterator.invoke(array, it.next());
        }
        child.a();
    }

    @Override
    public void f(Integer value) {
        if (value == null) {
            this.a.e();
        } else {
            this.a.c(value.intValue());
        }
    }

    @Override
    public void g(String key, Integer value) {
        p.f(key, "key");
        if (value == null) {
            this.a.m(key);
        } else {
            this.a.h(key, value.intValue());
        }
    }

    @Override
    public void h(String value) {
        if (value == null) {
            this.a.q();
        } else {
            this.a.o(value);
        }
    }

    @Override
    public void i(String key, Double value) {
        p.f(key, "key");
        if (value == null) {
            this.a.m(key);
        } else {
            this.a.g(key, value.doubleValue());
        }
    }

    @Override
    public <T extends a3.b> void j(Iterable<? extends T> values) {
        p.f(values, "values");
        this.a.p();
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            o(it.next());
        }
    }

    @Override
    public void k(Function1 block) {
        p.f(block, "block");
        SerializedJsonViewDriver child = this.a.f();
        block.invoke(new f(child));
        child.a();
    }

    @Override
    public void l(String key, Boolean value) {
        p.f(key, "key");
        if (value == null) {
            this.a.m(key);
        } else {
            this.a.k(key, value.booleanValue());
        }
    }

    @Override
    public <T extends a3.b> void m(String key, Iterable<? extends T> values) {
        p.f(key, "key");
        p.f(values, "values");
        SerializedJsonViewDriver child = this.a.l(key);
        f array = new f(child);
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            array.o(it.next());
        }
        child.a();
    }

    @Override
    public void n(String key, a3.b serializable) {
        p.f(key, "key");
        p.f(serializable, "serializable");
        SerializedJsonViewDriver child = this.a.n(key);
        serializable.serialize(new f(child));
        child.a();
    }

    @Override
    public void o(a3.b serializable) {
        p.f(serializable, "serializable");
        SerializedJsonViewDriver child = this.a.f();
        serializable.serialize(new f(child));
        child.a();
    }
}
