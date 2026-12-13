.class public final LP2/b$c;
.super Lkotlin/jvm/internal/r;
.source "LowLevelPreferencesBootstrapUpstreamsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP2/b;->d()V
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
.field public final synthetic e:LP2/b;


# direct methods
.method public constructor <init>(LP2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP2/b$c;->e:LP2/b;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP2/b$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LP2/b$c;->e:LP2/b;

    invoke-static {v0}, LP2/b;->a(LP2/b;)Ly/c;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Ly/c;->L6(Z)V

    .line 3
    iget-object v0, p0, LP2/b$c;->e:LP2/b;

    const/4 v2, 0x0

    invoke-static {v0, v2, v1, v2}, LP2/b;->i(LP2/b;Lw3/c;ILjava/lang/Object;)V

    return-void
.end method
