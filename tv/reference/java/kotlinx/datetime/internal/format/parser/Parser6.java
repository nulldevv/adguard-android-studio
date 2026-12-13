package kotlinx.datetime.internal.format.parser;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.MutableCollections;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.ParserKt, reason: use source file name */
/* JADX INFO: compiled from: Parser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002\u001a$\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u0003H\u0000¨\u0006\b"}, m19802d2 = {"formatError", "", "errors", "", "Lkotlinx/datetime/internal/format/parser/ParseError;", "concat", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "T", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class Parser6 {

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.ParserKt$formatError$1 */
    /* JADX INFO: compiled from: Parser.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "", "it", "Lkotlinx/datetime/internal/format/parser/ParseError;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C64841 extends Lambda implements Function1<ParseResult2, CharSequence> {
        public static final C64841 INSTANCE = new C64841();

        public C64841() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final CharSequence invoke(ParseResult2 it) {
            Intrinsics.m19859f(it, "it");
            return "position " + it.getPosition() + ": '" + it.getMessage().invoke() + CoreConstants.SINGLE_QUOTE_CHAR;
        }
    }

    public static final <T> Parser7<T> concat(List<? extends Parser7<? super T>> list) {
        Intrinsics.m19859f(list, "<this>");
        Parser7 parser7 = new Parser7(Collections5.m22325m(), Collections5.m22325m());
        if (!list.isEmpty()) {
            ListIterator<? extends Parser7<? super T>> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                parser7 = concat$append(listIterator.previous(), parser7);
            }
        }
        return concat$simplify(parser7, Collections5.m22325m());
    }

    private static final <T> Parser7<T> concat$append(Parser7<? super T> parser7, Parser7<? super T> parser8) {
        if (parser7.getFollowedBy().isEmpty()) {
            return new Parser7<>(_Collections.m21882H0(parser7.getOperations(), parser8.getOperations()), parser8.getFollowedBy());
        }
        List<ParserOperation<? super T>> operations = parser7.getOperations();
        List<Parser7<? super T>> followedBy = parser7.getFollowedBy();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(followedBy, 10));
        Iterator<T> it = followedBy.iterator();
        while (it.hasNext()) {
            arrayList.add(concat$append((Parser7) it.next(), parser8));
        }
        return new Parser7<>(operations, arrayList);
    }

    private static final <T> Parser7<T> concat$simplify(Parser7<? super T> parser7, List<UnconditionalModification<T>> list) {
        List listM22317e;
        ArrayList arrayList = new ArrayList();
        List listM21906b1 = _Collections.m21906b1(list);
        List listM21906b2 = null;
        for (ParserOperation<? super T> parserOperation : parser7.getOperations()) {
            if (parserOperation instanceof NumberSpanParserOperation) {
                if (listM21906b2 != null) {
                    listM21906b2.addAll(((NumberSpanParserOperation) parserOperation).getConsumers());
                } else {
                    listM21906b2 = _Collections.m21906b1(((NumberSpanParserOperation) parserOperation).getConsumers());
                }
            } else if (parserOperation instanceof UnconditionalModification) {
                listM21906b1.add(parserOperation);
            } else {
                if (listM21906b2 != null) {
                    arrayList.add(new NumberSpanParserOperation(listM21906b2));
                    listM21906b2 = null;
                }
                arrayList.add(parserOperation);
            }
        }
        List<Parser7<? super T>> followedBy = parser7.getFollowedBy();
        List<Parser7> arrayList2 = new ArrayList();
        Iterator<T> it = followedBy.iterator();
        while (it.hasNext()) {
            Parser7 parser7Concat$simplify = concat$simplify((Parser7) it.next(), listM21906b1);
            if (parser7Concat$simplify.getOperations().isEmpty()) {
                listM22317e = parser7Concat$simplify.getFollowedBy();
                if (listM22317e.isEmpty()) {
                    listM22317e = CollectionsJVM.m22317e(parser7Concat$simplify);
                }
            } else {
                listM22317e = CollectionsJVM.m22317e(parser7Concat$simplify);
            }
            MutableCollections.m22341C(arrayList2, listM22317e);
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = CollectionsJVM.m22317e(new Parser7(listM21906b1, Collections5.m22325m()));
        }
        if (listM21906b2 == null) {
            return new Parser7<>(arrayList, arrayList2);
        }
        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
            Iterator<T> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ParserOperation parserOperation2 = (ParserOperation) _Collections.m21925o0(((Parser7) it2.next()).getOperations());
                if (parserOperation2 != null && (parserOperation2 instanceof NumberSpanParserOperation)) {
                    ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(arrayList2, 10));
                    for (Parser7 parser8 : arrayList2) {
                        ParserOperation parserOperation3 = (ParserOperation) _Collections.m21925o0(parser8.getOperations());
                        arrayList3.add(parserOperation3 instanceof NumberSpanParserOperation ? new Parser7(_Collections.m21882H0(CollectionsJVM.m22317e(new NumberSpanParserOperation(_Collections.m21882H0(listM21906b2, ((NumberSpanParserOperation) parserOperation3).getConsumers()))), _Collections.m21909d0(parser8.getOperations(), 1)), parser8.getFollowedBy()) : parserOperation3 == null ? new Parser7(CollectionsJVM.m22317e(new NumberSpanParserOperation(listM21906b2)), parser8.getFollowedBy()) : new Parser7(_Collections.m21882H0(CollectionsJVM.m22317e(new NumberSpanParserOperation(listM21906b2)), parser8.getOperations()), parser8.getFollowedBy()));
                    }
                    return new Parser7<>(arrayList, arrayList3);
                }
            }
        }
        arrayList.add(new NumberSpanParserOperation(listM21906b2));
        return new Parser7<>(arrayList, arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatError(List<ParseResult2> list) {
        if (list.size() != 1) {
            String string = ((StringBuilder) _Collections.m21929s0(list, new StringBuilder(list.size() * 33), (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "Errors: ", (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : C64841.INSTANCE)).toString();
            Intrinsics.m19858e(string, "toString(...)");
            return string;
        }
        return "Position " + list.get(0).getPosition() + ": " + list.get(0).getMessage().invoke();
    }
}
