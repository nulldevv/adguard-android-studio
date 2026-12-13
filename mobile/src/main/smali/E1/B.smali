.class public interface abstract LE1/B;
.super Ljava/lang/Object;
.source "HttpsFilteringSettingsStorage.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010 \n\u0002\u0008\'\u0008f\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0003\u0010\u0004\"\u0004\u0008\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00088&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\t\u0010\n\"\u0004\u0008\u000b\u0010\u000cR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00088&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000e\u0010\n\"\u0004\u0008\u000f\u0010\u000cR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0011\u0010\u0004\"\u0004\u0008\u0012\u0010\u0006R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00148&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001a\u0010\u0004\"\u0004\u0008\u001b\u0010\u0006R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001d\u0010\u0004\"\u0004\u0008\u001e\u0010\u0006R$\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R$\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008&\u0010\"\"\u0004\u0008\'\u0010$R$\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008)\u0010\"\"\u0004\u0008*\u0010$R$\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008,\u0010\"\"\u0004\u0008-\u0010$R$\u00101\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008/\u0010\"\"\u0004\u00080\u0010$R$\u00104\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00082\u0010\"\"\u0004\u00083\u0010$R$\u00107\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00085\u0010\"\"\u0004\u00086\u0010$R$\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00088\u0010\"\"\u0004\u00089\u0010$R$\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008;\u0010\"\"\u0004\u0008<\u0010$R\u001e\u0010@\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008>\u0010\u0004\"\u0004\u0008?\u0010\u0006R\u001e\u0010C\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008A\u0010\u0004\"\u0004\u0008B\u0010\u0006R\u001e\u0010F\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008D\u0010\u0004\"\u0004\u0008E\u0010\u0006\u00a8\u0006G"
    }
    d2 = {
        "LE1/B;",
        "",
        "",
        "W3",
        "()Ljava/lang/Boolean;",
        "Z3",
        "(Ljava/lang/Boolean;)V",
        "httpsFilteringEnabled",
        "",
        "M3",
        "()Ljava/lang/String;",
        "H3",
        "(Ljava/lang/String;)V",
        "certKeyPairInPem",
        "E3",
        "R3",
        "intermediateCertKeyPairInPem",
        "F",
        "G3",
        "filterWithEvCertificate",
        "Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "v1",
        "()Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "A1",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V",
        "mode",
        "T3",
        "K3",
        "allowlistEnabled",
        "V3",
        "S3",
        "blocklistEnabled",
        "",
        "Y3",
        "()Ljava/util/List;",
        "c4",
        "(Ljava/util/List;)V",
        "allowList",
        "b4",
        "U3",
        "blockList",
        "w2",
        "I3",
        "deletedAllowlistDefaultRules",
        "Q3",
        "e4",
        "disabledAllowlistDefaultRules",
        "E",
        "a4",
        "allowlistCustomRules",
        "N3",
        "h4",
        "disabledAllowlistCustomRules",
        "X3",
        "P3",
        "disabledBlocklistRules",
        "L3",
        "J3",
        "excludedSubdomainsAllowlistRules",
        "f4",
        "O3",
        "excludedSubdomainsBlocklistRules",
        "D3",
        "d4",
        "ocspCheckEnabled",
        "M1",
        "F3",
        "enableEch",
        "o2",
        "g4",
        "http3FilteringEnabled",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract A1(Lcom/adguard/android/management/https/HttpsFilteringMode;)V
.end method

.method public abstract D3()Ljava/lang/Boolean;
.end method

.method public abstract E()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract E3()Ljava/lang/String;
.end method

.method public abstract F()Ljava/lang/Boolean;
.end method

.method public abstract F3(Ljava/lang/Boolean;)V
.end method

.method public abstract G3(Ljava/lang/Boolean;)V
.end method

.method public abstract H3(Ljava/lang/String;)V
.end method

.method public abstract I3(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract J3(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract K3(Ljava/lang/Boolean;)V
.end method

.method public abstract L3()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract M1()Ljava/lang/Boolean;
.end method

.method public abstract M3()Ljava/lang/String;
.end method

.method public abstract N3()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract O3(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract P3(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract Q3()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract R3(Ljava/lang/String;)V
.end method

.method public abstract S3(Ljava/lang/Boolean;)V
.end method

.method public abstract T3()Ljava/lang/Boolean;
.end method

.method public abstract U3(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract V3()Ljava/lang/Boolean;
.end method

.method public abstract W3()Ljava/lang/Boolean;
.end method

.method public abstract X3()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract Y3()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract Z3(Ljava/lang/Boolean;)V
.end method

.method public abstract a4(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract b4()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract c4(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract d4(Ljava/lang/Boolean;)V
.end method

.method public abstract e4(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract f4()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract g4(Ljava/lang/Boolean;)V
.end method

.method public abstract h4(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract o2()Ljava/lang/Boolean;
.end method

.method public abstract v1()Lcom/adguard/android/management/https/HttpsFilteringMode;
.end method

.method public abstract w2()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method
