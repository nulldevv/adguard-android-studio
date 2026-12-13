.class public Lcom/adguard/filter/NativeFilterRule;
.super Ljava/lang/Object;
.source "NativeFilterRule.java"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/filter/NativeFilterRule$RuleType;
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x19265eb8cb8b3319L


# instance fields
.field public filterListId:I

.field public isConnectionRule:Z

.field public isContent:Z

.field public isCookie:Z

.field public isCsp:Z

.field public isElemhide:Z

.field public isExtension:Z

.field public isGenericBlock:Z

.field public isGenericHide:Z

.field public isHls:Z

.field public isJsInject:Z

.field public isJsonprune:Z

.field public isPermissions:Z

.field public isPopup:Z

.field public isRedirect:Z

.field public isReferrerPolicy:Z

.field public isRemoveHeader:Z

.field public isRemoveParam:Z

.field public isReplace:Z

.field public isSpecificHide:Z

.field public isStealth:Z

.field public isUrlBlock:Z

.field public isUrlTransform:Z

.field public isWhitelist:Z

.field public isXmlprune:Z

.field public ruleText:Ljava/lang/String;

.field public type:Lcom/adguard/filter/NativeFilterRule$RuleType;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public isBlockingRule()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isWhitelist:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/adguard/filter/NativeFilterRule;->isContentModifyingRule()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/adguard/filter/NativeFilterRule;->isContentOverridingRule()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isCookie:Z

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isRemoveHeader:Z

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isPermissions:Z

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isCsp:Z

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isReferrerPolicy:Z

    .line 34
    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v0, 0x0

    .line 40
    :goto_0
    return v0
.end method

.method public isContentModifyingRule()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isWhitelist:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isReplace:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isHls:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isJsonprune:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isXmlprune:Z

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :cond_0
    const/4 v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    return v0
.end method

.method public isContentOverridingRule()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isWhitelist:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isRedirect:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/adguard/filter/NativeFilterRule;->isPopup:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/filter/NativeFilterRule;->ruleText:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
