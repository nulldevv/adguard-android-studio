.class public final LJ7/Z$c;
.super Lkotlin/jvm/internal/r;
.source "ScopesHolderForClass.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ7/Z;-><init>(LJ7/e;Lz8/n;Lkotlin/jvm/functions/Function1;LB8/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LJ7/Z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ7/Z<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LJ7/Z;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ7/Z<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LJ7/Z$c;->e:LJ7/Z;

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
.method public final a()Lt8/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ7/Z$c;->e:LJ7/Z;

    .line 2
    .line 3
    invoke-static {v0}, LJ7/Z;->b(LJ7/Z;)Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LJ7/Z$c;->e:LJ7/Z;

    .line 8
    .line 9
    invoke-static {v1}, LJ7/Z;->a(LJ7/Z;)LB8/g;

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
    check-cast v0, Lt8/h;

    .line 18
    .line 19
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ7/Z$c;->a()Lt8/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
