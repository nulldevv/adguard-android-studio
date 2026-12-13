package p238a3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: a3.c, reason: use source file name */
/* JADX INFO: compiled from: JsonSerializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00028\u00000\u0007H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"La3/c;", "", "La3/b;", "serializable", "", "c", "(La3/b;)Ljava/lang/String;", "Lkotlin/Function1;", "Lf3/b;", "Lm6/E;", "block", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "T", "json", "La3/a;", "deserializable", "a", "(Ljava/lang/String;La3/a;)Ljava/lang/Object;", "Lf3/a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface JsonSerializer2 {
    /* JADX INFO: renamed from: a */
    <T> T mo8706a(String json, JsonDeserializable<T> deserializable);

    /* JADX INFO: renamed from: b */
    <T> T mo8707b(String json, Function1<? super DeserializedJsonView, ? extends T> block);

    /* JADX INFO: renamed from: c */
    String mo8708c(JsonSerializable2 serializable);

    /* JADX INFO: renamed from: d */
    String mo8709d(Function1<? super SerializedJsonView, Unit> block);
}
