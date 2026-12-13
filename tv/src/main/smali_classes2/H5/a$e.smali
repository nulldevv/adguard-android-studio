.class public final LH5/a$e;
.super Lkotlin/jvm/internal/r;
.source "LegacyYouTubePlayerView.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH5/a;->d(LE5/d;ZLF5/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LH5/a;

.field public final synthetic i:LF5/a;

.field public final synthetic j:LE5/d;


# direct methods
.method public constructor <init>(LH5/a;LF5/a;LE5/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH5/a$e;->e:LH5/a;

    .line 2
    .line 3
    iput-object p2, p0, LH5/a$e;->i:LF5/a;

    .line 4
    .line 5
    iput-object p3, p0, LH5/a$e;->j:LE5/d;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH5/a$e;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LH5/a$e;->e:LH5/a;

    invoke-virtual {v0}, LH5/a;->getWebViewYouTubePlayer$core_release()LH5/c;

    move-result-object v0

    new-instance v1, LH5/a$e$a;

    iget-object v2, p0, LH5/a$e;->j:LE5/d;

    invoke-direct {v1, v2}, LH5/a$e$a;-><init>(LE5/d;)V

    iget-object v2, p0, LH5/a$e;->i:LF5/a;

    invoke-virtual {v0, v1, v2}, LH5/c;->e(Lkotlin/jvm/functions/Function1;LF5/a;)V

    return-void
.end method
