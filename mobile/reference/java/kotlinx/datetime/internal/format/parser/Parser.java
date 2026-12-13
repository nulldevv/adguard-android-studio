package kotlinx.datetime.internal.format.parser;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlinx.datetime.internal.format.parser.Copyable;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.MutableCollections;
import p334f7.MutableCollectionsJVM;
import p367i7.Comparisons;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: Parser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\r\b\u0081@\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003:\u0001)B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J^\u0010\u0017\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\u0013H\u0082\b¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001c\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010 \u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010#\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010'\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(\u0088\u0001\u0005\u0092\u0001\b\u0012\u0004\u0012\u00028\u00000\u0004¨\u0006*"}, m34209d2 = {"Lkotlinx/datetime/internal/format/parser/Parser;", "Lkotlinx/datetime/internal/format/parser/Copyable;", "Output", "", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "commands", "constructor-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;)Lkotlinx/datetime/internal/format/parser/ParserStructure;", "", "input", "", "startIndex", "initialContainer", "", "allowDanglingInput", "Lkotlin/Function1;", "Lkotlinx/datetime/internal/format/parser/ParseError;", "Le7/E;", "onError", "Lkotlin/Function2;", "onSuccess", "parse-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/CharSequence;ILkotlinx/datetime/internal/format/parser/Copyable;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "parse", "match-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/CharSequence;Lkotlinx/datetime/internal/format/parser/Copyable;I)Lkotlinx/datetime/internal/format/parser/Copyable;", "match", "matchOrNull-impl", "matchOrNull", "", "toString-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;)Ljava/lang/String;", "toString", "hashCode-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;)I", "hashCode", "other", "equals-impl", "(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/Object;)Z", "equals", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "ParserState", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Parser<Output extends Copyable<Output>> {
    private final ParserStructure<Output> commands;

    /* JADX INFO: compiled from: Parser.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lkotlinx/datetime/internal/format/parser/Parser$ParserState;", "Output", "", "output", "parserStructure", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "inputPosition", "", "(Ljava/lang/Object;Lkotlinx/datetime/internal/format/parser/ParserStructure;I)V", "getInputPosition", "()I", "getOutput", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getParserStructure", "()Lkotlinx/datetime/internal/format/parser/ParserStructure;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class ParserState<Output> {
        private final int inputPosition;
        private final Output output;
        private final ParserStructure<Output> parserStructure;

        /* JADX WARN: Multi-variable type inference failed */
        public ParserState(Output output, ParserStructure<? super Output> parserStructure, int i10) {
            Intrinsics3.m34267g(parserStructure, "parserStructure");
            this.output = output;
            this.parserStructure = parserStructure;
            this.inputPosition = i10;
        }

        public final int getInputPosition() {
            return this.inputPosition;
        }

        public final Output getOutput() {
            return this.output;
        }

        public final ParserStructure<Output> getParserStructure() {
            return this.parserStructure;
        }
    }

    private /* synthetic */ Parser(ParserStructure parserStructure) {
        this.commands = parserStructure;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Parser m41048boximpl(ParserStructure parserStructure) {
        return new Parser(parserStructure);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <Output extends Copyable<Output>> ParserStructure<Output> m41049constructorimpl(ParserStructure<? super Output> commands) {
        Intrinsics3.m34267g(commands, "commands");
        return commands;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m41050equalsimpl(ParserStructure<? super Output> parserStructure, Object obj) {
        return (obj instanceof Parser) && Intrinsics3.m34262b(parserStructure, ((Parser) obj).getCommands());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m41051equalsimpl0(ParserStructure<? super Output> parserStructure, ParserStructure<? super Output> parserStructure2) {
        return Intrinsics3.m34262b(parserStructure, parserStructure2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m41052hashCodeimpl(ParserStructure<? super Output> parserStructure) {
        return parserStructure.hashCode();
    }

    /* JADX INFO: renamed from: match-impl, reason: not valid java name */
    public static final Output m41053matchimpl(ParserStructure<? super Output> parserStructure, CharSequence input, Output initialContainer, int i10) throws ParseException {
        Intrinsics3.m34267g(input, "input");
        Intrinsics3.m34267g(initialContainer, "initialContainer");
        ArrayList arrayList = new ArrayList();
        List listM28630s = Collections4.m28630s(new ParserState(initialContainer, parserStructure, i10));
        while (true) {
            ParserState parserState = (ParserState) MutableCollections.m28650M(listM28630s);
            if (parserState != null) {
                Output output = (Output) ((Copyable) parserState.getOutput()).copy();
                int inputPosition = parserState.getInputPosition();
                ParserStructure parserStructure2 = parserState.getParserStructure();
                int size = parserStructure2.getOperations().size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        if (!parserStructure2.getFollowedBy().isEmpty()) {
                            int size2 = parserStructure2.getFollowedBy().size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i12 = size2 - 1;
                                listM28630s.add(new ParserState(output, (ParserStructure) parserStructure2.getFollowedBy().get(size2), inputPosition));
                                if (i12 < 0) {
                                    break;
                                }
                                size2 = i12;
                            }
                        } else {
                            if (inputPosition != input.length()) {
                                arrayList.add(new ParseResult2(inputPosition, Parser$parse$1$3.INSTANCE));
                                break;
                            }
                            return output;
                        }
                    } else {
                        Object objMo41036consumeFANa98k = ((ParserOperation) parserStructure2.getOperations().get(i11)).mo41036consumeFANa98k(output, input, inputPosition);
                        if (!(objMo41036consumeFANa98k instanceof Integer)) {
                            if (objMo41036consumeFANa98k instanceof ParseResult2) {
                                arrayList.add((ParseResult2) objMo41036consumeFANa98k);
                                break;
                            }
                            throw new IllegalStateException(("Unexpected parse result: " + objMo41036consumeFANa98k).toString());
                        }
                        inputPosition = ((Number) objMo41036consumeFANa98k).intValue();
                        i11++;
                    }
                }
            } else {
                if (arrayList.size() > 1) {
                    MutableCollectionsJVM.m28639B(arrayList, new Comparator() { // from class: kotlinx.datetime.internal.format.parser.Parser$match-impl$$inlined$sortByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t10, T t11) {
                            return Comparisons.m29845d(Integer.valueOf(((ParseResult2) t11).getPosition()), Integer.valueOf(((ParseResult2) t10).getPosition()));
                        }
                    });
                }
                throw new ParseException(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: match-impl$default, reason: not valid java name */
    public static /* synthetic */ Copyable m41054matchimpl$default(ParserStructure parserStructure, CharSequence charSequence, Copyable copyable, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m41053matchimpl(parserStructure, charSequence, copyable, i10);
    }

    /* JADX INFO: renamed from: matchOrNull-impl, reason: not valid java name */
    public static final Output m41055matchOrNullimpl(ParserStructure<? super Output> parserStructure, CharSequence input, Output initialContainer, int i10) {
        Intrinsics3.m34267g(input, "input");
        Intrinsics3.m34267g(initialContainer, "initialContainer");
        List listM28630s = Collections4.m28630s(new ParserState(initialContainer, parserStructure, i10));
        while (true) {
            ParserState parserState = (ParserState) MutableCollections.m28650M(listM28630s);
            if (parserState != null) {
                Output output = (Output) ((Copyable) parserState.getOutput()).copy();
                int inputPosition = parserState.getInputPosition();
                ParserStructure parserStructure2 = parserState.getParserStructure();
                int size = parserStructure2.getOperations().size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        if (!parserStructure2.getFollowedBy().isEmpty()) {
                            int size2 = parserStructure2.getFollowedBy().size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i12 = size2 - 1;
                                listM28630s.add(new ParserState(output, (ParserStructure) parserStructure2.getFollowedBy().get(size2), inputPosition));
                                if (i12 < 0) {
                                    break;
                                }
                                size2 = i12;
                            }
                        } else {
                            if (inputPosition != input.length()) {
                                new ParseResult2(inputPosition, Parser$parse$1$3.INSTANCE);
                                break;
                            }
                            return output;
                        }
                    } else {
                        Object objMo41036consumeFANa98k = ((ParserOperation) parserStructure2.getOperations().get(i11)).mo41036consumeFANa98k(output, input, inputPosition);
                        if (!(objMo41036consumeFANa98k instanceof Integer)) {
                            if (objMo41036consumeFANa98k instanceof ParseResult2) {
                                break;
                            }
                            throw new IllegalStateException(("Unexpected parse result: " + objMo41036consumeFANa98k).toString());
                        }
                        inputPosition = ((Number) objMo41036consumeFANa98k).intValue();
                        i11++;
                    }
                }
            } else {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: matchOrNull-impl$default, reason: not valid java name */
    public static /* synthetic */ Copyable m41056matchOrNullimpl$default(ParserStructure parserStructure, CharSequence charSequence, Copyable copyable, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m41055matchOrNullimpl(parserStructure, charSequence, copyable, i10);
    }

    /* JADX INFO: renamed from: parse-impl, reason: not valid java name */
    private static final void m41057parseimpl(ParserStructure<? super Output> parserStructure, CharSequence charSequence, int i10, Output output, boolean z9, Function1<? super ParseResult2, Unit> function1, Function2<? super Integer, ? super Output, Unit> function2) {
        List listM28630s = Collections4.m28630s(new ParserState(output, parserStructure, i10));
        while (true) {
            ParserState parserState = (ParserState) MutableCollections.m28650M(listM28630s);
            if (parserState != null) {
                Copyable copyable = (Copyable) ((Copyable) parserState.getOutput()).copy();
                int inputPosition = parserState.getInputPosition();
                ParserStructure parserStructure2 = parserState.getParserStructure();
                int size = parserStructure2.getOperations().size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        if (!parserStructure2.getFollowedBy().isEmpty()) {
                            int size2 = parserStructure2.getFollowedBy().size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i12 = size2 - 1;
                                listM28630s.add(new ParserState(copyable, (ParserStructure) parserStructure2.getFollowedBy().get(size2), inputPosition));
                                if (i12 < 0) {
                                    break;
                                } else {
                                    size2 = i12;
                                }
                            }
                        } else if (!z9 && inputPosition != charSequence.length()) {
                            function1.invoke(new ParseResult2(inputPosition, Parser$parse$1$3.INSTANCE));
                            break;
                        } else {
                            function2.mo40893invoke(Integer.valueOf(inputPosition), copyable);
                            break;
                        }
                    } else {
                        Object objMo41036consumeFANa98k = ((ParserOperation) parserStructure2.getOperations().get(i11)).mo41036consumeFANa98k(copyable, charSequence, inputPosition);
                        if (!(objMo41036consumeFANa98k instanceof Integer)) {
                            if (objMo41036consumeFANa98k instanceof ParseResult2) {
                                function1.invoke((ParseResult2) objMo41036consumeFANa98k);
                                break;
                            }
                            throw new IllegalStateException(("Unexpected parse result: " + objMo41036consumeFANa98k).toString());
                        }
                        inputPosition = ((Number) objMo41036consumeFANa98k).intValue();
                        i11++;
                    }
                }
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m41058toStringimpl(ParserStructure<? super Output> parserStructure) {
        return "Parser(commands=" + parserStructure + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public boolean equals(Object obj) {
        return m41050equalsimpl(this.commands, obj);
    }

    public int hashCode() {
        return m41052hashCodeimpl(this.commands);
    }

    public String toString() {
        return m41058toStringimpl(this.commands);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ ParserStructure getCommands() {
        return this.commands;
    }
}
