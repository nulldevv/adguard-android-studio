package kotlinx.datetime.internal.format.parser;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlinx.datetime.internal.format.parser.Parser3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.MutableCollections;
import p386n6.MutableCollectionsJVM;
import p416q6.Comparisons3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Parser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\r\b\u0081@\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003:\u0001)B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J^\u0010\u0017\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\u0013H\u0082\b¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001c\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010 \u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010#\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010'\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(\u0088\u0001\u0005\u0092\u0001\b\u0012\u0004\u0012\u00028\u00000\u0004¨\u0006*"}, m19802d2 = {"Lkotlinx/datetime/internal/format/parser/Parser;", "Lkotlinx/datetime/internal/format/parser/Copyable;", "Output", "", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "commands", "constructor-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;)Lkotlinx/datetime/internal/format/parser/ParserStructure;", "", "input", "", "startIndex", "initialContainer", "", "allowDanglingInput", "Lkotlin/Function1;", "Lkotlinx/datetime/internal/format/parser/ParseError;", "Lm6/E;", "onError", "Lkotlin/Function2;", "onSuccess", "parse-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/CharSequence;ILkotlinx/datetime/internal/format/parser/Copyable;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "parse", "match-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/CharSequence;Lkotlinx/datetime/internal/format/parser/Copyable;I)Lkotlinx/datetime/internal/format/parser/Copyable;", "match", "matchOrNull-impl", "matchOrNull", "", "toString-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;)Ljava/lang/String;", "toString", "hashCode-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;)I", "hashCode", "other", "equals-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/Object;)Z", "equals", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "ParserState", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Parser<Output extends Parser3<Output>> {
    private final Parser7<Output> commands;

    /* JADX INFO: compiled from: Parser.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lkotlinx/datetime/internal/format/parser/Parser$ParserState;", "Output", "", "output", "parserStructure", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "inputPosition", "", "(Ljava/lang/Object;Lkotlinx/datetime/internal/format/parser/ParserStructure;I)V", "getInputPosition", "()I", "getOutput", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getParserStructure", "()Lkotlinx/datetime/internal/format/parser/ParserStructure;", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class ParserState<Output> {
        private final int inputPosition;
        private final Output output;
        private final Parser7<Output> parserStructure;

        /* JADX WARN: Multi-variable type inference failed */
        public ParserState(Output output, Parser7<? super Output> parserStructure, int i9) {
            Intrinsics.m19859f(parserStructure, "parserStructure");
            this.output = output;
            this.parserStructure = parserStructure;
            this.inputPosition = i9;
        }

        public final int getInputPosition() {
            return this.inputPosition;
        }

        public final Output getOutput() {
            return this.output;
        }

        public final Parser7<Output> getParserStructure() {
            return this.parserStructure;
        }
    }

    private /* synthetic */ Parser(Parser7 parser7) {
        this.commands = parser7;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Parser m26573boximpl(Parser7 parser7) {
        return new Parser(parser7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <Output extends Parser3<Output>> Parser7<Output> m26574constructorimpl(Parser7<? super Output> commands) {
        Intrinsics.m19859f(commands, "commands");
        return commands;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m26575equalsimpl(Parser7<? super Output> parser7, Object obj) {
        return (obj instanceof Parser) && Intrinsics.m19854a(parser7, ((Parser) obj).getCommands());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m26576equalsimpl0(Parser7<? super Output> parser7, Parser7<? super Output> parser8) {
        return Intrinsics.m19854a(parser7, parser8);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m26577hashCodeimpl(Parser7<? super Output> parser7) {
        return parser7.hashCode();
    }

    /* JADX INFO: renamed from: match-impl, reason: not valid java name */
    public static final Output m26578matchimpl(Parser7<? super Output> parser7, CharSequence input, Output initialContainer, int i9) throws Parser4 {
        Intrinsics.m19859f(input, "input");
        Intrinsics.m19859f(initialContainer, "initialContainer");
        ArrayList arrayList = new ArrayList();
        List listM22331s = Collections5.m22331s(new ParserState(initialContainer, parser7, i9));
        while (true) {
            ParserState parserState = (ParserState) MutableCollections.m22351M(listM22331s);
            if (parserState != null) {
                Output output = (Output) ((Parser3) parserState.getOutput()).copy();
                int inputPosition = parserState.getInputPosition();
                Parser7 parserStructure = parserState.getParserStructure();
                int size = parserStructure.getOperations().size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        if (!parserStructure.getFollowedBy().isEmpty()) {
                            int size2 = parserStructure.getFollowedBy().size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i11 = size2 - 1;
                                listM22331s.add(new ParserState(output, (Parser7) parserStructure.getFollowedBy().get(size2), inputPosition));
                                if (i11 < 0) {
                                    break;
                                }
                                size2 = i11;
                            }
                        } else {
                            if (inputPosition != input.length()) {
                                arrayList.add(new ParseResult2(inputPosition, Parser5.INSTANCE));
                                break;
                            }
                            return output;
                        }
                    } else {
                        Object objMo26561consumeFANa98k = ((ParserOperation) parserStructure.getOperations().get(i10)).mo26561consumeFANa98k(output, input, inputPosition);
                        if (!(objMo26561consumeFANa98k instanceof Integer)) {
                            if (objMo26561consumeFANa98k instanceof ParseResult2) {
                                arrayList.add((ParseResult2) objMo26561consumeFANa98k);
                                break;
                            }
                            throw new IllegalStateException(("Unexpected parse result: " + objMo26561consumeFANa98k).toString());
                        }
                        inputPosition = ((Number) objMo26561consumeFANa98k).intValue();
                        i10++;
                    }
                }
            } else {
                if (arrayList.size() > 1) {
                    MutableCollectionsJVM.m22340B(arrayList, new Comparator() { // from class: kotlinx.datetime.internal.format.parser.Parser$match-impl$$inlined$sortByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t9, T t10) {
                            return Comparisons3.m23542d(Integer.valueOf(((ParseResult2) t10).getPosition()), Integer.valueOf(((ParseResult2) t9).getPosition()));
                        }
                    });
                }
                throw new Parser4(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: match-impl$default, reason: not valid java name */
    public static /* synthetic */ Parser3 m26579matchimpl$default(Parser7 parser7, CharSequence charSequence, Parser3 parser3, int i9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return m26578matchimpl(parser7, charSequence, parser3, i9);
    }

    /* JADX INFO: renamed from: matchOrNull-impl, reason: not valid java name */
    public static final Output m26580matchOrNullimpl(Parser7<? super Output> parser7, CharSequence input, Output initialContainer, int i9) {
        Intrinsics.m19859f(input, "input");
        Intrinsics.m19859f(initialContainer, "initialContainer");
        List listM22331s = Collections5.m22331s(new ParserState(initialContainer, parser7, i9));
        while (true) {
            ParserState parserState = (ParserState) MutableCollections.m22351M(listM22331s);
            if (parserState != null) {
                Output output = (Output) ((Parser3) parserState.getOutput()).copy();
                int inputPosition = parserState.getInputPosition();
                Parser7 parserStructure = parserState.getParserStructure();
                int size = parserStructure.getOperations().size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        if (!parserStructure.getFollowedBy().isEmpty()) {
                            int size2 = parserStructure.getFollowedBy().size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i11 = size2 - 1;
                                listM22331s.add(new ParserState(output, (Parser7) parserStructure.getFollowedBy().get(size2), inputPosition));
                                if (i11 < 0) {
                                    break;
                                }
                                size2 = i11;
                            }
                        } else {
                            if (inputPosition != input.length()) {
                                new ParseResult2(inputPosition, Parser5.INSTANCE);
                                break;
                            }
                            return output;
                        }
                    } else {
                        Object objMo26561consumeFANa98k = ((ParserOperation) parserStructure.getOperations().get(i10)).mo26561consumeFANa98k(output, input, inputPosition);
                        if (!(objMo26561consumeFANa98k instanceof Integer)) {
                            if (objMo26561consumeFANa98k instanceof ParseResult2) {
                                break;
                            }
                            throw new IllegalStateException(("Unexpected parse result: " + objMo26561consumeFANa98k).toString());
                        }
                        inputPosition = ((Number) objMo26561consumeFANa98k).intValue();
                        i10++;
                    }
                }
            } else {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: matchOrNull-impl$default, reason: not valid java name */
    public static /* synthetic */ Parser3 m26581matchOrNullimpl$default(Parser7 parser7, CharSequence charSequence, Parser3 parser3, int i9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return m26580matchOrNullimpl(parser7, charSequence, parser3, i9);
    }

    /* JADX INFO: renamed from: parse-impl, reason: not valid java name */
    private static final void m26582parseimpl(Parser7<? super Output> parser7, CharSequence charSequence, int i9, Output output, boolean z9, Function1<? super ParseResult2, Unit> function1, Function2<? super Integer, ? super Output, Unit> function2) {
        List listM22331s = Collections5.m22331s(new ParserState(output, parser7, i9));
        while (true) {
            ParserState parserState = (ParserState) MutableCollections.m22351M(listM22331s);
            if (parserState != null) {
                Parser3 parser3 = (Parser3) ((Parser3) parserState.getOutput()).copy();
                int inputPosition = parserState.getInputPosition();
                Parser7 parserStructure = parserState.getParserStructure();
                int size = parserStructure.getOperations().size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        if (!parserStructure.getFollowedBy().isEmpty()) {
                            int size2 = parserStructure.getFollowedBy().size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i11 = size2 - 1;
                                listM22331s.add(new ParserState(parser3, (Parser7) parserStructure.getFollowedBy().get(size2), inputPosition));
                                if (i11 < 0) {
                                    break;
                                } else {
                                    size2 = i11;
                                }
                            }
                        } else if (!z9 && inputPosition != charSequence.length()) {
                            function1.invoke(new ParseResult2(inputPosition, Parser5.INSTANCE));
                            break;
                        } else {
                            function2.mo26418invoke(Integer.valueOf(inputPosition), parser3);
                            break;
                        }
                    } else {
                        Object objMo26561consumeFANa98k = ((ParserOperation) parserStructure.getOperations().get(i10)).mo26561consumeFANa98k(parser3, charSequence, inputPosition);
                        if (!(objMo26561consumeFANa98k instanceof Integer)) {
                            if (objMo26561consumeFANa98k instanceof ParseResult2) {
                                function1.invoke((ParseResult2) objMo26561consumeFANa98k);
                                break;
                            }
                            throw new IllegalStateException(("Unexpected parse result: " + objMo26561consumeFANa98k).toString());
                        }
                        inputPosition = ((Number) objMo26561consumeFANa98k).intValue();
                        i10++;
                    }
                }
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m26583toStringimpl(Parser7<? super Output> parser7) {
        return "Parser(commands=" + parser7 + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public boolean equals(Object obj) {
        return m26575equalsimpl(this.commands, obj);
    }

    public int hashCode() {
        return m26577hashCodeimpl(this.commands);
    }

    public String toString() {
        return m26583toStringimpl(this.commands);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ Parser7 getCommands() {
        return this.commands;
    }
}
