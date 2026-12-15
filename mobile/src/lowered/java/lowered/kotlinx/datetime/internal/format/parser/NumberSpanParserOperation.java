package lowered.kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt (kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) */
public final class NumberSpanParserOperation {
    /** Ljava/util/List; */
    public Object consumers;
    public boolean isFlexible;
    public int minLength;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object consumers) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "consumers";
                    api.kotlin.jvm.internal.Intrinsics.g(consumers, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).consumers = consumers;
                    consumers = ((api.java.lang.Iterable) consumers).iterator();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.java.util.Iterator) consumers).hasNext();
                    i3 = 1;
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) consumers).next();
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.parser.NumberConsumer.class);
                    o2 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) o2).getLength();
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    i3 = ((api.java.lang.Integer) o2).intValue();
                case 4:
                    i1 = i1 + i3;
                    block = 1; continue;
                case 5:
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).minLength = i1;
                    consumers = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).consumers;
                    i1 = (consumers instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    i1 = ((api.java.util.Collection) consumers).isEmpty();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    iA1 = i0;
                    block = 12; continue;
                case 8:
                    consumers = ((api.java.lang.Iterable) consumers).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) consumers).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) consumers).next();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.parser.NumberConsumer.class);
                    o1 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) o1).getLength();
                    if (o1 != null) { block = 9; continue; }
                case 11:
                    iA1 = i3;
                case 12:
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).isFlexible = iA1;
                    consumers = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).consumers;
                    i1 = (consumers instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 13:
                    i1 = ((api.java.util.Collection) consumers).isEmpty();
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    block = 21; continue;
                case 15:
                    consumers = ((api.java.lang.Iterable) consumers).iterator();
                case 16:
                    i1 = ((api.java.util.Iterator) consumers).hasNext();
                    if (i1 == 0) { block = 21; continue; }
                case 17:
                    o1 = ((api.java.util.Iterator) consumers).next();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.parser.NumberConsumer.class);
                    o1 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) o1).getLength();
                    if (o1 == null) { block = 16; continue; }
                case 18:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    if (i1 <= 0) { block = 20; continue; }
                case 19:
                    block = 16; continue;
                case 20:
                    consumers = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Failed requirement.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) consumers).$init(o0);
                    throw (Throwable) consumers;
                case 21:
                    consumers = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).consumers;
                    i1 = (consumers instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 24; continue; }
                case 22:
                    i1 = ((api.java.util.Collection) consumers).isEmpty();
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    block = 30; continue;
                case 24:
                    consumers = ((api.java.lang.Iterable) consumers).iterator();
                case 25:
                    i1 = ((api.java.util.Iterator) consumers).hasNext();
                    if (i1 == 0) { block = 29; continue; }
                case 26:
                    o1 = ((api.java.util.Iterator) consumers).next();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.parser.NumberConsumer.class);
                    o1 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) o1).getLength();
                    if (o1 != null) { block = 25; continue; }
                case 27:
                    i0 = i0 + 1;
                    if (i0 >= 0) { block = 25; continue; }
                case 28:
                    api.f7.q.v();
                    block = 25; continue;
                case 29:
                    if (i0 > i3) { block = 31; continue; }
                case 30:
                    return;
                case 31:
                    consumers = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).consumers;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    consumers = ((api.java.lang.Iterable) consumers).iterator();
                case 32:
                    i1 = ((api.java.util.Iterator) consumers).hasNext();
                    if (i1 == 0) { block = 35; continue; }
                case 33:
                    o1 = ((api.java.util.Iterator) consumers).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.parser.NumberConsumer.class);
                    o2 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) o2).getLength();
                    if (o2 != null) { block = 32; continue; }
                case 34:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 32; continue;
                case 35:
                    consumers = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) consumers).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 36:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 38; continue; }
                case 37:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.parser.NumberConsumer.class);
                    o1 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) o1).getWhatThisExpects();
                    ((api.java.util.Collection) consumers).add(o1);
                    block = 36; continue;
                case 38:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "At most one variable-length numeric field in a row is allowed, but got several: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(consumers);
                    consumers = ". Parsing is undefined: for example, with variable-length month number and variable-length day of month, \'111\' can be parsed as Jan 11th or Nov 1st.";
                    ((api.java.lang.StringBuilder) o0).append(consumers);
                    consumers = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    consumers = ((api.java.lang.Object) consumers).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(consumers);
                    throw (Throwable) o0;
            }
        }
    }

    /** access$getWhatThisExpects(Lkotlinx/datetime/internal/format/parser/NumberSpanParserOperation;)Ljava/lang/String; */
    public static Object access$getWhatThisExpects(Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) arg1).getWhatThisExpects();
        return arg1;
    }

    /** getWhatThisExpects()Ljava/lang/String; */
    public static Object getWhatThisExpects(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).consumers;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.parser.NumberConsumer.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) o2).getLength();
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    o4 = "at least one digit";
                    block = 5; continue;
                case 4:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append$2(o4);
                    o4 = " digits";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                case 5:
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = " for ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o2 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) o2).getWhatThisExpects();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 6:
                    i0 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).isFlexible;
                    o2 = " digits: ";
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "a number with at least ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i3 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).minLength;
                    ((api.java.lang.StringBuilder) o0).append(i3);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 9; continue;
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "a number with exactly ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i3 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).minLength;
                    ((api.java.lang.StringBuilder) o0).append(i3);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 9:
                    return o0;
            }
        }
    }

    /** consume-FANa98k(Ljava/lang/Object;Ljava/lang/CharSequence;I)Ljava/lang/Object; */
    public static Object consume(Object self, Object storage, Object input, int startIndex) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.g(input, o0);
                    i0 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).minLength;
                    i0 = i0 + startIndex;
                    i1 = ((api.java.lang.CharSequence) input).length();
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    storage = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    input = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$1.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$1) input).$init(self);
                    storage = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) storage).Error(startIndex, input);
                    return storage;
                case 2:
                    o0 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o0).$init();
                case 3:
                    i1 = ((api.kotlin.jvm.internal.Ref$E) o0).e;
                    i1 = i1 + startIndex;
                    i2 = ((api.java.lang.CharSequence) input).length();
                    if (i1 >= i2) { block = 6; continue; }
                case 4:
                    i1 = ((api.kotlin.jvm.internal.Ref$E) o0).e;
                    i1 = i1 + startIndex;
                    i1 = ((api.java.lang.CharSequence) input).charAt(i1);
                    i1 = api.kotlinx.datetime.internal.UtilKt.isAsciiDigit(i1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = ((api.kotlin.jvm.internal.Ref$E) o0).e;
                    i1 = i1 + 1;
                    ((api.kotlin.jvm.internal.Ref$E) o0).e = i1;
                    block = 3; continue;
                case 6:
                    i1 = ((api.kotlin.jvm.internal.Ref$E) o0).e;
                    i2 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).minLength;
                    if (i1 >= i2) { block = 8; continue; }
                case 7:
                    storage = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    input = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$2.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$2) input).$init(o0, self);
                    storage = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) storage).Error(startIndex, input);
                    return storage;
                case 8:
                    o1 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).consumers;
                    i1 = ((api.java.util.List) o1).size();
                    i2 = 0;
                    o2 = null;
                case 9:
                    if (i2 >= i1) { block = 16; continue; }
                case 10:
                    o3 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).consumers;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.kotlinx.datetime.internal.format.parser.NumberConsumer.class);
                    o3 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) o3).getLength();
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    block = 13; continue;
                case 12:
                    i3 = ((api.kotlin.jvm.internal.Ref$E) o0).e;
                    i4 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).minLength;
                    i3 = i3 - i4;
                    i3 = i3 + 1;
                case 13:
                    o4 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).consumers;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.kotlinx.datetime.internal.format.parser.NumberConsumer.class);
                    i3 = i3 + startIndex;
                    o4 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) o4).consume(storage, input, startIndex, i3);
                    if (o4 == null) { block = 15; continue; }
                case 14:
                    storage = ((api.java.lang.CharSequence) input).subSequence(startIndex, i3);
                    storage = ((api.java.lang.Object) storage).$toString();
                    input = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    o0 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$3.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$3) o0).$init(storage, self, i2, o4);
                    storage = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) input).Error(startIndex, o0);
                    return storage;
                case 15:
                    i2 = i2 + 1;
                    startIndex = i3;
                    block = 9; continue;
                case 16:
                    storage = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    storage = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) storage).Ok$u002dQi1bsqg(startIndex);
                    return storage;
            }
        }
    }

    /** getConsumers()Ljava/util/List; */
    public static Object getConsumers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).consumers;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) self).getWhatThisExpects();
        return o0;
    }
}
