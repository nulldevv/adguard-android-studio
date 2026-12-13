package p291c4;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p234X3.JsonDeserializable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: c4.a, reason: use source file name */
/* JADX INFO: compiled from: DeserializedJsonView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0016\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0018\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H&¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0018\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0014H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H&¢\u0006\u0004\b\"\u0010#J+\u0010$\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0014H&¢\u0006\u0004\b$\u0010%J1\u0010&\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0018\"\u0004\b\u0000\u0010\u000f2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0014H&¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\fH&¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b*\u0010\u001fJ1\u0010+\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0018\"\u0004\b\u0000\u0010\u000f2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0014H&¢\u0006\u0004\b+\u0010'J\u0017\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0018H&¢\u0006\u0004\b,\u0010-¨\u0006."}, m34209d2 = {"Lc4/a;", "", "", Action.KEY_ATTRIBUTE, "p", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "a", "(Ljava/lang/String;)Ljava/lang/Long;", "", "g", "(Ljava/lang/String;)Ljava/lang/Boolean;", "T", "LX3/a;", "deserializable", "q", "(Ljava/lang/String;LX3/a;)Ljava/lang/Object;", "Lkotlin/Function1;", "block", "k", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "f", "(Ljava/lang/String;LX3/a;)Ljava/util/List;", "iterator", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "e", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Integer;", "o", "(LX3/a;)Ljava/lang/Object;", "j", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "l", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "n", "()Z", "c", "h", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DeserializedJsonView {
    /* JADX INFO: renamed from: a */
    Long mo13963a(String key);

    /* JADX INFO: renamed from: b */
    Integer mo13964b(String key);

    /* JADX INFO: renamed from: c */
    String mo13965c();

    /* JADX INFO: renamed from: d */
    Integer mo13966d();

    /* JADX INFO: renamed from: e */
    String mo13967e();

    /* JADX INFO: renamed from: f */
    <T> List<T> mo13968f(String key, JsonDeserializable<T> deserializable);

    /* JADX INFO: renamed from: g */
    Boolean mo13969g(String key);

    /* JADX INFO: renamed from: h */
    <T> List<T> mo13970h(Function1<? super DeserializedJsonView, ? extends T> iterator);

    /* JADX INFO: renamed from: i */
    List<String> mo13971i();

    /* JADX INFO: renamed from: j */
    <T> T mo13972j(Function1<? super DeserializedJsonView, ? extends T> block);

    /* JADX INFO: renamed from: k */
    <T> T mo13973k(String key, Function1<? super DeserializedJsonView, ? extends T> block);

    /* JADX INFO: renamed from: l */
    <T> List<T> mo13974l(Function1<? super DeserializedJsonView, ? extends T> iterator);

    /* JADX INFO: renamed from: m */
    <T> List<T> mo13975m(String key, Function1<? super DeserializedJsonView, ? extends T> iterator);

    /* JADX INFO: renamed from: n */
    boolean mo13976n();

    /* JADX INFO: renamed from: o */
    <T> T mo13977o(JsonDeserializable<T> deserializable);

    /* JADX INFO: renamed from: p */
    String mo13978p(String key);

    /* JADX INFO: renamed from: q */
    <T> T mo13979q(String key, JsonDeserializable<T> deserializable);
}
