package kotlinx.datetime.internal.format.parser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p139N8.Strings2;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7._Collections;
import p367i7.Comparisons;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Ref2;

/* JADX INFO: compiled from: ParserOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0015B/\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ-\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m34209d2 = {"Lkotlinx/datetime/internal/format/parser/StringSetParserOperation;", "Output", "Lkotlinx/datetime/internal/format/parser/ParserOperation;", "strings", "", "", "setter", "Lkotlinx/datetime/internal/format/parser/AssignableField;", "whatThisExpects", "(Ljava/util/Collection;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;)V", "trie", "Lkotlinx/datetime/internal/format/parser/StringSetParserOperation$TrieNode;", "consume", "Lkotlinx/datetime/internal/format/parser/ParseResult;", "storage", "input", "", "startIndex", "", "consume-FANa98k", "(Ljava/lang/Object;Ljava/lang/CharSequence;I)Ljava/lang/Object;", "TrieNode", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class StringSetParserOperation<Output> implements ParserOperation<Output> {
    private final AssignableField<Output, String> setter;
    private final TrieNode trie;
    private final String whatThisExpects;

    /* JADX INFO: compiled from: ParserOperation.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u00030\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR)\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0007\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lkotlinx/datetime/internal/format/parser/StringSetParserOperation$TrieNode;", "", "", "Le7/n;", "", "children", "", "isTerminal", "<init>", "(Ljava/util/List;Z)V", "Ljava/util/List;", "getChildren", "()Ljava/util/List;", "Z", "()Z", "setTerminal", "(Z)V", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class TrieNode {
        private final List<Tuples<String, TrieNode>> children;
        private boolean isTerminal;

        /* JADX WARN: Multi-variable type inference failed */
        public TrieNode() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        public final List<Tuples<String, TrieNode>> getChildren() {
            return this.children;
        }

        /* JADX INFO: renamed from: isTerminal, reason: from getter */
        public final boolean getIsTerminal() {
            return this.isTerminal;
        }

        public final void setTerminal(boolean z9) {
            this.isTerminal = z9;
        }

        public TrieNode(List<Tuples<String, TrieNode>> children, boolean z9) {
            Intrinsics3.m34267g(children, "children");
            this.children = children;
            this.isTerminal = z9;
        }

        public /* synthetic */ TrieNode(List list, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new ArrayList() : list, (i10 & 2) != 0 ? false : z9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StringSetParserOperation(Collection<String> strings, AssignableField<? super Output, String> setter, String whatThisExpects) {
        Intrinsics3.m34267g(strings, "strings");
        Intrinsics3.m34267g(setter, "setter");
        Intrinsics3.m34267g(whatThisExpects, "whatThisExpects");
        this.setter = setter;
        this.whatThisExpects = whatThisExpects;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        boolean z9 = false;
        int i10 = 3;
        this.trie = new TrieNode(null, z9, i10, 0 == true ? 1 : 0);
        for (String str : strings) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException(("Found an empty string in " + this.whatThisExpects).toString());
            }
            TrieNode trieNodeM27667d = this.trie;
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                List<Tuples<String, TrieNode>> children = trieNodeM27667d.getChildren();
                int iM28621j = Collections4.m28621j(children, 0, children.size(), new Collections5(String.valueOf(cCharAt)));
                if (iM28621j < 0) {
                    TrieNode trieNode = new TrieNode(objArr2 == true ? 1 : 0, z9, i10, objArr == true ? 1 : 0);
                    trieNodeM27667d.getChildren().add((-iM28621j) - 1, Tuples3.m27680a(String.valueOf(cCharAt), trieNode));
                    trieNodeM27667d = trieNode;
                } else {
                    trieNodeM27667d = trieNodeM27667d.getChildren().get(iM28621j).m27667d();
                }
            }
            if (!(!trieNodeM27667d.getIsTerminal())) {
                throw new IllegalArgumentException(("The string '" + str + "' was passed several times").toString());
            }
            trieNodeM27667d.setTerminal(true);
        }
        _init_$reduceTrie(this.trie);
    }

    private static final void _init_$reduceTrie(TrieNode trieNode) {
        Iterator<Tuples<String, TrieNode>> it = trieNode.getChildren().iterator();
        while (it.hasNext()) {
            _init_$reduceTrie(it.next().m27665b());
        }
        ArrayList arrayList = new ArrayList();
        for (Tuples<String, TrieNode> tuples : trieNode.getChildren()) {
            String strM27664a = tuples.m27664a();
            TrieNode trieNodeM27665b = tuples.m27665b();
            if (trieNodeM27665b.getIsTerminal() || trieNodeM27665b.getChildren().size() != 1) {
                arrayList.add(Tuples3.m27680a(strM27664a, trieNodeM27665b));
            } else {
                Tuples tuples2 = (Tuples) _Collections.m28179M0(trieNodeM27665b.getChildren());
                String str = (String) tuples2.m27664a();
                arrayList.add(Tuples3.m27680a(strM27664a + str, (TrieNode) tuples2.m27665b()));
            }
        }
        trieNode.getChildren().clear();
        trieNode.getChildren().addAll(_Collections.m28185S0(arrayList, new Comparator() { // from class: kotlinx.datetime.internal.format.parser.StringSetParserOperation$_init_$reduceTrie$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Comparisons.m29845d((String) ((Tuples) t10).m27666c(), (String) ((Tuples) t11).m27666c());
            }
        }));
    }

    @Override // kotlinx.datetime.internal.format.parser.ParserOperation
    /* JADX INFO: renamed from: consume-FANa98k */
    public Object mo41036consumeFANa98k(Output storage, CharSequence input, int startIndex) {
        String strM27664a;
        TrieNode trieNodeM27665b;
        Intrinsics3.m34267g(input, "input");
        TrieNode trieNode = this.trie;
        Ref2 ref2 = new Ref2();
        ref2.f36705e = startIndex;
        Integer numValueOf = null;
        loop0: while (ref2.f36705e <= input.length()) {
            if (trieNode.getIsTerminal()) {
                numValueOf = Integer.valueOf(ref2.f36705e);
            }
            Iterator<Tuples<String, TrieNode>> it = trieNode.getChildren().iterator();
            do {
                if (!it.hasNext()) {
                    break loop0;
                }
                Tuples<String, TrieNode> next = it.next();
                strM27664a = next.m27664a();
                trieNodeM27665b = next.m27665b();
            } while (!Strings2.m9009K0(input, strM27664a, ref2.f36705e, false, 4, null));
            ref2.f36705e += strM27664a.length();
            trieNode = trieNodeM27665b;
        }
        return numValueOf != null ? ParserOperationKt.setWithoutReassigning(this.setter, storage, input.subSequence(startIndex, numValueOf.intValue()).toString(), startIndex, numValueOf.intValue()) : ParseResult.INSTANCE.m41046ErrorRg3Co2E(startIndex, new StringSetParserOperation$consume$1(this, input, startIndex, ref2));
    }
}
