.class public final Lf2/w$b;
.super LN4/A;
.source "OpenedTabsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf2/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/A<",
        "Lf2/w$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u000c\u001a\u0004\u0008\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u000c\u001a\u0004\u0008\u0012\u0010\u000eR\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u0013\u001a\u0004\u0008\u0011\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Lf2/w$b;",
        "LN4/A;",
        "Lf2/w;",
        "",
        "sessionId",
        "title",
        "url",
        "Landroid/graphics/drawable/Drawable;",
        "icon",
        "<init>",
        "(Lf2/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V",
        "g",
        "Ljava/lang/String;",
        "j",
        "()Ljava/lang/String;",
        "h",
        "k",
        "i",
        "l",
        "Landroid/graphics/drawable/Drawable;",
        "()Landroid/graphics/drawable/Drawable;",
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
.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final j:Landroid/graphics/drawable/Drawable;

.field public final synthetic k:Lf2/w;


# direct methods
.method public constructor <init>(Lf2/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Landroid/graphics/drawable/Drawable;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "title"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "url"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lf2/w$b;->k:Lf2/w;

    .line 17
    .line 18
    sget v2, Le/g;->M2:I

    .line 19
    .line 20
    new-instance v0, Lf2/w$b$a;

    .line 21
    .line 22
    move-object v3, v0

    .line 23
    move-object v4, p1

    .line 24
    move-object v5, p5

    .line 25
    move-object v6, p3

    .line 26
    move-object v7, p4

    .line 27
    move-object v8, p2

    .line 28
    invoke-direct/range {v3 .. v8}, Lf2/w$b$a;-><init>(Lf2/w;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v5, Lf2/w$b$b;

    .line 32
    .line 33
    invoke-direct {v5, p2}, Lf2/w$b$b;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance v6, Lf2/w$b$c;

    .line 37
    .line 38
    invoke-direct {v6, p3, p4, p5}, Lf2/w$b$c;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V

    .line 39
    .line 40
    .line 41
    const/16 v8, 0x24

    .line 42
    .line 43
    const/4 v9, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v7, 0x0

    .line 46
    move-object v1, p0

    .line 47
    invoke-direct/range {v1 .. v9}, LN4/A;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 48
    .line 49
    .line 50
    iput-object p2, p0, Lf2/w$b;->g:Ljava/lang/String;

    .line 51
    .line 52
    iput-object p3, p0, Lf2/w$b;->h:Ljava/lang/String;

    .line 53
    .line 54
    iput-object p4, p0, Lf2/w$b;->i:Ljava/lang/String;

    .line 55
    .line 56
    iput-object p5, p0, Lf2/w$b;->j:Landroid/graphics/drawable/Drawable;

    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public final i()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/w$b;->j:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/w$b;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/w$b;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/w$b;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
