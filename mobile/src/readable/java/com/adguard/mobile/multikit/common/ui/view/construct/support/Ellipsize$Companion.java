package com.adguard.mobile.multikit.common.ui.view.construct.support;

import android.text.TextUtils.TruncateAt;
import com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion$b;
import e7.l;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import x5.e$a;

/** Ellipsize.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"},
    d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;", "Lx5/e$a;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "<init>", "()V", "Landroid/text/TextUtils$TruncateAt;", "toTruncateAt", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)Landroid/text/TextUtils$TruncateAt;", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class Ellipsize$Companion extends e$a {
    private Ellipsize$Companion() {
        super(com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion$a.e);
    }

    public Ellipsize$Companion(h value) {
        this();
    }

    public final TruncateAt toTruncateAt(Ellipsize ellipsize) {
        p.g(ellipsize, "<this>");
        int number = Ellipsize$Companion$b.a[ellipsize.ordinal()];
        TruncateAt truncateAt;
        if (number != 1) {
            if (number != 2) {
                if (number != 3) {
                    if (number != 4) {
                        if (number != 5) {
                            throw new l();
                        }

                        truncateAt = TruncateAt.MARQUEE;
                    } else {
                        truncateAt = TruncateAt.END;
                    }
                } else {
                    truncateAt = TruncateAt.MIDDLE;
                }
            } else {
                truncateAt = TruncateAt.START;
            }
        } else {
            truncateAt = null;
        }

        return truncateAt;
    }
}
