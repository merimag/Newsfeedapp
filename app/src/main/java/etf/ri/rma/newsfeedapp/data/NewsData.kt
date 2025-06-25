package etf.ri.rma.newsfeedapp.data
import etf.ri.rma.newsfeedapp.model.NewsItem

object NewsData {
    fun getAllNews(): List<NewsItem> {
        return listOf(
            NewsItem(
                uuid = "1",
                title = "Zbog straha od recesije, cijena nafte pala na najniži nivo od 2021!",
                snippet = "Cijene nafte nastavile su padati u ponedjeljak, pavši više od 2 posto",
                imageUrl = "https://cdn.klix.ba/2025/04/07/m_250407026.jpg",
                category = "Politics",
                isFeatured = true,
                source = "Klix",
                publishedDate = "07-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "2",
                title = "Navijači Sarajeva dobili veliku vijest nakon sigurnosnih provjera na Koševu.",
                snippet = "Navijači Sarajeva, ali i nogometaši, dočekali su sjajnu vijest jer se nakon nekoliko utakmica u upotrebu " +
                        "vraća sjeverna tribina Olimpijskog stadiona Asim Ferhatović Hase.",
                imageUrl = "https://cdn.klix.ba/2025/04/07/m_250407073.jpg",
                category = "Sports",
                isFeatured = true,
                source = "Izvor1",
                publishedDate = "07-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "3",
                title = "Mirvić u FK Sarajevo želi vratiti bivšeg reprezentativca Bosne i Hercegovine",
                snippet = "Nekadašnji bosanskohercegovački nogometni reprezentativac Gojko Cimirot bi mogao ponovno zaigrati za Sarajevo.",
                imageUrl = "https://cdn.klix.ba/2025/04/08/m_250408013.jpg",
                category = "Sports",
                isFeatured = false,
                source = "Izvor2",
                publishedDate = "08-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "4",
                title = "Vučić kaže da mu je najteža tema s Macronom bila BiH: Ne mogu prihvatiti da je jedino rješenje hapšenje Dodika",
                snippet = "Nakon današnjeg sastanka u Parizu s predsjednikom Francuske Emmanuelom Macronom," +
                        " predsjednik Srbije Aleksandar Vučić je iznio detalje i rekao da je tema bio i Milorad Dodik.",
                imageUrl = "https://cdn.klix.ba/2025/04/09/m_250409015.jpg",
                category = "Politics",
                isFeatured = false,
                source = "Izvor3",
                publishedDate = "09-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "5",
                title = "Američka senatorka tražila sankcije za Dragana Čovića na saslušanju Trumpove ambasadorice u Hrvatskoj",
                snippet = "U Kongresu SAD-a, odnosno pred Komitetom za vanjsku politiku američkog Senata, održano je" +
                        " saslušanje osoba koje je Donald Trump nominovao za ambasadorska mjesta u Vatikanu, Čileu i Hrvatskoj, a tema je bila i situacija u Bosni i Hercegovini.",
                imageUrl = "https://cdn.klix.ba/2025/04/09/m_250409009.jpg",
                category = "Politics",
                isFeatured = false,
                source = "Izvor4",
                publishedDate = "09-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "6",
                title = "Microsoft otpustio dvije inženjerke koje su se pobunile zbog saradnje s Izraelom",
                snippet = "Američki tehnološki div Microsoft otpustio je dvije softverske inženjerke koje su protestvovale protiv opskrbe " +
                        "izraelske vojske tehnologijom umjetne inteligencije.",
                imageUrl = "https://cdn.klix.ba/2025/04/10/m_250410041.jpg",
                category = "Politics",
                isFeatured = true,
                source = "Izvor5",
                publishedDate = "10-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "7",
                title = "Guliashvili ide na magnet, Gojković pod nož: Sarajevo u problemima pred Zrinjski",
                snippet = "Veliki broj fudbalera FK Sarajevo se ove proljetne polusezone muči s povredama, a stanje se iz sedmice u sedmicu pogoršava.",
                imageUrl = "https://cdn.klix.ba/2025/04/10/m_250410047.jpg",
                category = "Sports",
                isFeatured = false,
                source = "SportSport",
                publishedDate = "10-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "8",
                title = "Irfan Peljto ostavio Engleze u nevjerici: \"Ovo odavno nisam vidio! Gledajte i učite\"",
                snippet = "Irfan Peljto je s pomoćnicima Senadom Ibrišimbegovićem i Davorom Beljom odradio vrhunski posao na meču četvrtfinala" +
                        " Lige prvaka između Arsenala i Real Madrida (3:0).",
                imageUrl = "https://cdn.klix.ba/2025/04/11/m_250411019.jpg",
                category = "Sports",
                isFeatured = true,
                source = "Izvor6",
                publishedDate = "11-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "9",
                title = "Kina otvorila prvi mega centar za obuku humanoidnih robota",
                snippet = "Prvo postrojenje za obuku heterogenih humanoidnih robota u Kini je zvanično otvoreno i postat će potpuno operativno u julu. ",
                imageUrl = "https://cdn.klix.ba/2025/04/11/m_250411035.jpg",
                category = "Tech",
                isFeatured = false,
                source = "Izvor7",
                publishedDate = "11-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "10",
                title = "Microsoft priprema novi dizajn izbornika Start i uklanja \"bolnu tačku\"",
                snippet = "Microsoft radi na novom dizajnu izbornika Start svog operativnog sistema Windows 11, koji je veći i prilagodljiviji od postojećeg.",
                imageUrl = "https://cdn.klix.ba/2025/04/12/m_250412039.jpg",
                category = "Tech",
                isFeatured = false,
                source = "Izvor8",
                publishedDate = "12-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "11",
                title = "Instagram konačno radi na aplikaciji za iPad",
                snippet = "Kompanija Meta razvija verziju aplikacije Instagram za Appleov tablet iPad.",
                imageUrl = "https://cdn.klix.ba/2025/04/12/m_250412040.jpg",
                category = "Tech",
                isFeatured = false,
                source = "Izvor9",
                publishedDate = "12-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "12",
                title = "Naučnici oživjeli izumrlu vrstu vuka koja je postala poznata zahvaljujući \"Game of Thronesu\"",
                snippet = "Američka kompanija Colossal Biosciences, specijalizovana za genetski inžinjering, objavila je da su njeni " +
                        "naučnici uspjeli da uzgoje tri šteneta vuka iz vrste koja je izumrla prije više od 10.000 godina, a postala je popularna u seriji \"Game of Thrones\".",
                imageUrl = "https://cdn.klix.ba/2025/04/13/m_250413009.jpg",
                category = "Science",
                isFeatured = true,
                source = "Izvor10",
                publishedDate = "13-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "13",
                title = "Meta uvodi \"tinejdžerske profile\" za Facebook i Messenger",
                snippet = "Kompanija Meta uvodi \"tinejdžerske profile\" na svoju društvenu mrežu Facebook i aplikaciju Messenger.\n",
                imageUrl = "https://cdn.klix.ba/2025/04/13/m_250413028.jpg",
                category = "Tech",
                isFeatured = false,
                source = "Izvor11",
                publishedDate = "13-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "14",
                title = "Tajni ruski vojni satelit ispustio misteriozni objekt u orbitu",
                snippet = "Tri tajna ruska vojna satelita, koji su lansirani ranije ove godine, nalaze se u orbiti te su privukli pažnju analitičara i svemirskih tragača.",
                imageUrl = "https://cdn.klix.ba/2025/04/14/m_250414002.jpg",
                category = "Tech",
                isFeatured = false,
                source = "Izvor12",
                publishedDate = "14-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "15",
                title = "Apple priprema velike promjene dizajna iPhonea za 2027. godinu",
                snippet = "Prvi Appleov iPhone se pojavio u junu 2007. godine, što znači da će 2027. godine proslaviti svoj 20. rođendan, a Bloombergov novinar Mark" +
                        " Gurman tvrdi da kompanija iz Cupertina priprema veliki redizajn za svoj najvažniji uređaj.",
                imageUrl = "https://cdn.klix.ba/2025/04/14/m_250414005.jpg",
                category = "Tech",
                isFeatured = false,
                source = "Izvor13",
                publishedDate = "14-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "16",
                title = "Majla Čusto, porijeklom iz BiH, imenovana potpredsjednicom Muskovog SpaceX-a",
                snippet = "Majla Čusto, porijeklom iz Bosne i Hercegovine, imenovana je potpredsjednicom kompanije SpaceX – jedne od najinovativnijih" +
                        " svemirskih kompanija na svijetu.",
                imageUrl = "https://cdn.klix.ba/2025/04/15/m_250415039.jpg",
                category = "Tech",
                isFeatured = true,
                source = "Izvor14",
                publishedDate = "15-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "17",
                title = "Testirali smo novu Mercedes-Benz E-Klasu: Auto prema kojem se kroje ostali",
                snippet = "Kada se pojavi novo izdanje automobila koji više od 75 godina postavlja standarde u klasi i praktično je definiše onda je očekivano" +
                        " da privlači i veliku pažnju.",
                imageUrl = "https://cdn.klix.ba/2025/04/15/m_250415053.jpg",
                category = "Business",
                isFeatured = true,
                source = "Izvor15",
                publishedDate = "15-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "18",
                title = "Carine izazvale pobunu među republikancima, 13 zastupnika spremno da \"izda\" Donalda Trumpa",
                snippet = "Najmanje 13 zastupnika Republikanske stranke u donjem domu Kongresa SAD-a spremno je glasati za zakon kojim bi se" +
                        " značajno ograničila moć američkog predsjednika u kontekstu uvođenja carina, piše Axios.\n",
                imageUrl = "https://cdn.klix.ba/2025/04/16/m_250416049.jpg",
                category = "Politics",
                isFeatured = true,
                source = "Izvor16",
                publishedDate = "16-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "19",
                title = "Bizarnost policije na protestima u Beogradu: Priveli muškarca u auto, on im izašao na druga vrata i odšetao",
                snippet = "U Beogradu je sinoć održan protest stanara iz Bloka 4 na Novom Beogradu zbog gradnje poslovno-stambenog " +
                        "objekta, a postupanje policije je izazvalo podsmijeh na društvenim mrežama s obzirom na to da im je privedeni muškarac doslovno išetao iz vozila.",
                imageUrl = "https://cdn.klix.ba/2025/04/16/m_250416040.jpg",
                category = "Politics",
                isFeatured = true,
                source = "Izvor17",
                publishedDate = "16-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "20",
                title = "Srbija: Studenti u blokadi uz video objasnili svoj peti zahtjev",
                snippet = "Srbijanski studenti u blokadi objavili su na svojim društvenim mrežama novi video u kojem ističu da će krivci za smrt ljudi zbog pada nadstrešnice na" +
                        " Željezničkoj stanici u Novom Sadu morati odgovarati za svoj nemar.",
                imageUrl = "https://cdn.klix.ba/2025/04/17/m_250417006.jpg",
                category = "Politics",
                isFeatured = false,
                source = "Izvor18",
                publishedDate = "17-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "21",
                title = "Foreign Affairs analizira: Može li Dodik izazvati novi rat u srcu Evrope?",
                snippet = "U velikoj analizi za Foreign Affairs Ismet Fatih Čančar upozorava da secesionistička politika Milorada Dodika može izazvati raspad " +
                        "Bosne i Hercegovine, novi rat i ozbiljno ugroziti evropsku sigurnost.",
                imageUrl = "https://cdn.klix.ba/2025/04/17/m_250417001.jpg",
                category = "Politics",
                isFeatured = true,
                source = "Izvor19",
                publishedDate = "17-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "22",
                title = "U prodaju puštene trenerke Dinama u bojama Hajduka: Navijači ogorčeni, oglasio se i klub",
                snippet = "Kompanija Castore, dobavljač sportske opreme Dinama, je razljutio navijače zagrebačkog kluba kreacijom trenerki koje su u" +
                        " bojama najvećeg Dinamovog rivala Hajduka.",
                imageUrl = "https://cdn.klix.ba/2025/04/18/m_250418049.jpg",
                category = "Sports",
                isFeatured = false,
                source = "Izvor20",
                publishedDate = "18-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "23",
                title = "Inter u drami srušio Bayern u Minhenu i napravio veliki korak ka polufinalu Lige prvaka",
                snippet = "U prvoj utakmici četvrtfinala Lige prvaka odigranoj na Allianz Areni, Inter je kao gost pobijedio Bayern rezultatom 2:1" +
                        " nakon nevjerovatne završnice meča.",
                imageUrl = "https://cdn.klix.ba/2025/04/18/m_250418051.jpg",
                category = "Sports",
                isFeatured = false,
                source = "Izvor21",
                publishedDate = "18-04-2025",
                imageTags = emptyList()
            ),
            NewsItem(
                uuid = "24",
                title = "Sarajevo u drugom poluvremenu slomilo otpor GOŠK-a i trijumfovalo u Gabeli",
                snippet = "Nogometaši Sarajeva ostvarili su pobjedu u 24. kolu WWin lige Bosne i Hercegovine, pošto su na stadionu Perica Pero Pavlović u Gabeli " +
                        "savladali domaći GOŠK sa 2:0.\n",
                imageUrl = "https://cdn.klix.ba/2025/04/19/m_250419028.jpg",
                category = "Sports",
                isFeatured = false,
                source = "Izvor22",
                publishedDate = "19-04-2025",
                imageTags = emptyList()
            )
        )
    }
}