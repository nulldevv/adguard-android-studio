.class public final LS2/f$e;
.super Lkotlin/jvm/internal/r;
.source "ProxyServerEditViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/f;->g(I)LI0/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LC5/b<",
        "LI0/c;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC5/b;",
        "LI0/c;",
        "a",
        "()LC5/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LS2/f;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(LS2/f;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/f$e;->e:LS2/f;

    .line 2
    .line 3
    iput p2, p0, LS2/f$e;->i:I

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
.method public final a()LC5/b;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LC5/b<",
            "LI0/c;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LC5/b;

    .line 2
    .line 3
    iget-object v1, p0, LS2/f$e;->e:LS2/f;

    .line 4
    .line 5
    invoke-static {v1}, LS2/f;->a(LS2/f;)LI0/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, p0, LS2/f$e;->i:I

    .line 10
    .line 11
    invoke-interface {v1, v2}, LI0/d;->N7(I)LI0/c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, LC5/b;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS2/f$e;->a()LC5/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
