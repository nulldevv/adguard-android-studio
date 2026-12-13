.class public final Lz6/j;
.super Ljava/lang/Object;
.source "IconForm.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz6/j$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0018\u00002\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\u0007\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000c\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u0018\u001a\u0004\u0008\u001c\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u0018\u001a\u0004\u0008\u001e\u0010\u001aR\u001a\u0010 \u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u0018\u001a\u0004\u0008\u0013\u0010\u001a\u00a8\u0006!"
    }
    d2 = {
        "Lz6/j;",
        "",
        "Lz6/j$a;",
        "builder",
        "<init>",
        "(Lz6/j$a;)V",
        "Landroid/graphics/drawable/Drawable;",
        "a",
        "Landroid/graphics/drawable/Drawable;",
        "()Landroid/graphics/drawable/Drawable;",
        "drawable",
        "",
        "b",
        "Ljava/lang/Integer;",
        "()Ljava/lang/Integer;",
        "setDrawableRes",
        "(Ljava/lang/Integer;)V",
        "drawableRes",
        "Lz6/k;",
        "c",
        "Lz6/k;",
        "d",
        "()Lz6/k;",
        "iconGravity",
        "I",
        "g",
        "()I",
        "iconWidth",
        "e",
        "iconHeight",
        "f",
        "iconSpace",
        "iconColor",
        "balloon_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x4,
        0x2
    }
.end annotation


# instance fields
.field public final a:Landroid/graphics/drawable/Drawable;

.field public b:Ljava/lang/Integer;
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation
.end field

.field public final c:Lz6/k;

.field public final d:I
    .annotation build Landroidx/annotation/Px;
    .end annotation
.end field

.field public final e:I
    .annotation build Landroidx/annotation/Px;
    .end annotation
.end field

.field public final f:I
    .annotation build Landroidx/annotation/Px;
    .end annotation
.end field

.field public final g:I
    .annotation build Landroidx/annotation/ColorInt;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz6/j$a;)V
    .locals 1

    .line 1
    const-string v0, "builder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, Lz6/j$a;->a:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    iput-object v0, p0, Lz6/j;->a:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    iget-object v0, p1, Lz6/j$a;->b:Ljava/lang/Integer;

    .line 14
    .line 15
    iput-object v0, p0, Lz6/j;->b:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v0, p1, Lz6/j$a;->c:Lz6/k;

    .line 18
    .line 19
    iput-object v0, p0, Lz6/j;->c:Lz6/k;

    .line 20
    .line 21
    iget v0, p1, Lz6/j$a;->d:I

    .line 22
    .line 23
    iput v0, p0, Lz6/j;->d:I

    .line 24
    .line 25
    iget v0, p1, Lz6/j$a;->e:I

    .line 26
    .line 27
    iput v0, p0, Lz6/j;->e:I

    .line 28
    .line 29
    iget v0, p1, Lz6/j$a;->f:I

    .line 30
    .line 31
    iput v0, p0, Lz6/j;->f:I

    .line 32
    .line 33
    iget p1, p1, Lz6/j$a;->g:I

    .line 34
    .line 35
    iput p1, p0, Lz6/j;->g:I

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final a()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lz6/j;->a:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lz6/j;->b:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, Lz6/j;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public final d()Lz6/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lz6/j;->c:Lz6/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()I
    .locals 1

    .line 1
    iget v0, p0, Lz6/j;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public final f()I
    .locals 1

    .line 1
    iget v0, p0, Lz6/j;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public final g()I
    .locals 1

    .line 1
    iget v0, p0, Lz6/j;->d:I

    .line 2
    .line 3
    return v0
.end method
