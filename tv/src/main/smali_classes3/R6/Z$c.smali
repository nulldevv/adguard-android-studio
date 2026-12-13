.class public final LR6/Z$c;
.super Lkotlin/jvm/internal/r;
.source "ScopesHolderForClass.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR6/Z;-><init>(LR6/e;LH7/n;Lkotlin/jvm/functions/Function1;LJ7/g;)V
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


# direct methods
.method public constructor <init>(LR6/Z;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LR6/Z<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR6/Z$c;->e:LR6/Z;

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
.method public final a()LB7/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR6/Z$c;->e:LR6/Z;

    .line 2
    .line 3
    invoke-static {v0}, LR6/Z;->b(LR6/Z;)Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LR6/Z$c;->e:LR6/Z;

    .line 8
    .line 9
    invoke-static {v1}, LR6/Z;->a(LR6/Z;)LJ7/g;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LB7/h;

    .line 18
    .line 19
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LR6/Z$c;->a()LB7/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
