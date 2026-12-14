package lowered.com.google.android.material.color.utilities;

/** com.google.android.material.color.utilities.HctSolver */
public final class HctSolver {
    /** [D */
    public static double[] CRITICAL_PLANES;
    /** [[D */
    public static double[][] LINRGB_FROM_SCALED_DISCOUNT;
    /** [[D */
    public static double[][] SCALED_DISCOUNT_FROM_LINRGB;
    /** [D */
    public static double[] Y_FROM_LINRGB;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = 3;
        o1 = new double[i0];
        ((double[]) o1)[0] = Double.longBitsToDouble(4563180690278563712L);
        ((double[]) o1)[1] = Double.longBitsToDouble(4567656682865241161L);
        ((double[]) o1)[2] = Double.longBitsToDouble(4553792858995338393L);
        o2 = new double[i0];
        ((double[]) o2)[0] = Double.longBitsToDouble(4558572791660270439L);
        ((double[]) o2)[1] = Double.longBitsToDouble(4569014491814800473L);
        ((double[]) o2)[2] = Double.longBitsToDouble(4554668937701320922L);
        o3 = new double[i0];
        ((double[]) o3)[0] = Double.longBitsToDouble(4547115361972976925L);
        ((double[]) o3)[1] = Double.longBitsToDouble(4558086837743593197L);
        ((double[]) o3)[2] = Double.longBitsToDouble(4569750954828417064L);
        o1 = new double[][] {(double[]) o1, (double[]) o2, (double[]) o3};
        api.com.google.android.material.color.utilities.HctSolver.SCALED_DISCOUNT_FROM_LINRGB = o1;
        o1 = new double[i0];
        ((double[]) o1)[0] = Double.longBitsToDouble(4653754300308803648L);
        ((double[]) o1)[1] = Double.longBitsToDouble(-4570817500552742808L);
        ((double[]) o1)[2] = Double.longBitsToDouble(-4603490952067231679L);
        o2 = new double[i0];
        ((double[]) o2)[0] = Double.longBitsToDouble(-4579882583565303232L);
        ((double[]) o2)[1] = Double.longBitsToDouble(4648134020057450064L);
        ((double[]) o2)[2] = Double.longBitsToDouble(-4593606813847174742L);
        o3 = new double[i0];
        ((double[]) o3)[0] = Double.longBitsToDouble(4611516187505145207L);
        ((double[]) o3)[1] = Double.longBitsToDouble(-4590128720487386175L);
        ((double[]) o3)[2] = Double.longBitsToDouble(4644138734269452162L);
        o1 = new double[][] {(double[]) o1, (double[]) o2, (double[]) o3};
        api.com.google.android.material.color.utilities.HctSolver.LINRGB_FROM_SCALED_DISCOUNT = o1;
        o0 = new double[i0];
        ((double[]) o0)[0] = Double.longBitsToDouble(4596827742536767164L);
        ((double[]) o0)[1] = Double.longBitsToDouble(4604617168452267173L);
        ((double[]) o0)[2] = Double.longBitsToDouble(4589866978952703325L);
        api.com.google.android.material.color.utilities.HctSolver.Y_FROM_LINRGB = o0;
        i0 = 255;
        o0 = new double[i0];
        ((double[]) o0)[0] = Double.longBitsToDouble(4579902191445101026L);
        ((double[]) o0)[1] = Double.longBitsToDouble(4586722248283830121L);
        ((double[]) o0)[2] = Double.longBitsToDouble(4590132276703194669L);
        ((double[]) o0)[3] = Double.longBitsToDouble(4592319419119206566L);
        ((double[]) o0)[4] = Double.longBitsToDouble(4594089090726562190L);
        ((double[]) o0)[5] = Double.longBitsToDouble(4595182661934568139L);
        ((double[]) o0)[6] = Double.longBitsToDouble(4596276233142574086L);
        ((double[]) o0)[7] = Double.longBitsToDouble(4597369804350580035L);
        ((double[]) o0)[8] = Double.longBitsToDouble(4598319297551931200L);
        ((double[]) o0)[9] = Double.longBitsToDouble(4598866083155934174L);
        ((double[]) o0)[10] = Double.longBitsToDouble(4599415152223961264L);
        ((double[]) o0)[11] = Double.longBitsToDouble(4599993339557554103L);
        ((double[]) o0)[12] = Double.longBitsToDouble(4600604127797384872L);
        ((double[]) o0)[13] = Double.longBitsToDouble(4601248022022383854L);
        ((double[]) o0)[14] = Double.longBitsToDouble(4601925516007072940L);
        ((double[]) o0)[15] = Double.longBitsToDouble(4602637092872232998L);
        ((double[]) o0)[16] = Double.longBitsToDouble(4603031022424726288L);
        ((double[]) o0)[17] = Double.longBitsToDouble(4603421598565390387L);
        ((double[]) o0)[18] = Double.longBitsToDouble(4603829911699615164L);
        ((double[]) o0)[19] = Double.longBitsToDouble(4604256184796179975L);
        ((double[]) o0)[20] = Double.longBitsToDouble(4604700636746540938L);
        ((double[]) o0)[21] = Double.longBitsToDouble(4605163482557825057L);
        ((double[]) o0)[22] = Double.longBitsToDouble(4605644933531403035L);
        ((double[]) o0)[23] = Double.longBitsToDouble(4606145197428491360L);
        ((double[]) o0)[24] = Double.longBitsToDouble(4606664478624053163L);
        ((double[]) o0)[25] = Double.longBitsToDouble(4607192698525064880L);
        ((double[]) o0)[26] = Double.longBitsToDouble(4607471656564740588L);
        ((double[]) o0)[27] = Double.longBitsToDouble(4607760420350332768L);
        ((double[]) o0)[28] = Double.longBitsToDouble(4608059085967490067L);
        ((double[]) o0)[29] = Double.longBitsToDouble(4608367748123105663L);
        ((double[]) o0)[30] = Double.longBitsToDouble(4608686500196850546L);
        ((double[]) o0)[31] = Double.longBitsToDouble(4609015434289647817L);
        ((double[]) o0)[32] = Double.longBitsToDouble(4609354641269333833L);
        ((double[]) o0)[33] = Double.longBitsToDouble(4609704210813727368L);
        ((double[]) o0)[34] = Double.longBitsToDouble(4610064231451306159L);
        ((double[]) o0)[35] = Double.longBitsToDouble(4610434790599671070L);
        ((double[]) o0)[36] = Double.longBitsToDouble(4610815974601961079L);
        ((double[]) o0)[37] = Double.longBitsToDouble(4611207868761367246L);
        ((double[]) o0)[38] = Double.longBitsToDouble(4611610557373880335L);
        ((double[]) o0)[39] = Double.longBitsToDouble(4611855071093391427L);
        ((double[]) o0)[40] = Double.longBitsToDouble(4612067334359334994L);
        ((double[]) o0)[41] = Double.longBitsToDouble(4612285118425960339L);
        ((double[]) o0)[42] = Double.longBitsToDouble(4612508463574977203L);
        ((double[]) o0)[43] = Double.longBitsToDouble(4612737409655089301L);
        ((double[]) o0)[44] = Double.longBitsToDouble(4612971996094189114L);
        ((double[]) o0)[45] = Double.longBitsToDouble(4613212261911004224L);
        ((double[]) o0)[46] = Double.longBitsToDouble(4613458245726228713L);
        ((double[]) o0)[47] = Double.longBitsToDouble(4613709985773170670L);
        ((double[]) o0)[48] = Double.longBitsToDouble(4613967519907944419L);
        ((double[]) o0)[49] = Double.longBitsToDouble(4614230885619234013L);
        ((double[]) o0)[50] = Double.longBitsToDouble(4614500120037652566L);
        ((double[]) o0)[51] = Double.longBitsToDouble(4614775259944720202L);
        ((double[]) o0)[52] = Double.longBitsToDouble(4615056341781481853L);
        ((double[]) o0)[53] = Double.longBitsToDouble(4615343401656784577L);
        ((double[]) o0)[54] = Double.longBitsToDouble(4615636475355232722L);
        ((double[]) o0)[55] = Double.longBitsToDouble(4615935598344838114L);
        ((double[]) o0)[56] = Double.longBitsToDouble(4616215211919569774L);
        ((double[]) o0)[57] = Double.longBitsToDouble(4616370875292628065L);
        ((double[]) o0)[58] = Double.longBitsToDouble(4616529615599632208L);
        ((double[]) o0)[59] = Double.longBitsToDouble(4616691449976872178L);
        ((double[]) o0)[60] = Double.longBitsToDouble(4616856395419441158L);
        ((double[]) o0)[61] = Double.longBitsToDouble(4617024468784296090L);
        ((double[]) o0)[62] = Double.longBitsToDouble(4617195686793211866L);
        ((double[]) o0)[63] = Double.longBitsToDouble(4617370066035634218L);
        ((double[]) o0)[64] = Double.longBitsToDouble(4617547622971436010L);
        ((double[]) o0)[65] = Double.longBitsToDouble(4617728373933581454L);
        ((double[]) o0)[66] = Double.longBitsToDouble(4617912335130702427L);
        ((double[]) o0)[67] = Double.longBitsToDouble(4618099522649590851L);
        ((double[]) o0)[68] = Double.longBitsToDouble(4618289952457610916L);
        ((double[]) o0)[69] = Double.longBitsToDouble(4618483640405034599L);
        ((double[]) o0)[70] = Double.longBitsToDouble(4618680602227303887L);
        ((double[]) o0)[71] = Double.longBitsToDouble(4618880853547222806L);
        ((double[]) o0)[72] = Double.longBitsToDouble(4619084409877082270L);
        ((double[]) o0)[73] = Double.longBitsToDouble(4619291286620720537L);
        ((double[]) o0)[74] = Double.longBitsToDouble(4619501499075521954L);
        ((double[]) o0)[75] = Double.longBitsToDouble(4619715062434356516L);
        ((double[]) o0)[76] = Double.longBitsToDouble(4619931991787462676L);
        ((double[]) o0)[77] = Double.longBitsToDouble(4620152302124275621L);
        ((double[]) o0)[78] = Double.longBitsToDouble(4620376008335203209L);
        ((double[]) o0)[79] = Double.longBitsToDouble(4620603125213351606L);
        ((double[]) o0)[80] = Double.longBitsToDouble(4620763442569165759L);
        ((double[]) o0)[81] = Double.longBitsToDouble(4620880433674686702L);
        ((double[]) o0)[82] = Double.longBitsToDouble(4620999152019843489L);
        ((double[]) o0)[83] = Double.longBitsToDouble(4621119604814744327L);
        ((double[]) o0)[84] = Double.longBitsToDouble(4621241799224816048L);
        ((double[]) o0)[85] = Double.longBitsToDouble(4621365742371534952L);
        ((double[]) o0)[86] = Double.longBitsToDouble(4621491441333138438L);
        ((double[]) o0)[87] = Double.longBitsToDouble(4621618903145318084L);
        ((double[]) o0)[88] = Double.longBitsToDouble(4621748134801894866L);
        ((double[]) o0)[89] = Double.longBitsToDouble(4621879143255477120L);
        ((double[]) o0)[90] = Double.longBitsToDouble(4622011935418101880L);
        ((double[]) o0)[91] = Double.longBitsToDouble(4622146518161860145L);
        ((double[]) o0)[92] = Double.longBitsToDouble(4622282898319506637L);
        ((double[]) o0)[93] = Double.longBitsToDouble(4622421082685054575L);
        ((double[]) o0)[94] = Double.longBitsToDouble(4622561078014355982L);
        ((double[]) o0)[95] = Double.longBitsToDouble(4622702891025667973L);
        ((double[]) o0)[96] = Double.longBitsToDouble(4622846528400205557L);
        ((double[]) o0)[97] = Double.longBitsToDouble(4622991996782681293L);
        ((double[]) o0)[98] = Double.longBitsToDouble(4623139302781832335L);
        ((double[]) o0)[99] = Double.longBitsToDouble(4623288452970935186L);
        ((double[]) o0)[100] = Double.longBitsToDouble(4623439453888308616L);
        ((double[]) o0)[101] = Double.longBitsToDouble(4623592312037805078L);
        ((double[]) o0)[102] = Double.longBitsToDouble(4623747033889290991L);
        ((double[]) o0)[103] = Double.longBitsToDouble(4623903625879116247L);
        ((double[]) o0)[104] = Double.longBitsToDouble(4624062094410573275L);
        ((double[]) o0)[105] = Double.longBitsToDouble(4624222445854345961L);
        ((double[]) o0)[106] = Double.longBitsToDouble(4624384686548948761L);
        ((double[]) o0)[107] = Double.longBitsToDouble(4624548822801156258L);
        ((double[]) o0)[108] = Double.longBitsToDouble(4624714860886423508L);
        ((double[]) o0)[109] = Double.longBitsToDouble(4624882807049297389L);
        ((double[]) o0)[110] = Double.longBitsToDouble(4625052667503819266L);
        ((double[]) o0)[111] = Double.longBitsToDouble(4625210632871709275L);
        ((double[]) o0)[112] = Double.longBitsToDouble(4625297486651650571L);
        ((double[]) o0)[113] = Double.longBitsToDouble(4625385306808911890L);
        ((double[]) o0)[114] = Double.longBitsToDouble(4625474096391433360L);
        ((double[]) o0)[115] = Double.longBitsToDouble(4625563858432847940L);
        ((double[]) o0)[116] = Double.longBitsToDouble(4625654595952659106L);
        ((double[]) o0)[117] = Double.longBitsToDouble(4625746311956415008L);
        ((double[]) o0)[118] = Double.longBitsToDouble(4625839009435879146L);
        ((double[]) o0)[119] = Double.longBitsToDouble(4625932691369197680L);
        ((double[]) o0)[120] = Double.longBitsToDouble(4626027360721063483L);
        ((double[]) o0)[121] = Double.longBitsToDouble(4626123020442876984L);
        ((double[]) o0)[122] = Double.longBitsToDouble(4626219673472903927L);
        ((double[]) o0)[123] = Double.longBitsToDouble(4626317322736430091L);
        ((double[]) o0)[124] = Double.longBitsToDouble(4626415971145913094L);
        ((double[]) o0)[125] = Double.longBitsToDouble(4626515621601131305L);
        ((double[]) o0)[126] = Double.longBitsToDouble(4626616276989329999L);
        ((double[]) o0)[127] = Double.longBitsToDouble(4626717940185364762L);
        ((double[]) o0)[128] = Double.longBitsToDouble(4626820614051842266L);
        ((double[]) o0)[129] = Double.longBitsToDouble(4626924301439258476L);
        ((double[]) o0)[130] = Double.longBitsToDouble(4627029005186134299L);
        ((double[]) o0)[131] = Double.longBitsToDouble(4627134728119148831L);
        ((double[]) o0)[132] = Double.longBitsToDouble(4627241473053270172L);
        ((double[]) o0)[133] = Double.longBitsToDouble(4627349242791883926L);
        ((double[]) o0)[134] = Double.longBitsToDouble(4627458040126919441L);
        ((double[]) o0)[135] = Double.longBitsToDouble(4627567867838973780L);
        ((double[]) o0)[136] = Double.longBitsToDouble(4627678728697433589L);
        ((double[]) o0)[137] = Double.longBitsToDouble(4627790625460594799L);
        ((double[]) o0)[138] = Double.longBitsToDouble(4627903560875780285L);
        ((double[]) o0)[139] = Double.longBitsToDouble(4628017537679455519L);
        ((double[]) o0)[140] = Double.longBitsToDouble(4628132558597342234L);
        ((double[]) o0)[141] = Double.longBitsToDouble(4628248626344530177L);
        ((double[]) o0)[142] = Double.longBitsToDouble(4628365743625587008L);
        ((double[]) o0)[143] = Double.longBitsToDouble(4628483913134666308L);
        ((double[]) o0)[144] = Double.longBitsToDouble(4628603137555613863L);
        ((double[]) o0)[145] = Double.longBitsToDouble(4628723419562072149L);
        ((double[]) o0)[146] = Double.longBitsToDouble(4628844761817583119L);
        ((double[]) o0)[147] = Double.longBitsToDouble(4628967166975689348L);
        ((double[]) o0)[148] = Double.longBitsToDouble(4629090637680033469L);
        ((double[]) o0)[149] = Double.longBitsToDouble(4629215176564456113L);
        ((double[]) o0)[150] = Double.longBitsToDouble(4629340786253092199L);
        ((double[]) o0)[151] = Double.longBitsToDouble(4629467469360465727L);
        ((double[]) o0)[152] = Double.longBitsToDouble(4629595228491583094L);
        ((double[]) o0)[153] = Double.longBitsToDouble(4629712241589447398L);
        ((double[]) o0)[154] = Double.longBitsToDouble(4629777201067453150L);
        ((double[]) o0)[155] = Double.longBitsToDouble(4629842702436743186L);
        ((double[]) o0)[156] = Double.longBitsToDouble(4629908746981237562L);
        ((double[]) o0)[157] = Double.longBitsToDouble(4629975335980320128L);
        ((double[]) o0)[158] = Double.longBitsToDouble(4630042470708880985L);
        ((double[]) o0)[159] = Double.longBitsToDouble(4630110152437358354L);
        ((double[]) o0)[160] = Double.longBitsToDouble(4630178382431779783L);
        ((double[]) o0)[161] = Double.longBitsToDouble(4630247161953802740L);
        ((double[]) o0)[162] = Double.longBitsToDouble(4630316492260754622L);
        ((double[]) o0)[163] = Double.longBitsToDouble(4630386374605672153L);
        ((double[]) o0)[164] = Double.longBitsToDouble(4630456810237340203L);
        ((double[]) o0)[165] = Double.longBitsToDouble(4630527800400330062L);
        ((double[]) o0)[166] = Double.longBitsToDouble(4630599346335037121L);
        ((double[]) o0)[167] = Double.longBitsToDouble(4630671449277718047L);
        ((double[]) o0)[168] = Double.longBitsToDouble(4630744110460527385L);
        ((double[]) o0)[169] = Double.longBitsToDouble(4630817331111553677L);
        ((double[]) o0)[170] = Double.longBitsToDouble(4630891112454855033L);
        ((double[]) o0)[171] = Double.longBitsToDouble(4630965455710494212L);
        ((double[]) o0)[172] = Double.longBitsToDouble(4631040362094573213L);
        ((double[]) o0)[173] = Double.longBitsToDouble(4631115832819267388L);
        ((double[]) o0)[174] = Double.longBitsToDouble(4631191869092859051L);
        ((double[]) o0)[175] = Double.longBitsToDouble(4631268472119770665L);
        ((double[]) o0)[176] = Double.longBitsToDouble(4631345643100597525L);
        ((double[]) o0)[177] = Double.longBitsToDouble(4631423383232140038L);
        ((double[]) o0)[178] = Double.longBitsToDouble(4631501693707435534L);
        ((double[]) o0)[179] = Double.longBitsToDouble(4631580575715789650L);
        ((double[]) o0)[180] = Double.longBitsToDouble(4631660030442807299L);
        ((double[]) o0)[181] = Double.longBitsToDouble(4631740059070423220L);
        ((double[]) o0)[182] = Double.longBitsToDouble(4631820662776932122L);
        ((double[]) o0)[183] = Double.longBitsToDouble(4631901842737018425L);
        ((double[]) o0)[184] = Double.longBitsToDouble(4631983600121785599L);
        ((double[]) o0)[185] = Double.longBitsToDouble(4632065936098785144L);
        ((double[]) o0)[186] = Double.longBitsToDouble(4632148851832045157L);
        ((double[]) o0)[187] = Double.longBitsToDouble(4632232348482098562L);
        ((double[]) o0)[188] = Double.longBitsToDouble(4632316427206010939L);
        ((double[]) o0)[189] = Double.longBitsToDouble(4632401089157408025L);
        ((double[]) o0)[190] = Double.longBitsToDouble(4632486335486502848L);
        ((double[]) o0)[191] = Double.longBitsToDouble(4632572167340122509L);
        ((double[]) o0)[192] = Double.longBitsToDouble(4632658585861734647L);
        ((double[]) o0)[193] = Double.longBitsToDouble(4632745592191473537L);
        ((double[]) o0)[194] = Double.longBitsToDouble(4632833187466165889L);
        ((double[]) o0)[195] = Double.longBitsToDouble(4632921372819356314L);
        ((double[]) o0)[196] = Double.longBitsToDouble(4633010149381332451L);
        ((double[]) o0)[197] = Double.longBitsToDouble(4633099518279149837L);
        ((double[]) o0)[198] = Double.longBitsToDouble(4633189480636656412L);
        ((double[]) o0)[199] = Double.longBitsToDouble(4633280037574516751L);
        ((double[]) o0)[200] = Double.longBitsToDouble(4633371190210236008L);
        ((double[]) o0)[201] = Double.longBitsToDouble(4633462939658183536L);
        ((double[]) o0)[202] = Double.longBitsToDouble(4633555287029616272L);
        ((double[]) o0)[203] = Double.longBitsToDouble(4633648233432701789L);
        ((double[]) o0)[204] = Double.longBitsToDouble(4633741779972541089L);
        ((double[]) o0)[205] = Double.longBitsToDouble(4633835927751191153L);
        ((double[]) o0)[206] = Double.longBitsToDouble(4633930677867687184L);
        ((double[]) o0)[207] = Double.longBitsToDouble(4634026031418064590L);
        ((double[]) o0)[208] = Double.longBitsToDouble(4634121989495380747L);
        ((double[]) o0)[209] = Double.longBitsToDouble(4634211284876988415L);
        ((double[]) o0)[210] = Double.longBitsToDouble(4634259870076268772L);
        ((double[]) o0)[211] = Double.longBitsToDouble(4634308759169777192L);
        ((double[]) o0)[212] = Double.longBitsToDouble(4634357952698192419L);
        ((double[]) o0)[213] = Double.longBitsToDouble(4634407451200756650L);
        ((double[]) o0)[214] = Double.longBitsToDouble(4634457255215285655L);
        ((double[]) o0)[215] = Double.longBitsToDouble(4634507365278178801L);
        ((double[]) o0)[216] = Double.longBitsToDouble(4634557781924428958L);
        ((double[]) o0)[217] = Double.longBitsToDouble(4634608505687632279L);
        ((double[]) o0)[218] = Double.longBitsToDouble(4634659537099997902L);
        ((double[]) o0)[219] = Double.longBitsToDouble(4634710876692357502L);
        ((double[]) o0)[220] = Double.longBitsToDouble(4634762524994174769L);
        ((double[]) o0)[221] = Double.longBitsToDouble(4634814482533554771L);
        ((double[]) o0)[222] = Double.longBitsToDouble(4634866749837253199L);
        ((double[]) o0)[223] = Double.longBitsToDouble(4634919327430685537L);
        ((double[]) o0)[224] = Double.longBitsToDouble(4634972215837936106L);
        ((double[]) o0)[225] = Double.longBitsToDouble(4635025415581767022L);
        ((double[]) o0)[226] = Double.longBitsToDouble(4635078927183627061L);
        ((double[]) o0)[227] = Double.longBitsToDouble(4635132751163660409L);
        ((double[]) o0)[228] = Double.longBitsToDouble(4635186888040715339L);
        ((double[]) o0)[229] = Double.longBitsToDouble(4635241338332352781L);
        ((double[]) o0)[230] = Double.longBitsToDouble(4635296102554854808L);
        ((double[]) o0)[231] = Double.longBitsToDouble(4635351181223233026L);
        ((double[]) o0)[232] = Double.longBitsToDouble(4635406574851236876L);
        ((double[]) o0)[233] = Double.longBitsToDouble(4635462283951361850L);
        ((double[]) o0)[234] = Double.longBitsToDouble(4635518309034857618L);
        ((double[]) o0)[235] = Double.longBitsToDouble(4635574650611736079L);
        ((double[]) o0)[236] = Double.longBitsToDouble(4635631309190779308L);
        ((double[]) o0)[237] = Double.longBitsToDouble(4635688285279547439L);
        ((double[]) o0)[238] = Double.longBitsToDouble(4635745579384386464L);
        ((double[]) o0)[239] = Double.longBitsToDouble(4635803192010435943L);
        ((double[]) o0)[240] = Double.longBitsToDouble(4635861123661636633L);
        ((double[]) o0)[241] = Double.longBitsToDouble(4635919374840738054L);
        ((double[]) o0)[242] = Double.longBitsToDouble(4635977946049305967L);
        ((double[]) o0)[243] = Double.longBitsToDouble(4636036837787729777L);
        ((double[]) o0)[244] = Double.longBitsToDouble(4636096050555229854L);
        ((double[]) o0)[245] = Double.longBitsToDouble(4636155584849864797L);
        ((double[]) o0)[246] = Double.longBitsToDouble(4636215441168538620L);
        ((double[]) o0)[247] = Double.longBitsToDouble(4636275620007007844L);
        ((double[]) o0)[248] = Double.longBitsToDouble(4636336121859888558L);
        ((double[]) o0)[249] = Double.longBitsToDouble(4636396947220663375L);
        ((double[]) o0)[250] = Double.longBitsToDouble(4636458096581688329L);
        ((double[]) o0)[251] = Double.longBitsToDouble(4636519570434199722L);
        ((double[]) o0)[252] = Double.longBitsToDouble(4636581369268320872L);
        ((double[]) o0)[253] = Double.longBitsToDouble(4636643493573068830L);
        ((double[]) o0)[254] = Double.longBitsToDouble(4636705943836361001L);
        api.com.google.android.material.color.utilities.HctSolver.CRITICAL_PLANES = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** areInCyclicOrder(DDD)Z */
    public static int areInCyclicOrder(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object oA0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(bits0));
                    bits1 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.sanitizeRadians(Double.longBitsToDouble(bits1)));
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) - Double.longBitsToDouble(bits0));
                    bits0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.sanitizeRadians(Double.longBitsToDouble(bits2)));
                    iA0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(bits0));
                    if (iA0 >= 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    oA0 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** bisectToLimit(DD)[D */
    public static Object bisectToLimit(double arg1, double arg2) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o7 = null, o16 = null;
        int i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i19 = 0;
        long l3 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l11 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.color.utilities.HctSolver.bisectToSegment(Double.longBitsToDouble(bits0), Double.longBitsToDouble(bits1));
                    i1 = 0;
                    o1 = null;
                    o2 = ((Object[]) o0)[i1];
                    l3 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.hueOf(o2));
                    i5 = 1;
                    o0 = ((Object[]) o0)[i5];
                    i6 = i1;
                case 1:
                    i7 = 3;
                    if (i6 >= i7) { block = 15; continue; }
                case 2:
                    l7 = Double.doubleToRawLongBits(((double[]) o2)[i6]);
                    l9 = Double.doubleToRawLongBits(((double[]) o0)[i6]);
                    i11 = bridge.Runtime.cmpl(Double.longBitsToDouble(l7), Double.longBitsToDouble(l9));
                    if (i11 == 0) { block = 14; continue; }
                case 3:
                    i9 = bridge.Runtime.cmpg(Double.longBitsToDouble(l7), Double.longBitsToDouble(l9));
                    if (i9 >= 0) { block = 5; continue; }
                case 4:
                    l7 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.trueDelinearized(Double.longBitsToDouble(l7)));
                    i7 = api.com.google.android.material.color.utilities.HctSolver.criticalPlaneBelow(Double.longBitsToDouble(l7));
                    l8 = Double.doubleToRawLongBits(((double[]) o0)[i6]);
                    l8 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.trueDelinearized(Double.longBitsToDouble(l8)));
                    i8 = api.com.google.android.material.color.utilities.HctSolver.criticalPlaneAbove(Double.longBitsToDouble(l8));
                    block = 6; continue;
                case 5:
                    l7 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.trueDelinearized(Double.longBitsToDouble(l7)));
                    i7 = api.com.google.android.material.color.utilities.HctSolver.criticalPlaneAbove(Double.longBitsToDouble(l7));
                    l8 = Double.doubleToRawLongBits(((double[]) o0)[i6]);
                    l8 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.trueDelinearized(Double.longBitsToDouble(l8)));
                    i8 = api.com.google.android.material.color.utilities.HctSolver.criticalPlaneBelow(Double.longBitsToDouble(l8));
                case 6:
                    i15 = i1;
                    i13 = i7;
                    i14 = i8;
                case 7:
                    i7 = 8;
                    if (i15 >= i7) { block = 14; continue; }
                case 8:
                    i7 = i14 - i13;
                    i7 = api.java.lang.Math.abs(i7);
                    if (i7 > i5) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    i7 = i13 + i14;
                    l7 = Double.doubleToRawLongBits((double) i7);
                    l9 = 4611686018427387904L;
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) / Double.longBitsToDouble(l9));
                    l7 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l7)));
                    i11 = (int) Double.longBitsToDouble(l7);
                    o7 = api.com.google.android.material.color.utilities.HctSolver.CRITICAL_PLANES;
                    l7 = Double.doubleToRawLongBits(((double[]) o7)[i11]);
                    o16 = api.com.google.android.material.color.utilities.HctSolver.setCoordinate(o2, Double.longBitsToDouble(l7), o0, i6);
                    l17 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.hueOf(o16));
                    l7 = l3;
                    l9 = bits1;
                    i19 = i11;
                    l11 = l17;
                    i7 = api.com.google.android.material.color.utilities.HctSolver.areInCyclicOrder(Double.longBitsToDouble(l7), Double.longBitsToDouble(l9), Double.longBitsToDouble(l11));
                    if (i7 == 0) { block = 12; continue; }
                case 11:
                    o0 = o16;
                    i14 = i19;
                    block = 13; continue;
                case 12:
                    o2 = o16;
                    l3 = l17;
                    i13 = i19;
                case 13:
                    i15 = i15 + 1;
                    block = 7; continue;
                case 14:
                    i6 = i6 + 1;
                    block = 1; continue;
                case 15:
                    o0 = api.com.google.android.material.color.utilities.HctSolver.midpoint(o2, o0);
                    return o0;
            }
        }
    }

    /** bisectToSegment(DD)[[D */
    public static Object bisectToSegment(double arg1, double arg2) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object o0 = null, o1 = null, o5 = null, o19 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l2 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l20 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new double[i0];
                    i1 = 0;
                    o1 = null;
                    l2 = -4616189618054758400L;
                    ((double[]) o0)[i1] = Double.longBitsToDouble(l2);
                    i4 = 1;
                    ((double[]) o0)[i4] = Double.longBitsToDouble(l2);
                    i5 = 2;
                    ((double[]) o0)[i5] = Double.longBitsToDouble(l2);
                    l2 = 0L;
                    o5 = o0;
                    i6 = i1;
                    i7 = i6;
                    l15 = l2;
                    l17 = l15;
                    i8 = i4;
                case 1:
                    i9 = 12;
                    if (i6 >= i9) { block = 12; continue; }
                case 2:
                    l13 = bits0;
                    o19 = api.com.google.android.material.color.utilities.HctSolver.nthVertex(Double.longBitsToDouble(l13), i6);
                    l9 = Double.doubleToRawLongBits(((double[]) o19)[i1]);
                    i9 = bridge.Runtime.cmpg(Double.longBitsToDouble(l9), Double.longBitsToDouble(l2));
                    if (i9 >= 0) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    l20 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.hueOf(o19));
                    if (i7 != 0) { block = 6; continue; }
                case 5:
                    i7 = i4;
                    o0 = o19;
                    o5 = o0;
                    l15 = l20;
                    l17 = l15;
                    block = 11; continue;
                case 6:
                    if (i8 != 0) { block = 8; continue; }
                case 7:
                    l9 = l15;
                    l11 = l20;
                    l13 = l17;
                    i9 = api.com.google.android.material.color.utilities.HctSolver.areInCyclicOrder(Double.longBitsToDouble(l9), Double.longBitsToDouble(l11), Double.longBitsToDouble(l13));
                    if (i9 == 0) { block = 11; continue; }
                case 8:
                    l9 = l15;
                    l11 = bits1;
                    l13 = l20;
                    i8 = api.com.google.android.material.color.utilities.HctSolver.areInCyclicOrder(Double.longBitsToDouble(l9), Double.longBitsToDouble(l11), Double.longBitsToDouble(l13));
                    if (i8 == 0) { block = 10; continue; }
                case 9:
                    i8 = i1;
                    o5 = o19;
                    l17 = l20;
                    block = 11; continue;
                case 10:
                    i8 = i1;
                    o0 = o19;
                    l15 = l20;
                case 11:
                    i6 = i6 + 1;
                    block = 1; continue;
                case 12:
                    o0 = new double[][] {(double[]) o0, (double[]) o5};
                    return o0;
            }
        }
    }

    /** chromaticAdaptation(D)D */
    public static double chromaticAdaptation(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int iA0 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(bits0)));
        l2 = 4601237667291888353L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2)));
        iA0 = api.com.google.android.material.color.utilities.MathUtils.signum(Double.longBitsToDouble(bits0));
        bits0 = Double.doubleToRawLongBits((double) iA0);
        l2 = 4645744490609377280L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l2));
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
        l2 = 4628329633800288993L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(bits0);
    }

    /** criticalPlaneAbove(D)I */
    public static int criticalPlaneAbove(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int iA0 = 0;
        long l0 = 0L;
        l0 = 4602678819172646912L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(l0));
        bits0 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(bits0)));
        iA0 = (int) Double.longBitsToDouble(bits0);
        return iA0;
    }

    /** criticalPlaneBelow(D)I */
    public static int criticalPlaneBelow(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int iA0 = 0;
        long l0 = 0L;
        l0 = 4602678819172646912L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(l0));
        bits0 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(bits0)));
        iA0 = (int) Double.longBitsToDouble(bits0);
        return iA0;
    }

    /** findResultByJ(DDD)I */
    public static int findResultByJ(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o4 = null, o5 = null, o6 = null, o12 = null, o19 = null;
        int i0 = 0, i1 = 0, i5 = 0, i11 = 0, i12 = 0, i19 = 0, i22 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l4 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l28 = 0L, l30 = 0L, l32 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(bits2)));
                    l4 = 4622382067542392832L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
                    o6 = api.com.google.android.material.color.utilities.ViewingConditions.DEFAULT;
                    l7 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) o6).getN());
                    l9 = 4598895795485655695L;
                    l7 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l9), Double.longBitsToDouble(l7)));
                    l9 = 4610064722561534525L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) - Double.longBitsToDouble(l7));
                    l7 = 4604750475001237340L;
                    l7 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l9), Double.longBitsToDouble(l7)));
                    l9 = 4607182418800017408L;
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l7));
                    l11 = 4611686018427387904L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) + Double.longBitsToDouble(l11));
                    l13 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l13)));
                    l15 = 4615739258092021350L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l15));
                    l15 = 4598175219545276416L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l15));
                    l15 = 4660676196825845445L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l15));
                    l15 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) o6).getNc());
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l15));
                    l15 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) o6).getNcb());
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l15));
                    l15 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(bits0)));
                    l17 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(bits0)));
                    i19 = 0;
                    o19 = null;
                    i11 = i19;
                case 1:
                    i12 = 5;
                    if (i11 >= i12) { block = 22; continue; }
                case 2:
                    l20 = 4636737291354636288L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l20));
                    l20 = 0L;
                    i22 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l20));
                    if (i22 == 0) { block = 6; continue; }
                case 3:
                    i22 = bridge.Runtime.cmpl(Double.longBitsToDouble(l2), Double.longBitsToDouble(l20));
                    if (i22 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    l22 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l0)));
                    l22 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l22));
                    block = 7; continue;
                case 6:
                    l22 = l20;
                case 7:
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l22) * Double.longBitsToDouble(l7));
                    l22 = l13;
                    l12 = 4607682818758614130L;
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l4), Double.longBitsToDouble(l12)));
                    l12 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) o6).getAw());
                    l26 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) o6).getC());
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l26));
                    l28 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) o6).getZ());
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l26) / Double.longBitsToDouble(l28));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l9)));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l0));
                    l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) o6).getNbb());
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) / Double.longBitsToDouble(l0));
                    l0 = 4599166011463297925L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l12));
                    l9 = 4627167142146473984L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l9));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l4));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l22));
                    l24 = 4622382067542392832L;
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l24));
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l26) * Double.longBitsToDouble(l17));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l26));
                    l26 = 4637300241308057600L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l26));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l15));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l4));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l9));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l17));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l15));
                    l9 = 4646800021772042240L;
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l9));
                    l9 = 4646641692097642496L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l4));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l12));
                    l26 = 4643774165772402688L;
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l26) * Double.longBitsToDouble(l0));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l26));
                    l26 = 4653885274701430784L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l26));
                    l28 = 4651048534701768704L;
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) * Double.longBitsToDouble(l4));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) - Double.longBitsToDouble(l28));
                    l30 = 4643299176749203456L;
                    l30 = Double.doubleToRawLongBits(Double.longBitsToDouble(l30) * Double.longBitsToDouble(l0));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) - Double.longBitsToDouble(l30));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) / Double.longBitsToDouble(l26));
                    l30 = 4641944578423783424L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l30));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) - Double.longBitsToDouble(l4));
                    l4 = 4663648937956081664L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l4));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) - Double.longBitsToDouble(l0));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) / Double.longBitsToDouble(l26));
                    l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.inverseChromaticAdaptation(Double.longBitsToDouble(l9)));
                    l4 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.inverseChromaticAdaptation(Double.longBitsToDouble(l28)));
                    l9 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.inverseChromaticAdaptation(Double.longBitsToDouble(l12)));
                    i12 = 3;
                    o12 = new double[i12];
                    ((double[]) o12)[i19] = Double.longBitsToDouble(l0);
                    i0 = 1;
                    ((double[]) o12)[i0] = Double.longBitsToDouble(l4);
                    i1 = 2;
                    ((double[]) o12)[i1] = Double.longBitsToDouble(l9);
                    o4 = api.com.google.android.material.color.utilities.HctSolver.LINRGB_FROM_SCALED_DISCOUNT;
                    o4 = api.com.google.android.material.color.utilities.MathUtils.matrixMultiply(o12, o4);
                    l9 = Double.doubleToRawLongBits(((double[]) o4)[i19]);
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(l9), Double.longBitsToDouble(l20));
                    if (i5 < 0) { block = 22; continue; }
                case 8:
                    l13 = Double.doubleToRawLongBits(((double[]) o4)[i0]);
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(l13), Double.longBitsToDouble(l20));
                    if (i5 < 0) { block = 22; continue; }
                case 9:
                    l26 = Double.doubleToRawLongBits(((double[]) o4)[i1]);
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(l26), Double.longBitsToDouble(l20));
                    if (i5 >= 0) { block = 11; continue; }
                case 10:
                    block = 22; continue;
                case 11:
                    o5 = api.com.google.android.material.color.utilities.HctSolver.Y_FROM_LINRGB;
                    l28 = Double.doubleToRawLongBits(((double[]) o5)[i19]);
                    l30 = Double.doubleToRawLongBits(((double[]) o5)[i0]);
                    l32 = Double.doubleToRawLongBits(((double[]) o5)[i1]);
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) * Double.longBitsToDouble(l9));
                    l30 = Double.doubleToRawLongBits(Double.longBitsToDouble(l30) * Double.longBitsToDouble(l13));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) + Double.longBitsToDouble(l30));
                    l32 = Double.doubleToRawLongBits(Double.longBitsToDouble(l32) * Double.longBitsToDouble(l26));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) + Double.longBitsToDouble(l32));
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l28), Double.longBitsToDouble(l20));
                    if (i0 > 0) { block = 13; continue; }
                case 12:
                    return i19;
                case 13:
                    i0 = 4;
                    if (i11 == i0) { block = 15; continue; }
                case 14:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) - Double.longBitsToDouble(bits2));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l0)));
                    l13 = 4566758108544739836L;
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(l9), Double.longBitsToDouble(l13));
                    if (i5 >= 0) { block = 16; continue; }
                case 15:
                    i0 = 1;
                    block = 17; continue;
                case 16:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    l9 = 4611686018427387904L;
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) * Double.longBitsToDouble(l9));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l28));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l0));
                    i0 = 1;
                    i11 = i11 + i0;
                    l13 = l22;
                    l4 = l24;
                    l9 = 4607182418800017408L;
                    block = 1; continue;
                case 17:
                    l1 = Double.doubleToRawLongBits(((double[]) o4)[i19]);
                    l5 = 4636737995042078065L;
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l1), Double.longBitsToDouble(l5));
                    if (i1 > 0) { block = 22; continue; }
                case 18:
                    l0 = Double.doubleToRawLongBits(((double[]) o4)[i0]);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l5));
                    if (i0 > 0) { block = 22; continue; }
                case 19:
                    i0 = 2;
                    l0 = Double.doubleToRawLongBits(((double[]) o4)[i0]);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l5));
                    if (i0 <= 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i0 = api.com.google.android.material.color.utilities.ColorUtils.argbFromLinrgb(o4);
                    return i0;
                case 22:
                    return i19;
            }
        }
    }

    /** hueOf([D)D */
    public static double hueOf(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        o0 = api.com.google.android.material.color.utilities.HctSolver.SCALED_DISCOUNT_FROM_LINRGB;
        arg1 = api.com.google.android.material.color.utilities.MathUtils.matrixMultiply(arg1, o0);
        i0 = 0;
        o0 = null;
        l0 = Double.doubleToRawLongBits(((double[]) arg1)[i0]);
        l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.chromaticAdaptation(Double.longBitsToDouble(l0)));
        i2 = 1;
        l2 = Double.doubleToRawLongBits(((double[]) arg1)[i2]);
        l2 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.chromaticAdaptation(Double.longBitsToDouble(l2)));
        i4 = 2;
        l4 = Double.doubleToRawLongBits(((double[]) arg1)[i4]);
        l4 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.chromaticAdaptation(Double.longBitsToDouble(l4)));
        l6 = 4622382067542392832L;
        l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l6));
        l10 = -4600427019358961664L;
        l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(l2));
        l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l10));
        l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l4));
        l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) / Double.longBitsToDouble(l6));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
        l2 = 4611686018427387904L;
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l2));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l4));
        l2 = 4621256167635550208L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l0), Double.longBitsToDouble(l8)));
        return Double.longBitsToDouble(l0);
    }

    /** intercept(DDD)D */
    public static double intercept(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(bits0));
        bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) - Double.longBitsToDouble(bits0));
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(bits2));
        return Double.longBitsToDouble(bits1);
    }

    /** inverseChromaticAdaptation(D)D */
    public static double inverseChromaticAdaptation(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(bits0)));
        l2 = 4628329633800288993L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l0));
        l4 = 4645744490609377280L;
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l0));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l4));
        l0 = 0L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2)));
        iA0 = api.com.google.android.material.color.utilities.MathUtils.signum(Double.longBitsToDouble(bits0));
        bits0 = Double.doubleToRawLongBits((double) iA0);
        l2 = 4612543846927839427L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2)));
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(bits0);
    }

    /** isBounded(D)Z */
    public static int isBounded(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(bits0));
                    if (i0 > 0) { block = 3; continue; }
                case 1:
                    l0 = 4636737291354636288L;
                    iA0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l0));
                    if (iA0 > 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    oA0 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** lerpPoint([DD[D)[D */
    public static Object lerpPoint(Object arg1, double arg2, Object arg3) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object o0 = null;
        int i0 = 0, i3 = 0, i6 = 0, iA0 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L, l6 = 0L, l7 = 0L, l9 = 0L;
        i0 = 0;
        o0 = null;
        l1 = Double.doubleToRawLongBits(((double[]) arg1)[i0]);
        l3 = Double.doubleToRawLongBits(((double[]) arg3)[i0]);
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l1));
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(bits1));
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l3));
        i3 = 1;
        l4 = Double.doubleToRawLongBits(((double[]) arg1)[i3]);
        l6 = Double.doubleToRawLongBits(((double[]) arg3)[i3]);
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(l4));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(bits1));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l6));
        i6 = 2;
        l7 = Double.doubleToRawLongBits(((double[]) arg1)[i6]);
        l9 = Double.doubleToRawLongBits(((double[]) arg3)[i6]);
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) - Double.longBitsToDouble(l7));
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(bits1));
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l9));
        iA0 = 3;
        arg1 = new double[iA0];
        ((double[]) arg1)[i0] = Double.longBitsToDouble(l1);
        ((double[]) arg1)[i3] = Double.longBitsToDouble(l4);
        ((double[]) arg1)[i6] = Double.longBitsToDouble(l7);
        return arg1;
    }

    /** midpoint([D[D)[D */
    public static Object midpoint(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i5 = 0, i8 = 0, iA0 = 0;
        long l1 = 0L, l3 = 0L, l6 = 0L, l8 = 0L, l9 = 0L, lA0 = 0L;
        i0 = 0;
        o0 = null;
        l1 = Double.doubleToRawLongBits(((double[]) arg1)[i0]);
        l3 = Double.doubleToRawLongBits(((double[]) arg2)[i0]);
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l3));
        l3 = 4611686018427387904L;
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
        i5 = 1;
        l6 = Double.doubleToRawLongBits(((double[]) arg1)[i5]);
        l8 = Double.doubleToRawLongBits(((double[]) arg2)[i5]);
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l3));
        i8 = 2;
        l9 = Double.doubleToRawLongBits(((double[]) arg1)[i8]);
        lA0 = Double.doubleToRawLongBits(((double[]) arg2)[i8]);
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(lA0));
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l3));
        iA0 = 3;
        arg1 = new double[iA0];
        ((double[]) arg1)[i0] = Double.longBitsToDouble(l1);
        ((double[]) arg1)[i5] = Double.longBitsToDouble(l6);
        ((double[]) arg1)[i8] = Double.longBitsToDouble(l9);
        return arg1;
    }

    /** nthVertex(DI)[D */
    public static Object nthVertex(double arg1, int arg2) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i9 = 0, i12 = 0;
        long l4 = 0L, l7 = 0L, l10 = 0L, l13 = 0L, l15 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2;
                    i1 = 3;
                    o2 = api.com.google.android.material.color.utilities.HctSolver.Y_FROM_LINRGB;
                    i3 = 0;
                    o3 = null;
                    l4 = Double.doubleToRawLongBits(((double[]) o2)[i3]);
                    i6 = 1;
                    l7 = Double.doubleToRawLongBits(((double[]) o2)[i6]);
                    i9 = 2;
                    l10 = Double.doubleToRawLongBits(((double[]) o2)[i9]);
                    i2 = 4;
                    i12 = i0 % 4;
                    l13 = 4636737291354636288L;
                    l15 = 0L;
                    if (i12 > i6) { block = 2; continue; }
                case 1:
                    l17 = l15;
                    block = 3; continue;
                case 2:
                    l17 = l13;
                case 3:
                    i12 = i0 % 2;
                    if (i12 != 0) { block = 5; continue; }
                case 4:
                    l13 = l15;
                case 5:
                    if (i0 >= i2) { block = 9; continue; }
                case 6:
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l17));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(l7));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(l13));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) - Double.longBitsToDouble(l10));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) / Double.longBitsToDouble(l4));
                    i0 = api.com.google.android.material.color.utilities.HctSolver.isBounded(Double.longBitsToDouble(l7));
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = new double[i1];
                    ((double[]) o0)[i3] = Double.longBitsToDouble(l7);
                    ((double[]) o0)[i6] = Double.longBitsToDouble(l17);
                    ((double[]) o0)[i9] = Double.longBitsToDouble(l13);
                    return o0;
                case 8:
                    o0 = new double[i1];
                    ((double[]) o0)[0] = Double.longBitsToDouble(-4616189618054758400L);
                    ((double[]) o0)[1] = Double.longBitsToDouble(-4616189618054758400L);
                    ((double[]) o0)[2] = Double.longBitsToDouble(-4616189618054758400L);
                    return o0;
                case 9:
                    i2 = 8;
                    if (i0 >= i2) { block = 13; continue; }
                case 10:
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l13));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(l4));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(l17));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l10));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l7));
                    i0 = api.com.google.android.material.color.utilities.HctSolver.isBounded(Double.longBitsToDouble(l4));
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = new double[i1];
                    ((double[]) o0)[i3] = Double.longBitsToDouble(l13);
                    ((double[]) o0)[i6] = Double.longBitsToDouble(l4);
                    ((double[]) o0)[i9] = Double.longBitsToDouble(l17);
                    return o0;
                case 12:
                    o0 = new double[i1];
                    ((double[]) o0)[0] = Double.longBitsToDouble(-4616189618054758400L);
                    ((double[]) o0)[1] = Double.longBitsToDouble(-4616189618054758400L);
                    ((double[]) o0)[2] = Double.longBitsToDouble(-4616189618054758400L);
                    return o0;
                case 13:
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l17));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(l4));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l13));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l7));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l10));
                    i0 = api.com.google.android.material.color.utilities.HctSolver.isBounded(Double.longBitsToDouble(l4));
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = new double[i1];
                    ((double[]) o0)[i3] = Double.longBitsToDouble(l17);
                    ((double[]) o0)[i6] = Double.longBitsToDouble(l13);
                    ((double[]) o0)[i9] = Double.longBitsToDouble(l4);
                    return o0;
                case 15:
                    o0 = new double[i1];
                    ((double[]) o0)[0] = Double.longBitsToDouble(-4616189618054758400L);
                    ((double[]) o0)[1] = Double.longBitsToDouble(-4616189618054758400L);
                    ((double[]) o0)[2] = Double.longBitsToDouble(-4616189618054758400L);
                    return o0;
            }
        }
    }

    /** sanitizeRadians(D)D */
    public static double sanitizeRadians(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long l0 = 0L;
        l0 = 4627767455434157336L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) + Double.longBitsToDouble(l0));
        l0 = 4618760256179416344L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) % Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(bits0);
    }

    /** setCoordinate([DD[DI)[D */
    public static Object setCoordinate(Object arg1, double arg2, Object arg3, int arg4) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        long l0 = 0L, l2 = 0L, l4 = 0L;
        l0 = Double.doubleToRawLongBits(((double[]) arg1)[arg4]);
        l4 = Double.doubleToRawLongBits(((double[]) arg3)[arg4]);
        l2 = bits1;
        bits1 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.HctSolver.intercept(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2), Double.longBitsToDouble(l4)));
        arg1 = api.com.google.android.material.color.utilities.HctSolver.lerpPoint(arg1, Double.longBitsToDouble(bits1), arg3);
        return arg1;
    }

    /** solveToCam(DDD)Lcom/google/android/material/color/utilities/Cam16; */
    public static Object solveToCam(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object oA0 = null;
        int iA0 = 0;
        iA0 = api.com.google.android.material.color.utilities.HctSolver.solveToInt(Double.longBitsToDouble(bits0), Double.longBitsToDouble(bits1), Double.longBitsToDouble(bits2));
        oA0 = api.com.google.android.material.color.utilities.Cam16.fromInt(iA0);
        return oA0;
    }

    /** solveToInt(DDD)I */
    public static int solveToInt(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object oA0 = null;
        int i0 = 0, i2 = 0, iA0 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4547007122018943789L;
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l0));
                    if (i2 < 0) { block = 7; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits2), Double.longBitsToDouble(l0));
                    if (i0 < 0) { block = 7; continue; }
                case 2:
                    l0 = 4636737284317761870L;
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits2), Double.longBitsToDouble(l0));
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    bits0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(Double.longBitsToDouble(bits0)));
                    l0 = 4640537203540230144L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
                    l0 = 4614256656552045848L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
                    bits2 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.yFromLstar(Double.longBitsToDouble(bits2)));
                    l2 = bits0;
                    l4 = bits1;
                    l6 = bits2;
                    iA2 = api.com.google.android.material.color.utilities.HctSolver.findResultByJ(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    return iA2;
                case 6:
                    oA0 = api.com.google.android.material.color.utilities.HctSolver.bisectToLimit(Double.longBitsToDouble(bits2), Double.longBitsToDouble(bits0));
                    iA0 = api.com.google.android.material.color.utilities.ColorUtils.argbFromLinrgb(oA0);
                    return iA0;
                case 7:
                    iA0 = api.com.google.android.material.color.utilities.ColorUtils.argbFromLstar(Double.longBitsToDouble(bits2));
                    return iA0;
            }
        }
    }

    /** trueDelinearized(D)D */
    public static double trueDelinearized(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4636737291354636288L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
                    l0 = 4569365555819558681L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l0));
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    l0 = 4623462931452961751L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
                    block = 3; continue;
                case 2:
                    l0 = 4601177619296856747L;
                    bits0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l0)));
                    l0 = 4607430116779522785L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
                    l0 = 4588087156379966505L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(l0));
                case 3:
                    l0 = 4643176031446892544L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
                    return Double.longBitsToDouble(bits0);
            }
        }
    }
}
