.class public final Lz2/h$d;
.super Lkotlin/jvm/internal/r;
.source "PrivateDnsConflictManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz2/h;->i()V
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
.field public final synthetic e:Lz2/h;


# direct methods
.method public constructor <init>(Lz2/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz2/h$d;->e:Lz2/h;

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
    invoke-virtual {p0}, Lz2/h$d;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lz2/h$d;->e:Lz2/h;

    invoke-static {v0}, Lz2/h;->f(Lz2/h;)Lz2/l;

    move-result-object v1

    invoke-interface {v1}, Lz2/l;->getState()Lz2/j;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lz2/h;->e(Lz2/h;Lz2/j;Z)Lz2/c;

    move-result-object v1

    invoke-static {v0, v1}, Lz2/h;->d(Lz2/h;Lz2/c;)V

    return-void
.end method
