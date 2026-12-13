.class public final Ly6/a$c;
.super Ljava/lang/Object;
.source "LegacyYouTubePlayerView.kt"

# interfaces
.implements Lx6/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly6/a;-><init>(Landroid/content/Context;Lv6/b;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0004\u00a8\u0006\u0006"
    }
    d2 = {
        "y6/a$c",
        "Lx6/b$a;",
        "Le7/E;",
        "a",
        "()V",
        "b",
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
.field public final synthetic a:Ly6/a;


# direct methods
.method public constructor <init>(Ly6/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly6/a$c;->a:Ly6/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .line 1
    iget-object v0, p0, Ly6/a$c;->a:Ly6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ly6/a;->h()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ly6/a$c;->a:Ly6/a;

    .line 10
    .line 11
    invoke-static {v0}, Ly6/a;->a(Ly6/a;)Lt7/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Ly6/a$c;->a:Ly6/a;

    .line 20
    .line 21
    invoke-static {v0}, Ly6/a;->b(Ly6/a;)Lx6/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Ly6/a$c;->a:Ly6/a;

    .line 26
    .line 27
    invoke-virtual {v1}, Ly6/a;->g()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iget-object v2, p0, Ly6/a$c;->a:Ly6/a;

    .line 32
    .line 33
    invoke-virtual {v2}, Ly6/a;->getWebViewYouTubePlayer$core_release()Ly6/c;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Ly6/c;->getYoutubePlayer$core_release()Lu6/e;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v0, v1, v2}, Lx6/e;->l(ZLu6/e;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    return-void
.end method

.method public b()V
    .locals 0

    .line 1
    return-void
.end method
