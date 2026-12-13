.class public final LE4/g;
.super Ljava/lang/Object;
.source "ActButtons.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0008\u0008\u0001\u0010\t\u001a\u00020\u0008\u0012\u0008\u0008\u0001\u0010\n\u001a\u00020\u0008\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0013\u001a\u0004\u0008\u0017\u0010\u0015R\u001d\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u0016\u0010\u001aR\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010\u001c\u001a\u0004\u0008\u001f\u0010\u001eR\u0017\u0010\u000c\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010 \u001a\u0004\u0008\u001b\u0010!R\u0017\u0010\r\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001c\u001a\u0004\u0008\u0018\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\"\u001a\u0004\u0008\u0012\u0010#\u00a8\u0006$"
    }
    d2 = {
        "LE4/g;",
        "",
        "Li5/d;",
        "text",
        "progressText",
        "Ly4/d$b;",
        "Ly4/p;",
        "onClickListener",
        "",
        "styleId",
        "progressColor",
        "LD4/o;",
        "progressBarSide",
        "order",
        "LD4/n;",
        "disableStrategy",
        "<init>",
        "(Li5/d;Li5/d;Ly4/d$b;IILD4/o;ILD4/n;)V",
        "a",
        "Li5/d;",
        "h",
        "()Li5/d;",
        "b",
        "f",
        "c",
        "Ly4/d$b;",
        "()Ly4/d$b;",
        "d",
        "I",
        "g",
        "()I",
        "e",
        "LD4/o;",
        "()LD4/o;",
        "LD4/n;",
        "()LD4/n;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Li5/d;

.field public final b:Li5/d;

.field public final c:Ly4/d$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/d$b<",
            "Ly4/p;",
            ">;"
        }
    .end annotation
.end field

.field public final d:I

.field public final e:I

.field public final f:LD4/o;

.field public final g:I

.field public final h:LD4/n;


# direct methods
.method public constructor <init>(Li5/d;Li5/d;Ly4/d$b;IILD4/o;ILD4/n;)V
    .locals 1
    .param p4    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/ColorInt;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li5/d;",
            "Li5/d;",
            "Ly4/d$b<",
            "Ly4/p;",
            ">;II",
            "LD4/o;",
            "I",
            "LD4/n;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "text"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "progressText"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onClickListener"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "progressBarSide"

    .line 17
    .line 18
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "disableStrategy"

    .line 22
    .line 23
    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LE4/g;->a:Li5/d;

    .line 30
    .line 31
    iput-object p2, p0, LE4/g;->b:Li5/d;

    .line 32
    .line 33
    iput-object p3, p0, LE4/g;->c:Ly4/d$b;

    .line 34
    .line 35
    iput p4, p0, LE4/g;->d:I

    .line 36
    .line 37
    iput p5, p0, LE4/g;->e:I

    .line 38
    .line 39
    iput-object p6, p0, LE4/g;->f:LD4/o;

    .line 40
    .line 41
    iput p7, p0, LE4/g;->g:I

    .line 42
    .line 43
    iput-object p8, p0, LE4/g;->h:LD4/n;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final a()LD4/n;
    .locals 1

    .line 1
    iget-object v0, p0, LE4/g;->h:LD4/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ly4/d$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly4/d$b<",
            "Ly4/p;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE4/g;->c:Ly4/d$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, LE4/g;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public final d()LD4/o;
    .locals 1

    .line 1
    iget-object v0, p0, LE4/g;->f:LD4/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()I
    .locals 1

    .line 1
    iget v0, p0, LE4/g;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public final f()Li5/d;
    .locals 1

    .line 1
    iget-object v0, p0, LE4/g;->b:Li5/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()I
    .locals 1

    .line 1
    iget v0, p0, LE4/g;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public final h()Li5/d;
    .locals 1

    .line 1
    iget-object v0, p0, LE4/g;->a:Li5/d;

    .line 2
    .line 3
    return-object v0
.end method
