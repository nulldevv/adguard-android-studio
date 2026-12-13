package p455u5;

import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: renamed from: u5.b, reason: use source file name */
/* JADX INFO: compiled from: Base256Encoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Base256Encoder implements Encoder4 {
    /* JADX INFO: renamed from: c */
    public static char m25130c(char c9, int i9) {
        int i10 = c9 + ((i9 * 149) % 255) + 1;
        return i10 <= 255 ? (char) i10 : (char) (i10 - 256);
    }

    @Override // p455u5.Encoder4
    /* JADX INFO: renamed from: a */
    public void mo25128a(EncoderContext encoderContext) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (encoderContext.m25163i()) {
            sb.append(encoderContext.m25157c());
            encoderContext.f20975f++;
            if (HighLevelEncoder2.m25189n(encoderContext.m25158d(), encoderContext.f20975f, m25131b()) != m25131b()) {
                encoderContext.m25169o(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int iM25155a = encoderContext.m25155a() + length + 1;
        encoderContext.m25171q(iM25155a);
        boolean z9 = encoderContext.m25161g().m25243a() - iM25155a > 0;
        if (encoderContext.m25163i() || z9) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: " + length);
                }
                sb.setCharAt(0, (char) ((length / ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) + 249));
                sb.insert(1, (char) (length % ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
            }
        }
        int length2 = sb.length();
        for (int i9 = 0; i9 < length2; i9++) {
            encoderContext.m25172r(m25130c(sb.charAt(i9), encoderContext.m25155a() + 1));
        }
    }

    /* JADX INFO: renamed from: b */
    public int m25131b() {
        return 5;
    }
}
