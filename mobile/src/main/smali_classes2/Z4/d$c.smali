.class public final LZ4/d$c;
.super Lkotlin/jvm/internal/r;
.source "BottomNavigationFragmentActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ4/d;->c0(I)V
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

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(LZ4/d;ILjava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ4/d$c;->e:LZ4/d;

    .line 2
    .line 3
    iput p2, p0, LZ4/d$c;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LZ4/d$c;->j:Ljava/lang/Integer;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LZ4/d$c;->e:LZ4/d;

    .line 7
    .line 8
    invoke-virtual {p1}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LZ4/d$c;->e:LZ4/d;

    .line 15
    .line 16
    invoke-virtual {v0}, LZ4/d;->a0()Lu4/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lu4/b;->e(Landroidx/navigation/NavController;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object p1, p0, LZ4/d$c;->e:LZ4/d;

    .line 26
    .line 27
    invoke-virtual {p1}, LZ4/d;->Y()Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/google/android/material/navigation/NavigationBarView;->getMenu()Landroid/view/Menu;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget v0, p0, LZ4/d$c;->i:I

    .line 36
    .line 37
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_6

    .line 42
    .line 43
    iget p1, p0, LZ4/d$c;->i:I

    .line 44
    .line 45
    iget-object v0, p0, LZ4/d$c;->j:Ljava/lang/Integer;

    .line 46
    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-ne p1, v0, :cond_2

    .line 55
    .line 56
    iget-object p1, p0, LZ4/d$c;->e:LZ4/d;

    .line 57
    .line 58
    invoke-virtual {p1}, LZ4/d;->Y()Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget v0, p0, LZ4/d$c;->i:I

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lcom/google/android/material/navigation/NavigationBarView;->setSelectedItemId(I)V

    .line 65
    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_2
    :goto_0
    iget-object p1, p0, LZ4/d$c;->e:LZ4/d;

    .line 69
    .line 70
    invoke-virtual {p1}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    iget-object v0, p0, LZ4/d$c;->j:Ljava/lang/Integer;

    .line 77
    .line 78
    iget-object v1, p0, LZ4/d$c;->e:LZ4/d;

    .line 79
    .line 80
    invoke-virtual {v1}, LZ4/d;->Y()Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-static {v1}, LW4/h;->a(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)Landroid/view/ViewGroup;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-static {p1, v0, v1}, Lcom/adguard/mobile/multikit/common/ui/extension/k;->b(Landroidx/navigation/NavController;Ljava/lang/Integer;Landroid/view/ViewGroup;)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    const/4 p1, 0x0

    .line 94
    :goto_1
    iget-object v0, p0, LZ4/d$c;->e:LZ4/d;

    .line 95
    .line 96
    invoke-virtual {v0}, LZ4/d;->Y()Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarView;->getMenu()Landroid/view/Menu;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-eqz p1, :cond_4

    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    goto :goto_2

    .line 111
    :cond_4
    iget p1, p0, LZ4/d$c;->i:I

    .line 112
    .line 113
    :goto_2
    invoke-interface {v0, p1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-nez p1, :cond_5

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_5
    const/4 v0, 0x1

    .line 121
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 122
    .line 123
    .line 124
    :cond_6
    :goto_3
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ4/d$c;->a(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
