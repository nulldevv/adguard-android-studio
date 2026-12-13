.class public final LI2/Q;
.super LM5/a;
.source "PrivateBrowserOnboardingViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\r\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "LI2/Q;",
        "LM5/a;",
        "Lj1/c;",
        "uiSettingsManager",
        "LJ3/t;",
        "eventsManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lj1/c;LJ3/t;Lm3/N;)V",
        "Le7/E;",
        "d",
        "()V",
        "b",
        "Lj1/c;",
        "Lm3/L;",
        "c",
        "Lm3/L;",
        "singleThread",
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
.field public final b:Lj1/c;

.field public final c:Lm3/L;


# direct methods
.method public constructor <init>(Lj1/c;LJ3/t;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "uiSettingsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eventsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "threading"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p2}, LM5/a;-><init>(LJ3/t;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LI2/Q;->b:Lj1/c;

    .line 20
    .line 21
    const-string p1, "private-browser-view-model"

    .line 22
    .line 23
    invoke-interface {p3, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, LI2/Q;->c:Lm3/L;

    .line 28
    .line 29
    return-void
.end method

.method public static final synthetic c(LI2/Q;)Lj1/c;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/Q;->b:Lj1/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/Q;->c:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LI2/Q$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LI2/Q$a;-><init>(LI2/Q;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
