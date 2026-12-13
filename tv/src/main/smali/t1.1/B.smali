.class public interface abstract Lt1/B;
.super Ljava/lang/Object;
.source "HttpsFilteringSettingsStorage.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010 \n\u0002\u0008\'\u0008f\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0003\u0010\u0004\"\u0004\u0008\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00088&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\t\u0010\n\"\u0004\u0008\u000b\u0010\u000cR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00088&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000e\u0010\n\"\u0004\u0008\u000f\u0010\u000cR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0011\u0010\u0004\"\u0004\u0008\u0012\u0010\u0006R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00148&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001a\u0010\u0004\"\u0004\u0008\u001b\u0010\u0006R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001d\u0010\u0004\"\u0004\u0008\u001e\u0010\u0006R$\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R$\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008&\u0010\"\"\u0004\u0008\'\u0010$R$\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008)\u0010\"\"\u0004\u0008*\u0010$R$\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008,\u0010\"\"\u0004\u0008-\u0010$R$\u00101\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008/\u0010\"\"\u0004\u00080\u0010$R$\u00104\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00082\u0010\"\"\u0004\u00083\u0010$R$\u00107\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00085\u0010\"\"\u0004\u00086\u0010$R$\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00088\u0010\"\"\u0004\u00089\u0010$R$\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008;\u0010\"\"\u0004\u0008<\u0010$R\u001e\u0010@\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008>\u0010\u0004\"\u0004\u0008?\u0010\u0006R\u001e\u0010C\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008A\u0010\u0004\"\u0004\u0008B\u0010\u0006R\u001e\u0010F\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008D\u0010\u0004\"\u0004\u0008E\u0010\u0006\u00a8\u0006G"
    }
    d2 = {
        "Lt1/B;",
        "",
        "",
        "n",
        "()Ljava/lang/Boolean;",
        "setHttpsFilteringEnabled",
        "(Ljava/lang/Boolean;)V",
        "httpsFilteringEnabled",
        "",
        "f",
        "()Ljava/lang/String;",
        "d",
        "(Ljava/lang/String;)V",
        "certKeyPairInPem",
        "a",
        "i",
        "intermediateCertKeyPairInPem",
        "c",
        "setFilterWithEvCertificate",
        "filterWithEvCertificate",
        "Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "j",
        "()Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "setMode",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V",
        "mode",
        "k",
        "setAllowlistEnabled",
        "allowlistEnabled",
        "l",
        "setBlocklistEnabled",
        "blocklistEnabled",
        "",
        "p",
        "()Ljava/util/List;",
        "setAllowList",
        "(Ljava/util/List;)V",
        "allowList",
        "r",
        "setBlockList",
        "blockList",
        "s",
        "setDeletedAllowlistDefaultRules",
        "deletedAllowlistDefaultRules",
        "h",
        "setDisabledAllowlistDefaultRules",
        "disabledAllowlistDefaultRules",
        "b",
        "setAllowlistCustomRules",
        "allowlistCustomRules",
        "g",
        "setDisabledAllowlistCustomRules",
        "disabledAllowlistCustomRules",
        "o",
        "setDisabledBlocklistRules",
        "disabledBlocklistRules",
        "e",
        "setExcludedSubdomainsAllowlistRules",
        "excludedSubdomainsAllowlistRules",
        "t",
        "setExcludedSubdomainsBlocklistRules",
        "excludedSubdomainsBlocklistRules",
        "u",
        "setOcspCheckEnabled",
        "ocspCheckEnabled",
        "m",
        "setEnableEch",
        "enableEch",
        "q",
        "setHttp3FilteringEnabled",
        "http3FilteringEnabled",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract a()Ljava/lang/String;
.end method

.method public abstract b()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract c()Ljava/lang/Boolean;
.end method

.method public abstract d(Ljava/lang/String;)V
.end method

.method public abstract e()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract f()Ljava/lang/String;
.end method

.method public abstract g()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract h()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract i(Ljava/lang/String;)V
.end method

.method public abstract j()Lcom/adguard/android/management/https/HttpsFilteringMode;
.end method

.method public abstract k()Ljava/lang/Boolean;
.end method

.method public abstract l()Ljava/lang/Boolean;
.end method

.method public abstract m()Ljava/lang/Boolean;
.end method

.method public abstract n()Ljava/lang/Boolean;
.end method

.method public abstract o()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract p()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract q()Ljava/lang/Boolean;
.end method

.method public abstract r()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract s()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract t()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract u()Ljava/lang/Boolean;
.end method
