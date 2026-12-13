.class public final LL2/e$g;
.super Lkotlin/jvm/internal/r;
.source "DnsProviderDetailsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL2/e;->p(ILI3/b;Z)V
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
.field public final synthetic e:LL2/e;

.field public final synthetic i:I

.field public final synthetic j:LI3/b;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(LL2/e;ILI3/b;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/e$g;->e:LL2/e;

    .line 2
    .line 3
    iput p2, p0, LL2/e$g;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LL2/e$g;->j:LI3/b;

    .line 6
    .line 7
    iput-boolean p4, p0, LL2/e$g;->k:Z

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL2/e$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LL2/e$g;->e:LL2/e;

    invoke-static {v0}, LL2/e;->a(LL2/e;)Ly/c;

    move-result-object v0

    iget v1, p0, LL2/e$g;->i:I

    iget-object v2, p0, LL2/e$g;->j:LI3/b;

    invoke-virtual {v2}, LI3/b;->c()LI3/c;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ly/c;->T8(ILI3/c;)V

    .line 3
    iget-boolean v0, p0, LL2/e$g;->k:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LL2/e$g;->e:LL2/e;

    invoke-static {v0}, LL2/e;->a(LL2/e;)Ly/c;

    move-result-object v0

    iget-object v1, p0, LL2/e$g;->j:LI3/b;

    invoke-interface {v0, v1}, Ly/c;->Z9(LI3/b;)V

    :cond_0
    return-void
.end method
