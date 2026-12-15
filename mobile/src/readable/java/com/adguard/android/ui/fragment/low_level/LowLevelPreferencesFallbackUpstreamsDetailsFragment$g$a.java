package com.adguard.android.ui.fragment.low_level;

import C5.b;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a;
import com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$c;
import e.l;
import e7.E;
import f7.q;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** LowLevelPreferencesFallbackUpstreamsDetailsFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"},
    k = 3,
    mv = {1, 9, 0}
)
public final class LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a extends r implements Function1 {
    public final b e;
    public final LowLevelPreferencesFallbackUpstreamsDetailsFragment i;

    public LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a(b value, LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment) {
        super(1);
        this.e = value;
        this.i = lowLevelPreferencesFallbackUpstreamsDetailsFragment;
    }

    public Object invoke(Object value) {
        this.invoke((List)value);
        return E.a;
    }

    public final void invoke(List list) {
        p.g(list, "$this$entities");
        P2.c$b value = (P2.c$b)this.e.a();
        if (value != null) {
            list.add(new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$b(this.i, l.Xn, l.Tn));
            LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment = this.i;
            int number = l.Rn;
            DnsFallbackUpstreamsType dnsFallbackUpstreamsType = DnsFallbackUpstreamsType.Automatic;
            boolean flag = value.b() == dnsFallbackUpstreamsType;

            list.add(new LowLevelPreferencesFallbackUpstreamsDetailsFragment$a(lowLevelPreferencesFallbackUpstreamsDetailsFragment, number, dnsFallbackUpstreamsType, flag, value.a()));
            lowLevelPreferencesFallbackUpstreamsDetailsFragment = this.i;
            number = l.Wn;
            dnsFallbackUpstreamsType = DnsFallbackUpstreamsType.None;
            flag = value.b() == dnsFallbackUpstreamsType;

            list.add(new LowLevelPreferencesFallbackUpstreamsDetailsFragment$a(lowLevelPreferencesFallbackUpstreamsDetailsFragment, number, dnsFallbackUpstreamsType, flag, value.a()));
            LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment2 = this.i;
            number = l.Sn;
            DnsFallbackUpstreamsType dnsFallbackUpstreamsType2 = DnsFallbackUpstreamsType.CustomDns;
            flag = value.b() == dnsFallbackUpstreamsType2;

            list.add(new LowLevelPreferencesFallbackUpstreamsDetailsFragment$a(lowLevelPreferencesFallbackUpstreamsDetailsFragment2, number, dnsFallbackUpstreamsType2, flag, value.a()));
            if (value.b() == dnsFallbackUpstreamsType2) {
                list.add(
                    new LowLevelPreferencesFallbackUpstreamsDetailsFragment$c(
                        this.i,
                        l.Uo,
                        q.u0(value.d(), "\n", null, null, 0, null, null, 62, null),
                        new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a$a(this.i)
                    )
                );
            }
        }
    }
}
