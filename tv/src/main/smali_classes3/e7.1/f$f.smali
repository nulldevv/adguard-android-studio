.class public final Le7/f$f;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaClassDescriptor.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le7/f;-><init>(Ld7/g;LR6/m;Lh7/g;LR6/e;)V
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
        "Le7/g;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Le7/f;


# direct methods
.method public constructor <init>(Le7/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le7/f$f;->e:Le7/f;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LJ7/g;)Le7/g;
    .locals 7

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Le7/g;

    .line 7
    .line 8
    iget-object v0, p0, Le7/f$f;->e:Le7/f;

    .line 9
    .line 10
    invoke-static {v0}, Le7/f;->I0(Le7/f;)Ld7/g;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-object v3, p0, Le7/f$f;->e:Le7/f;

    .line 15
    .line 16
    invoke-virtual {v3}, Le7/f;->M0()Lh7/g;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    iget-object v0, p0, Le7/f$f;->e:Le7/f;

    .line 21
    .line 22
    invoke-static {v0}, Le7/f;->H0(Le7/f;)LR6/e;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    :goto_0
    move v5, v0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    iget-object v0, p0, Le7/f$f;->e:Le7/f;

    .line 34
    .line 35
    invoke-static {v0}, Le7/f;->J0(Le7/f;)Le7/g;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    move-object v1, p1

    .line 40
    invoke-direct/range {v1 .. v6}, Le7/g;-><init>(Ld7/g;LR6/e;Lh7/g;ZLe7/g;)V

    .line 41
    .line 42
    .line 43
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ7/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le7/f$f;->a(LJ7/g;)Le7/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
