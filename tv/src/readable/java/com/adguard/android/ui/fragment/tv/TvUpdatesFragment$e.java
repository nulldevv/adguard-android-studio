package com.adguard.android.ui.fragment.tv;

import com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b;
import i.a;
import i.a$c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import m6.E;

/** TvUpdatesFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Li/a;", "it", "Lm6/E;", "a", "(Li/a;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class TvUpdatesFragment$e extends r implements Function1 {
    public final TvUpdatesFragment e;

    public TvUpdatesFragment$e(TvUpdatesFragment tvUpdatesFragment) {
        super(1);
        this.e = tvUpdatesFragment;
    }

    public final void a(a it) {
        p.f(it, "it");
        if (it instanceof i.a$a) {
            F4.a value = TvUpdatesFragment.v(this.e);
            if (value != null) {
                value.a(TvUpdatesFragment$b.AppUpdateDownloaded);
            }
        } else if (it instanceof a$c) {
            F4.a value2 = TvUpdatesFragment.v(this.e);
            if (value2 != null) {
                value2.a(TvUpdatesFragment$b.Downloading);
            }
        } else if (it instanceof i.a$b) {
            F4.a value3 = TvUpdatesFragment.v(this.e);
            if (value3 != null) {
                value3.a(TvUpdatesFragment$b.AppUpdateDownloadError);
            }
        }
    }

    public Object invoke(Object value) {
        this.a((a)value);
        return E.a;
    }
}
