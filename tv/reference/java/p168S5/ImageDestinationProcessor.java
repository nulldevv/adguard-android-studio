package p168S5;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: S5.a, reason: use source file name */
/* JADX INFO: compiled from: ImageDestinationProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ImageDestinationProcessor {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static ImageDestinationProcessor m6133a() {
        return new b();
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public abstract String mo6134b(@NonNull String str);

    /* JADX INFO: renamed from: S5.a$b */
    /* JADX INFO: compiled from: ImageDestinationProcessor.java */
    public static class b extends ImageDestinationProcessor {
        public b() {
        }

        @Override // p168S5.ImageDestinationProcessor
        @NonNull
        /* JADX INFO: renamed from: b */
        public String mo6134b(@NonNull String str) {
            return str;
        }
    }
}
