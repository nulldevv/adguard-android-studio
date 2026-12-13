.class public final Lm0/a;
.super Ljava/lang/Object;
.source "DataToImport.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0005\u0010\u0007\"\u0004\u0008\u0008\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u0014\u001a\u0004\u0008\u000c\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001d\"\u0004\u0008\u001e\u0010\u001fR\"\u0010&\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\"\u001a\u0004\u0008\u001a\u0010#\"\u0004\u0008$\u0010%\u00a8\u0006\'"
    }
    d2 = {
        "Lm0/a;",
        "",
        "<init>",
        "()V",
        "Ly/g;",
        "a",
        "Ly/g;",
        "()Ly/g;",
        "setDnsSettings",
        "(Ly/g;)V",
        "dnsSettings",
        "LD/h;",
        "b",
        "LD/h;",
        "c",
        "()LD/h;",
        "setFilteringSettings",
        "(LD/h;)V",
        "filteringSettings",
        "LC/i;",
        "LC/i;",
        "()LC/i;",
        "setExtensionsSettings",
        "(LC/i;)V",
        "extensionsSettings",
        "LY0/b;",
        "d",
        "LY0/b;",
        "e",
        "()LY0/b;",
        "setProtectionSettings",
        "(LY0/b;)V",
        "protectionSettings",
        "LJ/k;",
        "LJ/k;",
        "()LJ/k;",
        "setHttpsFilteringSettingsFromLink",
        "(LJ/k;)V",
        "httpsFilteringSettingsFromLink",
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
.field public a:Ly/g;

.field public b:LD/h;

.field public c:LC/i;

.field public d:LY0/b;

.field public e:LJ/k;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ly/g;

    .line 5
    .line 6
    invoke-direct {v0}, Ly/g;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lm0/a;->a:Ly/g;

    .line 10
    .line 11
    new-instance v0, LD/h;

    .line 12
    .line 13
    invoke-direct {v0}, LD/h;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lm0/a;->b:LD/h;

    .line 17
    .line 18
    new-instance v0, LC/i;

    .line 19
    .line 20
    invoke-direct {v0}, LC/i;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lm0/a;->c:LC/i;

    .line 24
    .line 25
    new-instance v0, LY0/b;

    .line 26
    .line 27
    invoke-direct {v0}, LY0/b;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lm0/a;->d:LY0/b;

    .line 31
    .line 32
    new-instance v0, LJ/k;

    .line 33
    .line 34
    invoke-direct {v0}, LJ/k;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lm0/a;->e:LJ/k;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a()Ly/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lm0/a;->a:Ly/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LC/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lm0/a;->c:LC/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LD/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lm0/a;->b:LD/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LJ/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lm0/a;->e:LJ/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()LY0/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lm0/a;->d:LY0/b;

    .line 2
    .line 3
    return-object v0
.end method
