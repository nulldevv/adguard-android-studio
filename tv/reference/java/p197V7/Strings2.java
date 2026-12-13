package p197V7;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p070H6.PrimitiveRanges2;
import p070H6.Progressions2;
import p070H6._Ranges;
import p188U7.Sequence2;
import p188U7._Sequences;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.PrimitiveIterators;
import p386n6._Arrays;
import p386n6._ArraysJvm;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V7.y, reason: use source file name */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000^\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0013\u001a\u001d\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\u000b\u0010\n\u001a#\u0010\u000f\u001a\u00020\b*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\u00020\u0000*\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u001a\u001a#\u0010\u001e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u001c\u001a#\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010\u001c\u001a#\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b \u0010\u001a\u001a#\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b!\u0010\u001c\u001a)\u0010%\u001a\u00020\b*\u00020\b2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\b¢\u0006\u0004\b%\u0010&\u001a!\u0010'\u001a\u00020\b*\u00020\b2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010*\u001a\u00020\u0000*\u00020\u00002\u0006\u0010)\u001a\u00020\b¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010-\u001a\u00020\u0000*\u00020\u00002\u0006\u0010,\u001a\u00020\b¢\u0006\u0004\b-\u0010+\u001a+\u0010.\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b.\u0010/\u001a;\u00105\u001a\u000203*\u00020\b2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u00104\u001a\u000203H\u0000¢\u0006\u0004\b5\u00106\u001a#\u00108\u001a\u000203*\u00020\b2\u0006\u00107\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b8\u00109\u001a#\u0010:\u001a\u000203*\u00020\b2\u0006\u00107\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b:\u00109\u001a#\u0010;\u001a\u000203*\u00020\b2\u0006\u0010)\u001a\u00020\b2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b;\u0010<\u001a+\u0010=\u001a\u000203*\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b=\u0010>\u001a#\u0010?\u001a\u000203*\u00020\b2\u0006\u0010,\u001a\u00020\b2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b?\u0010<\u001a-\u0010@\u001a\u00020\f*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b@\u0010A\u001a-\u0010B\u001a\u00020\f*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\bB\u0010A\u001a=\u0010D\u001a\u00020\f*\u00020\b2\u0006\u00101\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u00104\u001a\u0002032\b\b\u0002\u0010C\u001a\u000203H\u0002¢\u0006\u0004\bD\u0010E\u001aG\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0000\u0018\u00010H*\u00020\b2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00000F2\u0006\u0010\"\u001a\u00020\f2\u0006\u00104\u001a\u0002032\u0006\u0010C\u001a\u000203H\u0002¢\u0006\u0004\bI\u0010J\u001a-\u0010K\u001a\u00020\f*\u00020\b2\u0006\u00107\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\bK\u0010L\u001a-\u0010N\u001a\u00020\f*\u00020\b2\u0006\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\bN\u0010O\u001a-\u0010P\u001a\u00020\f*\u00020\b2\u0006\u00107\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\bP\u0010L\u001a-\u0010Q\u001a\u00020\f*\u00020\b2\u0006\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\bQ\u0010O\u001a&\u0010R\u001a\u000203*\u00020\b2\u0006\u00101\u001a\u00020\b2\b\b\u0002\u00104\u001a\u000203H\u0086\u0002¢\u0006\u0004\bR\u0010<\u001a&\u0010S\u001a\u000203*\u00020\b2\u0006\u00107\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u000203H\u0086\u0002¢\u0006\u0004\bS\u00109\u001a?\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00130V*\u00020\b2\u0006\u0010T\u001a\u00020\u00012\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010U\u001a\u00020\fH\u0002¢\u0006\u0004\bW\u0010X\u001aG\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00130V*\u00020\b2\u000e\u0010T\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000Y2\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010U\u001a\u00020\fH\u0002¢\u0006\u0004\bZ\u0010[\u001a\u0017\u0010]\u001a\u00020\\2\u0006\u0010U\u001a\u00020\fH\u0000¢\u0006\u0004\b]\u0010^\u001a?\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00000V*\u00020\b2\u0012\u0010T\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000Y\"\u00020\u00002\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010U\u001a\u00020\f¢\u0006\u0004\b_\u0010`\u001a?\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00000a*\u00020\b2\u0012\u0010T\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000Y\"\u00020\u00002\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010U\u001a\u00020\f¢\u0006\u0004\bb\u0010c\u001a7\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00000a*\u00020\b2\n\u0010T\u001a\u00020\u0001\"\u00020\u00022\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010U\u001a\u00020\f¢\u0006\u0004\bd\u0010e\u001a1\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00000a*\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u00104\u001a\u0002032\u0006\u0010U\u001a\u00020\fH\u0002¢\u0006\u0004\bf\u0010g\u001a\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00000V*\u00020\b¢\u0006\u0004\bh\u0010i\u001a\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00000a*\u00020\b¢\u0006\u0004\bj\u0010k\u001a\u0015\u0010l\u001a\u0004\u0018\u000103*\u00020\u0000H\u0007¢\u0006\u0004\bl\u0010m\"\u0015\u0010p\u001a\u00020\u0013*\u00020\b8F¢\u0006\u0006\u001a\u0004\bn\u0010o\"\u0015\u0010s\u001a\u00020\f*\u00020\b8F¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006t"}, m19802d2 = {"", "", "", "chars", "d1", "(Ljava/lang/String;[C)Ljava/lang/String;", "g1", "e1", "", "c1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "f1", "", "length", "padChar", "l0", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "m0", "(Ljava/lang/String;IC)Ljava/lang/String;", "LH6/h;", "range", "M0", "(Ljava/lang/CharSequence;LH6/h;)Ljava/lang/String;", "delimiter", "missingDelimiterValue", "V0", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "W0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "N0", "O0", "Z0", "R0", "S0", "startIndex", "endIndex", "replacement", "x0", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "t0", "(Ljava/lang/CharSequence;II)Ljava/lang/CharSequence;", "prefix", "s0", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "u0", "v0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "thisOffset", "other", "otherOffset", "", "ignoreCase", "r0", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "G0", "(Ljava/lang/CharSequence;CZ)Z", "Q", "I0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "H0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IZ)Z", "R", "d0", "(Ljava/lang/CharSequence;[CIZ)I", "i0", "last", "Z", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Lm6/n;", "U", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lm6/n;", "X", "(Ljava/lang/CharSequence;CIZ)I", TypedValues.Custom.S_STRING, "Y", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "e0", "f0", "N", "M", "delimiters", "limit", "LU7/h;", "n0", "(Ljava/lang/CharSequence;[CIZI)LU7/h;", "", "o0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)LU7/h;", "Lm6/E;", "y0", "(I)V", "E0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)LU7/h;", "", "A0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "z0", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "B0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "j0", "(Ljava/lang/CharSequence;)LU7/h;", "k0", "(Ljava/lang/CharSequence;)Ljava/util/List;", "b1", "(Ljava/lang/String;)Ljava/lang/Boolean;", "V", "(Ljava/lang/CharSequence;)LH6/h;", "indices", "W", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/text/StringsKt")
public class Strings2 extends StringsJVM {

    /* JADX INFO: renamed from: V7.y$a */
    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "", "currentIndex", "Lm6/n;", "a", "(Ljava/lang/CharSequence;I)Lm6/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<CharSequence, Integer, Tuples<? extends Integer, ? extends Integer>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ char[] f5987e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5988i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(char[] cArr, boolean z9) {
            super(2);
            this.f5987e = cArr;
            this.f5988i = z9;
        }

        /* JADX INFO: renamed from: a */
        public final Tuples<Integer, Integer> m7219a(CharSequence $receiver, int i9) {
            Intrinsics.m19859f($receiver, "$this$$receiver");
            int iM7192d0 = Strings2.m7192d0($receiver, this.f5987e, i9, this.f5988i);
            if (iM7192d0 < 0) {
                return null;
            }
            return Tuples3.m21624a(Integer.valueOf(iM7192d0), 1);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Tuples<? extends Integer, ? extends Integer> mo26418invoke(CharSequence charSequence, Integer num) {
            return m7219a(charSequence, num.intValue());
        }
    }

    /* JADX INFO: renamed from: V7.y$b */
    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "", "currentIndex", "Lm6/n;", "a", "(Ljava/lang/CharSequence;I)Lm6/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<CharSequence, Integer, Tuples<? extends Integer, ? extends Integer>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<String> f5989e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5990i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<String> list, boolean z9) {
            super(2);
            this.f5989e = list;
            this.f5990i = z9;
        }

        /* JADX INFO: renamed from: a */
        public final Tuples<Integer, Integer> m7220a(CharSequence $receiver, int i9) {
            Intrinsics.m19859f($receiver, "$this$$receiver");
            Tuples tuplesM7174U = Strings2.m7174U($receiver, this.f5989e, i9, this.f5990i, false);
            if (tuplesM7174U != null) {
                return Tuples3.m21624a(tuplesM7174U.m21610c(), Integer.valueOf(((String) tuplesM7174U.m21611d()).length()));
            }
            return null;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Tuples<? extends Integer, ? extends Integer> mo26418invoke(CharSequence charSequence, Integer num) {
            return m7220a(charSequence, num.intValue());
        }
    }

    /* JADX INFO: renamed from: V7.y$c */
    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LH6/h;", "it", "", "a", "(LH6/h;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<PrimitiveRanges2, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CharSequence f5991e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(CharSequence charSequence) {
            super(1);
            this.f5991e = charSequence;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(PrimitiveRanges2 it) {
            Intrinsics.m19859f(it, "it");
            return Strings2.m7159M0(this.f5991e, it);
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static final List<String> m7145A0(CharSequence charSequence, String[] delimiters, boolean z9, int i9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return m7146B0(charSequence, str, z9, i9);
            }
        }
        Iterable iterableM6913k = _Sequences.m6913k(m7209q0(charSequence, delimiters, 0, z9, i9, 2, null));
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(iterableM6913k, 10));
        Iterator it = iterableM6913k.iterator();
        while (it.hasNext()) {
            arrayList.add(m7159M0(charSequence, (PrimitiveRanges2) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B0 */
    public static final List<String> m7146B0(CharSequence charSequence, String str, boolean z9, int i9) {
        m7217y0(i9);
        int length = 0;
        int iM7182Y = m7182Y(charSequence, str, 0, z9);
        if (iM7182Y == -1 || i9 == 1) {
            return CollectionsJVM.m22317e(charSequence.toString());
        }
        boolean z10 = i9 > 0;
        ArrayList arrayList = new ArrayList(z10 ? _Ranges.m2281e(i9, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iM7182Y).toString());
            length = str.length() + iM7182Y;
            if (z10 && arrayList.size() == i9 - 1) {
                break;
            }
            iM7182Y = m7182Y(charSequence, str, length, z9);
        } while (iM7182Y != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: C0 */
    public static /* synthetic */ List m7147C0(CharSequence charSequence, char[] cArr, boolean z9, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return m7218z0(charSequence, cArr, z9, i9);
    }

    /* JADX INFO: renamed from: D0 */
    public static /* synthetic */ List m7148D0(CharSequence charSequence, String[] strArr, boolean z9, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return m7145A0(charSequence, strArr, z9, i9);
    }

    /* JADX INFO: renamed from: E0 */
    public static final Sequence2<String> m7149E0(CharSequence charSequence, String[] delimiters, boolean z9, int i9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(delimiters, "delimiters");
        return _Sequences.m6927y(m7209q0(charSequence, delimiters, 0, z9, i9, 2, null), new c(charSequence));
    }

    /* JADX INFO: renamed from: F0 */
    public static /* synthetic */ Sequence2 m7150F0(CharSequence charSequence, String[] strArr, boolean z9, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return m7149E0(charSequence, strArr, z9, i9);
    }

    /* JADX INFO: renamed from: G0 */
    public static final boolean m7151G0(CharSequence charSequence, char c9, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        return charSequence.length() > 0 && Char.m6996d(charSequence.charAt(0), c9, z9);
    }

    /* JADX INFO: renamed from: H0 */
    public static final boolean m7152H0(CharSequence charSequence, CharSequence prefix, int i9, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(prefix, "prefix");
        return (!z9 && (charSequence instanceof String) && (prefix instanceof String)) ? StringsJVM.m7133J((String) charSequence, (String) prefix, i9, false, 4, null) : m7210r0(charSequence, i9, prefix, 0, prefix.length(), z9);
    }

    /* JADX INFO: renamed from: I0 */
    public static final boolean m7153I0(CharSequence charSequence, CharSequence prefix, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(prefix, "prefix");
        return (!z9 && (charSequence instanceof String) && (prefix instanceof String)) ? StringsJVM.m7134K((String) charSequence, (String) prefix, false, 2, null) : m7210r0(charSequence, 0, prefix, 0, prefix.length(), z9);
    }

    /* JADX INFO: renamed from: J0 */
    public static /* synthetic */ boolean m7154J0(CharSequence charSequence, char c9, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return m7151G0(charSequence, c9, z9);
    }

    /* JADX INFO: renamed from: K0 */
    public static /* synthetic */ boolean m7155K0(CharSequence charSequence, CharSequence charSequence2, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m7152H0(charSequence, charSequence2, i9, z9);
    }

    /* JADX INFO: renamed from: L0 */
    public static /* synthetic */ boolean m7157L0(CharSequence charSequence, CharSequence charSequence2, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return m7153I0(charSequence, charSequence2, z9);
    }

    /* JADX INFO: renamed from: M */
    public static final boolean m7158M(CharSequence charSequence, char c9, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        return m7188b0(charSequence, c9, 0, z9, 2, null) >= 0;
    }

    /* JADX INFO: renamed from: M0 */
    public static final String m7159M0(CharSequence charSequence, PrimitiveRanges2 range) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(range, "range");
        return charSequence.subSequence(range.getStart().intValue(), range.getEndInclusive().intValue() + 1).toString();
    }

    /* JADX INFO: renamed from: N */
    public static boolean m7160N(CharSequence charSequence, CharSequence other, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(other, "other");
        if (other instanceof String) {
            if (m7190c0(charSequence, (String) other, 0, z9, 2, null) < 0) {
                return false;
            }
        } else if (m7186a0(charSequence, other, 0, charSequence.length(), z9, false, 16, null) < 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: N0 */
    public static String m7161N0(String str, char c9, String missingDelimiterValue) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(missingDelimiterValue, "missingDelimiterValue");
        int iM7188b0 = m7188b0(str, c9, 0, false, 6, null);
        if (iM7188b0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM7188b0 + 1, str.length());
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ boolean m7162O(CharSequence charSequence, char c9, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return m7158M(charSequence, c9, z9);
    }

    /* JADX INFO: renamed from: O0 */
    public static String m7163O0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(delimiter, "delimiter");
        Intrinsics.m19859f(missingDelimiterValue, "missingDelimiterValue");
        int iM7190c0 = m7190c0(str, delimiter, 0, false, 6, null);
        if (iM7190c0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM7190c0 + delimiter.length(), str.length());
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: P */
    public static /* synthetic */ boolean m7164P(CharSequence charSequence, CharSequence charSequence2, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return m7160N(charSequence, charSequence2, z9);
    }

    /* JADX INFO: renamed from: P0 */
    public static /* synthetic */ String m7165P0(String str, char c9, String str2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str2 = str;
        }
        return m7161N0(str, c9, str2);
    }

    /* JADX INFO: renamed from: Q */
    public static final boolean m7166Q(CharSequence charSequence, char c9, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        return charSequence.length() > 0 && Char.m6996d(charSequence.charAt(m7178W(charSequence)), c9, z9);
    }

    /* JADX INFO: renamed from: Q0 */
    public static /* synthetic */ String m7167Q0(String str, String str2, String str3, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str3 = str;
        }
        return m7163O0(str, str2, str3);
    }

    /* JADX INFO: renamed from: R */
    public static final boolean m7168R(CharSequence charSequence, CharSequence suffix, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(suffix, "suffix");
        return (!z9 && (charSequence instanceof String) && (suffix instanceof String)) ? StringsJVM.m7141w((String) charSequence, (String) suffix, false, 2, null) : m7210r0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z9);
    }

    /* JADX INFO: renamed from: R0 */
    public static String m7169R0(String str, char c9, String missingDelimiterValue) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(missingDelimiterValue, "missingDelimiterValue");
        int iM7198g0 = m7198g0(str, c9, 0, false, 6, null);
        if (iM7198g0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM7198g0 + 1, str.length());
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: S */
    public static /* synthetic */ boolean m7170S(CharSequence charSequence, char c9, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return m7166Q(charSequence, c9, z9);
    }

    /* JADX INFO: renamed from: S0 */
    public static final String m7171S0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(delimiter, "delimiter");
        Intrinsics.m19859f(missingDelimiterValue, "missingDelimiterValue");
        int iM7200h0 = m7200h0(str, delimiter, 0, false, 6, null);
        if (iM7200h0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM7200h0 + delimiter.length(), str.length());
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ boolean m7172T(CharSequence charSequence, CharSequence charSequence2, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return m7168R(charSequence, charSequence2, z9);
    }

    /* JADX INFO: renamed from: T0 */
    public static /* synthetic */ String m7173T0(String str, char c9, String str2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str2 = str;
        }
        return m7169R0(str, c9, str2);
    }

    /* JADX INFO: renamed from: U */
    public static final Tuples<Integer, String> m7174U(CharSequence charSequence, Collection<String> collection, int i9, boolean z9, boolean z10) {
        Object next;
        String str;
        Object next2;
        String str2;
        if (!z9 && collection.size() == 1) {
            String str3 = (String) _Collections.m21886L0(collection);
            int iM7190c0 = !z10 ? m7190c0(charSequence, str3, i9, false, 4, null) : m7200h0(charSequence, str3, i9, false, 4, null);
            if (iM7190c0 < 0) {
                return null;
            }
            return Tuples3.m21624a(Integer.valueOf(iM7190c0), str3);
        }
        Progressions2 primitiveRanges2 = !z10 ? new PrimitiveRanges2(_Ranges.m2279c(i9, 0), charSequence.length()) : _Ranges.m2289m(_Ranges.m2281e(i9, m7178W(charSequence)), 0);
        if (charSequence instanceof String) {
            int iM2243b = primitiveRanges2.getFirst();
            int iM2244c = primitiveRanges2.getLast();
            int iM2245d = primitiveRanges2.getStep();
            if ((iM2245d > 0 && iM2243b <= iM2244c) || (iM2245d < 0 && iM2244c <= iM2243b)) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        str2 = (String) next2;
                    } while (!StringsJVM.m7144z(str2, 0, (String) charSequence, iM2243b, str2.length(), z9));
                    String str4 = (String) next2;
                    if (str4 != null) {
                        return Tuples3.m21624a(Integer.valueOf(iM2243b), str4);
                    }
                    if (iM2243b != iM2244c) {
                        iM2243b += iM2245d;
                    }
                }
            }
        } else {
            int iM2243b2 = primitiveRanges2.getFirst();
            int iM2244c2 = primitiveRanges2.getLast();
            int iM2245d2 = primitiveRanges2.getStep();
            if ((iM2245d2 > 0 && iM2243b2 <= iM2244c2) || (iM2245d2 < 0 && iM2244c2 <= iM2243b2)) {
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        str = (String) next;
                    } while (!m7210r0(str, 0, charSequence, iM2243b2, str.length(), z9));
                    String str5 = (String) next;
                    if (str5 != null) {
                        return Tuples3.m21624a(Integer.valueOf(iM2243b2), str5);
                    }
                    if (iM2243b2 != iM2244c2) {
                        iM2243b2 += iM2245d2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public static /* synthetic */ String m7175U0(String str, String str2, String str3, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str3 = str;
        }
        return m7171S0(str, str2, str3);
    }

    /* JADX INFO: renamed from: V */
    public static PrimitiveRanges2 m7176V(CharSequence charSequence) {
        Intrinsics.m19859f(charSequence, "<this>");
        return new PrimitiveRanges2(0, charSequence.length() - 1);
    }

    /* JADX INFO: renamed from: V0 */
    public static String m7177V0(String str, char c9, String missingDelimiterValue) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(missingDelimiterValue, "missingDelimiterValue");
        int iM7188b0 = m7188b0(str, c9, 0, false, 6, null);
        if (iM7188b0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM7188b0);
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: W */
    public static int m7178W(CharSequence charSequence) {
        Intrinsics.m19859f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: W0 */
    public static final String m7179W0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(delimiter, "delimiter");
        Intrinsics.m19859f(missingDelimiterValue, "missingDelimiterValue");
        int iM7190c0 = m7190c0(str, delimiter, 0, false, 6, null);
        if (iM7190c0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM7190c0);
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: X */
    public static final int m7180X(CharSequence charSequence, char c9, int i9, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        return (z9 || !(charSequence instanceof String)) ? m7192d0(charSequence, new char[]{c9}, i9, z9) : ((String) charSequence).indexOf(c9, i9);
    }

    /* JADX INFO: renamed from: X0 */
    public static /* synthetic */ String m7181X0(String str, char c9, String str2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str2 = str;
        }
        return m7177V0(str, c9, str2);
    }

    /* JADX INFO: renamed from: Y */
    public static final int m7182Y(CharSequence charSequence, String string, int i9, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(string, "string");
        return (z9 || !(charSequence instanceof String)) ? m7186a0(charSequence, string, i9, charSequence.length(), z9, false, 16, null) : ((String) charSequence).indexOf(string, i9);
    }

    /* JADX INFO: renamed from: Y0 */
    public static /* synthetic */ String m7183Y0(String str, String str2, String str3, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str3 = str;
        }
        return m7179W0(str, str2, str3);
    }

    /* JADX INFO: renamed from: Z */
    public static final int m7184Z(CharSequence charSequence, CharSequence charSequence2, int i9, int i10, boolean z9, boolean z10) {
        Progressions2 primitiveRanges2 = !z10 ? new PrimitiveRanges2(_Ranges.m2279c(i9, 0), _Ranges.m2281e(i10, charSequence.length())) : _Ranges.m2289m(_Ranges.m2281e(i9, m7178W(charSequence)), _Ranges.m2279c(i10, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iM2243b = primitiveRanges2.getFirst();
            int iM2244c = primitiveRanges2.getLast();
            int iM2245d = primitiveRanges2.getStep();
            if ((iM2245d <= 0 || iM2243b > iM2244c) && (iM2245d >= 0 || iM2244c > iM2243b)) {
                return -1;
            }
            while (!StringsJVM.m7144z((String) charSequence2, 0, (String) charSequence, iM2243b, charSequence2.length(), z9)) {
                if (iM2243b == iM2244c) {
                    return -1;
                }
                iM2243b += iM2245d;
            }
            return iM2243b;
        }
        int iM2243b2 = primitiveRanges2.getFirst();
        int iM2244c2 = primitiveRanges2.getLast();
        int iM2245d2 = primitiveRanges2.getStep();
        if ((iM2245d2 <= 0 || iM2243b2 > iM2244c2) && (iM2245d2 >= 0 || iM2244c2 > iM2243b2)) {
            return -1;
        }
        while (!m7210r0(charSequence2, 0, charSequence, iM2243b2, charSequence2.length(), z9)) {
            if (iM2243b2 == iM2244c2) {
                return -1;
            }
            iM2243b2 += iM2245d2;
        }
        return iM2243b2;
    }

    /* JADX INFO: renamed from: Z0 */
    public static String m7185Z0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(delimiter, "delimiter");
        Intrinsics.m19859f(missingDelimiterValue, "missingDelimiterValue");
        int iM7200h0 = m7200h0(str, delimiter, 0, false, 6, null);
        if (iM7200h0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM7200h0);
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ int m7186a0(CharSequence charSequence, CharSequence charSequence2, int i9, int i10, boolean z9, boolean z10, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            z10 = false;
        }
        return m7184Z(charSequence, charSequence2, i9, i10, z9, z10);
    }

    /* JADX INFO: renamed from: a1 */
    public static /* synthetic */ String m7187a1(String str, String str2, String str3, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str3 = str;
        }
        return m7185Z0(str, str2, str3);
    }

    /* JADX INFO: renamed from: b0 */
    public static /* synthetic */ int m7188b0(CharSequence charSequence, char c9, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m7180X(charSequence, c9, i9, z9);
    }

    /* JADX INFO: renamed from: b1 */
    public static Boolean m7189b1(String str) {
        Intrinsics.m19859f(str, "<this>");
        if (Intrinsics.m19854a(str, "true")) {
            return Boolean.TRUE;
        }
        if (Intrinsics.m19854a(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public static /* synthetic */ int m7190c0(CharSequence charSequence, String str, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m7182Y(charSequence, str, i9, z9);
    }

    /* JADX INFO: renamed from: c1 */
    public static CharSequence m7191c1(CharSequence charSequence) {
        Intrinsics.m19859f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i9 = 0;
        boolean z9 = false;
        while (i9 <= length) {
            boolean zM6995c = CharJVM.m6995c(charSequence.charAt(!z9 ? i9 : length));
            if (z9) {
                if (!zM6995c) {
                    break;
                }
                length--;
            } else if (zM6995c) {
                i9++;
            } else {
                z9 = true;
            }
        }
        return charSequence.subSequence(i9, length + 1);
    }

    /* JADX INFO: renamed from: d0 */
    public static final int m7192d0(CharSequence charSequence, char[] chars, int i9, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(chars, "chars");
        if (!z9 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(_Arrays.m22200g0(chars), i9);
        }
        PrimitiveIterators primitiveIteratorsM2246e = new PrimitiveRanges2(_Ranges.m2279c(i9, 0), m7178W(charSequence)).iterator();
        while (primitiveIteratorsM2246e.hasNext()) {
            int iNextInt = primitiveIteratorsM2246e.nextInt();
            char cCharAt = charSequence.charAt(iNextInt);
            for (char c9 : chars) {
                if (Char.m6996d(c9, cCharAt, z9)) {
                    return iNextInt;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d1 */
    public static String m7193d1(String str, char... chars) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(chars, "chars");
        int length = str.length() - 1;
        int i9 = 0;
        boolean z9 = false;
        while (i9 <= length) {
            boolean zM22158A = _Arrays.m22158A(chars, str.charAt(!z9 ? i9 : length));
            if (z9) {
                if (!zM22158A) {
                    break;
                }
                length--;
            } else if (zM22158A) {
                i9++;
            } else {
                z9 = true;
            }
        }
        return str.subSequence(i9, length + 1).toString();
    }

    /* JADX INFO: renamed from: e0 */
    public static final int m7194e0(CharSequence charSequence, char c9, int i9, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        return (z9 || !(charSequence instanceof String)) ? m7201i0(charSequence, new char[]{c9}, i9, z9) : ((String) charSequence).lastIndexOf(c9, i9);
    }

    /* JADX INFO: renamed from: e1 */
    public static String m7195e1(String str, char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(chars, "chars");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i9 = length - 1;
            if (!_Arrays.m22158A(chars, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i9 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i9;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: f0 */
    public static final int m7196f0(CharSequence charSequence, String string, int i9, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(string, "string");
        return (z9 || !(charSequence instanceof String)) ? m7184Z(charSequence, string, i9, 0, z9, true) : ((String) charSequence).lastIndexOf(string, i9);
    }

    /* JADX INFO: renamed from: f1 */
    public static CharSequence m7197f1(CharSequence charSequence) {
        Intrinsics.m19859f(charSequence, "<this>");
        int length = charSequence.length();
        for (int i9 = 0; i9 < length; i9++) {
            if (!CharJVM.m6995c(charSequence.charAt(i9))) {
                return charSequence.subSequence(i9, charSequence.length());
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: g0 */
    public static /* synthetic */ int m7198g0(CharSequence charSequence, char c9, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = m7178W(charSequence);
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m7194e0(charSequence, c9, i9, z9);
    }

    /* JADX INFO: renamed from: g1 */
    public static String m7199g1(String str, char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(chars, "chars");
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            if (!_Arrays.m22158A(chars, str.charAt(i9))) {
                charSequenceSubSequence = str.subSequence(i9, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: h0 */
    public static /* synthetic */ int m7200h0(CharSequence charSequence, String str, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = m7178W(charSequence);
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m7196f0(charSequence, str, i9, z9);
    }

    /* JADX INFO: renamed from: i0 */
    public static final int m7201i0(CharSequence charSequence, char[] chars, int i9, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(chars, "chars");
        if (!z9 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(_Arrays.m22200g0(chars), i9);
        }
        for (int iM2281e = _Ranges.m2281e(i9, m7178W(charSequence)); -1 < iM2281e; iM2281e--) {
            char cCharAt = charSequence.charAt(iM2281e);
            for (char c9 : chars) {
                if (Char.m6996d(c9, cCharAt, z9)) {
                    return iM2281e;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j0 */
    public static final Sequence2<String> m7202j0(CharSequence charSequence) {
        Intrinsics.m19859f(charSequence, "<this>");
        return m7150F0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    /* JADX INFO: renamed from: k0 */
    public static final List<String> m7203k0(CharSequence charSequence) {
        Intrinsics.m19859f(charSequence, "<this>");
        return _Sequences.m6910E(m7202j0(charSequence));
    }

    /* JADX INFO: renamed from: l0 */
    public static final CharSequence m7204l0(CharSequence charSequence, int i9, char c9) {
        Intrinsics.m19859f(charSequence, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException("Desired length " + i9 + " is less than zero.");
        }
        if (i9 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i9);
        PrimitiveIterators primitiveIteratorsM2246e = new PrimitiveRanges2(1, i9 - charSequence.length()).iterator();
        while (primitiveIteratorsM2246e.hasNext()) {
            primitiveIteratorsM2246e.nextInt();
            sb.append(c9);
        }
        sb.append(charSequence);
        return sb;
    }

    /* JADX INFO: renamed from: m0 */
    public static String m7205m0(String str, int i9, char c9) {
        Intrinsics.m19859f(str, "<this>");
        return m7204l0(str, i9, c9).toString();
    }

    /* JADX INFO: renamed from: n0 */
    public static final Sequence2<PrimitiveRanges2> m7206n0(CharSequence charSequence, char[] cArr, int i9, boolean z9, int i10) {
        m7217y0(i10);
        return new Strings(charSequence, i9, i10, new a(cArr, z9));
    }

    /* JADX INFO: renamed from: o0 */
    public static final Sequence2<PrimitiveRanges2> m7207o0(CharSequence charSequence, String[] strArr, int i9, boolean z9, int i10) {
        m7217y0(i10);
        return new Strings(charSequence, i9, i10, new b(_ArraysJvm.m22136f(strArr), z9));
    }

    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ Sequence2 m7208p0(CharSequence charSequence, char[] cArr, int i9, boolean z9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i9 = 0;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return m7206n0(charSequence, cArr, i9, z9, i10);
    }

    /* JADX INFO: renamed from: q0 */
    public static /* synthetic */ Sequence2 m7209q0(CharSequence charSequence, String[] strArr, int i9, boolean z9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i9 = 0;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return m7207o0(charSequence, strArr, i9, z9, i10);
    }

    /* JADX INFO: renamed from: r0 */
    public static final boolean m7210r0(CharSequence charSequence, int i9, CharSequence other, int i10, int i11, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(other, "other");
        if (i10 < 0 || i9 < 0 || i9 > charSequence.length() - i11 || i10 > other.length() - i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!Char.m6996d(charSequence.charAt(i9 + i12), other.charAt(i10 + i12), z9)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s0 */
    public static String m7211s0(String str, CharSequence prefix) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(prefix, "prefix");
        if (!m7157L0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: t0 */
    public static CharSequence m7212t0(CharSequence charSequence, int i9, int i10) {
        Intrinsics.m19859f(charSequence, "<this>");
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("End index (" + i10 + ") is less than start index (" + i9 + ").");
        }
        if (i10 == i9) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(charSequence.length() - (i10 - i9));
        sb.append(charSequence, 0, i9);
        Intrinsics.m19858e(sb, "append(...)");
        sb.append(charSequence, i10, charSequence.length());
        Intrinsics.m19858e(sb, "append(...)");
        return sb;
    }

    /* JADX INFO: renamed from: u0 */
    public static String m7213u0(String str, CharSequence suffix) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(suffix, "suffix");
        if (!m7172T(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: v0 */
    public static final String m7214v0(String str, String delimiter, String replacement, String missingDelimiterValue) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(delimiter, "delimiter");
        Intrinsics.m19859f(replacement, "replacement");
        Intrinsics.m19859f(missingDelimiterValue, "missingDelimiterValue");
        int iM7190c0 = m7190c0(str, delimiter, 0, false, 6, null);
        return iM7190c0 == -1 ? missingDelimiterValue : m7216x0(str, 0, iM7190c0, replacement).toString();
    }

    /* JADX INFO: renamed from: w0 */
    public static /* synthetic */ String m7215w0(String str, String str2, String str3, String str4, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            str4 = str;
        }
        return m7214v0(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: x0 */
    public static final CharSequence m7216x0(CharSequence charSequence, int i9, int i10, CharSequence replacement) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(replacement, "replacement");
        if (i10 >= i9) {
            StringBuilder sb = new StringBuilder();
            sb.append(charSequence, 0, i9);
            Intrinsics.m19858e(sb, "append(...)");
            sb.append(replacement);
            sb.append(charSequence, i10, charSequence.length());
            Intrinsics.m19858e(sb, "append(...)");
            return sb;
        }
        throw new IndexOutOfBoundsException("End index (" + i10 + ") is less than start index (" + i9 + ").");
    }

    /* JADX INFO: renamed from: y0 */
    public static final void m7217y0(int i9) {
        if (i9 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i9).toString());
    }

    /* JADX INFO: renamed from: z0 */
    public static final List<String> m7218z0(CharSequence charSequence, char[] delimiters, boolean z9, int i9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return m7146B0(charSequence, String.valueOf(delimiters[0]), z9, i9);
        }
        Iterable iterableM6913k = _Sequences.m6913k(m7208p0(charSequence, delimiters, 0, z9, i9, 2, null));
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(iterableM6913k, 10));
        Iterator it = iterableM6913k.iterator();
        while (it.hasNext()) {
            arrayList.add(m7159M0(charSequence, (PrimitiveRanges2) it.next()));
        }
        return arrayList;
    }
}
