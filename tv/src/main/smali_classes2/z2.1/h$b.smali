.class public final Lz2/h$b;
.super Lkotlin/jvm/internal/r;
.source "PrivateDnsConflictManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz2/h;-><init>(Lz2/l;Lz2/a;Lz2/b;Lz2/i;Lp2/e;Lkotlin/jvm/functions/Function1;)V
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

.field public final synthetic i:Lz2/j;


# direct methods
.method public constructor <init>(Lz2/h;Lz2/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz2/h$b;->e:Lz2/h;

    .line 2
    .line 3
    iput-object p2, p0, Lz2/h$b;->i:Lz2/j;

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
    invoke-virtual {p0}, Lz2/h$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lz2/h$b;->e:Lz2/h;

    iget-object v1, p0, Lz2/h$b;->i:Lz2/j;

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lz2/h;->e(Lz2/h;Lz2/j;Z)Lz2/c;

    move-result-object v1

    invoke-static {v0, v1}, Lz2/h;->d(Lz2/h;Lz2/c;)V

    return-void
.end method
