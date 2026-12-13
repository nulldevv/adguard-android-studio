package com.adguard.mobile.multikit.common.p300ui.view.construct.support;

import android.text.TextUtils;
import p323e7.NoWhenBranchMatchedException;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: Ellipsize.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "", "Lx5/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "None", "Start", "Middle", "End", "Marquee", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum Ellipsize implements Countable {
    None(0),
    Start(1),
    Middle(2),
    End(3),
    Marquee(4);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Ellipsize.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;", "Lx5/e$a;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "<init>", "()V", "Landroid/text/TextUtils$TruncateAt;", "toTruncateAt", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)Landroid/text/TextUtils$TruncateAt;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Countable.a<Ellipsize> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion$a */
        /* JADX INFO: compiled from: Ellipsize.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C7049a extends FunctionReferenceImpl implements InterfaceC10177a<Ellipsize[]> {

            /* JADX INFO: renamed from: e */
            public static final C7049a f25634e = new C7049a();

            public C7049a() {
                super(0, Ellipsize.class, "values", "values()[Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Ellipsize[] invoke() {
                return Ellipsize.values();
            }
        }

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion$b */
        /* JADX INFO: compiled from: Ellipsize.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C7050b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f25635a;

            static {
                int[] iArr = new int[Ellipsize.values().length];
                try {
                    iArr[Ellipsize.None.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Ellipsize.Start.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Ellipsize.Middle.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Ellipsize.End.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Ellipsize.Marquee.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f25635a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TextUtils.TruncateAt toTruncateAt(Ellipsize ellipsize) {
            Intrinsics3.m34267g(ellipsize, "<this>");
            int i10 = C7050b.f25635a[ellipsize.ordinal()];
            if (i10 == 1) {
                return null;
            }
            if (i10 == 2) {
                return TextUtils.TruncateAt.START;
            }
            if (i10 == 3) {
                return TextUtils.TruncateAt.MIDDLE;
            }
            if (i10 == 4) {
                return TextUtils.TruncateAt.END;
            }
            if (i10 == 5) {
                return TextUtils.TruncateAt.MARQUEE;
            }
            throw new NoWhenBranchMatchedException();
        }

        private Companion() {
            super(C7049a.f25634e);
        }
    }

    Ellipsize(int i10) {
        this.code = i10;
    }

    public static EnumEntries<Ellipsize> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }
}
