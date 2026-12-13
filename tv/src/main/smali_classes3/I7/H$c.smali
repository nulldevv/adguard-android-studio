.class public final LI7/H$c;
.super Lkotlin/jvm/internal/r;
.source "KotlinTypeFactory.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/H;->i(LI7/d0;LI7/h0;Ljava/util/List;ZLJ7/g;)LI7/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LJ7/g;",
        "LI7/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LI7/h0;

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LI7/l0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:LI7/d0;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(LI7/h0;Ljava/util/List;LI7/d0;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/h0;",
            "Ljava/util/List<",
            "+",
            "LI7/l0;",
            ">;",
            "LI7/d0;",
            "Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI7/H$c;->e:LI7/h0;

    .line 2
    .line 3
    iput-object p2, p0, LI7/H$c;->i:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, LI7/H$c;->j:LI7/d0;

    .line 6
    .line 7
    iput-boolean p4, p0, LI7/H$c;->k:Z

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LJ7/g;)LI7/O;
    .locals 4

    .line 1
    const-string v0, "refiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LI7/H;->a:LI7/H;

    .line 7
    .line 8
    iget-object v1, p0, LI7/H$c;->e:LI7/h0;

    .line 9
    .line 10
    iget-object v2, p0, LI7/H$c;->i:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {v0, v1, p1, v2}, LI7/H;->a(LI7/H;LI7/h0;LJ7/g;Ljava/util/List;)LI7/H$b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :cond_0
    invoke-virtual {v0}, LI7/H$b;->a()LI7/O;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_1
    iget-object v1, p0, LI7/H$c;->j:LI7/d0;

    .line 28
    .line 29
    invoke-virtual {v0}, LI7/H$b;->b()LI7/h0;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, LI7/H$c;->i:Ljava/util/List;

    .line 37
    .line 38
    iget-boolean v3, p0, LI7/H$c;->k:Z

    .line 39
    .line 40
    invoke-static {v1, v0, v2, v3, p1}, LI7/H;->i(LI7/d0;LI7/h0;Ljava/util/List;ZLJ7/g;)LI7/O;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ7/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI7/H$c;->a(LJ7/g;)LI7/O;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
