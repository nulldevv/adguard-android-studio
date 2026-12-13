package p521w7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p008A7.KProperty4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w7.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: ObservableProperty.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\f\u001a\u00020\u000b2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000f\u001a\u00020\u000e2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0012\u001a\u00028\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J.\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0014\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0014\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"Lw7/b;", "V", "Lw7/d;", "", "initialValue", "<init>", "(Ljava/lang/Object;)V", "LA7/k;", "property", "oldValue", "newValue", "", DateTokenConverter.CONVERTER_KEY, "(LA7/k;Ljava/lang/Object;Ljava/lang/Object;)Z", "Le7/E;", "c", "(LA7/k;Ljava/lang/Object;Ljava/lang/Object;)V", "thisRef", "a", "(Ljava/lang/Object;LA7/k;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;LA7/k;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Object;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class ObservableProperty<V> implements Interfaces2<Object, V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public V value;

    public ObservableProperty(V v10) {
        this.value = v10;
    }

    @Override // p521w7.Interfaces2, p521w7.Interfaces
    /* JADX INFO: renamed from: a */
    public V mo4486a(Object thisRef, KProperty4<?> property) {
        Intrinsics3.m34267g(property, "property");
        return this.value;
    }

    @Override // p521w7.Interfaces2
    /* JADX INFO: renamed from: b */
    public void mo31252b(Object thisRef, KProperty4<?> property, V value) {
        Intrinsics3.m34267g(property, "property");
        V v10 = this.value;
        if (mo34645d(property, v10, value)) {
            this.value = value;
            m39573c(property, v10, value);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m39573c(KProperty4<?> property, V oldValue, V newValue) {
        Intrinsics3.m34267g(property, "property");
    }

    /* JADX INFO: renamed from: d */
    public boolean mo34645d(KProperty4<?> property, V oldValue, V newValue) {
        Intrinsics3.m34267g(property, "property");
        return true;
    }

    public String toString() {
        return "ObservableProperty(value=" + this.value + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
