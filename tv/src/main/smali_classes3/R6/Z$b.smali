.class public final LR6/Z$b;
.super Lkotlin/jvm/internal/r;
.source "ScopesHolderForClass.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR6/Z;->c(LJ7/g;)LB7/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LR6/Z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LR6/Z<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic i:LJ7/g;


# direct methods
.method public constructor <init>(LR6/Z;LJ7/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LR6/Z<",
            "TT;>;",
            "LJ7/g;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR6/Z$b;->e:LR6/Z;

    .line 2
    .line 3
    iput-object p2, p0, LR6/Z$b;->i:LJ7/g;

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
.method public final a()LB7/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR6/Z$b;->e:LR6/Z;

    .line 2
    .line 3
    invoke-static {v0}, LR6/Z;->b(LR6/Z;)Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LR6/Z$b;->i:LJ7/g;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LB7/h;

    .line 14
    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LR6/Z$b;->a()LB7/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
