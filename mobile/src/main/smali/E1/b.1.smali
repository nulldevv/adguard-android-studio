.class public final LE1/b;
.super Ljava/lang/Object;
.source "AutomationSettingsStorageImpl.kt"

# interfaces
.implements LE1/a;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0008\u0010\t\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "LE1/b;",
        "LE1/a;",
        "Lo4/b;",
        "prefsAdapter",
        "<init>",
        "(Lo4/b;)V",
        "a",
        "Lo4/b;",
        "",
        "value",
        "b",
        "Ljava/lang/Boolean;",
        "N2",
        "()Ljava/lang/Boolean;",
        "O2",
        "(Ljava/lang/Boolean;)V",
        "automationEnabled",
        "",
        "c",
        "Ljava/lang/String;",
        "J",
        "()Ljava/lang/String;",
        "w",
        "(Ljava/lang/String;)V",
        "automationPinCode",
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

.field public b:Ljava/lang/Boolean;

.field public c:Ljava/lang/String;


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
    iput-object p1, p0, LE1/b;->a:Lo4/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public J()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/b;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->AutomationPinCode:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/b;->c:Ljava/lang/String;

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

.method public N2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/b;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->AutomationEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/b;->b:Ljava/lang/Boolean;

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

.method public O2(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/b;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->AutomationEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public w(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/b;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->AutomationPinCode:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
