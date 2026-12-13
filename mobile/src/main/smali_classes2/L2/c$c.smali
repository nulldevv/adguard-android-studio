.class public final LL2/c$c;
.super Lkotlin/jvm/internal/r;
.source "DnsFilterViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL2/c;->h(Ly/b;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke",
        "()Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:LL2/c;

.field public final synthetic i:Ly/b;


# direct methods
.method public constructor <init>(LL2/c;Ly/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/c$c;->e:LL2/c;

    .line 2
    .line 3
    iput-object p2, p0, LL2/c$c;->i:Ly/b;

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
.method public final invoke()Ljava/lang/Boolean;
    .locals 2

    .line 2
    iget-object v0, p0, LL2/c$c;->e:LL2/c;

    invoke-static {v0}, LL2/c;->d(LL2/c;)Ly/c;

    move-result-object v0

    iget-object v1, p0, LL2/c$c;->i:Ly/b;

    invoke-interface {v0, v1}, Ly/c;->o9(Ly/b;)Lo1/b;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL2/c$c;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
