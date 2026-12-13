.class public final enum LL1/J;
.super Ljava/lang/Enum;
.source "StorageKey_N93_3707ec4543.kt"

# interfaces
.implements Le4/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LL1/J;",
        ">;",
        "Le4/c;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "LL1/J;",
        "",
        "Le4/c;",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "getValue",
        "()Ljava/lang/String;",
        "FiltersList",
        "FiltersMeta",
        "DnsFiltersList",
        "DnsFiltersMeta",
        "FilteringPermissionsList",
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
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[LL1/J;

.field public static final enum DnsFiltersList:LL1/J;

.field public static final enum DnsFiltersMeta:LL1/J;

.field public static final enum FilteringPermissionsList:LL1/J;

.field public static final enum FiltersList:LL1/J;

.field public static final enum FiltersMeta:LL1/J;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LL1/J;
    .locals 5

    .line 1
    sget-object v0, LL1/J;->FiltersList:LL1/J;

    .line 2
    .line 3
    sget-object v1, LL1/J;->FiltersMeta:LL1/J;

    .line 4
    .line 5
    sget-object v2, LL1/J;->DnsFiltersList:LL1/J;

    .line 6
    .line 7
    sget-object v3, LL1/J;->DnsFiltersMeta:LL1/J;

    .line 8
    .line 9
    sget-object v4, LL1/J;->FilteringPermissionsList:LL1/J;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [LL1/J;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LL1/J;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "filters_list"

    .line 5
    .line 6
    const-string v3, "FiltersList"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LL1/J;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LL1/J;->FiltersList:LL1/J;

    .line 12
    .line 13
    new-instance v0, LL1/J;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "filters_list_meta"

    .line 17
    .line 18
    const-string v3, "FiltersMeta"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, LL1/J;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LL1/J;->FiltersMeta:LL1/J;

    .line 24
    .line 25
    new-instance v0, LL1/J;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "dns_filters_list"

    .line 29
    .line 30
    const-string v3, "DnsFiltersList"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, LL1/J;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LL1/J;->DnsFiltersList:LL1/J;

    .line 36
    .line 37
    new-instance v0, LL1/J;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "dns_filters_meta"

    .line 41
    .line 42
    const-string v3, "DnsFiltersMeta"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, LL1/J;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LL1/J;->DnsFiltersMeta:LL1/J;

    .line 48
    .line 49
    new-instance v0, LL1/J;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "filtering_permissions_list"

    .line 53
    .line 54
    const-string v3, "FilteringPermissionsList"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, LL1/J;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LL1/J;->FilteringPermissionsList:LL1/J;

    .line 60
    .line 61
    invoke-static {}, LL1/J;->$values()[LL1/J;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, LL1/J;->$VALUES:[LL1/J;

    .line 66
    .line 67
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, LL1/J;->$ENTRIES:Lm7/a;

    .line 72
    .line 73
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LL1/J;->value:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "LL1/J;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LL1/J;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LL1/J;
    .locals 1

    .line 1
    const-class v0, LL1/J;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LL1/J;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LL1/J;
    .locals 1

    .line 1
    sget-object v0, LL1/J;->$VALUES:[LL1/J;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LL1/J;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LL1/J;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
