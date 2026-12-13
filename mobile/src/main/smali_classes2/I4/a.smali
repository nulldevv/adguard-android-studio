.class public abstract LI4/a;
.super Landroidx/lifecycle/ViewModel;
.source "AbstractDialogViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Ly4/d<",
        "TT;>;>",
        "Landroidx/lifecycle/ViewModel;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008&\u0018\u0000*\u000e\u0008\u0000\u0010\u0002*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\t\u0010\u0008R\"\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\u0008\"\u0004\u0008\r\u0010\u000eR$\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\u0011\u001a\u0004\u0008\n\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00068&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0008R\u001c\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00188&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001c8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u001eR\u001c\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010 8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008!\u0010\"R\u001c\u0010\'\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "LI4/a;",
        "Ly4/d;",
        "T",
        "Landroidx/lifecycle/ViewModel;",
        "<init>",
        "()V",
        "",
        "i",
        "()Z",
        "h",
        "a",
        "Z",
        "b",
        "k",
        "(Z)V",
        "dismissStarted",
        "",
        "Ljava/lang/String;",
        "()Ljava/lang/String;",
        "j",
        "(Ljava/lang/String;)V",
        "dialogName",
        "c",
        "hideNotificationPanel",
        "Ly4/d$a;",
        "d",
        "()Ly4/d$a;",
        "onActivityResultListener",
        "Ly4/d$f;",
        "g",
        "()Ly4/d$f;",
        "onShowListener",
        "Ly4/d$e;",
        "f",
        "()Ly4/d$e;",
        "onPermissionRequestResultListener",
        "Ly4/d$d;",
        "e",
        "()Ly4/d$d;",
        "onPauseListener",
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
.field public a:Z

.field public b:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LI4/a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LI4/a;->a:Z

    .line 2
    .line 3
    return v0
.end method

.method public abstract c()Z
.end method

.method public abstract d()Ly4/d$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly4/d$a<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract e()Ly4/d$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly4/d$d<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract f()Ly4/d$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly4/d$e<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract g()Ly4/d$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly4/d$f<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract h()Z
.end method

.method public abstract i()Z
.end method

.method public final j(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI4/a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final k(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LI4/a;->a:Z

    .line 2
    .line 3
    return-void
.end method
