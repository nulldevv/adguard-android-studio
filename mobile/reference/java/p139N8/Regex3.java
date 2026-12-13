package p139N8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import p129M8._Sequences;
import p334f7.AbstractCollection;
import p334f7.AbstractList;
import p334f7.Collections4;
import p334f7._Collections;
import p552z7.PrimitiveRanges2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N8.j, reason: use source file name */
/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u001eR\u0014\u0010#\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m34209d2 = {"LN8/j;", "LN8/i;", "Ljava/util/regex/Matcher;", "matcher", "", "input", "<init>", "(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V", "next", "()LN8/i;", "a", "Ljava/util/regex/Matcher;", "b", "Ljava/lang/CharSequence;", "LN8/h;", "c", "LN8/h;", "()LN8/h;", "groups", "", "", DateTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "groupValues_", "Lz7/h;", "()Lz7/h;", "range", "getValue", "()Ljava/lang/String;", "value", "()Ljava/util/List;", "groupValues", "Ljava/util/regex/MatchResult;", "f", "()Ljava/util/regex/MatchResult;", "matchResult", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Regex3 implements MatchResult2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Matcher matcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CharSequence input;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MatchResult groups;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List<String> groupValues_;

    /* JADX INFO: renamed from: N8.j$a */
    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(m34208d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"N8/j$a", "Lf7/c;", "", "", "index", "b", "(I)Ljava/lang/String;", "a", "()I", "size", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends AbstractList<String> {
        public a() {
        }

        @Override // p334f7.AbstractCollection
        /* JADX INFO: renamed from: a */
        public int getSize() {
            return Regex3.this.m8861f().groupCount() + 1;
        }

        @Override // p334f7.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String get(int index) {
            String strGroup = Regex3.this.m8861f().group(index);
            return strGroup == null ? "" : strGroup;
        }

        /* JADX INFO: renamed from: c */
        public /* bridge */ int m8863c(String str) {
            return super.indexOf(str);
        }

        @Override // p334f7.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return contains((String) obj);
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public /* bridge */ int m8864d(String str) {
            return super.lastIndexOf(str);
        }

        @Override // p334f7.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return m8863c((String) obj);
            }
            return -1;
        }

        @Override // p334f7.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return m8864d((String) obj);
            }
            return -1;
        }

        public /* bridge */ boolean contains(String str) {
            return super.contains(str);
        }
    }

    /* JADX INFO: renamed from: N8.j$b */
    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(m34208d1 = {"\u0000)\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"N8/j$b", "", "Lf7/a;", "LN8/g;", "", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "", "index", "get", "(I)LN8/g;", "a", "()I", "size", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends AbstractCollection<MatchGroup> implements MatchResult {

        /* JADX INFO: renamed from: N8.j$b$a */
        /* JADX INFO: compiled from: Regex.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "LN8/g;", "a", "(I)LN8/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Integer, MatchGroup> {
            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final MatchGroup m8866a(int i10) {
                return b.this.get(i10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ MatchGroup invoke(Integer num) {
                return m8866a(num.intValue());
            }
        }

        public b() {
        }

        @Override // p334f7.AbstractCollection
        /* JADX INFO: renamed from: a */
        public int getSize() {
            return Regex3.this.m8861f().groupCount() + 1;
        }

        /* JADX INFO: renamed from: b */
        public /* bridge */ boolean m8865b(MatchGroup matchGroup) {
            return super.contains(matchGroup);
        }

        @Override // p334f7.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null || (obj instanceof MatchGroup)) {
                return m8865b((MatchGroup) obj);
            }
            return false;
        }

        @Override // p139N8.MatchResult
        public MatchGroup get(int index) {
            PrimitiveRanges2 primitiveRanges2M8886i = Regex5.m8886i(Regex3.this.m8861f(), index);
            if (primitiveRanges2M8886i.getStart().intValue() < 0) {
                return null;
            }
            String strGroup = Regex3.this.m8861f().group(index);
            Intrinsics3.m34266f(strGroup, "group(...)");
            return new MatchGroup(strGroup, primitiveRanges2M8886i);
        }

        @Override // p334f7.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<MatchGroup> iterator() {
            return _Sequences.m8239y(_Collections.m28193Z(Collections4.m28625n(this)), new a()).iterator();
        }
    }

    public Regex3(Matcher matcher, CharSequence input) {
        Intrinsics3.m34267g(matcher, "matcher");
        Intrinsics3.m34267g(input, "input");
        this.matcher = matcher;
        this.input = input;
        this.groups = new b();
    }

    @Override // p139N8.MatchResult2
    /* JADX INFO: renamed from: a */
    public MatchResult2.b mo8854a() {
        return MatchResult2.a.m8858a(this);
    }

    @Override // p139N8.MatchResult2
    /* JADX INFO: renamed from: b */
    public List<String> mo8855b() {
        if (this.groupValues_ == null) {
            this.groupValues_ = new a();
        }
        List<String> list = this.groupValues_;
        Intrinsics3.m34264d(list);
        return list;
    }

    @Override // p139N8.MatchResult2
    /* JADX INFO: renamed from: c, reason: from getter */
    public MatchResult getGroups() {
        return this.groups;
    }

    @Override // p139N8.MatchResult2
    /* JADX INFO: renamed from: d */
    public PrimitiveRanges2 mo8857d() {
        return Regex5.m8885h(m8861f());
    }

    /* JADX INFO: renamed from: f */
    public final MatchResult m8861f() {
        return this.matcher;
    }

    @Override // p139N8.MatchResult2
    public String getValue() {
        String strGroup = m8861f().group();
        Intrinsics3.m34266f(strGroup, "group(...)");
        return strGroup;
    }

    @Override // p139N8.MatchResult2
    public MatchResult2 next() {
        int iEnd = m8861f().end() + (m8861f().end() == m8861f().start() ? 1 : 0);
        if (iEnd > this.input.length()) {
            return null;
        }
        Matcher matcher = this.matcher.pattern().matcher(this.input);
        Intrinsics3.m34266f(matcher, "matcher(...)");
        return Regex5.m8883f(matcher, iEnd, this.input);
    }
}
