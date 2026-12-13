package p282d2;

import java.util.Random;
import p070H6._Ranges;
import p188U7._Sequences;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: d2.g, reason: use source file name */
/* JADX INFO: compiled from: RandomTextUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Ld2/g;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "", "minLength", "maxLength", "b", "(II)Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RandomTextUtils {

    /* JADX INFO: renamed from: a */
    public static final RandomTextUtils f12113a = new RandomTextUtils();

    /* JADX INFO: renamed from: d2.g$a */
    /* JADX INFO: compiled from: RandomTextUtils.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(I)Ljava/lang/Character;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Integer, Character> {

        /* JADX INFO: renamed from: e */
        public static final a f12114e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Character m14327a(int i9) {
            return Character.valueOf("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(new Random().nextInt(62)));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Character invoke(Integer num) {
            return m14327a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m14325a() {
        return m14326b(5, 8);
    }

    /* JADX INFO: renamed from: b */
    public final String m14326b(int minLength, int maxLength) {
        return _Sequences.m6925w(_Sequences.m6927y(_Collections.m21901Z(_Ranges.m2291o(0, minLength + new Random().nextInt(maxLength - minLength))), a.f12114e), "", null, null, 0, null, null, 62, null);
    }
}
