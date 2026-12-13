.class public final LJ/j$c;
.super Ljava/lang/Object;
.source "HttpsFilteringManagerImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u001f\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001c\u0010\u0008\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u000c\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u000bR\u0017\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158F\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0017R\u0017\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158F\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u0017R\u0017\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158F\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010\u0017R\u0017\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158F\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u0017R\u0017\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158F\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010\u0017R\u0017\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158F\u00a2\u0006\u0006\u001a\u0004\u0008!\u0010\u0017R\u0017\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158F\u00a2\u0006\u0006\u001a\u0004\u0008#\u0010\u0017R\u0017\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158F\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010\u0017R\u0017\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158F\u00a2\u0006\u0006\u001a\u0004\u0008\'\u0010\u0017R\u0011\u0010*\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008)\u0010\u000bR\u0011\u0010,\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010\u000bR\u0011\u0010.\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008-\u0010\u000bR\u0011\u00100\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008/\u0010\u000bR\u0011\u00102\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u00081\u0010\u000bR\u0011\u00104\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u00083\u0010\u000b\u00a8\u00065"
    }
    d2 = {
        "LJ/j$c;",
        "",
        "<init>",
        "()V",
        "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;",
        "kotlin.jvm.PlatformType",
        "a",
        "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;",
        "defaultSettings",
        "",
        "o",
        "()Z",
        "defaultFilterWithEvCertificate",
        "Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "r",
        "()Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "defaultHttpsFilteringMode",
        "c",
        "defaultAllowlistEnabled",
        "e",
        "defaultBlocklistEnabled",
        "",
        "",
        "()Ljava/util/List;",
        "defaultAllowlist",
        "d",
        "defaultBlocklist",
        "i",
        "defaultDisabledBlocklistRules",
        "m",
        "defaultExcludedSubdomainsAllowlistRules",
        "f",
        "defaultDeletedAllowlistDefaultRules",
        "h",
        "defaultDisabledAllowlistDefaultRules",
        "b",
        "defaultAllowlistCustomRules",
        "g",
        "defaultDisabledAllowlistCustomRules",
        "n",
        "defaultExcludedSubdomainsBlocklistRules",
        "s",
        "defaultOcspEnabled",
        "j",
        "defaultEnableEch",
        "p",
        "defaultHttp3FilteringEnabled",
        "q",
        "defaultHttpsFilteringEnabledState",
        "l",
        "defaultEnforceCertificateTransparency",
        "k",
        "defaultEnableTls13",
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
.field public final a:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyUtils;->getDefaultFilteringSettings()Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LJ/j$c;->a:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final b()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final c()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final d()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final e()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final f()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final g()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final h()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j$c;->a:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isEnableEch()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final k()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j$c;->a:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isEnableTLS13()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final l()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j$c;->a:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isEnforceCertificateTransparency()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final m()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final n()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final o()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final p()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j$c;->a:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isHttp3FilteringEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final q()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final r()Lcom/adguard/android/management/https/HttpsFilteringMode;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/management/https/HttpsFilteringMode;->AllExceptDomainsFromList:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j$c;->a:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isOcspCheckEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
