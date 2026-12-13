package kotlinx.datetime.internal.format.parser;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MutableCollections;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Parser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002\u001a$\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u0003H\u0000¨\u0006\b"}, m34209d2 = {"formatError", "", "errors", "", "Lkotlinx/datetime/internal/format/parser/ParseError;", "concat", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "T", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class ParserKt {

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.ParserKt$formatError$1 */
    /* JADX INFO: compiled from: Parser.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "", "it", "Lkotlinx/datetime/internal/format/parser/ParseError;", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C93831 extends Lambda implements Function1<ParseResult2, CharSequence> {
        public static final C93831 INSTANCE = new C93831();

        public C93831() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final CharSequence invoke(ParseResult2 it) {
            Intrinsics3.m34267g(it, "it");
            return "position " + it.getPosition() + ": '" + it.getMessage().invoke() + CoreConstants.SINGLE_QUOTE_CHAR;
        }
    }

    public static final <T> ParserStructure<T> concat(List<? extends ParserStructure<? super T>> list) {
        Intrinsics3.m34267g(list, "<this>");
        ParserStructure parserStructure = new ParserStructure(Collections4.m28624m(), Collections4.m28624m());
        if (!list.isEmpty()) {
            ListIterator<? extends ParserStructure<? super T>> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                parserStructure = concat$append(listIterator.previous(), parserStructure);
            }
        }
        return concat$simplify(parserStructure, Collections4.m28624m());
    }

    private static final <T> ParserStructure<T> concat$append(ParserStructure<? super T> parserStructure, ParserStructure<? super T> parserStructure2) {
        if (parserStructure.getFollowedBy().isEmpty()) {
            return new ParserStructure<>(_Collections.m28174H0(parserStructure.getOperations(), parserStructure2.getOperations()), parserStructure2.getFollowedBy());
        }
        List<ParserOperation<? super T>> operations = parserStructure.getOperations();
        List<ParserStructure<? super T>> followedBy = parserStructure.getFollowedBy();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(followedBy, 10));
        Iterator<T> it = followedBy.iterator();
        while (it.hasNext()) {
            arrayList.add(concat$append((ParserStructure) it.next(), parserStructure2));
        }
        return new ParserStructure<>(operations, arrayList);
    }

    private static final <T> ParserStructure<T> concat$simplify(ParserStructure<? super T> parserStructure, List<UnconditionalModification<T>> list) {
        List listM28616e;
        ArrayList arrayList = new ArrayList();
        List listM28198b1 = _Collections.m28198b1(list);
        List listM28198b2 = null;
        for (ParserOperation<? super T> parserOperation : parserStructure.getOperations()) {
            if (parserOperation instanceof NumberSpanParserOperation) {
                if (listM28198b2 != null) {
                    listM28198b2.addAll(((NumberSpanParserOperation) parserOperation).getConsumers());
                } else {
                    listM28198b2 = _Collections.m28198b1(((NumberSpanParserOperation) parserOperation).getConsumers());
                }
            } else if (parserOperation instanceof UnconditionalModification) {
                listM28198b1.add(parserOperation);
            } else {
                if (listM28198b2 != null) {
                    arrayList.add(new NumberSpanParserOperation(listM28198b2));
                    listM28198b2 = null;
                }
                arrayList.add(parserOperation);
            }
        }
        List<ParserStructure<? super T>> followedBy = parserStructure.getFollowedBy();
        List<ParserStructure> arrayList2 = new ArrayList();
        Iterator<T> it = followedBy.iterator();
        while (it.hasNext()) {
            ParserStructure parserStructureConcat$simplify = concat$simplify((ParserStructure) it.next(), listM28198b1);
            if (parserStructureConcat$simplify.getOperations().isEmpty()) {
                listM28616e = parserStructureConcat$simplify.getFollowedBy();
                if (listM28616e.isEmpty()) {
                    listM28616e = CollectionsJVM.m28616e(parserStructureConcat$simplify);
                }
            } else {
                listM28616e = CollectionsJVM.m28616e(parserStructureConcat$simplify);
            }
            MutableCollections.m28640C(arrayList2, listM28616e);
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = CollectionsJVM.m28616e(new ParserStructure(listM28198b1, Collections4.m28624m()));
        }
        if (listM28198b2 == null) {
            return new ParserStructure<>(arrayList, arrayList2);
        }
        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
            Iterator<T> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ParserOperation parserOperation2 = (ParserOperation) _Collections.m28216n0(((ParserStructure) it2.next()).getOperations());
                if (parserOperation2 != null && (parserOperation2 instanceof NumberSpanParserOperation)) {
                    ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
                    for (ParserStructure parserStructure2 : arrayList2) {
                        ParserOperation parserOperation3 = (ParserOperation) _Collections.m28216n0(parserStructure2.getOperations());
                        arrayList3.add(parserOperation3 instanceof NumberSpanParserOperation ? new ParserStructure(_Collections.m28174H0(CollectionsJVM.m28616e(new NumberSpanParserOperation(_Collections.m28174H0(listM28198b2, ((NumberSpanParserOperation) parserOperation3).getConsumers()))), _Collections.m28201d0(parserStructure2.getOperations(), 1)), parserStructure2.getFollowedBy()) : parserOperation3 == null ? new ParserStructure(CollectionsJVM.m28616e(new NumberSpanParserOperation(listM28198b2)), parserStructure2.getFollowedBy()) : new ParserStructure(_Collections.m28174H0(CollectionsJVM.m28616e(new NumberSpanParserOperation(listM28198b2)), parserStructure2.getOperations()), parserStructure2.getFollowedBy()));
                    }
                    return new ParserStructure<>(arrayList, arrayList3);
                }
            }
        }
        arrayList.add(new NumberSpanParserOperation(listM28198b2));
        return new ParserStructure<>(arrayList, arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatError(List<ParseResult2> list) {
        if (list.size() != 1) {
            String string = ((StringBuilder) _Collections.m28220r0(list, new StringBuilder(list.size() * 33), (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "Errors: ", (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : C93831.INSTANCE)).toString();
            Intrinsics3.m34266f(string, "toString(...)");
            return string;
        }
        return "Position " + list.get(0).getPosition() + ": " + list.get(0).getMessage().invoke();
    }
}
