package p303f3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonSerializable2;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: f3.b, reason: use source file name */
/* JADX INFO: compiled from: SerializedJsonView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017JE\u0010\u001d\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\u001f\u001a\u00020\u0005\"\b\b\u0000\u0010\u0018*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H&¢\u0006\u0004\b\u001f\u0010 J+\u0010#\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050!H&¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\u00020\u00052\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050!H&¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b-\u0010&J'\u0010.\u001a\u00020\u0005\"\b\b\u0000\u0010\u0018*\u00020\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H&¢\u0006\u0004\b.\u0010/¨\u00060"}, m19802d2 = {"Lf3/b;", "", "", Action.KEY_ATTRIBUTE, "value", "Lm6/E;", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "", "g", "(Ljava/lang/String;Ljava/lang/Integer;)V", "", "c", "(Ljava/lang/String;Ljava/lang/Long;)V", "", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/Double;)V", "", "l", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "La3/b;", "serializable", "n", "(Ljava/lang/String;La3/b;)V", "T", "", "values", "Lkotlin/Function2;", "iterator", "e", "(Ljava/lang/String;Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V", "m", "(Ljava/lang/String;Ljava/lang/Iterable;)V", "Lkotlin/Function1;", "block", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "f", "(Ljava/lang/Integer;)V", "o", "(La3/b;)V", "k", "(Lkotlin/jvm/functions/Function1;)V", "h", "j", "(Ljava/lang/Iterable;)V", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface SerializedJsonView {
    /* JADX INFO: renamed from: a */
    void mo10235a(String key, Function1<? super SerializedJsonView, Unit> block);

    /* JADX INFO: renamed from: b */
    void mo10236b(String key, String value);

    /* JADX INFO: renamed from: c */
    void mo10237c(String key, Long value);

    /* JADX INFO: renamed from: d */
    void mo10238d(String value);

    /* JADX INFO: renamed from: e */
    <T> void mo10239e(String key, Iterable<? extends T> values, Function2<? super SerializedJsonView, ? super T, Unit> iterator);

    /* JADX INFO: renamed from: f */
    void mo10240f(Integer value);

    /* JADX INFO: renamed from: g */
    void mo10241g(String key, Integer value);

    /* JADX INFO: renamed from: h */
    void mo10242h(String value);

    /* JADX INFO: renamed from: i */
    void mo10243i(String key, Double value);

    /* JADX INFO: renamed from: j */
    <T extends JsonSerializable2> void mo10244j(Iterable<? extends T> values);

    /* JADX INFO: renamed from: k */
    void mo10245k(Function1<? super SerializedJsonView, Unit> block);

    /* JADX INFO: renamed from: l */
    void mo10246l(String key, Boolean value);

    /* JADX INFO: renamed from: m */
    <T extends JsonSerializable2> void mo10247m(String key, Iterable<? extends T> values);

    /* JADX INFO: renamed from: n */
    void mo10248n(String key, JsonSerializable2 serializable);

    /* JADX INFO: renamed from: o */
    void mo10249o(JsonSerializable2 serializable);
}
