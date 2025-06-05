package etf.ri.rma.newsfeedapp.data
import etf.ri.rma.newsfeedapp.model.NewsItem

object NewsData {
    fun getAllNews(): List<NewsItem> {
        return listOf(
            NewsItem(
                "1",
                "Zbog straha od recesije, cijena nafte pala na najniži nivo od 2021!",
                "Cijene nafte nastavile su padati u ponedjeljak, pavši više od 2 posto",
                "https://cdn.klix.ba/2025/04/07/m_250407026.jpg",
                "Politics",
                true,
                "Klix",
                "07-04-2025"
            ),
            NewsItem(
                "2",
                "Navijači Sarajeva dobili veliku vijest nakon sigurnosnih provjera na Koševu.",
                "Navijači Sarajeva, ali i nogometaši, dočekali su sjajnu vijest jer se nakon nekoliko utakmica u upotrebu " +
                        "vraća sjeverna tribina Olimpijskog stadiona Asim Ferhatović Hase.",
                "https://cdn.klix.ba/2025/04/07/m_250407073.jpg",
                "Sports",
                true,
                "Izvor1",
                "07-04-2025"
            ),
            NewsItem(
                "3",
                "Mirvić u FK Sarajevo želi vratiti bivšeg reprezentativca Bosne i Hercegovine",
                "Nekadašnji bosanskohercegovački nogometni reprezentativac Gojko Cimirot bi mogao ponovno zaigrati za Sarajevo.",
                "https://cdn.klix.ba/2025/04/08/m_250408013.jpg",
                "Sports",
                false,
                "Izvor2",
                "08-04-2025"
            ),
            NewsItem(
                "4",
                "Vučić kaže da mu je najteža tema s Macronom bila BiH: Ne mogu prihvatiti da je jedino rješenje hapšenje Dodika",
                "Nakon današnjeg sastanka u Parizu s predsjednikom Francuske Emmanuelom Macronom," +
                        " predsjednik Srbije Aleksandar Vučić je iznio detalje i rekao da je tema bio i Milorad Dodik.",
                "https://cdn.klix.ba/2025/04/09/m_250409015.jpg",
                "Politics",
                false,
                "Izvor3",
                "09-04-2025"
            ),
            NewsItem(
                "5",
                "Američka senatorka tražila sankcije za Dragana Čovića na saslušanju Trumpove ambasadorice u Hrvatskoj",
                "U Kongresu SAD-a, odnosno pred Komitetom za vanjsku politiku američkog Senata, održano je" +
                        " saslušanje osoba koje je Donald Trump nominovao za ambasadorska mjesta u Vatikanu, Čileu i Hrvatskoj, a tema je bila i situacija u Bosni i Hercegovini.",
                "https://cdn.klix.ba/2025/04/09/m_250409009.jpg",
                "Politics",
                false,
                "Izvor4",
                "09-04-2025"
            ),
            NewsItem(
                "6",
                "Microsoft otpustio dvije inženjerke koje su se pobunile zbog saradnje s Izraelom",
                "Američki tehnološki div Microsoft otpustio je dvije softverske inženjerke koje su protestvovale protiv opskrbe " +
                        "izraelske vojske tehnologijom umjetne inteligencije.",
                "https://cdn.klix.ba/2025/04/10/m_250410041.jpg",
                "Politics",
                true,
                "Izvor5",
                "10-04-2025"
            ),
            NewsItem(
                "7",
                "Guliashvili ide na magnet, Gojković pod nož: Sarajevo u problemima pred Zrinjski",
                "Veliki broj fudbalera FK Sarajevo se ove proljetne polusezone muči s povredama, a stanje se iz sedmice u sedmicu pogoršava.",
                "https://cdn.klix.ba/2025/04/10/m_250410047.jpg",
                "Sports",
                false,
                "SportSport",
                "10-04-2025"
            ),
            NewsItem(
                "8",
                "Irfan Peljto ostavio Engleze u nevjerici: \"Ovo odavno nisam vidio! Gledajte i učite\"",
                "Irfan Peljto je s pomoćnicima Senadom Ibrišimbegovićem i Davorom Beljom odradio vrhunski posao na meču četvrtfinala" +
                        " Lige prvaka između Arsenala i Real Madrida (3:0).",
                "https://cdn.klix.ba/2025/04/11/m_250411019.jpg",
                "Sports",
                true,
                "Izvor6",
                "11-04-2025"
            ),
            NewsItem(
                "9",
                "Kina otvorila prvi mega centar za obuku humanoidnih robota",
                "Prvo postrojenje za obuku heterogenih humanoidnih robota u Kini je zvanično otvoreno i postat će potpuno operativno u julu. ",
                "https://cdn.klix.ba/2025/04/11/m_250411035.jpg",
                "Tech",
                false,
                "Izvor7",
                "11-04-2025"
            ),
            NewsItem(
                "10",
                "Microsoft priprema novi dizajn izbornika Start i uklanja \"bolnu tačku\"",
                "Microsoft radi na novom dizajnu izbornika Start svog operativnog sistema Windows 11, koji je veći i prilagodljiviji od postojećeg.",
                "https://cdn.klix.ba/2025/04/12/m_250412039.jpg",
                "Tech",
                false,
                "Izvor8",
                "12-04-2025"
            ),
            NewsItem(
                "11",
                "Instagram konačno radi na aplikaciji za iPad",
                "Kompanija Meta razvija verziju aplikacije Instagram za Appleov tablet iPad.",
                "https://cdn.klix.ba/2025/04/12/m_250412040.jpg",
                "Tech",
                false,
                "Izvor9",
                "12-04-2025"
            ),
            NewsItem(
                "12",
                "Naučnici oživjeli izumrlu vrstu vuka koja je postala poznata zahvaljujući \"Game of Thronesu\"",
                "Američka kompanija Colossal Biosciences, specijalizovana za genetski inžinjering, objavila je da su njeni " +
                        "naučnici uspjeli da uzgoje tri šteneta vuka iz vrste koja je izumrla prije više od 10.000 godina, a postala je popularna u seriji \"Game of Thrones\".",
                "https://cdn.klix.ba/2025/04/13/m_250413009.jpg",
                "Science",
                true,
                "Izvor10",
                "13-04-2025"
            ),
            NewsItem(
                "13",
                "Meta uvodi \"tinejdžerske profile\" za Facebook i Messenger",
                "Kompanija Meta uvodi \"tinejdžerske profile\" na svoju društvenu mrežu Facebook i aplikaciju Messenger.\n",
                "https://cdn.klix.ba/2025/04/13/m_250413028.jpg",
                "Tech",
                false,
                "Izvor11",
                "13-04-2025"
            ),
            NewsItem(
                "14",
                "Tajni ruski vojni satelit ispustio misteriozni objekt u orbitu",
                "Tri tajna ruska vojna satelita, koji su lansirani ranije ove godine, nalaze se u orbiti te su privukli pažnju analitičara i svemirskih tragača.",
                "https://cdn.klix.ba/2025/04/14/m_250414002.jpg",
                "Tech",
                false,
                "Izvor12",
                "14-04-2025"
            ),
            NewsItem(
                "15",
                "Apple priprema velike promjene dizajna iPhonea za 2027. godinu",
                "Prvi Appleov iPhone se pojavio u junu 2007. godine, što znači da će 2027. godine proslaviti svoj 20. rođendan, a Bloombergov novinar Mark" +
                        " Gurman tvrdi da kompanija iz Cupertina priprema veliki redizajn za svoj najvažniji uređaj.",
                "https://cdn.klix.ba/2025/04/14/m_250414005.jpg",
                "Tech",
                false,
                "Izvor13",
                "14-04-2025"
            ),
            NewsItem(
                "16",
                "Majla Čusto, porijeklom iz BiH, imenovana potpredsjednicom Muskovog SpaceX-a",
                "Majla Čusto, porijeklom iz Bosne i Hercegovine, imenovana je potpredsjednicom kompanije SpaceX – jedne od najinovativnijih" +
                        " svemirskih kompanija na svijetu.",
                "https://cdn.klix.ba/2025/04/15/m_250415039.jpg",
                "Tech",
                true,
                "Izvor14",
                "15-04-2025"
            ),
            NewsItem(
                "17",
                "Testirali smo novu Mercedes-Benz E-Klasu: Auto prema kojem se kroje ostali",
                "Kada se pojavi novo izdanje automobila koji više od 75 godina postavlja standarde u klasi i praktično je definiše onda je očekivano" +
                        " da privlači i veliku pažnju.",
                "https://cdn.klix.ba/2025/04/15/m_250415053.jpg",
                "Business",
                true,
                "Izvor15",
                "15-04-2025"
            ),
            NewsItem(
                "18",
                "Carine izazvale pobunu među republikancima, 13 zastupnika spremno da \"izda\" Donalda Trumpa",
                "Najmanje 13 zastupnika Republikanske stranke u donjem domu Kongresa SAD-a spremno je glasati za zakon kojim bi se" +
                        " značajno ograničila moć američkog predsjednika u kontekstu uvođenja carina, piše Axios.\n",
                "https://cdn.klix.ba/2025/04/16/m_250416049.jpg",
                "Politics",
                true,
                "Izvor16",
                "16-04-2025"
            ),
            NewsItem(
                "19",
                "Bizarnost policije na protestima u Beogradu: Priveli muškarca u auto, on im izašao na druga vrata i odšetao",
                "U Beogradu je sinoć održan protest stanara iz Bloka 4 na Novom Beogradu zbog gradnje poslovno-stambenog " +
                        "objekta, a postupanje policije je izazvalo podsmijeh na društvenim mrežama s obzirom na to da im je privedeni muškarac doslovno išetao iz vozila.",
                "https://cdn.klix.ba/2025/04/16/m_250416040.jpg",
                "Politics",
                true,
                "Izvor17",
                "16-04-2025"
            ),
            NewsItem(
                "20",
                "Srbija: Studenti u blokadi uz video objasnili svoj peti zahtjev",
                "Srbijanski studenti u blokadi objavili su na svojim društvenim mrežama novi video u kojem ističu da će krivci za smrt ljudi zbog pada nadstrešnice na" +
                        " Željezničkoj stanici u Novom Sadu morati odgovarati za svoj nemar.",
                "https://cdn.klix.ba/2025/04/17/m_250417006.jpg",
                "Politics",
                false,
                "Izvor18",
                "17-04-2025"
            ),
            NewsItem(
                "21",
                "Foreign Affairs analizira: Može li Dodik izazvati novi rat u srcu Evrope?",
                "U velikoj analizi za Foreign Affairs Ismet Fatih Čančar upozorava da secesionistička politika Milorada Dodika može izazvati raspad " +
                        "Bosne i Hercegovine, novi rat i ozbiljno ugroziti evropsku sigurnost.",
                "https://cdn.klix.ba/2025/04/17/m_250417001.jpg",
                "Politics",
                true,
                "Izvor19",
                "17-04-2025"
            ),
            NewsItem(
                "22",
                "U prodaju puštene trenerke Dinama u bojama Hajduka: Navijači ogorčeni, oglasio se i klub",
                "Kompanija Castore, dobavljač sportske opreme Dinama, je razljutio navijače zagrebačkog kluba kreacijom trenerki koje su u" +
                        " bojama najvećeg Dinamovog rivala Hajduka.",
                "https://cdn.klix.ba/2025/04/18/m_250418049.jpg",
                "Sports",
                false,
                "Izvor20",
                "18-04-2025"
            ),
            NewsItem(
                "23",
                "Inter u drami srušio Bayern u Minhenu i napravio veliki korak ka polufinalu Lige prvaka",
                "U prvoj utakmici četvrtfinala Lige prvaka odigranoj na Allianz Areni, Inter je kao gost pobijedio Bayern rezultatom 2:1" +
                        " nakon nevjerovatne završnice meča.",
                "https://cdn.klix.ba/2025/04/18/m_250418051.jpg",
                "Sports",
                false,
                "Izvor21",
                "18-04-2025"
            ),
            NewsItem(
                "24",
                "Sarajevo u drugom poluvremenu slomilo otpor GOŠK-a i trijumfovalo u Gabeli",
                "Nogometaši Sarajeva ostvarili su pobjedu u 24. kolu WWin lige Bosne i Hercegovine, pošto su na stadionu Perica Pero Pavlović u Gabeli " +
                        "savladali domaći GOŠK sa 2:0.\n",
                "https://cdn.klix.ba/2025/04/19/m_250419028.jpg",
                "Sports",
                false,
                "Izvor22",
                "19-04-2025"
            )
        )
    }
}