package p262c3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.serialization.json.driver.SerializedJsonViewDriver;
import java.util.Iterator;
import p238a3.JsonSerializable2;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c3.f, reason: use source file name */
/* JADX INFO: compiled from: SerializedJsonViewImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJE\u0010!\u001a\u00020\t\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u001fH\u0016¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\u00020\t\"\b\b\u0000\u0010\u001c*\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b#\u0010$J+\u0010'\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b-\u0010.J#\u0010/\u001a\u00020\t2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0%H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b1\u0010*J'\u00102\u001a\u00020\t\"\b\b\u0000\u0010\u001c*\u00020\u00182\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00104¨\u00065"}, m19802d2 = {"Lc3/f;", "Lf3/b;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;", "driver", "<init>", "(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V", "", Action.KEY_ATTRIBUTE, "value", "Lm6/E;", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "", "g", "(Ljava/lang/String;Ljava/lang/Integer;)V", "", "c", "(Ljava/lang/String;Ljava/lang/Long;)V", "", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/Double;)V", "", "l", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "La3/b;", "serializable", "n", "(Ljava/lang/String;La3/b;)V", "T", "", "values", "Lkotlin/Function2;", "iterator", "e", "(Ljava/lang/String;Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V", "m", "(Ljava/lang/String;Ljava/lang/Iterable;)V", "Lkotlin/Function1;", "block", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "f", "(Ljava/lang/Integer;)V", "o", "(La3/b;)V", "k", "(Lkotlin/jvm/functions/Function1;)V", "h", "j", "(Ljava/lang/Iterable;)V", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SerializedJsonViewImpl implements SerializedJsonView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SerializedJsonViewDriver driver;

    public SerializedJsonViewImpl(SerializedJsonViewDriver driver) {
        Intrinsics.m19859f(driver, "driver");
        this.driver = driver;
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: a */
    public void mo10235a(String key, Function1<? super SerializedJsonView, Unit> block) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(block, "block");
        SerializedJsonViewDriver serializedJsonViewDriverM11839n = this.driver.m11839n(key);
        block.invoke(new SerializedJsonViewImpl(serializedJsonViewDriverM11839n));
        serializedJsonViewDriverM11839n.m11826a();
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: b */
    public void mo10236b(String key, String value) {
        Intrinsics.m19859f(key, "key");
        if (value == null) {
            this.driver.m11838m(key);
        } else {
            this.driver.m11835j(key, value);
        }
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: c */
    public void mo10237c(String key, Long value) {
        Intrinsics.m19859f(key, "key");
        if (value == null) {
            this.driver.m11838m(key);
        } else {
            this.driver.m11834i(key, value.longValue());
        }
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: d */
    public void mo10238d(String value) {
        if (value == null) {
            this.driver.m11830e();
        } else {
            this.driver.m11829d(value);
        }
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: e */
    public <T> void mo10239e(String key, Iterable<? extends T> values, Function2<? super SerializedJsonView, ? super T, Unit> iterator) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(values, "values");
        Intrinsics.m19859f(iterator, "iterator");
        SerializedJsonViewDriver serializedJsonViewDriverM11837l = this.driver.m11837l(key);
        SerializedJsonViewImpl serializedJsonViewImpl = new SerializedJsonViewImpl(serializedJsonViewDriverM11837l);
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            iterator.mo26418invoke(serializedJsonViewImpl, it.next());
        }
        serializedJsonViewDriverM11837l.m11826a();
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: f */
    public void mo10240f(Integer value) {
        if (value == null) {
            this.driver.m11830e();
        } else {
            this.driver.m11828c(value.intValue());
        }
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: g */
    public void mo10241g(String key, Integer value) {
        Intrinsics.m19859f(key, "key");
        if (value == null) {
            this.driver.m11838m(key);
        } else {
            this.driver.m11833h(key, value.intValue());
        }
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: h */
    public void mo10242h(String value) {
        if (value == null) {
            this.driver.m11842q();
        } else {
            this.driver.m11840o(value);
        }
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: i */
    public void mo10243i(String key, Double value) {
        Intrinsics.m19859f(key, "key");
        if (value == null) {
            this.driver.m11838m(key);
        } else {
            this.driver.m11832g(key, value.doubleValue());
        }
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: j */
    public <T extends JsonSerializable2> void mo10244j(Iterable<? extends T> values) {
        Intrinsics.m19859f(values, "values");
        this.driver.m11841p();
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            mo10249o(it.next());
        }
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: k */
    public void mo10245k(Function1<? super SerializedJsonView, Unit> block) {
        Intrinsics.m19859f(block, "block");
        SerializedJsonViewDriver serializedJsonViewDriverM11831f = this.driver.m11831f();
        block.invoke(new SerializedJsonViewImpl(serializedJsonViewDriverM11831f));
        serializedJsonViewDriverM11831f.m11826a();
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: l */
    public void mo10246l(String key, Boolean value) {
        Intrinsics.m19859f(key, "key");
        if (value == null) {
            this.driver.m11838m(key);
        } else {
            this.driver.m11836k(key, value.booleanValue());
        }
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: m */
    public <T extends JsonSerializable2> void mo10247m(String key, Iterable<? extends T> values) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(values, "values");
        SerializedJsonViewDriver serializedJsonViewDriverM11837l = this.driver.m11837l(key);
        SerializedJsonViewImpl serializedJsonViewImpl = new SerializedJsonViewImpl(serializedJsonViewDriverM11837l);
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            serializedJsonViewImpl.mo10249o(it.next());
        }
        serializedJsonViewDriverM11837l.m11826a();
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: n */
    public void mo10248n(String key, JsonSerializable2 serializable) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(serializable, "serializable");
        SerializedJsonViewDriver serializedJsonViewDriverM11839n = this.driver.m11839n(key);
        serializable.serialize(new SerializedJsonViewImpl(serializedJsonViewDriverM11839n));
        serializedJsonViewDriverM11839n.m11826a();
    }

    @Override // p303f3.SerializedJsonView
    /* JADX INFO: renamed from: o */
    public void mo10249o(JsonSerializable2 serializable) {
        Intrinsics.m19859f(serializable, "serializable");
        SerializedJsonViewDriver serializedJsonViewDriverM11831f = this.driver.m11831f();
        serializable.serialize(new SerializedJsonViewImpl(serializedJsonViewDriverM11831f));
        serializedJsonViewDriverM11831f.m11826a();
    }
}
