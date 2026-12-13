.class public final LR6/K;
.super Ljava/lang/Object;
.source "NotFoundClasses.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR6/K$a;,
        LR6/K$b;
    }
.end annotation


# instance fields
.field public final a:LH7/n;

.field public final b:LR6/H;

.field public final c:LH7/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/g<",
            "Lq7/c;",
            "LR6/L;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LH7/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/g<",
            "LR6/K$a;",
            "LR6/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LH7/n;LR6/H;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "module"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LR6/K;->a:LH7/n;

    .line 15
    .line 16
    iput-object p2, p0, LR6/K;->b:LR6/H;

    .line 17
    .line 18
    new-instance p2, LR6/K$d;

    .line 19
    .line 20
    invoke-direct {p2, p0}, LR6/K$d;-><init>(LR6/K;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, p2}, LH7/n;->g(Lkotlin/jvm/functions/Function1;)LH7/g;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iput-object p2, p0, LR6/K;->c:LH7/g;

    .line 28
    .line 29
    new-instance p2, LR6/K$c;

    .line 30
    .line 31
    invoke-direct {p2, p0}, LR6/K$c;-><init>(LR6/K;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, p2}, LH7/n;->g(Lkotlin/jvm/functions/Function1;)LH7/g;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, LR6/K;->d:LH7/g;

    .line 39
    .line 40
    return-void
.end method

.method public static final synthetic a(LR6/K;)LR6/H;
    .locals 0

    .line 1
    iget-object p0, p0, LR6/K;->b:LR6/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(LR6/K;)LH7/g;
    .locals 0

    .line 1
    iget-object p0, p0, LR6/K;->c:LH7/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(LR6/K;)LH7/n;
    .locals 0

    .line 1
    iget-object p0, p0, LR6/K;->a:LH7/n;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final d(Lq7/b;Ljava/util/List;)LR6/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/b;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "LR6/e;"
        }
    .end annotation

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParametersCount"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LR6/K;->d:LH7/g;

    .line 12
    .line 13
    new-instance v1, LR6/K$a;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2}, LR6/K$a;-><init>(Lq7/b;Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LR6/e;

    .line 23
    .line 24
    return-object p1
.end method
