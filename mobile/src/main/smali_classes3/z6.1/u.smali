.class public final Lz6/u;
.super Ljava/lang/Object;
.source "TextForm.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz6/u$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\r\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000c8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00118\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0012\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u001d\u001a\u0004\u0008\u0007\u0010\u001eR\u0017\u0010!\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0013\u001a\u0004\u0008 \u0010\u0014R\u0019\u0010&\u001a\u0004\u0018\u00010\"8\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010#\u001a\u0004\u0008$\u0010%R\u0017\u0010\'\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010\u0013\u001a\u0004\u0008\u0017\u0010\u0014\u00a8\u0006("
    }
    d2 = {
        "Lz6/u;",
        "",
        "Lz6/u$a;",
        "builder",
        "<init>",
        "(Lz6/u$a;)V",
        "",
        "a",
        "Ljava/lang/CharSequence;",
        "b",
        "()Ljava/lang/CharSequence;",
        "text",
        "",
        "F",
        "f",
        "()F",
        "textSize",
        "",
        "c",
        "I",
        "()I",
        "textColor",
        "",
        "d",
        "Z",
        "e",
        "()Z",
        "textIsHtml",
        "Landroid/text/method/MovementMethod;",
        "Landroid/text/method/MovementMethod;",
        "()Landroid/text/method/MovementMethod;",
        "movementMethod",
        "g",
        "textStyle",
        "Landroid/graphics/Typeface;",
        "Landroid/graphics/Typeface;",
        "h",
        "()Landroid/graphics/Typeface;",
        "textTypeface",
        "textGravity",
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
.field public final a:Ljava/lang/CharSequence;

.field public final b:F

.field public final c:I
    .annotation build Landroidx/annotation/ColorInt;
    .end annotation
.end field

.field public final d:Z

.field public final e:Landroid/text/method/MovementMethod;

.field public final f:I

.field public final g:Landroid/graphics/Typeface;

.field public final h:I


# direct methods
.method public constructor <init>(Lz6/u$a;)V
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
    iget-object v0, p1, Lz6/u$a;->a:Ljava/lang/CharSequence;

    .line 10
    .line 11
    iput-object v0, p0, Lz6/u;->a:Ljava/lang/CharSequence;

    .line 12
    .line 13
    iget v0, p1, Lz6/u$a;->b:F

    .line 14
    .line 15
    iput v0, p0, Lz6/u;->b:F

    .line 16
    .line 17
    iget v0, p1, Lz6/u$a;->c:I

    .line 18
    .line 19
    iput v0, p0, Lz6/u;->c:I

    .line 20
    .line 21
    iget-boolean v0, p1, Lz6/u$a;->d:Z

    .line 22
    .line 23
    iput-boolean v0, p0, Lz6/u;->d:Z

    .line 24
    .line 25
    iget-object v0, p1, Lz6/u$a;->e:Landroid/text/method/MovementMethod;

    .line 26
    .line 27
    iput-object v0, p0, Lz6/u;->e:Landroid/text/method/MovementMethod;

    .line 28
    .line 29
    iget v0, p1, Lz6/u$a;->f:I

    .line 30
    .line 31
    iput v0, p0, Lz6/u;->f:I

    .line 32
    .line 33
    iget-object v0, p1, Lz6/u$a;->g:Landroid/graphics/Typeface;

    .line 34
    .line 35
    iput-object v0, p0, Lz6/u;->g:Landroid/graphics/Typeface;

    .line 36
    .line 37
    iget p1, p1, Lz6/u$a;->h:I

    .line 38
    .line 39
    iput p1, p0, Lz6/u;->h:I

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final a()Landroid/text/method/MovementMethod;
    .locals 1

    .line 1
    iget-object v0, p0, Lz6/u;->e:Landroid/text/method/MovementMethod;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lz6/u;->a:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, Lz6/u;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, Lz6/u;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public final e()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lz6/u;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public final f()F
    .locals 1

    .line 1
    iget v0, p0, Lz6/u;->b:F

    .line 2
    .line 3
    return v0
.end method

.method public final g()I
    .locals 1

    .line 1
    iget v0, p0, Lz6/u;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public final h()Landroid/graphics/Typeface;
    .locals 1

    .line 1
    iget-object v0, p0, Lz6/u;->g:Landroid/graphics/Typeface;

    .line 2
    .line 3
    return-object v0
.end method
