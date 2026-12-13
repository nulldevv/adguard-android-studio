package p291c4;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonSerializable2;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: c4.b, reason: use source file name */
/* JADX INFO: compiled from: SerializedJsonView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017JE\u0010\u001d\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\u001f\u001a\u00020\u0005\"\b\b\u0000\u0010\u0018*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H&¢\u0006\u0004\b\u001f\u0010 J+\u0010#\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050!H&¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\u00020\u00052\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050!H&¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b-\u0010&J=\u0010.\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u001bH&¢\u0006\u0004\b.\u0010/J'\u00100\u001a\u00020\u0005\"\b\b\u0000\u0010\u0018*\u00020\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H&¢\u0006\u0004\b0\u00101¨\u00062"}, m34209d2 = {"Lc4/b;", "", "", Action.KEY_ATTRIBUTE, "value", "Le7/E;", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "", "j", "(Ljava/lang/String;Ljava/lang/Integer;)V", "", "f", "(Ljava/lang/String;Ljava/lang/Long;)V", "", "l", "(Ljava/lang/String;Ljava/lang/Double;)V", "", "o", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "LX3/b;", "serializable", "c", "(Ljava/lang/String;LX3/b;)V", "T", "", "values", "Lkotlin/Function2;", "iterator", "h", "(Ljava/lang/String;Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V", "p", "(Ljava/lang/String;Ljava/lang/Iterable;)V", "Lkotlin/Function1;", "block", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "g", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Integer;)V", "a", "(LX3/b;)V", "n", "(Lkotlin/jvm/functions/Function1;)V", "k", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V", "m", "(Ljava/lang/Iterable;)V", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface SerializedJsonView {
    /* JADX INFO: renamed from: a */
    void mo13993a(JsonSerializable2 serializable);

    /* JADX INFO: renamed from: b */
    void mo13994b(String key, Function1<? super SerializedJsonView, Unit> block);

    /* JADX INFO: renamed from: c */
    void mo13995c(String key, JsonSerializable2 serializable);

    /* JADX INFO: renamed from: d */
    <T> void mo13996d(Iterable<? extends T> values, Function2<? super SerializedJsonView, ? super T, Unit> iterator);

    /* JADX INFO: renamed from: e */
    void mo13997e(String key, String value);

    /* JADX INFO: renamed from: f */
    void mo13998f(String key, Long value);

    /* JADX INFO: renamed from: g */
    void mo13999g(String value);

    /* JADX INFO: renamed from: h */
    <T> void mo14000h(String key, Iterable<? extends T> values, Function2<? super SerializedJsonView, ? super T, Unit> iterator);

    /* JADX INFO: renamed from: i */
    void mo14001i(Integer value);

    /* JADX INFO: renamed from: j */
    void mo14002j(String key, Integer value);

    /* JADX INFO: renamed from: k */
    void mo14003k(String value);

    /* JADX INFO: renamed from: l */
    void mo14004l(String key, Double value);

    /* JADX INFO: renamed from: m */
    <T extends JsonSerializable2> void mo14005m(Iterable<? extends T> values);

    /* JADX INFO: renamed from: n */
    void mo14006n(Function1<? super SerializedJsonView, Unit> block);

    /* JADX INFO: renamed from: o */
    void mo14007o(String key, Boolean value);

    /* JADX INFO: renamed from: p */
    <T extends JsonSerializable2> void mo14008p(String key, Iterable<? extends T> values);
}
