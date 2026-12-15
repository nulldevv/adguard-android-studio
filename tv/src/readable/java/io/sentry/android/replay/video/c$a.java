package io.sentry.android.replay.video;

import B6.a;
import V7.o;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** SimpleVideoEncoder.kt */
@kotlin.Metadata(
    d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"},
    k = 3,
    mv = {1, 8, 0},
    xi = 48
)
public final class c$a extends r implements a {
    public static final c$a e = new c$a();

    public c$a() {
        super(0);
    }

    public final Boolean invoke() {
        boolean flag = false;
        MediaCodecInfo[] values = new MediaCodecList(0).getCodecInfos();
        p.e(values, "MediaCodecList(MediaCode…)\n            .codecInfos");
        int number = values.length;
        int number2 = 0;

        boolean flag2;
        while (true) {
            flag2 = flag;
            if (number2 >= number) {
                break;
            }

            String text = values[number2].getName();
            p.e(text, "it.name");
            if (o.P(text, "c2.exynos", false, 2, null)) {
                flag2 = true;
                break;
            }

            number2++;
        }

        return flag2;
    }

}
