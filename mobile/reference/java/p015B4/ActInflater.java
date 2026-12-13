package p015B4;

import android.view.ViewGroup;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B4.a, reason: use source file name */
/* JADX INFO: compiled from: ActInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0011\"\u0004\b\u0013\u0010\u0005¨\u0006\u0015"}, m34209d2 = {"LB4/a;", "", "", "id", "<init>", "(I)V", "Landroid/view/ViewGroup;", "rootView", "Ly4/p;", "dialog", "minHeight", "Le7/E;", "e", "(Landroid/view/ViewGroup;Ly4/p;I)V", "a", "I", "b", "()I", DateTokenConverter.CONVERTER_KEY, "setLayoutId", "layoutId", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class ActInflater {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final AsyncLoggerDecorator f522c = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(ActInflater.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int id;

    /* JADX INFO: renamed from: B4.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ActInflater.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0004X\u0085\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"LB4/a$a;", "", "<init>", "()V", "LC3/a;", "LOG", "LC3/a;", "a", "()LC3/a;", "getLOG$annotations", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final AsyncLoggerDecorator m711a() {
            return ActInflater.f522c;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ActInflater(int i10) {
        this.id = i10;
    }

    /* JADX INFO: renamed from: c */
    public static final AsyncLoggerDecorator m707c() {
        return INSTANCE.m711a();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo709d();

    /* JADX INFO: renamed from: e */
    public abstract void mo710e(ViewGroup rootView, SceneDialog dialog, int minHeight);
}
