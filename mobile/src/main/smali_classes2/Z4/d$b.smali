.class public final LZ4/d$b;
.super Lkotlin/jvm/internal/r;
.source "BottomNavigationFragmentActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ4/d;->v()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/google/android/material/bottomnavigation/BottomNavigationView;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcom/google/android/material/bottomnavigation/BottomNavigationView;",
        "it",
        "Le7/E;",
        "a",
        "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LZ4/d;


# direct methods
.method public constructor <init>(LZ4/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ4/d$b;->e:LZ4/d;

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
.method public final a(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V
    .locals 4

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LZ4/d$b;->e:LZ4/d;

    .line 7
    .line 8
    invoke-virtual {p1}, LZ4/d;->a0()Lu4/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LZ4/d$b;->e:LZ4/d;

    .line 15
    .line 16
    invoke-virtual {v0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroidx/navigation/NavController;->removeOnDestinationChangedListener(Landroidx/navigation/NavController$OnDestinationChangedListener;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object p1, p0, LZ4/d$b;->e:LZ4/d;

    .line 26
    .line 27
    new-instance v0, Lu4/b;

    .line 28
    .line 29
    invoke-virtual {p1}, LZ4/d;->Z()Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v2, p0, LZ4/d$b;->e:LZ4/d;

    .line 34
    .line 35
    invoke-virtual {v2}, LZ4/d;->Y()Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-object v3, p0, LZ4/d$b;->e:LZ4/d;

    .line 40
    .line 41
    invoke-static {v3}, LZ4/d;->X(LZ4/d;)Lu4/a;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-direct {v0, v1, v2, v3}, Lu4/b;-><init>(Landroid/view/View;Lcom/google/android/material/bottomnavigation/BottomNavigationView;Lu4/a;)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, LZ4/d$b;->e:LZ4/d;

    .line 49
    .line 50
    invoke-virtual {v1}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Landroidx/navigation/NavController;->addOnDestinationChangedListener(Landroidx/navigation/NavController$OnDestinationChangedListener;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    invoke-virtual {p1, v0}, LZ4/d;->f0(Lu4/b;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ4/d$b;->a(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
