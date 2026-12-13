.class public final LJ/j$h;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ/j;->A5(LY/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:LY/a;

.field public final synthetic i:LJ/j;


# direct methods
.method public constructor <init>(LY/a;LJ/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/j$h;->e:LY/a;

    .line 2
    .line 3
    iput-object p2, p0, LJ/j$h;->i:LJ/j;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ/j$h;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LJ/j$h;->e:LY/a;

    invoke-virtual {v0}, LY/a;->p()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, LJ/j$h;->i:LJ/j;

    if-eqz v0, :cond_0

    .line 3
    invoke-static {v0}, Lf7/L;->w(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    .line 4
    invoke-static {v1}, LJ/j;->c2(LJ/j;)LF/b;

    move-result-object v2

    new-instance v3, LJ/j$h$a;

    invoke-direct {v3, v1, v0}, LJ/j$h$a;-><init>(LJ/j;Ljava/util/Map;)V

    invoke-virtual {v2, v3}, LF/b;->y(Lkotlin/jvm/functions/Function1;)V

    :cond_0
    return-void
.end method
