package com.adguard.mobile.multikit.common.p274ui.view.construct.support;

import android.text.TextUtils;
import p016B6.InterfaceC0107a;
import p376m6.NoWhenBranchMatchedException;
import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Ellipsize.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "", "Lt4/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "None", "Start", "Middle", "End", "Marquee", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum Ellipsize implements Countable {
    None(0),
    Start(1),
    Middle(2),
    End(3),
    Marquee(4);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Ellipsize.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;", "Lt4/e$a;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "<init>", "()V", "Landroid/text/TextUtils$TruncateAt;", "toTruncateAt", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)Landroid/text/TextUtils$TruncateAt;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends Countable.a<Ellipsize> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion$a */
        /* JADX INFO: compiled from: Ellipsize.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C4430a extends FunctionReferenceImpl implements InterfaceC0107a<Ellipsize[]> {

            /* JADX INFO: renamed from: e */
            public static final C4430a f11160e = new C4430a();

            public C4430a() {
                super(0, Ellipsize.class, "values", "values()[Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", 0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final Ellipsize[] invoke() {
                return Ellipsize.values();
            }
        }

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion$b */
        /* JADX INFO: compiled from: Ellipsize.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C4431b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f11161a;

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
                f11161a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TextUtils.TruncateAt toTruncateAt(Ellipsize ellipsize) {
            Intrinsics.m19859f(ellipsize, "<this>");
            int i9 = C4431b.f11161a[ellipsize.ordinal()];
            if (i9 == 1) {
                return null;
            }
            if (i9 == 2) {
                return TextUtils.TruncateAt.START;
            }
            if (i9 == 3) {
                return TextUtils.TruncateAt.MIDDLE;
            }
            if (i9 == 4) {
                return TextUtils.TruncateAt.END;
            }
            if (i9 == 5) {
                return TextUtils.TruncateAt.MARQUEE;
            }
            throw new NoWhenBranchMatchedException();
        }

        private Companion() {
            super(C4430a.f11160e);
        }
    }

    Ellipsize(int i9) {
        this.code = i9;
    }

    public static EnumEntries<Ellipsize> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }
}
