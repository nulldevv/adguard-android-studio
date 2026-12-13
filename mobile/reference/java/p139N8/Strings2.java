package p139N8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p129M8.Sequence2;
import p129M8._Sequences;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.PrimitiveIterators;
import p334f7._Arrays;
import p334f7._ArraysJvm;
import p334f7._Collections;
import p552z7.PrimitiveRanges2;
import p552z7.Progressions2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N8.y, reason: use source file name */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0013\u001a\u001d\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\u000b\u0010\n\u001a#\u0010\u000f\u001a\u00020\b*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\u00020\u0000*\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u001a\u001a#\u0010\u001e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u001c\u001a#\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010\u001c\u001a#\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b \u0010\u001a\u001a#\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b!\u0010\u001c\u001a)\u0010%\u001a\u00020\b*\u00020\b2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\b¢\u0006\u0004\b%\u0010&\u001a!\u0010'\u001a\u00020\b*\u00020\b2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010*\u001a\u00020\u0000*\u00020\u00002\u0006\u0010)\u001a\u00020\b¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010-\u001a\u00020\u0000*\u00020\u00002\u0006\u0010,\u001a\u00020\b¢\u0006\u0004\b-\u0010+\u001a+\u0010.\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b.\u0010/\u001a;\u00105\u001a\u000203*\u00020\b2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u00104\u001a\u000203H\u0000¢\u0006\u0004\b5\u00106\u001a#\u00108\u001a\u000203*\u00020\b2\u0006\u00107\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b8\u00109\u001a#\u0010:\u001a\u000203*\u00020\b2\u0006\u00107\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b:\u00109\u001a#\u0010;\u001a\u000203*\u00020\b2\u0006\u0010)\u001a\u00020\b2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b;\u0010<\u001a+\u0010=\u001a\u000203*\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b=\u0010>\u001a#\u0010?\u001a\u000203*\u00020\b2\u0006\u0010,\u001a\u00020\b2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b?\u0010<\u001a-\u0010@\u001a\u00020\f*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b@\u0010A\u001a-\u0010B\u001a\u00020\f*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\bB\u0010A\u001a=\u0010D\u001a\u00020\f*\u00020\b2\u0006\u00101\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u00104\u001a\u0002032\b\b\u0002\u0010C\u001a\u000203H\u0002¢\u0006\u0004\bD\u0010E\u001aG\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0000\u0018\u00010H*\u00020\b2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00000F2\u0006\u0010\"\u001a\u00020\f2\u0006\u00104\u001a\u0002032\u0006\u0010C\u001a\u000203H\u0002¢\u0006\u0004\bI\u0010J\u001a-\u0010K\u001a\u00020\f*\u00020\b2\u0006\u00107\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\bK\u0010L\u001a-\u0010N\u001a\u00020\f*\u00020\b2\u0006\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\bN\u0010O\u001a-\u0010P\u001a\u00020\f*\u00020\b2\u0006\u00107\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\bP\u0010L\u001a-\u0010Q\u001a\u00020\f*\u00020\b2\u0006\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\bQ\u0010O\u001a&\u0010R\u001a\u000203*\u00020\b2\u0006\u00101\u001a\u00020\b2\b\b\u0002\u00104\u001a\u000203H\u0086\u0002¢\u0006\u0004\bR\u0010<\u001a&\u0010S\u001a\u000203*\u00020\b2\u0006\u00107\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u000203H\u0086\u0002¢\u0006\u0004\bS\u00109\u001a?\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00130V*\u00020\b2\u0006\u0010T\u001a\u00020\u00012\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010U\u001a\u00020\fH\u0002¢\u0006\u0004\bW\u0010X\u001aG\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00130V*\u00020\b2\u000e\u0010T\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000Y2\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010U\u001a\u00020\fH\u0002¢\u0006\u0004\bZ\u0010[\u001a\u0017\u0010]\u001a\u00020\\2\u0006\u0010U\u001a\u00020\fH\u0000¢\u0006\u0004\b]\u0010^\u001a?\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00000V*\u00020\b2\u0012\u0010T\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000Y\"\u00020\u00002\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010U\u001a\u00020\f¢\u0006\u0004\b_\u0010`\u001a?\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00000a*\u00020\b2\u0012\u0010T\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000Y\"\u00020\u00002\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010U\u001a\u00020\f¢\u0006\u0004\bb\u0010c\u001a7\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00000a*\u00020\b2\n\u0010T\u001a\u00020\u0001\"\u00020\u00022\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010U\u001a\u00020\f¢\u0006\u0004\bd\u0010e\u001a1\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00000a*\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u00104\u001a\u0002032\u0006\u0010U\u001a\u00020\fH\u0002¢\u0006\u0004\bf\u0010g\u001a\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00000V*\u00020\b¢\u0006\u0004\bh\u0010i\u001a\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00000a*\u00020\b¢\u0006\u0004\bj\u0010k\u001a\u0015\u0010l\u001a\u0004\u0018\u000103*\u00020\u0000H\u0007¢\u0006\u0004\bl\u0010m\"\u0015\u0010p\u001a\u00020\u0013*\u00020\b8F¢\u0006\u0006\u001a\u0004\bn\u0010o\"\u0015\u0010s\u001a\u00020\f*\u00020\b8F¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006t"}, m34209d2 = {"", "", "", "chars", "d1", "(Ljava/lang/String;[C)Ljava/lang/String;", "g1", "e1", "", "c1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "f1", "", "length", "padChar", "l0", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "m0", "(Ljava/lang/String;IC)Ljava/lang/String;", "Lz7/h;", "range", "M0", "(Ljava/lang/CharSequence;Lz7/h;)Ljava/lang/String;", "delimiter", "missingDelimiterValue", "V0", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "W0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "N0", "O0", "Z0", "R0", "S0", "startIndex", "endIndex", "replacement", "x0", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "t0", "(Ljava/lang/CharSequence;II)Ljava/lang/CharSequence;", "prefix", "s0", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "u0", "v0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "thisOffset", "other", "otherOffset", "", "ignoreCase", "r0", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "G0", "(Ljava/lang/CharSequence;CZ)Z", "Q", "I0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "H0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IZ)Z", "R", "d0", "(Ljava/lang/CharSequence;[CIZ)I", "i0", "last", "Z", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Le7/n;", "U", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Le7/n;", "X", "(Ljava/lang/CharSequence;CIZ)I", TypedValues.Custom.S_STRING, "Y", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "e0", "f0", "N", "M", "delimiters", "limit", "LM8/h;", "n0", "(Ljava/lang/CharSequence;[CIZI)LM8/h;", "", "o0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)LM8/h;", "Le7/E;", "y0", "(I)V", "E0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)LM8/h;", "", "A0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "z0", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "B0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "j0", "(Ljava/lang/CharSequence;)LM8/h;", "k0", "(Ljava/lang/CharSequence;)Ljava/util/List;", "b1", "(Ljava/lang/String;)Ljava/lang/Boolean;", "V", "(Ljava/lang/CharSequence;)Lz7/h;", "indices", "W", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/text/StringsKt")
public class Strings2 extends StringsJVM {

    /* JADX INFO: renamed from: N8.y$a */
    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "currentIndex", "Le7/n;", "a", "(Ljava/lang/CharSequence;I)Le7/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<CharSequence, Integer, Tuples<? extends Integer, ? extends Integer>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ char[] f7630e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f7631i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(char[] cArr, boolean z9) {
            super(2);
            this.f7630e = cArr;
            this.f7631i = z9;
        }

        /* JADX INFO: renamed from: a */
        public final Tuples<Integer, Integer> m9073a(CharSequence $receiver, int i10) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            int iM9046d0 = Strings2.m9046d0($receiver, this.f7630e, i10, this.f7631i);
            if (iM9046d0 < 0) {
                return null;
            }
            return Tuples3.m27680a(Integer.valueOf(iM9046d0), 1);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Tuples<? extends Integer, ? extends Integer> mo40893invoke(CharSequence charSequence, Integer num) {
            return m9073a(charSequence, num.intValue());
        }
    }

    /* JADX INFO: renamed from: N8.y$b */
    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "currentIndex", "Le7/n;", "a", "(Ljava/lang/CharSequence;I)Le7/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<CharSequence, Integer, Tuples<? extends Integer, ? extends Integer>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<String> f7632e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f7633i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<String> list, boolean z9) {
            super(2);
            this.f7632e = list;
            this.f7633i = z9;
        }

        /* JADX INFO: renamed from: a */
        public final Tuples<Integer, Integer> m9074a(CharSequence $receiver, int i10) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            Tuples tuplesM9028U = Strings2.m9028U($receiver, this.f7632e, i10, this.f7633i, false);
            if (tuplesM9028U != null) {
                return Tuples3.m27680a(tuplesM9028U.m27666c(), Integer.valueOf(((String) tuplesM9028U.m27667d()).length()));
            }
            return null;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Tuples<? extends Integer, ? extends Integer> mo40893invoke(CharSequence charSequence, Integer num) {
            return m9074a(charSequence, num.intValue());
        }
    }

    /* JADX INFO: renamed from: N8.y$c */
    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lz7/h;", "it", "", "a", "(Lz7/h;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<PrimitiveRanges2, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CharSequence f7634e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(CharSequence charSequence) {
            super(1);
            this.f7634e = charSequence;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(PrimitiveRanges2 it) {
            Intrinsics3.m34267g(it, "it");
            return Strings2.m9013M0(this.f7634e, it);
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static final List<String> m8999A0(CharSequence charSequence, String[] delimiters, boolean z9, int i10) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return m9000B0(charSequence, str, z9, i10);
            }
        }
        Iterable iterableM8225k = _Sequences.m8225k(m9063q0(charSequence, delimiters, 0, z9, i10, 2, null));
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(iterableM8225k, 10));
        Iterator it = iterableM8225k.iterator();
        while (it.hasNext()) {
            arrayList.add(m9013M0(charSequence, (PrimitiveRanges2) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B0 */
    public static final List<String> m9000B0(CharSequence charSequence, String str, boolean z9, int i10) {
        m9071y0(i10);
        int length = 0;
        int iM9036Y = m9036Y(charSequence, str, 0, z9);
        if (iM9036Y == -1 || i10 == 1) {
            return CollectionsJVM.m28616e(charSequence.toString());
        }
        boolean z10 = i10 > 0;
        ArrayList arrayList = new ArrayList(z10 ? _Ranges.m40822f(i10, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iM9036Y).toString());
            length = str.length() + iM9036Y;
            if (z10 && arrayList.size() == i10 - 1) {
                break;
            }
            iM9036Y = m9036Y(charSequence, str, length, z9);
        } while (iM9036Y != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: C0 */
    public static /* synthetic */ List m9001C0(CharSequence charSequence, char[] cArr, boolean z9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m9072z0(charSequence, cArr, z9, i10);
    }

    /* JADX INFO: renamed from: D0 */
    public static /* synthetic */ List m9002D0(CharSequence charSequence, String[] strArr, boolean z9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m8999A0(charSequence, strArr, z9, i10);
    }

    /* JADX INFO: renamed from: E0 */
    public static final Sequence2<String> m9003E0(CharSequence charSequence, String[] delimiters, boolean z9, int i10) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(delimiters, "delimiters");
        return _Sequences.m8239y(m9063q0(charSequence, delimiters, 0, z9, i10, 2, null), new c(charSequence));
    }

    /* JADX INFO: renamed from: F0 */
    public static /* synthetic */ Sequence2 m9004F0(CharSequence charSequence, String[] strArr, boolean z9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m9003E0(charSequence, strArr, z9, i10);
    }

    /* JADX INFO: renamed from: G0 */
    public static final boolean m9005G0(CharSequence charSequence, char c10, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        return charSequence.length() > 0 && Char.m8845d(charSequence.charAt(0), c10, z9);
    }

    /* JADX INFO: renamed from: H0 */
    public static final boolean m9006H0(CharSequence charSequence, CharSequence prefix, int i10, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(prefix, "prefix");
        return (!z9 && (charSequence instanceof String) && (prefix instanceof String)) ? StringsJVM.m8987J((String) charSequence, (String) prefix, i10, false, 4, null) : m9064r0(charSequence, i10, prefix, 0, prefix.length(), z9);
    }

    /* JADX INFO: renamed from: I0 */
    public static final boolean m9007I0(CharSequence charSequence, CharSequence prefix, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(prefix, "prefix");
        return (!z9 && (charSequence instanceof String) && (prefix instanceof String)) ? StringsJVM.m8988K((String) charSequence, (String) prefix, false, 2, null) : m9064r0(charSequence, 0, prefix, 0, prefix.length(), z9);
    }

    /* JADX INFO: renamed from: J0 */
    public static /* synthetic */ boolean m9008J0(CharSequence charSequence, char c10, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m9005G0(charSequence, c10, z9);
    }

    /* JADX INFO: renamed from: K0 */
    public static /* synthetic */ boolean m9009K0(CharSequence charSequence, CharSequence charSequence2, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return m9006H0(charSequence, charSequence2, i10, z9);
    }

    /* JADX INFO: renamed from: L0 */
    public static /* synthetic */ boolean m9011L0(CharSequence charSequence, CharSequence charSequence2, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m9007I0(charSequence, charSequence2, z9);
    }

    /* JADX INFO: renamed from: M */
    public static final boolean m9012M(CharSequence charSequence, char c10, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        return m9042b0(charSequence, c10, 0, z9, 2, null) >= 0;
    }

    /* JADX INFO: renamed from: M0 */
    public static final String m9013M0(CharSequence charSequence, PrimitiveRanges2 range) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(range, "range");
        return charSequence.subSequence(range.getStart().intValue(), range.getEndInclusive().intValue() + 1).toString();
    }

    /* JADX INFO: renamed from: N */
    public static boolean m9014N(CharSequence charSequence, CharSequence other, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(other, "other");
        if (other instanceof String) {
            if (m9044c0(charSequence, (String) other, 0, z9, 2, null) < 0) {
                return false;
            }
        } else if (m9040a0(charSequence, other, 0, charSequence.length(), z9, false, 16, null) < 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: N0 */
    public static String m9015N0(String str, char c10, String missingDelimiterValue) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(missingDelimiterValue, "missingDelimiterValue");
        int iM9042b0 = m9042b0(str, c10, 0, false, 6, null);
        if (iM9042b0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM9042b0 + 1, str.length());
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ boolean m9016O(CharSequence charSequence, char c10, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m9012M(charSequence, c10, z9);
    }

    /* JADX INFO: renamed from: O0 */
    public static String m9017O0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(delimiter, "delimiter");
        Intrinsics3.m34267g(missingDelimiterValue, "missingDelimiterValue");
        int iM9044c0 = m9044c0(str, delimiter, 0, false, 6, null);
        if (iM9044c0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM9044c0 + delimiter.length(), str.length());
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: P */
    public static /* synthetic */ boolean m9018P(CharSequence charSequence, CharSequence charSequence2, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m9014N(charSequence, charSequence2, z9);
    }

    /* JADX INFO: renamed from: P0 */
    public static /* synthetic */ String m9019P0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m9015N0(str, c10, str2);
    }

    /* JADX INFO: renamed from: Q */
    public static final boolean m9020Q(CharSequence charSequence, char c10, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        return charSequence.length() > 0 && Char.m8845d(charSequence.charAt(m9032W(charSequence)), c10, z9);
    }

    /* JADX INFO: renamed from: Q0 */
    public static /* synthetic */ String m9021Q0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m9017O0(str, str2, str3);
    }

    /* JADX INFO: renamed from: R */
    public static final boolean m9022R(CharSequence charSequence, CharSequence suffix, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(suffix, "suffix");
        return (!z9 && (charSequence instanceof String) && (suffix instanceof String)) ? StringsJVM.m8995w((String) charSequence, (String) suffix, false, 2, null) : m9064r0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z9);
    }

    /* JADX INFO: renamed from: R0 */
    public static String m9023R0(String str, char c10, String missingDelimiterValue) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(missingDelimiterValue, "missingDelimiterValue");
        int iM9052g0 = m9052g0(str, c10, 0, false, 6, null);
        if (iM9052g0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM9052g0 + 1, str.length());
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: S */
    public static /* synthetic */ boolean m9024S(CharSequence charSequence, char c10, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m9020Q(charSequence, c10, z9);
    }

    /* JADX INFO: renamed from: S0 */
    public static final String m9025S0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(delimiter, "delimiter");
        Intrinsics3.m34267g(missingDelimiterValue, "missingDelimiterValue");
        int iM9054h0 = m9054h0(str, delimiter, 0, false, 6, null);
        if (iM9054h0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM9054h0 + delimiter.length(), str.length());
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ boolean m9026T(CharSequence charSequence, CharSequence charSequence2, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m9022R(charSequence, charSequence2, z9);
    }

    /* JADX INFO: renamed from: T0 */
    public static /* synthetic */ String m9027T0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m9023R0(str, c10, str2);
    }

    /* JADX INFO: renamed from: U */
    public static final Tuples<Integer, String> m9028U(CharSequence charSequence, Collection<String> collection, int i10, boolean z9, boolean z10) {
        Object next;
        String str;
        Object next2;
        String str2;
        if (!z9 && collection.size() == 1) {
            String str3 = (String) _Collections.m28178L0(collection);
            int iM9044c0 = !z10 ? m9044c0(charSequence, str3, i10, false, 4, null) : m9054h0(charSequence, str3, i10, false, 4, null);
            if (iM9044c0 < 0) {
                return null;
            }
            return Tuples3.m27680a(Integer.valueOf(iM9044c0), str3);
        }
        Progressions2 primitiveRanges2 = !z10 ? new PrimitiveRanges2(_Ranges.m40819c(i10, 0), charSequence.length()) : _Ranges.m40830n(_Ranges.m40822f(i10, m9032W(charSequence)), 0);
        if (charSequence instanceof String) {
            int iM40781b = primitiveRanges2.getFirst();
            int iM40782c = primitiveRanges2.getLast();
            int iM40783d = primitiveRanges2.getStep();
            if ((iM40783d > 0 && iM40781b <= iM40782c) || (iM40783d < 0 && iM40782c <= iM40781b)) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        str2 = (String) next2;
                    } while (!StringsJVM.m8998z(str2, 0, (String) charSequence, iM40781b, str2.length(), z9));
                    String str4 = (String) next2;
                    if (str4 != null) {
                        return Tuples3.m27680a(Integer.valueOf(iM40781b), str4);
                    }
                    if (iM40781b != iM40782c) {
                        iM40781b += iM40783d;
                    }
                }
            }
        } else {
            int iM40781b2 = primitiveRanges2.getFirst();
            int iM40782c2 = primitiveRanges2.getLast();
            int iM40783d2 = primitiveRanges2.getStep();
            if ((iM40783d2 > 0 && iM40781b2 <= iM40782c2) || (iM40783d2 < 0 && iM40782c2 <= iM40781b2)) {
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        str = (String) next;
                    } while (!m9064r0(str, 0, charSequence, iM40781b2, str.length(), z9));
                    String str5 = (String) next;
                    if (str5 != null) {
                        return Tuples3.m27680a(Integer.valueOf(iM40781b2), str5);
                    }
                    if (iM40781b2 != iM40782c2) {
                        iM40781b2 += iM40783d2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public static /* synthetic */ String m9029U0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m9025S0(str, str2, str3);
    }

    /* JADX INFO: renamed from: V */
    public static PrimitiveRanges2 m9030V(CharSequence charSequence) {
        Intrinsics3.m34267g(charSequence, "<this>");
        return new PrimitiveRanges2(0, charSequence.length() - 1);
    }

    /* JADX INFO: renamed from: V0 */
    public static String m9031V0(String str, char c10, String missingDelimiterValue) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(missingDelimiterValue, "missingDelimiterValue");
        int iM9042b0 = m9042b0(str, c10, 0, false, 6, null);
        if (iM9042b0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM9042b0);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: W */
    public static int m9032W(CharSequence charSequence) {
        Intrinsics3.m34267g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: W0 */
    public static String m9033W0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(delimiter, "delimiter");
        Intrinsics3.m34267g(missingDelimiterValue, "missingDelimiterValue");
        int iM9044c0 = m9044c0(str, delimiter, 0, false, 6, null);
        if (iM9044c0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM9044c0);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: X */
    public static final int m9034X(CharSequence charSequence, char c10, int i10, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        return (z9 || !(charSequence instanceof String)) ? m9046d0(charSequence, new char[]{c10}, i10, z9) : ((String) charSequence).indexOf(c10, i10);
    }

    /* JADX INFO: renamed from: X0 */
    public static /* synthetic */ String m9035X0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m9031V0(str, c10, str2);
    }

    /* JADX INFO: renamed from: Y */
    public static final int m9036Y(CharSequence charSequence, String string, int i10, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(string, "string");
        return (z9 || !(charSequence instanceof String)) ? m9040a0(charSequence, string, i10, charSequence.length(), z9, false, 16, null) : ((String) charSequence).indexOf(string, i10);
    }

    /* JADX INFO: renamed from: Y0 */
    public static /* synthetic */ String m9037Y0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m9033W0(str, str2, str3);
    }

    /* JADX INFO: renamed from: Z */
    public static final int m9038Z(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z9, boolean z10) {
        Progressions2 primitiveRanges2 = !z10 ? new PrimitiveRanges2(_Ranges.m40819c(i10, 0), _Ranges.m40822f(i11, charSequence.length())) : _Ranges.m40830n(_Ranges.m40822f(i10, m9032W(charSequence)), _Ranges.m40819c(i11, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iM40781b = primitiveRanges2.getFirst();
            int iM40782c = primitiveRanges2.getLast();
            int iM40783d = primitiveRanges2.getStep();
            if ((iM40783d <= 0 || iM40781b > iM40782c) && (iM40783d >= 0 || iM40782c > iM40781b)) {
                return -1;
            }
            while (!StringsJVM.m8998z((String) charSequence2, 0, (String) charSequence, iM40781b, charSequence2.length(), z9)) {
                if (iM40781b == iM40782c) {
                    return -1;
                }
                iM40781b += iM40783d;
            }
            return iM40781b;
        }
        int iM40781b2 = primitiveRanges2.getFirst();
        int iM40782c2 = primitiveRanges2.getLast();
        int iM40783d2 = primitiveRanges2.getStep();
        if ((iM40783d2 <= 0 || iM40781b2 > iM40782c2) && (iM40783d2 >= 0 || iM40782c2 > iM40781b2)) {
            return -1;
        }
        while (!m9064r0(charSequence2, 0, charSequence, iM40781b2, charSequence2.length(), z9)) {
            if (iM40781b2 == iM40782c2) {
                return -1;
            }
            iM40781b2 += iM40783d2;
        }
        return iM40781b2;
    }

    /* JADX INFO: renamed from: Z0 */
    public static String m9039Z0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(delimiter, "delimiter");
        Intrinsics3.m34267g(missingDelimiterValue, "missingDelimiterValue");
        int iM9054h0 = m9054h0(str, delimiter, 0, false, 6, null);
        if (iM9054h0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM9054h0);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ int m9040a0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z9, boolean z10, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z10 = false;
        }
        return m9038Z(charSequence, charSequence2, i10, i11, z9, z10);
    }

    /* JADX INFO: renamed from: a1 */
    public static /* synthetic */ String m9041a1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m9039Z0(str, str2, str3);
    }

    /* JADX INFO: renamed from: b0 */
    public static /* synthetic */ int m9042b0(CharSequence charSequence, char c10, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return m9034X(charSequence, c10, i10, z9);
    }

    /* JADX INFO: renamed from: b1 */
    public static Boolean m9043b1(String str) {
        Intrinsics3.m34267g(str, "<this>");
        if (Intrinsics3.m34262b(str, "true")) {
            return Boolean.TRUE;
        }
        if (Intrinsics3.m34262b(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public static /* synthetic */ int m9044c0(CharSequence charSequence, String str, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return m9036Y(charSequence, str, i10, z9);
    }

    /* JADX INFO: renamed from: c1 */
    public static CharSequence m9045c1(CharSequence charSequence) {
        Intrinsics3.m34267g(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z9 = false;
        while (i10 <= length) {
            boolean zM8844c = CharJVM.m8844c(charSequence.charAt(!z9 ? i10 : length));
            if (z9) {
                if (!zM8844c) {
                    break;
                }
                length--;
            } else if (zM8844c) {
                i10++;
            } else {
                z9 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    /* JADX INFO: renamed from: d0 */
    public static final int m9046d0(CharSequence charSequence, char[] chars, int i10, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(chars, "chars");
        if (!z9 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(_Arrays.m28502j0(chars), i10);
        }
        PrimitiveIterators primitiveIteratorsM40784e = new PrimitiveRanges2(_Ranges.m40819c(i10, 0), m9032W(charSequence)).iterator();
        while (primitiveIteratorsM40784e.hasNext()) {
            int iNextInt = primitiveIteratorsM40784e.nextInt();
            char cCharAt = charSequence.charAt(iNextInt);
            for (char c10 : chars) {
                if (Char.m8845d(c10, cCharAt, z9)) {
                    return iNextInt;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d1 */
    public static String m9047d1(String str, char... chars) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(chars, "chars");
        int length = str.length() - 1;
        int i10 = 0;
        boolean z9 = false;
        while (i10 <= length) {
            boolean zM28452A = _Arrays.m28452A(chars, str.charAt(!z9 ? i10 : length));
            if (z9) {
                if (!zM28452A) {
                    break;
                }
                length--;
            } else if (zM28452A) {
                i10++;
            } else {
                z9 = true;
            }
        }
        return str.subSequence(i10, length + 1).toString();
    }

    /* JADX INFO: renamed from: e0 */
    public static final int m9048e0(CharSequence charSequence, char c10, int i10, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        return (z9 || !(charSequence instanceof String)) ? m9055i0(charSequence, new char[]{c10}, i10, z9) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    /* JADX INFO: renamed from: e1 */
    public static String m9049e1(String str, char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(chars, "chars");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i10 = length - 1;
            if (!_Arrays.m28452A(chars, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i10 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i10;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: f0 */
    public static final int m9050f0(CharSequence charSequence, String string, int i10, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(string, "string");
        return (z9 || !(charSequence instanceof String)) ? m9038Z(charSequence, string, i10, 0, z9, true) : ((String) charSequence).lastIndexOf(string, i10);
    }

    /* JADX INFO: renamed from: f1 */
    public static CharSequence m9051f1(CharSequence charSequence) {
        Intrinsics3.m34267g(charSequence, "<this>");
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!CharJVM.m8844c(charSequence.charAt(i10))) {
                return charSequence.subSequence(i10, charSequence.length());
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: g0 */
    public static /* synthetic */ int m9052g0(CharSequence charSequence, char c10, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = m9032W(charSequence);
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return m9048e0(charSequence, c10, i10, z9);
    }

    /* JADX INFO: renamed from: g1 */
    public static String m9053g1(String str, char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(chars, "chars");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!_Arrays.m28452A(chars, str.charAt(i10))) {
                charSequenceSubSequence = str.subSequence(i10, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: h0 */
    public static /* synthetic */ int m9054h0(CharSequence charSequence, String str, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = m9032W(charSequence);
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return m9050f0(charSequence, str, i10, z9);
    }

    /* JADX INFO: renamed from: i0 */
    public static final int m9055i0(CharSequence charSequence, char[] chars, int i10, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(chars, "chars");
        if (!z9 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(_Arrays.m28502j0(chars), i10);
        }
        for (int iM40822f = _Ranges.m40822f(i10, m9032W(charSequence)); -1 < iM40822f; iM40822f--) {
            char cCharAt = charSequence.charAt(iM40822f);
            for (char c10 : chars) {
                if (Char.m8845d(c10, cCharAt, z9)) {
                    return iM40822f;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j0 */
    public static final Sequence2<String> m9056j0(CharSequence charSequence) {
        Intrinsics3.m34267g(charSequence, "<this>");
        return m9004F0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    /* JADX INFO: renamed from: k0 */
    public static List<String> m9057k0(CharSequence charSequence) {
        Intrinsics3.m34267g(charSequence, "<this>");
        return _Sequences.m8222F(m9056j0(charSequence));
    }

    /* JADX INFO: renamed from: l0 */
    public static final CharSequence m9058l0(CharSequence charSequence, int i10, char c10) {
        Intrinsics3.m34267g(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i10);
        PrimitiveIterators primitiveIteratorsM40784e = new PrimitiveRanges2(1, i10 - charSequence.length()).iterator();
        while (primitiveIteratorsM40784e.hasNext()) {
            primitiveIteratorsM40784e.nextInt();
            sb.append(c10);
        }
        sb.append(charSequence);
        return sb;
    }

    /* JADX INFO: renamed from: m0 */
    public static String m9059m0(String str, int i10, char c10) {
        Intrinsics3.m34267g(str, "<this>");
        return m9058l0(str, i10, c10).toString();
    }

    /* JADX INFO: renamed from: n0 */
    public static final Sequence2<PrimitiveRanges2> m9060n0(CharSequence charSequence, char[] cArr, int i10, boolean z9, int i11) {
        m9071y0(i11);
        return new Strings(charSequence, i10, i11, new a(cArr, z9));
    }

    /* JADX INFO: renamed from: o0 */
    public static final Sequence2<PrimitiveRanges2> m9061o0(CharSequence charSequence, String[] strArr, int i10, boolean z9, int i11) {
        m9071y0(i11);
        return new Strings(charSequence, i10, i11, new b(_ArraysJvm.m28430f(strArr), z9));
    }

    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ Sequence2 m9062p0(CharSequence charSequence, char[] cArr, int i10, boolean z9, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z9 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m9060n0(charSequence, cArr, i10, z9, i11);
    }

    /* JADX INFO: renamed from: q0 */
    public static /* synthetic */ Sequence2 m9063q0(CharSequence charSequence, String[] strArr, int i10, boolean z9, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z9 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m9061o0(charSequence, strArr, i10, z9, i11);
    }

    /* JADX INFO: renamed from: r0 */
    public static final boolean m9064r0(CharSequence charSequence, int i10, CharSequence other, int i11, int i12, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!Char.m8845d(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z9)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s0 */
    public static String m9065s0(String str, CharSequence prefix) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(prefix, "prefix");
        if (!m9011L0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: t0 */
    public static CharSequence m9066t0(CharSequence charSequence, int i10, int i11) {
        Intrinsics3.m34267g(charSequence, "<this>");
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
        }
        if (i11 == i10) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(charSequence.length() - (i11 - i10));
        sb.append(charSequence, 0, i10);
        Intrinsics3.m34266f(sb, "append(...)");
        sb.append(charSequence, i11, charSequence.length());
        Intrinsics3.m34266f(sb, "append(...)");
        return sb;
    }

    /* JADX INFO: renamed from: u0 */
    public static String m9067u0(String str, CharSequence suffix) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(suffix, "suffix");
        if (!m9026T(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: v0 */
    public static final String m9068v0(String str, String delimiter, String replacement, String missingDelimiterValue) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(delimiter, "delimiter");
        Intrinsics3.m34267g(replacement, "replacement");
        Intrinsics3.m34267g(missingDelimiterValue, "missingDelimiterValue");
        int iM9044c0 = m9044c0(str, delimiter, 0, false, 6, null);
        return iM9044c0 == -1 ? missingDelimiterValue : m9070x0(str, 0, iM9044c0, replacement).toString();
    }

    /* JADX INFO: renamed from: w0 */
    public static /* synthetic */ String m9069w0(String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str4 = str;
        }
        return m9068v0(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: x0 */
    public static final CharSequence m9070x0(CharSequence charSequence, int i10, int i11, CharSequence replacement) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(replacement, "replacement");
        if (i11 >= i10) {
            StringBuilder sb = new StringBuilder();
            sb.append(charSequence, 0, i10);
            Intrinsics3.m34266f(sb, "append(...)");
            sb.append(replacement);
            sb.append(charSequence, i11, charSequence.length());
            Intrinsics3.m34266f(sb, "append(...)");
            return sb;
        }
        throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
    }

    /* JADX INFO: renamed from: y0 */
    public static final void m9071y0(int i10) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
    }

    /* JADX INFO: renamed from: z0 */
    public static final List<String> m9072z0(CharSequence charSequence, char[] delimiters, boolean z9, int i10) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return m9000B0(charSequence, String.valueOf(delimiters[0]), z9, i10);
        }
        Iterable iterableM8225k = _Sequences.m8225k(m9062p0(charSequence, delimiters, 0, z9, i10, 2, null));
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(iterableM8225k, 10));
        Iterator it = iterableM8225k.iterator();
        while (it.hasNext()) {
            arrayList.add(m9013M0(charSequence, (PrimitiveRanges2) it.next()));
        }
        return arrayList;
    }
}
