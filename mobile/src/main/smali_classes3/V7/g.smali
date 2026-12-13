.class public final LV7/g;
.super Ljava/lang/Object;
.source "context.kt"


# instance fields
.field public final a:LV7/b;

.field public final b:LV7/k;

.field public final c:Le7/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Le7/g<",
            "LS7/y;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Le7/g;

.field public final e:LX7/d;


# direct methods
.method public constructor <init>(LV7/b;LV7/k;Le7/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV7/b;",
            "LV7/k;",
            "Le7/g<",
            "LS7/y;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "components"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParameterResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "delegateForDefaultTypeQualifiers"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LV7/g;->a:LV7/b;

    .line 20
    .line 21
    iput-object p2, p0, LV7/g;->b:LV7/k;

    .line 22
    .line 23
    iput-object p3, p0, LV7/g;->c:Le7/g;

    .line 24
    .line 25
    iput-object p3, p0, LV7/g;->d:Le7/g;

    .line 26
    .line 27
    new-instance p1, LX7/d;

    .line 28
    .line 29
    invoke-direct {p1, p0, p2}, LX7/d;-><init>(LV7/g;LV7/k;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, LV7/g;->e:LX7/d;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final a()LV7/b;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/g;->a:LV7/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LS7/y;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/g;->d:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LS7/y;

    .line 8
    .line 9
    return-object v0
.end method

.method public final c()Le7/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Le7/g<",
            "LS7/y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LV7/g;->c:Le7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LJ7/H;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/g;->a:LV7/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LV7/b;->m()LJ7/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final e()Lz8/n;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/g;->a:LV7/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LV7/b;->u()Lz8/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final f()LV7/k;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/g;->b:LV7/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()LX7/d;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/g;->e:LX7/d;

    .line 2
    .line 3
    return-object v0
.end method
