package p123N5;

import androidx.annotation.NonNull;
import p132O5.MarkwonTheme;
import p159R5.AsyncDrawableLoader;
import p159R5.ImageSizeResolver;
import p159R5.ImageSizeResolverDef;
import p168S5.ImageDestinationProcessor;
import p177T5.SyntaxHighlight;
import p177T5.SyntaxHighlightNoOp;

/* JADX INFO: renamed from: N5.g, reason: use source file name */
/* JADX INFO: compiled from: MarkwonConfiguration.java */
/* JADX INFO: loaded from: classes2.dex */
public class MarkwonConfiguration {

    /* JADX INFO: renamed from: a */
    public final MarkwonTheme f3840a;

    /* JADX INFO: renamed from: b */
    public final AsyncDrawableLoader f3841b;

    /* JADX INFO: renamed from: c */
    public final SyntaxHighlight f3842c;

    /* JADX INFO: renamed from: d */
    public final LinkResolver f3843d;

    /* JADX INFO: renamed from: e */
    public final ImageDestinationProcessor f3844e;

    /* JADX INFO: renamed from: f */
    public final ImageSizeResolver f3845f;

    /* JADX INFO: renamed from: g */
    public final MarkwonSpansFactory f3846g;

    /* JADX INFO: renamed from: N5.g$b */
    /* JADX INFO: compiled from: MarkwonConfiguration.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public MarkwonTheme f3847a;

        /* JADX INFO: renamed from: b */
        public AsyncDrawableLoader f3848b;

        /* JADX INFO: renamed from: c */
        public SyntaxHighlight f3849c;

        /* JADX INFO: renamed from: d */
        public LinkResolver f3850d;

        /* JADX INFO: renamed from: e */
        public ImageDestinationProcessor f3851e;

        /* JADX INFO: renamed from: f */
        public ImageSizeResolver f3852f;

        /* JADX INFO: renamed from: g */
        public MarkwonSpansFactory f3853g;

        @NonNull
        /* JADX INFO: renamed from: h */
        public MarkwonConfiguration m4599h(@NonNull MarkwonTheme markwonTheme, @NonNull MarkwonSpansFactory markwonSpansFactory) {
            this.f3847a = markwonTheme;
            this.f3853g = markwonSpansFactory;
            if (this.f3848b == null) {
                this.f3848b = AsyncDrawableLoader.m5747a();
            }
            if (this.f3849c == null) {
                this.f3849c = new SyntaxHighlightNoOp();
            }
            if (this.f3850d == null) {
                this.f3850d = new LinkResolverDef();
            }
            if (this.f3851e == null) {
                this.f3851e = ImageDestinationProcessor.m6133a();
            }
            if (this.f3852f == null) {
                this.f3852f = new ImageSizeResolverDef();
            }
            return new MarkwonConfiguration(this);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public ImageDestinationProcessor m4587a() {
        return this.f3844e;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public LinkResolver m4588b() {
        return this.f3843d;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public MarkwonSpansFactory m4589c() {
        return this.f3846g;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public SyntaxHighlight m4590d() {
        return this.f3842c;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public MarkwonTheme m4591e() {
        return this.f3840a;
    }

    public MarkwonConfiguration(@NonNull b bVar) {
        this.f3840a = bVar.f3847a;
        this.f3841b = bVar.f3848b;
        this.f3842c = bVar.f3849c;
        this.f3843d = bVar.f3850d;
        this.f3844e = bVar.f3851e;
        this.f3845f = bVar.f3852f;
        this.f3846g = bVar.f3853g;
    }
}
