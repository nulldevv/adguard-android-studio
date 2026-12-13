package p254Z3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.serialization.json.driver.SerializedJsonViewDriver;
import java.util.Iterator;
import p234X3.JsonSerializable2;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z3.f, reason: use source file name */
/* JADX INFO: compiled from: SerializedJsonViewImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJE\u0010!\u001a\u00020\t\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u001fH\u0016¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\u00020\t\"\b\b\u0000\u0010\u001c*\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b#\u0010$J+\u0010'\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b-\u0010.J#\u0010/\u001a\u00020\t2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0%H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b1\u0010*J=\u00102\u001a\u00020\t\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u001fH\u0016¢\u0006\u0004\b2\u00103J'\u00104\u001a\u00020\t\"\b\b\u0000\u0010\u001c*\u00020\u00182\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00106¨\u00067"}, m34209d2 = {"LZ3/f;", "Lc4/b;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;", "driver", "<init>", "(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V", "", Action.KEY_ATTRIBUTE, "value", "Le7/E;", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "", "j", "(Ljava/lang/String;Ljava/lang/Integer;)V", "", "f", "(Ljava/lang/String;Ljava/lang/Long;)V", "", "l", "(Ljava/lang/String;Ljava/lang/Double;)V", "", "o", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "LX3/b;", "serializable", "c", "(Ljava/lang/String;LX3/b;)V", "T", "", "values", "Lkotlin/Function2;", "iterator", "h", "(Ljava/lang/String;Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V", "p", "(Ljava/lang/String;Ljava/lang/Iterable;)V", "Lkotlin/Function1;", "block", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "g", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Integer;)V", "a", "(LX3/b;)V", "n", "(Lkotlin/jvm/functions/Function1;)V", "k", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V", "m", "(Ljava/lang/Iterable;)V", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SerializedJsonViewImpl implements SerializedJsonView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SerializedJsonViewDriver driver;

    public SerializedJsonViewImpl(SerializedJsonViewDriver driver) {
        Intrinsics3.m34267g(driver, "driver");
        this.driver = driver;
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: a */
    public void mo13993a(JsonSerializable2 serializable) {
        Intrinsics3.m34267g(serializable, "serializable");
        SerializedJsonViewDriver serializedJsonViewDriverM23754f = this.driver.m23754f();
        serializable.serialize(new SerializedJsonViewImpl(serializedJsonViewDriverM23754f));
        serializedJsonViewDriverM23754f.m23749a();
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: b */
    public void mo13994b(String key, Function1<? super SerializedJsonView, Unit> block) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(block, "block");
        SerializedJsonViewDriver serializedJsonViewDriverM23762n = this.driver.m23762n(key);
        block.invoke(new SerializedJsonViewImpl(serializedJsonViewDriverM23762n));
        serializedJsonViewDriverM23762n.m23749a();
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: c */
    public void mo13995c(String key, JsonSerializable2 serializable) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(serializable, "serializable");
        SerializedJsonViewDriver serializedJsonViewDriverM23762n = this.driver.m23762n(key);
        serializable.serialize(new SerializedJsonViewImpl(serializedJsonViewDriverM23762n));
        serializedJsonViewDriverM23762n.m23749a();
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: d */
    public <T> void mo13996d(Iterable<? extends T> values, Function2<? super SerializedJsonView, ? super T, Unit> iterator) {
        Intrinsics3.m34267g(values, "values");
        Intrinsics3.m34267g(iterator, "iterator");
        this.driver.m23764p();
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            iterator.mo40893invoke(this, it.next());
        }
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: e */
    public void mo13997e(String key, String value) {
        Intrinsics3.m34267g(key, "key");
        if (value == null) {
            this.driver.m23761m(key);
        } else {
            this.driver.m23758j(key, value);
        }
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: f */
    public void mo13998f(String key, Long value) {
        Intrinsics3.m34267g(key, "key");
        if (value == null) {
            this.driver.m23761m(key);
        } else {
            this.driver.m23757i(key, value.longValue());
        }
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: g */
    public void mo13999g(String value) {
        if (value == null) {
            this.driver.m23753e();
        } else {
            this.driver.m23752d(value);
        }
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: h */
    public <T> void mo14000h(String key, Iterable<? extends T> values, Function2<? super SerializedJsonView, ? super T, Unit> iterator) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(values, "values");
        Intrinsics3.m34267g(iterator, "iterator");
        SerializedJsonViewDriver serializedJsonViewDriverM23760l = this.driver.m23760l(key);
        SerializedJsonViewImpl serializedJsonViewImpl = new SerializedJsonViewImpl(serializedJsonViewDriverM23760l);
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            iterator.mo40893invoke(serializedJsonViewImpl, it.next());
        }
        serializedJsonViewDriverM23760l.m23749a();
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: i */
    public void mo14001i(Integer value) {
        if (value == null) {
            this.driver.m23753e();
        } else {
            this.driver.m23751c(value.intValue());
        }
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: j */
    public void mo14002j(String key, Integer value) {
        Intrinsics3.m34267g(key, "key");
        if (value == null) {
            this.driver.m23761m(key);
        } else {
            this.driver.m23756h(key, value.intValue());
        }
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: k */
    public void mo14003k(String value) {
        if (value == null) {
            this.driver.m23765q();
        } else {
            this.driver.m23763o(value);
        }
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: l */
    public void mo14004l(String key, Double value) {
        Intrinsics3.m34267g(key, "key");
        if (value == null) {
            this.driver.m23761m(key);
        } else {
            this.driver.m23755g(key, value.doubleValue());
        }
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: m */
    public <T extends JsonSerializable2> void mo14005m(Iterable<? extends T> values) {
        Intrinsics3.m34267g(values, "values");
        this.driver.m23764p();
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            mo13993a(it.next());
        }
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: n */
    public void mo14006n(Function1<? super SerializedJsonView, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        SerializedJsonViewDriver serializedJsonViewDriverM23754f = this.driver.m23754f();
        block.invoke(new SerializedJsonViewImpl(serializedJsonViewDriverM23754f));
        serializedJsonViewDriverM23754f.m23749a();
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: o */
    public void mo14007o(String key, Boolean value) {
        Intrinsics3.m34267g(key, "key");
        if (value == null) {
            this.driver.m23761m(key);
        } else {
            this.driver.m23759k(key, value.booleanValue());
        }
    }

    @Override // p291c4.SerializedJsonView
    /* JADX INFO: renamed from: p */
    public <T extends JsonSerializable2> void mo14008p(String key, Iterable<? extends T> values) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(values, "values");
        SerializedJsonViewDriver serializedJsonViewDriverM23760l = this.driver.m23760l(key);
        SerializedJsonViewImpl serializedJsonViewImpl = new SerializedJsonViewImpl(serializedJsonViewDriverM23760l);
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            serializedJsonViewImpl.mo13993a(it.next());
        }
        serializedJsonViewDriverM23760l.m23749a();
    }
}
