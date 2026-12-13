.class public final LW3/b;
.super Ljava/lang/Object;
.source "NavigationCommand.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW3/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0011\u001a\u0004\u0008\n\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "LW3/b;",
        "",
        "",
        "destination",
        "",
        "wayPoints",
        "Landroid/os/Bundle;",
        "args",
        "<init>",
        "(I[ILandroid/os/Bundle;)V",
        "a",
        "I",
        "b",
        "()I",
        "[I",
        "c",
        "()[I",
        "Landroid/os/Bundle;",
        "()Landroid/os/Bundle;",
        "d",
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
.field public static final d:LW3/b$a;


# instance fields
.field public final a:I

.field public final b:[I

.field public final c:Landroid/os/Bundle;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LW3/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LW3/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LW3/b;->d:LW3/b$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(I[ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "wayPoints"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "args"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput p1, p0, LW3/b;->a:I

    .line 15
    .line 16
    iput-object p2, p0, LW3/b;->b:[I

    .line 17
    .line 18
    iput-object p3, p0, LW3/b;->c:Landroid/os/Bundle;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/b;->c:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, LW3/b;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public final c()[I
    .locals 1

    .line 1
    iget-object v0, p0, LW3/b;->b:[I

    .line 2
    .line 3
    return-object v0
.end method
