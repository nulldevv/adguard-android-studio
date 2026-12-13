package p411m7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import java.lang.Enum;
import p334f7.AbstractList;
import p334f7._Arrays;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m7.c, reason: use source file name */
/* JADX INFO: compiled from: EnumEntries.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0003\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00060\u0005j\u0002`\u0006B\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"Lm7/c;", "", "T", "Lm7/a;", "Lf7/c;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "entries", "<init>", "([Ljava/lang/Enum;)V", "", "index", "c", "(I)Ljava/lang/Enum;", "element", "", "b", "(Ljava/lang/Enum;)Z", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Enum;)I", "e", IntegerTokenConverter.CONVERTER_KEY, "[Ljava/lang/Enum;", "a", "()I", "size", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EnumEntries3<T extends Enum<T>> extends AbstractList<T> implements EnumEntries<T>, Serializable {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final T[] entries;

    public EnumEntries3(T[] entries) {
        Intrinsics3.m34267g(entries, "entries");
        this.entries = entries;
    }

    @Override // p334f7.AbstractCollection
    /* JADX INFO: renamed from: a */
    public int get_size() {
        return this.entries.length;
    }

    /* JADX INFO: renamed from: b */
    public boolean m35126b(T element) {
        Intrinsics3.m34267g(element, "element");
        return ((Enum) _Arrays.m28480O(this.entries, element.ordinal())) == element;
    }

    @Override // p334f7.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public T get(int index) {
        AbstractList.INSTANCE.m28339b(index, this.entries.length);
        return this.entries[index];
    }

    @Override // p334f7.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return m35126b((Enum) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public int m35128d(T element) {
        Intrinsics3.m34267g(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) _Arrays.m28480O(this.entries, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public int m35129e(T element) {
        Intrinsics3.m34267g(element, "element");
        return indexOf(element);
    }

    @Override // p334f7.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return m35128d((Enum) obj);
        }
        return -1;
    }

    @Override // p334f7.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return m35129e((Enum) obj);
        }
        return -1;
    }
}
