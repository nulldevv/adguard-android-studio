package p495u3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p407m3.Future;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: u3.d, reason: use source file name */
/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0003\u0010\u0004JI\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t\"\b\b\u0001\u0010\u0005*\u00020\u00012\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H&¢\u0006\u0004\b\n\u0010\u000bJI\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\t\"\b\b\u0001\u0010\u0005*\u00020\u00012\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H&¢\u0006\u0004\b\f\u0010\u000bJ%\u0010\r\u001a\u00028\u00002\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u0006H&¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u00028\u00002\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u0006H&¢\u0006\u0004\b\u000f\u0010\u000eJI\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0011\"\b\b\u0001\u0010\u0005*\u00020\u00012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H&¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0006H&¢\u0006\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, m34209d2 = {"Lu3/d;", "", "T", "get", "()Ljava/lang/Object;", "R", "Lkotlin/Function1;", "calculate", "convert", "Lu3/f;", "b", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu3/f;", "f", "c", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", DateTokenConverter.CONVERTER_KEY, "update", "Lm3/s;", "e", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm3/s;", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DataModel<T> {
    /* JADX INFO: renamed from: a */
    T mo38312a(Function1<? super T, ? extends T> update);

    /* JADX INFO: renamed from: b */
    <R> RequestedData<R> mo38313b(Function1<? super T, ? extends T> calculate, Function1<? super T, ? extends R> convert);

    /* JADX INFO: renamed from: c */
    T mo38314c(Function1<? super T, ? extends T> calculate);

    /* JADX INFO: renamed from: d */
    T mo38315d(Function1<? super T, ? extends T> calculate);

    /* JADX INFO: renamed from: e */
    <R> Future<R> mo38316e(Function1<? super T, ? extends T> update, Function1<? super T, ? extends R> convert);

    /* JADX INFO: renamed from: f */
    <R> RequestedData<R> mo38317f(Function1<? super T, ? extends T> calculate, Function1<? super T, ? extends R> convert);

    T get();
}
