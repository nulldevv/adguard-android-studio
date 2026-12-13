.class public final LR4/f;
.super Ljava/lang/Object;
.source "SwipeBackground.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR4/f$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u000cB+\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000c\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000f\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0016\u001a\u0004\u0008\u0012\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "LR4/f;",
        "",
        "Landroid/graphics/drawable/Drawable;",
        "background",
        "LR4/h;",
        "content",
        "",
        "leftSwipe",
        "Landroid/graphics/Rect;",
        "itemBounds",
        "<init>",
        "(Landroid/graphics/drawable/Drawable;LR4/h;ZLandroid/graphics/Rect;)V",
        "a",
        "Landroid/graphics/drawable/Drawable;",
        "()Landroid/graphics/drawable/Drawable;",
        "b",
        "LR4/h;",
        "()LR4/h;",
        "c",
        "Z",
        "d",
        "()Z",
        "Landroid/graphics/Rect;",
        "()Landroid/graphics/Rect;",
        "e",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LR4/f$a;


# instance fields
.field public final a:Landroid/graphics/drawable/Drawable;

.field public final b:LR4/h;

.field public final c:Z

.field public final d:Landroid/graphics/Rect;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LR4/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LR4/f$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LR4/f;->e:LR4/f$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/graphics/drawable/Drawable;LR4/h;ZLandroid/graphics/Rect;)V
    .locals 1

    .line 1
    const-string v0, "itemBounds"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LR4/f;->a:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    iput-object p2, p0, LR4/f;->b:LR4/h;

    .line 12
    .line 13
    iput-boolean p3, p0, LR4/f;->c:Z

    .line 14
    .line 15
    iput-object p4, p0, LR4/f;->d:Landroid/graphics/Rect;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, LR4/f;->a:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LR4/h;
    .locals 1

    .line 1
    iget-object v0, p0, LR4/f;->b:LR4/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Landroid/graphics/Rect;
    .locals 1

    .line 1
    iget-object v0, p0, LR4/f;->d:Landroid/graphics/Rect;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LR4/f;->c:Z

    .line 2
    .line 3
    return v0
.end method
