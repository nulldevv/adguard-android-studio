package p243Y2;

import java.util.Random;
import p129M8._Sequences;
import p334f7._Collections;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Y2.g, reason: use source file name */
/* JADX INFO: compiled from: RandomTextUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LY2/g;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "", "minLength", "maxLength", "b", "(II)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RandomTextUtils {

    /* JADX INFO: renamed from: a */
    public static final RandomTextUtils f12374a = new RandomTextUtils();

    /* JADX INFO: renamed from: Y2.g$a */
    /* JADX INFO: compiled from: RandomTextUtils.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(I)Ljava/lang/Character;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Integer, Character> {

        /* JADX INFO: renamed from: e */
        public static final a f12375e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Character m13798a(int i10) {
            return Character.valueOf("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(new Random().nextInt(62)));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Character invoke(Integer num) {
            return m13798a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m13796a() {
        return m13797b(5, 8);
    }

    /* JADX INFO: renamed from: b */
    public final String m13797b(int minLength, int maxLength) {
        return _Sequences.m8237w(_Sequences.m8239y(_Collections.m28193Z(_Ranges.m40833q(0, minLength + new Random().nextInt(maxLength - minLength))), a.f12375e), "", null, null, 0, null, null, 62, null);
    }
}
