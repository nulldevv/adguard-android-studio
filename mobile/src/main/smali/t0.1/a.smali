.class public final Lt0/a;
.super Ln4/a;
.source "Adaptation_N101.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt0/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u000cB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0015R\u001a\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "Lt0/a;",
        "Ln4/a;",
        "Ln4/g;",
        "adapterFactory",
        "Landroid/content/Context;",
        "context",
        "Lkotlin/Function0;",
        "Lo4/b;",
        "secretsAdapterProvider",
        "<init>",
        "(Ln4/g;Landroid/content/Context;Lt7/a;)V",
        "Ln4/b;",
        "a",
        "()Ln4/b;",
        "basePrefs",
        "secretsPrefs",
        "Lz1/p;",
        "key",
        "",
        "d",
        "(Lo4/b;Lo4/b;Lz1/p;)Z",
        "Landroid/content/Context;",
        "e",
        "Lt7/a;",
        "f",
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
.field public static final f:Lt0/a$a;


# instance fields
.field public final d:Landroid/content/Context;

.field public final e:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Lo4/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lt0/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lt0/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lt0/a;->f:Lt0/a$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ln4/g;Landroid/content/Context;Lt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln4/g;",
            "Landroid/content/Context;",
            "Lt7/a<",
            "+",
            "Lo4/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "adapterFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "secretsAdapterProvider"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1}, Ln4/a;-><init>(Ln4/g;)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lt0/a;->d:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p3, p0, Lt0/a;->e:Lt7/a;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public a()Ln4/b;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ln4/a;->c()Ln4/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lo4/c$a;

    .line 6
    .line 7
    const-string v2, "base"

    .line 8
    .line 9
    iget-object v3, p0, Lt0/a;->d:Landroid/content/Context;

    .line 10
    .line 11
    invoke-direct {v1, v2, v3}, Lo4/c$a;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Ln4/g;->e(Lo4/c;)Lo4/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lt0/a;->e:Lt7/a;

    .line 19
    .line 20
    invoke-interface {v1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lo4/b;

    .line 25
    .line 26
    sget-object v2, Lz1/p;->CertKeyPairInPem:Lz1/p;

    .line 27
    .line 28
    invoke-virtual {p0, v0, v1, v2}, Lt0/a;->d(Lo4/b;Lo4/b;Lz1/p;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    sget-object v3, Lz1/p;->SecondaryCertKeyPairInPem:Lz1/p;

    .line 33
    .line 34
    invoke-virtual {p0, v0, v1, v3}, Lt0/a;->d(Lo4/b;Lo4/b;Lz1/p;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    new-instance v0, Ln4/b$c;

    .line 46
    .line 47
    const-string v1, "A certificate key pair could not be stored encrypted and was dropped: the CA will be regenerated"

    .line 48
    .line 49
    invoke-direct {v0, v1}, Ln4/b$c;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-object v0
.end method

.method public final d(Lo4/b;Lo4/b;Lz1/p;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, p3, v0}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-interface {p2, p3, v1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p3, v0}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-interface {p1, p3, v0}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return p2
.end method
