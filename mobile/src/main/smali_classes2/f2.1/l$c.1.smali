.class public final Lf2/l$c;
.super LN4/v;
.source "BrowserSearchClearableFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lf2/l$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u0019\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lf2/l$c;",
        "LN4/v;",
        "Lf2/l;",
        "Landroid/graphics/drawable/Drawable;",
        "icon",
        "",
        "url",
        "<init>",
        "(Lf2/l;Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V",
        "g",
        "Landroid/graphics/drawable/Drawable;",
        "i",
        "()Landroid/graphics/drawable/Drawable;",
        "h",
        "Ljava/lang/String;",
        "j",
        "()Ljava/lang/String;",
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
.field public final g:Landroid/graphics/drawable/Drawable;

.field public final h:Ljava/lang/String;

.field public final synthetic i:Lf2/l;


# direct methods
.method public constructor <init>(Lf2/l;Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lf2/l$c;->i:Lf2/l;

    .line 7
    .line 8
    new-instance v2, Lf2/l$c$a;

    .line 9
    .line 10
    invoke-direct {v2, p3, p2, p1}, Lf2/l$c$a;-><init>(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lf2/l;)V

    .line 11
    .line 12
    .line 13
    sget-object v4, Lf2/l$c$b;->e:Lf2/l$c$b;

    .line 14
    .line 15
    new-instance v5, Lf2/l$c$c;

    .line 16
    .line 17
    invoke-direct {v5, p2, p3}, Lf2/l$c$c;-><init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/16 v7, 0x12

    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    move-object v1, p0

    .line 26
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, Lf2/l$c;->g:Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    iput-object p3, p0, Lf2/l$c;->h:Ljava/lang/String;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final i()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/l$c;->g:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/l$c;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
