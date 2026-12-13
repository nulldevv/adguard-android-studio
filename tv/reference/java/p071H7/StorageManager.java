package p071H7;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: H7.n, reason: use source file name */
/* JADX INFO: compiled from: StorageManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface StorageManager {
    /* JADX INFO: renamed from: a */
    <T> storage5<T> mo2302a(InterfaceC0107a<? extends T> interfaceC0107a);

    /* JADX INFO: renamed from: b */
    <K, V> storage2<K, V> mo2303b();

    /* JADX INFO: renamed from: c */
    <K, V> storage<K, V> mo2304c();

    /* JADX INFO: renamed from: d */
    <T> storage6<T> mo2305d(InterfaceC0107a<? extends T> interfaceC0107a);

    /* JADX INFO: renamed from: e */
    <T> storage5<T> mo2306e(InterfaceC0107a<? extends T> interfaceC0107a, Function1<? super Boolean, ? extends T> function1, Function1<? super T, Unit> function2);

    /* JADX INFO: renamed from: f */
    <T> storage5<T> mo2307f(InterfaceC0107a<? extends T> interfaceC0107a, T t9);

    /* JADX INFO: renamed from: g */
    <K, V> storage3<K, V> mo2308g(Function1<? super K, ? extends V> function1);

    /* JADX INFO: renamed from: h */
    <T> T mo2309h(InterfaceC0107a<? extends T> interfaceC0107a);

    /* JADX INFO: renamed from: i */
    <K, V> storage4<K, V> mo2310i(Function1<? super K, ? extends V> function1);
}
