.class public final LH5/a$b;
.super LE5/a;
.source "LegacyYouTubePlayerView.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH5/a;-><init>(Landroid/content/Context;LE5/b;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "H5/a$b",
        "LE5/a;",
        "LD5/e;",
        "youTubePlayer",
        "Lm6/E;",
        "h",
        "(LD5/e;)V",
        "core_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic a:LH5/a;


# direct methods
.method public constructor <init>(LH5/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH5/a$b;->a:LH5/a;

    .line 2
    .line 3
    invoke-direct {p0}, LE5/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public h(LD5/e;)V
    .locals 2

    .line 1
    const-string v0, "youTubePlayer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH5/a$b;->a:LH5/a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, LH5/a;->setYouTubePlayerReady$core_release(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LH5/a$b;->a:LH5/a;

    .line 13
    .line 14
    invoke-static {v0}, LH5/a;->c(LH5/a;)Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, LE5/c;

    .line 33
    .line 34
    invoke-interface {v1, p1}, LE5/c;->a(LD5/e;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v0, p0, LH5/a$b;->a:LH5/a;

    .line 39
    .line 40
    invoke-static {v0}, LH5/a;->c(LH5/a;)Ljava/util/Set;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 45
    .line 46
    .line 47
    invoke-interface {p1, p0}, LD5/e;->c(LE5/d;)Z

    .line 48
    .line 49
    .line 50
    return-void
.end method
