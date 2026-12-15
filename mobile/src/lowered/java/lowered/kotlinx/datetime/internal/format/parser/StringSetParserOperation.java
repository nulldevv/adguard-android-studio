package lowered.kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt (kotlinx.datetime.internal.format.parser.StringSetParserOperation) */
public final class StringSetParserOperation {
    /** Lkotlinx/datetime/internal/format/parser/AssignableField; */
    public Object setter;
    /** Lkotlinx/datetime/internal/format/parser/StringSetParserOperation$TrieNode; */
    public Object trie;
    public String whatThisExpects;

    /** <init>(Ljava/util/Collection;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;)V */
    public static void initialize(Object self, Object strings, Object setter, Object whatThisExpects) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "strings";
                    api.kotlin.jvm.internal.Intrinsics.g(strings, o0);
                    o0 = "setter";
                    api.kotlin.jvm.internal.Intrinsics.g(setter, o0);
                    o0 = "whatThisExpects";
                    api.kotlin.jvm.internal.Intrinsics.g(whatThisExpects, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation) self).setter = setter;
                    ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation) self).whatThisExpects = whatThisExpects;
                    setter = api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode.$allocate();
                    iA3 = 0;
                    whatThisExpects = null;
                    i0 = 0;
                    o0 = null;
                    i1 = 3;
                    ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) setter).$init(whatThisExpects, i0, i1, whatThisExpects);
                    ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation) self).trie = setter;
                    strings = ((api.java.util.Collection) strings).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) strings).hasNext();
                    if (iA2 == 0) { block = 13; continue; }
                case 2:
                    setter = ((api.java.util.Iterator) strings).next();
                    setter = bridge.Runtime.cast(setter, api.java.lang.String.class);
                    i2 = ((api.java.lang.CharSequence) setter).length();
                    if (i2 <= 0) { block = 12; continue; }
                case 3:
                    o2 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation) self).trie;
                    i3 = ((api.java.lang.String) setter).length();
                    i4 = i0;
                case 4:
                    i5 = 1;
                    if (i4 >= i3) { block = 9; continue; }
                case 5:
                    i6 = ((api.java.lang.String) setter).charAt(i4);
                    o7 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) o2).getChildren();
                    o8 = api.java.lang.String.valueOf$2(i6);
                    i9 = ((api.java.util.List) o7).size();
                    o10 = api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$special$$inlined$binarySearchBy$default$1.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$special$$inlined$binarySearchBy$default$1) o10).$init(o8);
                    i7 = api.f7.q.j(o7, i0, i9, o10);
                    if (i7 >= 0) { block = 7; continue; }
                case 6:
                    o8 = api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) o8).$init(whatThisExpects, i0, i1, whatThisExpects);
                    o2 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) o2).getChildren();
                    i7 = -i7;
                    i7 = i7 - i5;
                    o5 = api.java.lang.String.valueOf$2(i6);
                    o5 = api.e7.Tuples$t.a(o5, o8);
                    ((api.java.util.List) o2).add(i7, o5);
                    o2 = o8;
                    block = 8; continue;
                case 7:
                    o2 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) o2).getChildren();
                    o2 = ((api.java.util.List) o2).get(i7);
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    o2 = ((api.e7.Tuples$n) o2).d();
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode.class);
                case 8:
                    i4 = i4 + 1;
                    block = 4; continue;
                case 9:
                    i3 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) o2).isTerminal();
                    i3 = i3 ^ i5;
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) o2).setIsTerminal(i5);
                    block = 1; continue;
                case 11:
                    strings = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) strings).$init();
                    whatThisExpects = "The string \'";
                    ((api.java.lang.StringBuilder) strings).append(whatThisExpects);
                    ((api.java.lang.StringBuilder) strings).append(setter);
                    setter = "\' was passed several times";
                    ((api.java.lang.StringBuilder) strings).append(setter);
                    strings = ((api.java.lang.StringBuilder) strings).$toString();
                    setter = api.java.lang.IllegalArgumentException.$allocate();
                    strings = ((api.java.lang.Object) strings).$toString();
                    ((api.java.lang.IllegalArgumentException) setter).$init(strings);
                    throw (Throwable) setter;
                case 12:
                    strings = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) strings).$init();
                    setter = "Found an empty string in ";
                    ((api.java.lang.StringBuilder) strings).append(setter);
                    setter = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation) self).whatThisExpects;
                    ((api.java.lang.StringBuilder) strings).append(setter);
                    strings = ((api.java.lang.StringBuilder) strings).$toString();
                    setter = api.java.lang.IllegalArgumentException.$allocate();
                    strings = ((api.java.lang.Object) strings).$toString();
                    ((api.java.lang.IllegalArgumentException) setter).$init(strings);
                    throw (Throwable) setter;
                case 13:
                    strings = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation) self).trie;
                    api.kotlinx.datetime.internal.format.parser.StringSetParserOperation._init_$reduceTrie(strings);
                    return;
            }
        }
    }

    /** _init_$reduceTrie(Lkotlinx/datetime/internal/format/parser/StringSetParserOperation$TrieNode;)V */
    public static void _init_$reduceTrie(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) arg1).getChildren();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.Tuples$n.class);
                    o1 = ((api.e7.Tuples$n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode.class);
                    api.kotlinx.datetime.internal.format.parser.StringSetParserOperation._init_$reduceTrie(o1);
                    block = 1; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) arg1).getChildren();
                    o1 = ((api.java.util.List) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    o3 = ((api.e7.Tuples$n) o2).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.e7.Tuples$n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode.class);
                    i4 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) o2).isTerminal();
                    if (i4 != 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) o2).getChildren();
                    i4 = ((api.java.util.List) o4).size();
                    i5 = 1;
                    if (i4 != i5) { block = 8; continue; }
                case 7:
                    o2 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) o2).getChildren();
                    o2 = api.f7.q.M0(o2);
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    o4 = ((api.e7.Tuples$n) o2).a();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o2 = ((api.e7.Tuples$n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode.class);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    o2 = api.e7.Tuples$t.a(o3, o2);
                    ((api.java.util.List) o0).add(o2);
                    block = 4; continue;
                case 8:
                    o2 = api.e7.Tuples$t.a(o3, o2);
                    ((api.java.util.List) o0).add(o2);
                    block = 4; continue;
                case 9:
                    o1 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) arg1).getChildren();
                    ((api.java.util.List) o1).clear();
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) arg1).getChildren();
                    o1 = api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$_init_$reduceTrie$$inlined$sortedBy$1.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$_init_$reduceTrie$$inlined$sortedBy$1) o1).$init();
                    o0 = api.f7.q.S0(o0, o1);
                    ((api.java.util.List) arg1).addAll(o0);
                    return;
            }
        }
    }

    /** access$getWhatThisExpects$p(Lkotlinx/datetime/internal/format/parser/StringSetParserOperation;)Ljava/lang/String; */
    public static Object access$getWhatThisExpects$p(Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation) arg1).whatThisExpects;
        return arg1;
    }

    /** consume-FANa98k(Ljava/lang/Object;Ljava/lang/CharSequence;I)Ljava/lang/Object; */
    public static Object consume(Object self, Object storage, Object input, int startIndex) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.g(input, o0);
                    o0 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation) self).trie;
                    o1 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o1).$init();
                    ((api.kotlin.jvm.internal.Ref$E) o1).e = startIndex;
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.kotlin.jvm.internal.Ref$E) o1).e;
                    i4 = ((api.java.lang.CharSequence) input).length();
                    if (i3 > i4) { block = 8; continue; }
                case 2:
                    i3 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) o0).isTerminal();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i2 = ((api.kotlin.jvm.internal.Ref$E) o1).e;
                    o2 = api.java.lang.Integer.valueOf(i2);
                case 4:
                    o0 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) o0).getChildren();
                    o0 = ((api.java.util.List) o0).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.e7.Tuples$n.class);
                    o4 = ((api.e7.Tuples$n) o3).a();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.e7.Tuples$n) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode.class);
                    i7 = ((api.kotlin.jvm.internal.Ref$E) o1).e;
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = input;
                    o6 = o4;
                    i5 = api.N8.o.K0(o5, o6, i7, i8, i9, o10);
                    if (i5 == 0) { block = 5; continue; }
                case 7:
                    i0 = ((api.kotlin.jvm.internal.Ref$E) o1).e;
                    i4 = ((api.java.lang.String) o4).length();
                    i0 = i0 + i4;
                    ((api.kotlin.jvm.internal.Ref$E) o1).e = i0;
                    o0 = o3;
                    block = 1; continue;
                case 8:
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation) self).setter;
                    i1 = ((api.java.lang.Integer) o2).intValue();
                    input = ((api.java.lang.CharSequence) input).subSequence(startIndex, i1);
                    input = ((api.java.lang.Object) input).$toString();
                    i1 = ((api.java.lang.Integer) o2).intValue();
                    storage = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.access$setWithoutReassigning(o0, storage, input, startIndex, i1);
                    block = 11; continue;
                case 10:
                    storage = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    o0 = api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$consume$1.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$consume$1) o0).$init(self, input, startIndex, o1);
                    storage = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) storage).Error(startIndex, o0);
                case 11:
                    return storage;
            }
        }
    }
}
