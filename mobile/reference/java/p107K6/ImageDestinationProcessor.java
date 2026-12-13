package p107K6;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: K6.a, reason: use source file name */
/* JADX INFO: compiled from: ImageDestinationProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ImageDestinationProcessor {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static ImageDestinationProcessor m7205a() {
        return new b();
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public abstract String mo7206b(@NonNull String str);

    /* JADX INFO: renamed from: K6.a$b */
    /* JADX INFO: compiled from: ImageDestinationProcessor.java */
    public static class b extends ImageDestinationProcessor {
        public b() {
        }

        @Override // p107K6.ImageDestinationProcessor
        @NonNull
        /* JADX INFO: renamed from: b */
        public String mo7206b(@NonNull String str) {
            return str;
        }
    }
}
