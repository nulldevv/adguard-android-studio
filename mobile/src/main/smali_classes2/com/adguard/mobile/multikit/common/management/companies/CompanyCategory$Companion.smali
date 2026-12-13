.class public final Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory$Companion;
.super Lx5/e$a;
.source "CompanyCategory.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lx5/e$a<",
        "Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory$Companion;",
        "Lx5/e$a;",
        "Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;",
        "<init>",
        "()V",
        "default",
        "Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;",
        "getDefault",
        "()Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    sget-object v0, Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory$Companion$a;->e:Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory$Companion$a;

    invoke-direct {p0, v0}, Lx5/e$a;-><init>(Lt7/a;)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getDefault()Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;
    .locals 1

    .line 1
    invoke-static {}, Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;->access$getDefault$cp()Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
