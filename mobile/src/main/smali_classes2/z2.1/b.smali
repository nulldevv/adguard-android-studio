.class public final Lz2/b;
.super Ljava/lang/Object;
.source "SerialSnackHandler.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000c*\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "Lz2/b;",
        "",
        "Landroid/view/View;",
        "rootView",
        "",
        "Lz2/a;",
        "snacks",
        "<init>",
        "(Landroid/view/View;Ljava/util/List;)V",
        "",
        "d",
        "()Z",
        "Le7/E;",
        "b",
        "()V",
        "Lb5/a;",
        "c",
        "(Lb5/a;)V",
        "a",
        "Landroid/view/View;",
        "Ljava/util/List;",
        "Lb5/a;",
        "snackBar",
        "Lz2/a;",
        "currentSnackBundle",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Landroid/view/View;

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz2/a;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lb5/a;

.field public d:Lz2/a;


# direct methods
.method public constructor <init>(Landroid/view/View;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/List<",
            "Lz2/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "rootView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "snacks"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lz2/b;->a:Landroid/view/View;

    .line 15
    .line 16
    iput-object p2, p0, Lz2/b;->b:Ljava/util/List;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic a(Lz2/b;)Lz2/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lz2/b;->d:Lz2/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz2/b;->d:Lz2/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lz2/a;->a()Lt7/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lz2/b;->d:Lz2/a;

    .line 16
    .line 17
    iget-object v0, p0, Lz2/b;->c:Lb5/a;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {v0, v1}, Lb5/c;->c(Z)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public final c(Lb5/a;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lb5/c;->b()Lcom/google/android/material/snackbar/Snackbar;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lz2/b$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lz2/b$a;-><init>(Lz2/b;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->addCallback(Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback;)Lcom/google/android/material/snackbar/BaseTransientBottomBar;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final d()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lz2/b;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    move-object v2, v1

    .line 18
    check-cast v2, Lz2/a;

    .line 19
    .line 20
    invoke-virtual {v2}, Lz2/a;->d()Lt7/a;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x0

    .line 38
    :goto_0
    check-cast v1, Lz2/a;

    .line 39
    .line 40
    if-nez v1, :cond_2

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    return v0

    .line 44
    :cond_2
    iget-object v0, p0, Lz2/b;->d:Lz2/a;

    .line 45
    .line 46
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    const/4 v2, 0x1

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    return v2

    .line 54
    :cond_3
    new-instance v0, La5/h;

    .line 55
    .line 56
    iget-object v3, p0, Lz2/b;->a:Landroid/view/View;

    .line 57
    .line 58
    invoke-direct {v0, v3}, La5/h;-><init>(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Lz2/a;->g()Ljava/lang/CharSequence;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    new-instance v4, Lz2/b$b;

    .line 66
    .line 67
    invoke-direct {v4, v1, p0}, Lz2/b$b;-><init>(Lz2/a;Lz2/b;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v3, v4}, La5/b;->u(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/b;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, La5/h;

    .line 75
    .line 76
    invoke-virtual {v1}, Lz2/a;->f()Ljava/lang/CharSequence;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    new-instance v4, Lz2/b$c;

    .line 81
    .line 82
    invoke-direct {v4, v1}, Lz2/b$c;-><init>(Lz2/a;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v3, v4}, La5/e;->E(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/e;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, La5/h;

    .line 90
    .line 91
    new-instance v3, Lz2/b$d;

    .line 92
    .line 93
    invoke-direct {v3, p0}, Lz2/b$d;-><init>(Lz2/b;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v3}, La5/b;->w(Lt7/a;)La5/b;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, La5/h;

    .line 101
    .line 102
    const/4 v3, -0x2

    .line 103
    invoke-virtual {v0, v3}, La5/b;->k(I)La5/b;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, La5/h;

    .line 108
    .line 109
    invoke-virtual {v0}, La5/b;->j()Lb5/c;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Lb5/a;

    .line 114
    .line 115
    iput-object v0, p0, Lz2/b;->c:Lb5/a;

    .line 116
    .line 117
    if-eqz v0, :cond_4

    .line 118
    .line 119
    invoke-virtual {p0, v0}, Lz2/b;->c(Lb5/a;)V

    .line 120
    .line 121
    .line 122
    :cond_4
    iput-object v1, p0, Lz2/b;->d:Lz2/a;

    .line 123
    .line 124
    invoke-virtual {v1}, Lz2/a;->c()Lt7/a;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_5

    .line 129
    .line 130
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    :cond_5
    iget-object v0, p0, Lz2/b;->c:Lb5/a;

    .line 134
    .line 135
    if-eqz v0, :cond_6

    .line 136
    .line 137
    invoke-virtual {v0, v2}, Lb5/c;->c(Z)V

    .line 138
    .line 139
    .line 140
    :cond_6
    return v2
.end method
