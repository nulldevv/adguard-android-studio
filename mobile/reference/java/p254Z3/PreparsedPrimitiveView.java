package p254Z3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p234X3.JsonDeserializable;
import p291c4.DeserializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z3.e, reason: use source file name */
/* JADX INFO: compiled from: PreparsedPrimitiveView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\u001f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J3\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010!\"\u0004\b\u0000\u0010\u00182\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\"\u0010#J9\u0010%\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010!\"\u0004\b\u0000\u0010\u00182\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b)\u0010*J%\u0010+\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b+\u0010,J+\u0010-\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b-\u0010.J1\u0010/\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010!\"\u0004\b\u0000\u0010\u00182\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0015H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b3\u0010(J1\u00104\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010!\"\u0004\b\u0000\u0010\u00182\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b4\u00100J\u0017\u00105\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00108¨\u00069"}, m34209d2 = {"LZ3/e;", "Lc4/a;", "", "typeFirst", "", "value", "<init>", "(CLjava/lang/String;)V", "LZ3/b;", "entry", "packed", "(LZ3/b;Ljava/lang/String;)V", Action.KEY_ATTRIBUTE, "p", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "a", "(Ljava/lang/String;)Ljava/lang/Long;", "", "g", "(Ljava/lang/String;)Ljava/lang/Boolean;", "T", "LX3/a;", "deserializable", "q", "(Ljava/lang/String;LX3/a;)Ljava/lang/Object;", "Lkotlin/Function1;", "block", "k", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "f", "(Ljava/lang/String;LX3/a;)Ljava/util/List;", "iterator", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "e", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Integer;", "o", "(LX3/a;)Ljava/lang/Object;", "j", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "l", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "n", "()Z", "c", "h", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "C", "Ljava/lang/String;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PreparsedPrimitiveView implements DeserializedJsonView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final char typeFirst;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String value;

    public PreparsedPrimitiveView(char c10, String value) {
        Intrinsics3.m34267g(value, "value");
        this.typeFirst = c10;
        this.value = value;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: a */
    public Long mo13963a(String key) {
        Intrinsics3.m34267g(key, "key");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: b */
    public Integer mo13964b(String key) {
        Intrinsics3.m34267g(key, "key");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: c */
    public String mo13965c() {
        if (this.typeFirst == 'N') {
            return null;
        }
        return this.value;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: d */
    public Integer mo13966d() {
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: e */
    public String mo13967e() {
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: f */
    public <T> List<T> mo13968f(String key, JsonDeserializable<T> deserializable) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(deserializable, "deserializable");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: g */
    public Boolean mo13969g(String key) {
        Intrinsics3.m34267g(key, "key");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: h */
    public <T> List<T> mo13970h(Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics3.m34267g(iterator, "iterator");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: i */
    public List<String> mo13971i() {
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: j */
    public <T> T mo13972j(Function1<? super DeserializedJsonView, ? extends T> block) {
        Intrinsics3.m34267g(block, "block");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: k */
    public <T> T mo13973k(String key, Function1<? super DeserializedJsonView, ? extends T> block) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(block, "block");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: l */
    public <T> List<T> mo13974l(Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics3.m34267g(iterator, "iterator");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: m */
    public <T> List<T> mo13975m(String key, Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(iterator, "iterator");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: n */
    public boolean mo13976n() {
        return false;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: o */
    public <T> T mo13977o(JsonDeserializable<T> deserializable) {
        Intrinsics3.m34267g(deserializable, "deserializable");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: p */
    public String mo13978p(String key) {
        Intrinsics3.m34267g(key, "key");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: q */
    public <T> T mo13979q(String key, JsonDeserializable<T> deserializable) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(deserializable, "deserializable");
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PreparsedPrimitiveView(PreparsedObjectView entry, String packed) {
        Intrinsics3.m34267g(entry, "entry");
        Intrinsics3.m34267g(packed, "packed");
        char typeFirst = entry.getTypeFirst();
        String strSubstring = packed.substring(entry.getValueStart(), entry.getValueEnd());
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        this(typeFirst, strSubstring);
    }
}
