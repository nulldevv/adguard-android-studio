.class public final LE1/f;
.super Ljava/lang/Object;
.source "DevSettingsStorageImpl.kt"

# interfaces
.implements LE1/e;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0010\t\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R.\u0010\u000f\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u0006\u0010\u000c\"\u0004\u0008\r\u0010\u000eR.\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0008\u0010\t\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R.\u0010\u001a\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u000b\u001a\u0004\u0008\u0011\u0010\u000c\"\u0004\u0008\u0019\u0010\u000eR.\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\u0008\u0010\t\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u001c\u001a\u0004\u0008\u0018\u0010\u001d\"\u0004\u0008\n\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "LE1/f;",
        "LE1/e;",
        "Lo4/b;",
        "prefsAdapter",
        "<init>",
        "(Lo4/b;)V",
        "a",
        "Lo4/b;",
        "",
        "value",
        "b",
        "Ljava/lang/String;",
        "()Ljava/lang/String;",
        "f",
        "(Ljava/lang/String;)V",
        "developerName",
        "",
        "c",
        "Ljava/lang/Boolean;",
        "e",
        "()Ljava/lang/Boolean;",
        "g",
        "(Ljava/lang/Boolean;)V",
        "showToastAfterProtectionRestart",
        "d",
        "h",
        "customTelemetryUrl",
        "",
        "Ljava/lang/Long;",
        "()Ljava/lang/Long;",
        "(Ljava/lang/Long;)V",
        "crLiteRecommendedUpdateTime",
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
.field public final a:Lo4/b;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/Boolean;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Lo4/b;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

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
    iput-object p1, p0, LE1/f;->a:Lo4/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/f;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DeveloperName:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/f;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public b(Ljava/lang/Long;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/f;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->CRLiteRecommendedUpdateTime:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->b(Le4/c;Ljava/lang/Long;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public c()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/f;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->CustomTelemetryUrl:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/f;->d:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public d()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/f;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->CRLiteRecommendedUpdateTime:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/f;->e:Ljava/lang/Long;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->g(Le4/c;Ljava/lang/Long;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public e()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/f;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ShowToastAfterProtectionRestart:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/f;->c:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public f(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/f;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DeveloperName:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public g(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/f;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ShowToastAfterProtectionRestart:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public h(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/f;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->CustomTelemetryUrl:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
