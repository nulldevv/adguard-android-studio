.class public final LL6/k$a$p;
.super Lkotlin/jvm/internal/r;
.source "KClassImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL6/k$a;-><init>(LL6/k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0008\u0008\u0000\u0010\u0002*\u00020\u0003H\n\u00a2\u0006\u0002\u0008\u0004"
    }
    d2 = {
        "<anonymous>",
        "",
        "T",
        "",
        "invoke"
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
.field public final synthetic e:LL6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LL6/k<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic i:LL6/k$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LL6/k<",
            "TT;>.a;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LL6/k;LL6/k$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL6/k<",
            "TT;>;",
            "LL6/k<",
            "TT;>.a;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LL6/k$a$p;->e:LL6/k;

    .line 2
    .line 3
    iput-object p2, p0, LL6/k$a$p;->i:LL6/k$a;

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
    invoke-virtual {p0}, LL6/k$a$p;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 2

    .line 2
    iget-object v0, p0, LL6/k$a$p;->e:LL6/k;

    invoke-virtual {v0}, LL6/k;->i()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->isAnonymousClass()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    .line 3
    :cond_0
    iget-object v0, p0, LL6/k$a$p;->e:LL6/k;

    invoke-static {v0}, LL6/k;->Q(LL6/k;)Lq7/b;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Lq7/b;->k()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v0, p0, LL6/k$a$p;->i:LL6/k$a;

    iget-object v1, p0, LL6/k$a$p;->e:LL6/k;

    invoke-virtual {v1}, LL6/k;->i()Ljava/lang/Class;

    move-result-object v1

    invoke-static {v0, v1}, LL6/k$a;->b(LL6/k$a;Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {v0}, Lq7/b;->j()Lq7/f;

    move-result-object v0

    invoke-virtual {v0}, Lq7/f;->e()Ljava/lang/String;

    move-result-object v0

    const-string v1, "asString(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    return-object v0
.end method
