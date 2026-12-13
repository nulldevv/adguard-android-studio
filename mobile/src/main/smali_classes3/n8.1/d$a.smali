.class public final Ln8/d$a;
.super Lkotlin/jvm/internal/r;
.source "CapturedTypeConstructor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln8/d;->b(LA8/l0;LJ7/g0;)LA8/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LA8/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LA8/l0;


# direct methods
.method public constructor <init>(LA8/l0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln8/d$a;->e:LA8/l0;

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
.method public final a()LA8/G;
    .locals 2

    .line 1
    iget-object v0, p0, Ln8/d$a;->e:LA8/l0;

    .line 2
    .line 3
    invoke-interface {v0}, LA8/l0;->getType()LA8/G;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getType(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ln8/d$a;->a()LA8/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
