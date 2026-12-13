.class public final LG7/a$a;
.super Ljava/lang/Object;
.source "BuiltInsLoader.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:LG7/a$a;

.field public static final b:Le7/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Le7/g<",
            "LG7/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LG7/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, LG7/a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG7/a$a;->a:LG7/a$a;

    .line 7
    .line 8
    sget-object v0, Le7/k;->PUBLICATION:Le7/k;

    .line 9
    .line 10
    sget-object v1, LG7/a$a$a;->e:LG7/a$a$a;

    .line 11
    .line 12
    invoke-static {v0, v1}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, LG7/a$a;->b:Le7/g;

    .line 17
    .line 18
    return-void
.end method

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
.method public final a()LG7/a;
    .locals 1

    .line 1
    sget-object v0, LG7/a$a;->b:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG7/a;

    .line 8
    .line 9
    return-object v0
.end method
