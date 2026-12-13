package p057F6;

import androidx.annotation.NonNull;
import p067G6.MarkwonTheme;
import p097J6.AsyncDrawableLoader;
import p097J6.ImageSizeResolver;
import p097J6.ImageSizeResolverDef;
import p107K6.ImageDestinationProcessor;
import p117L6.SyntaxHighlight;
import p117L6.SyntaxHighlightNoOp;

/* JADX INFO: renamed from: F6.g, reason: use source file name */
/* JADX INFO: compiled from: MarkwonConfiguration.java */
/* JADX INFO: loaded from: classes3.dex */
public class MarkwonConfiguration {

    /* JADX INFO: renamed from: a */
    public final MarkwonTheme f2100a;

    /* JADX INFO: renamed from: b */
    public final AsyncDrawableLoader f2101b;

    /* JADX INFO: renamed from: c */
    public final SyntaxHighlight f2102c;

    /* JADX INFO: renamed from: d */
    public final LinkResolver f2103d;

    /* JADX INFO: renamed from: e */
    public final ImageDestinationProcessor f2104e;

    /* JADX INFO: renamed from: f */
    public final ImageSizeResolver f2105f;

    /* JADX INFO: renamed from: g */
    public final MarkwonSpansFactory f2106g;

    /* JADX INFO: renamed from: F6.g$b */
    /* JADX INFO: compiled from: MarkwonConfiguration.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public MarkwonTheme f2107a;

        /* JADX INFO: renamed from: b */
        public AsyncDrawableLoader f2108b;

        /* JADX INFO: renamed from: c */
        public SyntaxHighlight f2109c;

        /* JADX INFO: renamed from: d */
        public LinkResolver f2110d;

        /* JADX INFO: renamed from: e */
        public ImageDestinationProcessor f2111e;

        /* JADX INFO: renamed from: f */
        public ImageSizeResolver f2112f;

        /* JADX INFO: renamed from: g */
        public MarkwonSpansFactory f2113g;

        @NonNull
        /* JADX INFO: renamed from: h */
        public MarkwonConfiguration m3228h(@NonNull MarkwonTheme markwonTheme, @NonNull MarkwonSpansFactory markwonSpansFactory) {
            this.f2107a = markwonTheme;
            this.f2113g = markwonSpansFactory;
            if (this.f2108b == null) {
                this.f2108b = AsyncDrawableLoader.m6859a();
            }
            if (this.f2109c == null) {
                this.f2109c = new SyntaxHighlightNoOp();
            }
            if (this.f2110d == null) {
                this.f2110d = new LinkResolverDef();
            }
            if (this.f2111e == null) {
                this.f2111e = ImageDestinationProcessor.m7205a();
            }
            if (this.f2112f == null) {
                this.f2112f = new ImageSizeResolverDef();
            }
            return new MarkwonConfiguration(this);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public ImageDestinationProcessor m3216a() {
        return this.f2104e;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public LinkResolver m3217b() {
        return this.f2103d;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public MarkwonSpansFactory m3218c() {
        return this.f2106g;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public SyntaxHighlight m3219d() {
        return this.f2102c;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public MarkwonTheme m3220e() {
        return this.f2100a;
    }

    public MarkwonConfiguration(@NonNull b bVar) {
        this.f2100a = bVar.f2107a;
        this.f2101b = bVar.f2108b;
        this.f2102c = bVar.f2109c;
        this.f2103d = bVar.f2110d;
        this.f2104e = bVar.f2111e;
        this.f2105f = bVar.f2112f;
        this.f2106g = bVar.f2113g;
    }
}
