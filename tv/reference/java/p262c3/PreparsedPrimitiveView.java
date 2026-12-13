package p262c3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p238a3.JsonDeserializable;
import p303f3.DeserializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c3.e, reason: use source file name */
/* JADX INFO: compiled from: PreparsedPrimitiveView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\u001f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J3\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010!\"\u0004\b\u0000\u0010\u00182\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\"\u0010#J9\u0010%\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010!\"\u0004\b\u0000\u0010\u00182\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b)\u0010*J%\u0010+\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b+\u0010,J+\u0010-\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0015H\u0016¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b1\u0010(J1\u00102\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010!\"\u0004\b\u0000\u0010\u00182\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00107¨\u00068"}, m19802d2 = {"Lc3/e;", "Lf3/a;", "", "typeFirst", "", "value", "<init>", "(CLjava/lang/String;)V", "Lc3/b;", "entry", "packed", "(Lc3/b;Ljava/lang/String;)V", Action.KEY_ATTRIBUTE, "o", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "a", "(Ljava/lang/String;)Ljava/lang/Long;", "", "g", "(Ljava/lang/String;)Ljava/lang/Boolean;", "T", "La3/a;", "deserializable", "p", "(Ljava/lang/String;La3/a;)Ljava/lang/Object;", "Lkotlin/Function1;", "block", "k", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "f", "(Ljava/lang/String;La3/a;)Ljava/util/List;", "iterator", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "e", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Integer;", "l", "(La3/a;)Ljava/lang/Object;", "j", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "n", "()Z", "c", "h", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "C", "Ljava/lang/String;", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PreparsedPrimitiveView implements DeserializedJsonView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final char typeFirst;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String value;

    public PreparsedPrimitiveView(char c9, String value) {
        Intrinsics.m19859f(value, "value");
        this.typeFirst = c9;
        this.value = value;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: a */
    public Long mo10207a(String key) {
        Intrinsics.m19859f(key, "key");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: b */
    public Integer mo10208b(String key) {
        Intrinsics.m19859f(key, "key");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: c */
    public String mo10209c() {
        if (this.typeFirst == 'N') {
            return null;
        }
        return this.value;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: d */
    public Integer mo10210d() {
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: e */
    public String mo10211e() {
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: f */
    public <T> List<T> mo10212f(String key, JsonDeserializable<T> deserializable) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(deserializable, "deserializable");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: g */
    public Boolean mo10213g(String key) {
        Intrinsics.m19859f(key, "key");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: h */
    public <T> List<T> mo10214h(Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics.m19859f(iterator, "iterator");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: i */
    public List<String> mo10215i() {
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: j */
    public <T> T mo10216j(Function1<? super DeserializedJsonView, ? extends T> block) {
        Intrinsics.m19859f(block, "block");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: k */
    public <T> T mo10217k(String key, Function1<? super DeserializedJsonView, ? extends T> block) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(block, "block");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: l */
    public <T> T mo10218l(JsonDeserializable<T> deserializable) {
        Intrinsics.m19859f(deserializable, "deserializable");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: m */
    public <T> List<T> mo10219m(String key, Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(iterator, "iterator");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: n */
    public boolean mo10220n() {
        return false;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: o */
    public String mo10221o(String key) {
        Intrinsics.m19859f(key, "key");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: p */
    public <T> T mo10222p(String key, JsonDeserializable<T> deserializable) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(deserializable, "deserializable");
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PreparsedPrimitiveView(PreparsedObjectView entry, String packed) {
        Intrinsics.m19859f(entry, "entry");
        Intrinsics.m19859f(packed, "packed");
        char typeFirst = entry.getTypeFirst();
        String strSubstring = packed.substring(entry.getValueStart(), entry.getValueEnd());
        Intrinsics.m19858e(strSubstring, "substring(...)");
        this(typeFirst, strSubstring);
    }
}
