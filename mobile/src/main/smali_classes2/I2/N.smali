.class public final LI2/N;
.super LM5/a;
.source "LicenseOrTrialSuccessActivationViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/N$a;,
        LI2/N$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00192\u00020\u0001:\u0002 \u0011B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001e\u00a8\u0006!"
    }
    d2 = {
        "LI2/N;",
        "LM5/a;",
        "LK0/a;",
        "plusManager",
        "LF5/f;",
        "localization",
        "LJ3/t;",
        "eventsManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LK0/a;LF5/f;LJ3/t;Lm3/N;)V",
        "Lw2/b;",
        "strategy",
        "Le7/E;",
        "g",
        "(Lw2/b;)V",
        "b",
        "LK0/a;",
        "c",
        "LF5/f;",
        "Lg5/l;",
        "LI2/N$b;",
        "d",
        "Lg5/l;",
        "f",
        "()Lg5/l;",
        "configurationLiveData",
        "Lm3/L;",
        "e",
        "Lm3/L;",
        "singleThread",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final f:LI2/N$a;

.field public static final g:LC3/n;


# instance fields
.field public final b:LK0/a;

.field public final c:LF5/f;

.field public final d:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LI2/N$b;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lm3/L;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LI2/N$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LI2/N$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LI2/N;->f:LI2/N$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LI2/N;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LI2/N;->g:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LK0/a;LF5/f;LJ3/t;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "plusManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "localization"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "eventsManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "threading"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p3}, LM5/a;-><init>(LJ3/t;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LI2/N;->b:LK0/a;

    .line 25
    .line 26
    iput-object p2, p0, LI2/N;->c:LF5/f;

    .line 27
    .line 28
    new-instance p1, Lg5/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lg5/l;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LI2/N;->d:Lg5/l;

    .line 34
    .line 35
    const-string p1, "license-or-trial-success-activation-vm"

    .line 36
    .line 37
    invoke-interface {p4, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, LI2/N;->e:Lm3/L;

    .line 42
    .line 43
    return-void
.end method

.method public static final synthetic c()LC3/n;
    .locals 1

    .line 1
    sget-object v0, LI2/N;->g:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d(LI2/N;)LF5/f;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/N;->c:LF5/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LI2/N;)LK0/a;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/N;->b:LK0/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final f()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LI2/N$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/N;->d:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g(Lw2/b;)V
    .locals 2

    .line 1
    const-string v0, "strategy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/N;->e:Lm3/L;

    .line 7
    .line 8
    new-instance v1, LI2/N$c;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LI2/N$c;-><init>(LI2/N;Lw2/b;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
