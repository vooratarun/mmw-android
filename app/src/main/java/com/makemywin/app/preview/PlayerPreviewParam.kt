@file:Suppress("unused")

package com.makemywin.app.preview

import android.util.ArrayMap
import com.makemywin.app.models.*
import com.makemywin.app.models.Role.ar
import com.makemywin.app.models.Role.bat
import com.makemywin.app.models.Role.bowl
import com.makemywin.app.models.Role.wk
import com.makemywin.app.ui.create_team.model.SelectedPlayersState

val sampleCashbackItems = listOf(
    CashbackItem(
        amount = CashInfo(100),
        cashback = CashInfo(4),
        cashbackId = "a",
        finalAmount = CashInfo(104),
        group = 1,
        groupId = "a"
    ),
    CashbackItem(
        amount = CashInfo(500),
        cashback = CashInfo(19),
        cashbackId = "b",
        finalAmount = CashInfo(519),
        group = 1,
        groupId = "b"
    ),
    CashbackItem(
        amount = CashInfo(1000),
        cashback = CashInfo(49),
        cashbackId = "c",
        finalAmount = CashInfo(1049),
        group = 1,
        groupId = "c"
    ),
    CashbackItem(
        amount = CashInfo(2000),
        cashback = CashInfo(99),
        cashbackId = "d",
        finalAmount = CashInfo(2099),
        group = 1,
        groupId = "d"
    )
)

val sampleBanners = listOf(
    Pair("file:///android_asset/banner_1.webp",50),
    Pair("file:///android_asset/banner_2.webp",50),
)

val sampleTournamentInfo = TournamentInfo(
    name = "Indian Premier League 2022",
    shortName = "IPL 2022",
    "213"
)

val sampleTopPlayerInfos = listOf(
    TopPlayerInfo(
        id = "sdfbsdfb",
        selectedPercentage = 92.1f,
        imageUrl = "file:///android_asset/ic_user",
        name = "Player1"
    ),
    TopPlayerInfo(
        id = "sdfbsdfb2",
        selectedPercentage = 88.1f,
        imageUrl = "file:///android_asset/ic_user",
        name = "Tushar Garg"
    ),
    TopPlayerInfo(
        id = "sdfbsdfb3",
        selectedPercentage = 82.1f,
        imageUrl = "file:///android_asset/ic_user",
        name = "Tushar Garg"
    ),
    TopPlayerInfo(
        id = "sdfbsdb3",
        selectedPercentage = 94.1f,
        imageUrl = "file:///android_asset/ic_user",
        name = "TusGarg"
    ),
    TopPlayerInfo(
        id = "sdfsdfb4",
        selectedPercentage = 89.1f,
        imageUrl = "file:///android_asset/ic_user",
        name = "Tu"
    ),
    TopPlayerInfo(
        id = "sdfsdfbadsfasdf4",
        selectedPercentage = 72.1f,
        imageUrl = "file:///android_asset/ic_user",
        name = "Tu"
    ),
)

val sampleTeamInfo = listOf(
    TeamInfo(
        id = "123",
        imageUrl = "file:///android_asset/ipl_kkr.webp",
        name = "Kolkata Knight Riders",
        shortName = "KKR",
        topSquad = sampleTopPlayerInfos.take(3),
        teamSquad = listOf()
    ),
    TeamInfo(
        id = "456",
        imageUrl = "file:///android_asset/ipl_hs.webp",
        name = "Royal Challengers Bangalore",
        shortName = "HS",
        topSquad = sampleTopPlayerInfos.takeLast(3),
        teamSquad = listOf()
    )
)

val sampleUserPointsList = listOf(
    UserPoints(
        points = 23f,
        team1 = TeamShortInfo(
            name = "Pakistan",
            shortName = "PAK",
            id = "pak123"
        ),
        team2 = TeamShortInfo(
            name = "India",
            shortName = "IND",
            id = "Ind123"
        ), matchId = "indpak123",
        teamId = "asdf123",
        teamName = "T2"
    ),
    UserPoints(
        points = 223f,
        team1 = TeamShortInfo(
            name = "Pakistan",
            shortName = "PAK",
            id = "pak123"
        ),
        team2 = TeamShortInfo(
            name = "India",
            shortName = "IND",
            id = "Ind123"
        ), matchId = "indpak123",
        teamId = "asdf123",
        teamName = "T4"
    ),
    UserPoints(
        points = 233f,
        team1 = TeamShortInfo(
            name = "Pakistan",
            shortName = "PAK",
            id = "pak123"
        ),
        team2 = TeamShortInfo(
            name = "India",
            shortName = "IND",
            id = "Ind123"
        ), matchId = "indpak123",
        teamId = "asdf123",
        teamName = "T5"
    ),
    UserPoints(
        points = 3f,
        team1 = TeamShortInfo(
            name = "Pakistan",
            shortName = "PAK",
            id = "pak123"
        ),
        team2 = TeamShortInfo(
            name = "India",
            shortName = "IND",
            id = "Ind123"
        ), matchId = "indpak123",
        teamId = "asdf123",
        teamName = "T3"
    ),
)

val sampleMatchInfo = listOf(
    MatchInfo(
        format = "Indian Premiere League 2022 - 1",
        matchId = "a",
        startTime = "2022-04-29 14:00:00.0",
        tossTime = "2022-04-29 13:35:00.0",
        autoTeamsBeforeToss = false,
        playing11Announced = false,
        venue = "",
        sportsId = 1,
        teamCreateRules = true,
        team1 = sampleTeamInfo[0],
        team2 = sampleTeamInfo[1],
        tournamentInfo = sampleTournamentInfo,
    ),
    MatchInfo(
        format = "Indian Premiere League 2022 - 2",
        matchId = "b",
        startTime = "2022-04-27 14:00:00.0",
        tossTime = "2022-04-27 13:35:00.0",
        autoTeamsBeforeToss = false,
        playing11Announced = false,
        venue = "",
        sportsId = 1,
        teamCreateRules = true,
        team1 = sampleTeamInfo[0],
        team2 = sampleTeamInfo[1],
        tournamentInfo = sampleTournamentInfo,
    ),
    MatchInfo(
        format = "Indian Premiere League 2022 - 3",
        matchId = "c",
        startTime = "2022-04-27 14:00:00.0",
        tossTime = "2022-04-27 13:35:00.0",
        autoTeamsBeforeToss = false,
        playing11Announced = false,
        sportsId = 1,
        teamCreateRules = true,
        venue = "",
        team1 = sampleTeamInfo[0],
        team2 = sampleTeamInfo[1],
        tournamentInfo = sampleTournamentInfo,
    ),
    MatchInfo(
        format = "Indian Premiere League 2022",
        matchId = "d",
        startTime = "2022-04-27 14:00:00.0",
        tossTime = "2022-04-27 13:35:00.0",
        autoTeamsBeforeToss = false,
        playing11Announced = false,
        venue = "",
        sportsId = 1,
        teamCreateRules = true,
        team1 = sampleTeamInfo[0],
        team2 = sampleTeamInfo[1],
        tournamentInfo = sampleTournamentInfo,
    ),
    MatchInfo(
        format = "Indian Premiere League 2022",
        matchId = "e",
        startTime = "2022-04-27 14:00:00.0",
        tossTime = "2022-04-27 13:35:00.0",
        autoTeamsBeforeToss = false,
        playing11Announced = false,
        venue = "",
        sportsId = 1,
        teamCreateRules = true,
        team1 = sampleTeamInfo[0],
        team2 = sampleTeamInfo[1],
        tournamentInfo = sampleTournamentInfo,
    ),
    MatchInfo(
        format = "Indian Premiere League 2022",
        matchId = "f",
        startTime = "2022-04-27 14:00:00.0",
        tossTime = "2022-04-27 13:35:00.0",
        autoTeamsBeforeToss = false,
        playing11Announced = false,
        venue = "",
        teamCreateRules = true,
        sportsId = 1,
        team1 = sampleTeamInfo[0],
        team2 = sampleTeamInfo[1],
        tournamentInfo = sampleTournamentInfo,
    )

)

val sampleCreateMultipleTeam = listOf(
    CreateMultipleTeamResponse(
        matchInfo = sampleMatchInfo.first(),
        team =  SelectedTeamInfo(),
        temporary = false,
        teamId = "",
        sportsId = 1
    )
)

val myContestItems = listOf(
    MyContest(
        winnersPercentage = 80,
        contestTeams = listOf(ContestTeam("T2", "b6878a57-b435-4165-a1fd-51c719ede66b", winnings = CashInfo(5000, "INR", 100))),
        matchId = "2a415f7esfd-8d56-482f-92d5-3e93517746de",
        entryFee = CashInfo(400, "INR", 100),
        type = "public",
        contestId = "1dd1db66-adf563a-4647-b5d0-5882c2430e21",
        firstPrize = CashInfo(500, "INR", 100),
        tournamentId = "6fced9d5-d823-482f-ad21-629eb8a30230",
        filledSpots = 0,
        maxSpots = 5,
        maxEntriesAllowed = 1,
        minSpots = 5,
        distributionGroupId = "100",
        numberOfWinners = "4",
        category = "5ML",
        totalPrize = CashInfo(2000, "INR", 100),
        isConfirmed = null,
        rankDistribution = listOf()
    ),
    MyContest(
        winnersPercentage = 80,
        contestTeams = listOf(ContestTeam("T2", "b6878aas57-b435-4165-a1fd-51c719ede66b", winnings = CashInfo(5000, "INR", 100))),
        matchId = "2a415f7e-8d5jdth6-48sdfg2f-92d5-3e93517746def",
        entryFee = CashInfo(400, "INR", 100),
        type = "public",
        contestId = "1dd1db66-563a-4647-b5gfdhd0-5882c2430e21",
        firstPrize = CashInfo(500, "INR", 100),
        tournamentId = "6fced9d5-d823-482f-ad21-629eb8a30230",
        filledSpots = 0,
        maxSpots = 5,
        maxEntriesAllowed = 1,
        minSpots = 5,
        distributionGroupId = "100",
        numberOfWinners = "4",
        category = "5ML",
        isConfirmed = false,
        totalPrize = CashInfo(2000, "INR", 100),
        rankDistribution = listOf(),
    )
)
val myContestItem =
    MyContest(
        winnersPercentage = 80,
        contestTeams = listOf(ContestTeam("T2",
            "b6878asdfa57-b435-4165-a1fd-51c719ede66b",
            winnings = CashInfo(5000, "INR", 100))),
        matchId = "2a415f7e-8d56-482f-92d5-3e93517746de",
        entryFee = CashInfo(400, "INR", 100),
        type = "public",
        contestId = "1dd1db66-563a-4647-b5d0jhf-5882c2430e21",
        firstPrize = CashInfo(500, "INR", 100),
        tournamentId = "6fced9d5-d823-482f-ad21-629eb8a30230",
        filledSpots = 0,
        maxSpots = 5,
        maxEntriesAllowed = 1,
        minSpots = 5,
        distributionGroupId = "100",
        numberOfWinners = "4",
        category = "5ML",
        totalPrize = CashInfo(2000, "INR", 100),
        isConfirmed = false,
        rankDistribution = listOf()
    )

val myContestTeams = listOf(
    ContestTeam("T2", "b6878a57-b435-4165-a1fd-51c719ede66b", winnings = CashInfo(5000, "INR", 100))
)

val upComingMatchInfoList = listOf(
    UpComingMatch(
        sampleMatchInfo[0],
        numberOfContests = "3",
        numberOfTeams = "2"
    ),
    UpComingMatch(
        sampleMatchInfo[1],
        numberOfContests = "4",
        numberOfTeams = "5"
    ),
)

val liveMatchList = listOf(
    LiveMatch(
        sampleMatchInfo[2],
        numberOfContests = "3",
        numberOfTeams = "2",
        miniScoreCard = MiniScoreCard(
            listOf(
                MiniScoreCardDetails("12/2", "4", ""),
                MiniScoreCardDetails("12/2", "4", "")
            )
        )
    ),
    LiveMatch(
        sampleMatchInfo[3],
        numberOfContests = "4",
        numberOfTeams = "5",
        miniScoreCard = MiniScoreCard(
            listOf(
                MiniScoreCardDetails("12/2", "4", ""),
                MiniScoreCardDetails("12/2", "4", "")
            )
        ),
    ),
)

val completedMatchList = listOf(
    CompletedMatch(
        sampleMatchInfo[4],
        numberOfContests = "4",
        numberOfTeams = "5",
        miniScoreCard = MiniScoreCard(
            listOf(
                MiniScoreCardDetails("12/2", "4", ""),
                MiniScoreCardDetails("12/2", "4", "")
            )
        ),
        moneyInvested = CashInfo(400, "", 1),
        moneyWon = CashInfo(500, "", 1)
    ),
    CompletedMatch(
        sampleMatchInfo[5],
        numberOfContests = "4",
        numberOfTeams = "5",
        miniScoreCard = MiniScoreCard(
            listOf(
                MiniScoreCardDetails("12/2", "4", ""),
                MiniScoreCardDetails("12/2", "4", "")
            )
        ),
        moneyInvested = CashInfo(400, "", 1),
        moneyWon = CashInfo(0, "", 1)
    )
)

val samplePlayerList = listOf(
    Player(
        id = "a",
        imgUrl = "https://cdn.pixabay.com/photo/2015/10/05/22/37/blank-profile-picture-973460__340.png",
        name = "Venkatesh Iyer",
        credits = 9.5f,
        role = wk,
        shortName = "KKR"
    ),
    Player(
        id = "b",
        imgUrl = "file:///android_asset/ic_user",
        name = "Mitchell Marsh",
        credits = 9f,
        role = wk,
        shortName = "HS"
    ),
    Player(
        id = "c",
        imgUrl = "file:///android_asset/ic_user",
        name = "Eoin Morgan",
        credits = 8.5f,
        role = bat,
        shortName = "KKR"
    ),
    Player(
        id = "d",
        imgUrl = "file:///android_asset/ic_user",
        name = "Mohammad Nabi",
        credits = 9f,
        role = bat,
        shortName = "VIA"
    ),
    Player(
        id = "e",
        imgUrl = "file:///android_asset/ic_user",
        name = "Mohammad Nabi",
        credits = 9f,
        role = bat,
        shortName = "VIA"
    ),
    Player(
        id = "f",
        imgUrl = "file:///android_asset/ic_user",
        name = "Alok Iyer",
        credits = 8f,
        role = ar,
        shortName = "KKR"
    ),
    Player(
        id = "g",
        imgUrl = "file:///android_asset/ic_user",
        name = "Alok Iyer",
        credits = 8f,
        role = ar,
        shortName = "KKR"
    ),
    Player(
        id = "h",
        imgUrl = "file:///android_asset/ic_user",
        name = "Alok Iyer",
        credits = 8f,
        role = ar,
        shortName = "KKR"
    ),
    Player(
        id = "i",
        imgUrl = "file:///android_asset/ic_user",
        name = "Alok Iyer",
        credits = 8f,
        role = ar,
        shortName = "KKR"
    ),
    Player(
        id = "j",
        imgUrl = "file:///android_asset/ic_user",
        name = "Alok Iyer",
        credits = 8f,
        role = bowl,
        shortName = "KKR"
    ),
)

val sampleSelectedPlayersState = SelectedPlayersState(
    allPlayersMap = mutableMapOf<String, Player>().apply {
        samplePlayerList.forEach {
            put(it.id, it)
        }
    },
    playersTeamMap = mutableMapOf<String, String>().apply {
        var toggle = true
        samplePlayerList.forEach {
            put(it.id, if (toggle) "KKR" else "MC")
            toggle = !toggle
        }
    },
    selectionConfigMap = mapOf(
        wk to SelectionConfig(
            min = 3,
            max = 6
        )
    )
)

val samplePlayerPercentageInfoList = listOf(
    PlayerPercentageInfo(
        id = "a",
        selectedPercentage = 92.1f,
        captainPercentage = 20f,
        viceCaptainPercentage = 40f,
        points = 45f,
    ),
    PlayerPercentageInfo(
        id = "b",
        selectedPercentage = 92.1f,
        captainPercentage = 20f,
        viceCaptainPercentage = 40f,
        points = 22f,
    ),
    PlayerPercentageInfo(
        id = "c",
        selectedPercentage = 92.1f,
        captainPercentage = 20f,
        viceCaptainPercentage = 40f,
        points = 12f,
    ),
    PlayerPercentageInfo(
        id = "d",
        selectedPercentage = 92.1f,
        captainPercentage = 20f,
        viceCaptainPercentage = 40f,
        points = 32f,
    ),
)

val sampleSelectedPlayersInfo = listOf(
    SelectedTeamInfo(
        captain = "",
        viceCaptain = "",
        ar = listOf("", ""),
        bat = listOf("", ""),
        bowl = listOf("", ""),
        wk = listOf("", ""),
    ),
    SelectedTeamInfo(
        captain = "",
        viceCaptain = "",
        ar = listOf("", "", ""),
        bat = listOf("", ""),
        bowl = listOf("", ""),
        wk = listOf("", ""),
    )
)

val sampleContests = listOf(
    ContestGroup(
        contestGroupId = "a",
        contestId = "a",
        entryFee = CashInfo(100, "", 1),
        firstPrize = CashInfo(0, "", 1),
        totalPrize = CashInfo(0, "", 1),
        prizePool = CashInfo(0, "", 1),
        maxEntriesAllowed = 0,
        maxSpots = 5,
        filledSpots = 1,
        noOfWinners = 3,
        winnersPercentage = 80,
        category = "MEGA",
        rankDistribution = listOf()
    ),
    ContestGroup(
        contestGroupId = "b",
        contestId = "a",
        entryFee = CashInfo(200, "", 1),
        firstPrize = CashInfo(0, "", 1),
        totalPrize = CashInfo(0, "", 1),
        prizePool = CashInfo(0, "", 1),
        maxEntriesAllowed = 0,
        maxSpots = 4,
        filledSpots = 2,
        noOfWinners = 3,
        winnersPercentage = 80,
        category = "MEGA",
        rankDistribution = listOf()
    ),
    ContestGroup(
        contestGroupId = "c",
        contestId = "a",
        entryFee = CashInfo(300, "", 1),
        firstPrize = CashInfo(0, "", 1),
        totalPrize = CashInfo(0, "", 1),
        prizePool = CashInfo(0, "", 1),
        maxEntriesAllowed = 0,
        maxSpots = 4,
        filledSpots = 2,
        noOfWinners = 3,
        winnersPercentage = 80,
        category = "MEGA",
        rankDistribution = listOf()
    ),
    ContestGroup(
        contestGroupId = "d",
        contestId = "a",
        entryFee = CashInfo(400, "", 1),
        firstPrize = CashInfo(100, "", 1),
        totalPrize = CashInfo(0, "", 1),
        prizePool = CashInfo(0, "", 1),
        maxEntriesAllowed = 0,
        maxSpots = 4,
        filledSpots = 2,
        noOfWinners = 3,
        winnersPercentage = 80,
        category = "MEGA",
        rankDistribution = listOf()
    ),
)

val sampleContestMeta = ContestType(
    contestants = 5,
    percentage = 25f,
    type = "Low Risk",
    winners = 4,
)

val sampleMatchContestsResponse = sampleContests

val sampleSquadPercentageResponse = SquadPercentageResponse(
    matchId = "2a415f7e-8d56-482f-92d5-3e93517746de",
    sportsId = 1,
    tournamentId = "6fced9d5-d823-482f-ad21-629eb8a30230",
    team1Percentage = TeamPercentageInfo(
        percentageInfos = listOf(
            PlayerPercentageInfo(
                viceCaptainPercentage = 22f,
                captainPercentage = 2f,
                id = "a",
                selectedPercentage = 0f
            ),
            PlayerPercentageInfo(
                viceCaptainPercentage = 13f,
                captainPercentage = 12f,
                id = "b",
                selectedPercentage = 0f
            ),
            PlayerPercentageInfo(
                viceCaptainPercentage = 0f,
                captainPercentage = 0f,
                id = "55ed3a84-42c9-4a18-9648-ffc5ebe1688",
                selectedPercentage = 0f
            ),
            PlayerPercentageInfo(
                viceCaptainPercentage = 0f,
                captainPercentage = 0f,
                id = "55ed3a84-42c9-4a18-9648-ffc5ebe1388",
                selectedPercentage = 0f
            ),
            PlayerPercentageInfo(
                viceCaptainPercentage = 0f,
                captainPercentage = 0f,
                id = "55ed3a84-42c9-4a18-9648-ffc5ebe6388",
                selectedPercentage = 0f
            )
        ),
    ),
    team2Percentage = TeamPercentageInfo(
        percentageInfos = listOf(
            PlayerPercentageInfo(
                viceCaptainPercentage = 32f,
                captainPercentage = 66f,
                id = "c",
                selectedPercentage = 0f
            ),
            PlayerPercentageInfo(
                viceCaptainPercentage = 1f,
                captainPercentage = 2f,
                id = "d",
                selectedPercentage = 0f
            ),
            PlayerPercentageInfo(
                viceCaptainPercentage = 0f,
                captainPercentage = 0f,
                id = "55ed3a84-42c9-4a18-9648-ffc5be16388",
                selectedPercentage = 0f
            ),
            PlayerPercentageInfo(
                viceCaptainPercentage = 0f,
                captainPercentage = 0f,
                id = "55ed3a84-42c9-4a18-9648-ffcebe16388",
                selectedPercentage = 0f
            ),
            PlayerPercentageInfo(
                viceCaptainPercentage = 0f,
                captainPercentage = 0f,
                id = "55ed3a84-42c9-4a18-9648-ff5ebe16388",
                selectedPercentage = 0f
            ),
        )

    ),
)

val sampleSelectedTeamInfo = SelectedTeamInfo(
    captain = "",
    viceCaptain = "",
    ar = listOf("a", "b", "c", "d", "e"),
    bat = listOf("b"),
    bowl = listOf("c"),
    wk = listOf()
)

val sampleStateInfo = listOf(
    StateInfo(
        id = "1",
        name = "Andaman and Nicobar"
    ),
    StateInfo(
        id = "2",
        name = "Andhra Pradesh"
    ),
    StateInfo(
        id = "3",
        name = "Arunachal Pradesh"
    ),
    StateInfo(
        id = "4",
        name = "Assam"
    ),
    StateInfo(
        id = "5",
        name = "Bihar"
    ),
    StateInfo(
        id = "6",
        name = "Chandigarh"
    ),
)

val myTeamDisplayItem = MyTeamDisplayItem(
    "1",
    "Team 1",
    teamAllowed = true,
    alreadyJoined = false,
    roleAndNumberOfPlayersMap = ArrayMap<String, Int>().apply {
        put("wk", 3)
        put("bat", 3)
        put("ar", 3)
        put("bowl", 2)
    },
    PlayerInfoDisplayItem(
        "Kohli",
        "file:///android_asset/default-player-image-large.png",
    ),
    PlayerInfoDisplayItem(
        "Iyer",
        "file:///android_asset/default-player-image-large.png"
    ),
    listOf(
        TeamDisplayItem("RCB", 5),
        TeamDisplayItem("KKR", 6),

        )
)

val myTeamDisplayItems = listOf(
    MyTeamDisplayItem(
        teamId = "1",
        name = "Team 1",
        teamAllowed = true,
        alreadyJoined = false,
        roleAndNumberOfPlayersMap = ArrayMap<String, Int>().apply {
            put("wk", 3)
            put("bat", 3)
            put("ar", 3)
            put("bowl", 2)
        },
        captainInfo = PlayerInfoDisplayItem(
            playerName = "Kohli",
            imageURL = "https://d13ir53smqqeyp.cloudfront.net/player-images/default-player-image.png"
        ),
        viceCaptainInfo = PlayerInfoDisplayItem(
            playerName = "Iyer",
            imageURL = "https://d13ir53smqqeyp.cloudfront.net/player-images/default-player-image.png"
        ),
        selectedTeamPlayersCount = listOf(
            TeamDisplayItem("RCB", 5),
            TeamDisplayItem("KKR", 6),
        )
    ),

    MyTeamDisplayItem(
        teamId = "1",
        name = "Team 1",
        teamAllowed = true,
        alreadyJoined = false,
        roleAndNumberOfPlayersMap = ArrayMap<String, Int>().apply {
            put("wk", 3)
            put("bat", 3)
            put("ar", 3)
            put("bowl", 2)
        },
        captainInfo = PlayerInfoDisplayItem(
            playerName = "Kohli",
            imageURL = "https://d13ir53smqqeyp.cloudfront.net/player-images/default-player-image.png"
        ),
        viceCaptainInfo = PlayerInfoDisplayItem(
            playerName = "Iyer",
            imageURL = "https://d13ir53smqqeyp.cloudfront.net/player-images/default-player-image.png"
        ),
        selectedTeamPlayersCount = listOf(
            TeamDisplayItem("RCB", 5),
            TeamDisplayItem("KKR", 6),
        )
    )
)

val leaderBoardItems = listOf(
    LeaderBoardItem(
        799.23,
        "33af3fa1-113c-4939-9b5a-51dfb5b1c1d4",
        "Dharma",
        "b0d4a2a8-a468-4acc-a652-48f0bb492814",
        CashInfo(),
        1,
        "Team A",
        "file:///android_asset/default-player-image.webp"
    ),

    LeaderBoardItem(
        799.23,
        "33af3fa1-113c-4939-9b5a-51dfb5b1c1d4",
        "Dharma",
        "b0d4a2a8-a468-4acc-a652-48f0bb492814",
        CashInfo(),
        1,
        "Team A",
        "file:///android_asset/default-player-image.webp"
    ),

    LeaderBoardItem(
        799.23,
        "33af3fa1-113c-4939-9b5a-51dfb5b1c1d4",
        "Dharma",
        "b0d4a2a8-a468-4acc-a652-48f0bb492814",
        CashInfo(),
        1,
        "Team A",
        "file:///android_asset/default-player-image.webp"
    ),

    LeaderBoardItem(
        799.23,
        "33af3fa1-113c-4939-9b5a-51dfb5b1c1d4",
        "Dharma",
        "b0d4a2a8-a468-4acc-a652-48f0bb492814",
        CashInfo(),
        1,
        "Team A",
        "file:///android_asset/default-player-image.webp"
    ),

    LeaderBoardItem(
        799.23,
        "33af3fa1-113c-4939-9b5a-51dfb5b1c1d4",
        "Dharma",
        "b0d4a2a8-a468-4acc-a652-48f0bb492814",
        CashInfo(),
        1,
        "Team A",
        "file:///android_asset/default-player-image.webp"
    )
)

val leaderBoard = LeaderBoard(
    "4d13884d-c946-4ea4-b7de-d488ef31c312",
    "9a99adcf-b32d-4e7d-8f11-f2eed7d622d0",
    leaderBoardList = leaderBoardItems
)

val scoreCardDetail = ScoreCardDetails(
    "217/7",
    "completed",
    inningsNumber = 1,
    teamId = "45a8a619-700b-4b7d-a0b5-1d92aaae6011",
    overs = "20",
//    teamName = "Rajasthan Royals",
//    "RR",

    scoreCard = ScoreCard(
        batsmenList = listOf(
            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80"
            ),
            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80"
            ),
            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80"
            ),
            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80"
            ),
            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80"
            )
        ),

        bowlersList = listOf(),
        didNotBatList = listOf(
            DidNotBatBatsmenInAMatch(
                playerID = "12",
                name = "Jasprit Bumrah",
                shortName = "J B"
            ),

            DidNotBatBatsmenInAMatch(
                playerID = "22",
                name = "Jasprit Bumrah",
                shortName = "J B"
            ),

            DidNotBatBatsmenInAMatch(
                playerID = "32",
                name = "Jasprit Bumrah",
                shortName = "J B"
            ),

            DidNotBatBatsmenInAMatch(
                playerID = "42",
                name = "Jasprit Bumrah",
                shortName = "J B"
            ),

            ),

        fallOfWicketsList = listOf(
            FallOfWicketItem(
                score = "12",
                playerID = "12",
                wicketNumber = 1,
                batsmenName = "Virat Kohli",
                shortName = "V K",
                overs = "12.3"
            ),
            FallOfWicketItem(
                score = "12",
                playerID = "22",
                wicketNumber = 1,
                batsmenName = "Virat Kohli",
                shortName = "V K",
                overs = "12.3"
            ),
            FallOfWicketItem(
                score = "12",
                playerID = "22",
                wicketNumber = 1,
                batsmenName = "Virat Kohli",
                shortName = "V K",
                overs = "12.3"
            ),
            FallOfWicketItem(
                score = "12",
                playerID = "22",
                wicketNumber = 1,
                batsmenName = "Virat Kohli",
                shortName = "V K",
                overs = "12.3"
            ),
            FallOfWicketItem(
                score = "12",
                playerID = "22",
                wicketNumber = 1,
                batsmenName = "Virat Kohli",
                shortName = "V K",
                overs = "12.3"
            ),
        )
    )
)

val scoreCardDetails = ScoreCardDetails(
    "217/7",
    "completed",
    inningsNumber = 1,
    teamId = "45a8a619-700b-4b7d-a0b5-1d92aaae6011",
    overs = "20",
//    teamName = "Rajasthan Royals",
//    "RR",

    scoreCard = ScoreCard(
        batsmenList = listOf(
            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80"
            ),
            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80"
            ),
            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80"
            ),
            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80"
            ),
            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80"
            )
        ),

        bowlersList = listOf(),
        didNotBatList = listOf(
            DidNotBatBatsmenInAMatch(
                playerID = "12",
                name = "Jasprit Bumrah",
                shortName = "J B"
            ),

            DidNotBatBatsmenInAMatch(
                playerID = "22",
                name = "Jasprit Bumrah",
                shortName = "J B"
            ),

            DidNotBatBatsmenInAMatch(
                playerID = "32",
                name = "Jasprit Bumrah",
                shortName = "J B"
            ),

            DidNotBatBatsmenInAMatch(
                playerID = "42",
                name = "Jasprit Bumrah",
                shortName = "J B"
            ),

            ),

        fallOfWicketsList = listOf(
            FallOfWicketItem(
                score = "12",
                playerID = "12",
                wicketNumber = 1,
                batsmenName = "Virat Kohli",
                shortName = "V K",
                overs = "12.3"
            ),
            FallOfWicketItem(
                score = "12",
                playerID = "22",
                wicketNumber = 1,
                batsmenName = "Virat Kohli",
                shortName = "V K",
                overs = "12.3"
            ),
            FallOfWicketItem(
                score = "12",
                playerID = "22",
                wicketNumber = 1,
                batsmenName = "Virat Kohli",
                shortName = "V K",
                overs = "12.3"
            ),
            FallOfWicketItem(
                score = "12",
                playerID = "22",
                wicketNumber = 1,
                batsmenName = "Virat Kohli",
                shortName = "V K",
                overs = "12.3"
            ),
            FallOfWicketItem(
                score = "12",
                playerID = "22",
                wicketNumber = 1,
                batsmenName = "Virat Kohli",
                shortName = "V K",
                overs = "12.3"
            ),
        )
    )
)

val fullScoreCardDetails = FullScoreCardDetails(
    fullScoreCard = FullScoreCard(
        listOf(
            ScoreCardDetails(
                "217/7",
                "completed",
                inningsNumber = 1,
                teamId = "45a8a619-700b-4b7d-a0b5-1d92aaae6011",
                overs = "20",
//                teamName = "Rajasthan Royals",
//                "RR",

                scoreCard = ScoreCard(
                    batsmenList = listOf(
                        BatsmenStatsInAMatch(
                            strikeRate = "120",
                            "1001",
                            "1jsdf20",
                            "100",
                            true,
                            "Virat Kohli",
                            "c & b M Shami",
                            "V Kohli",
                            "6",
                            "80"
                        ),
                        BatsmenStatsInAMatch(
                            strikeRate = "120",
                            "100",
                            "12hsdg1",
                            "100",
                            true,
                            "Virat Kohli",
                            "c & b M Shami",
                            "V Kohli",
                            "6",
                            "80"
                        ),
                        BatsmenStatsInAMatch(
                            strikeRate = "120",
                            "100",
                            "12ffg4",
                            "100",
                            true,
                            "Virat Kohli",
                            "c & b M Shami",
                            "V Kohli",
                            "6",
                            "80"
                        ),
                        BatsmenStatsInAMatch(
                            strikeRate = "120",
                            "100",
                            "12as6",
                            "100",
                            true,
                            "Virat Kohli",
                            "c & b M Shami",
                            "V Kohli",
                            "6",
                            "80"
                        ),
                        BatsmenStatsInAMatch(
                            strikeRate = "120",
                            "100",
                            "12",
                            "100",
                            true,
                            "Virat Kohli",
                            "c & b M Shami",
                            "V Kohli",
                            "6",
                            "80"
                        )
                    ),

                    bowlersList = listOf(
                        BowlerStatsInAMatch(
                            playerID = "12",
                            runsConceded = "118",
                            name = "Jasprit Bumrah",
                            maidens = "1",
                            noBalls = "21",
                            shortName = "J B",
                            economy = "15.5",
                            overs = "26",
                            wicket = "2",
                            wides = "11"
                        ),
                        BowlerStatsInAMatch(
                            playerID = "12",
                            runsConceded = "8",
                            name = "Jasprit Bumrah",
                            maidens = "1",
                            noBalls = "2",
                            shortName = "J B",
                            economy = "5.5",
                            overs = "6",
                            wicket = "2",
                            wides = "1"
                        ),
                        BowlerStatsInAMatch(
                            playerID = "12",
                            runsConceded = "8",
                            name = "Jasprit Bumrah",
                            maidens = "1",
                            noBalls = "2",
                            shortName = "J B",
                            economy = "5.5",
                            overs = "6",
                            wicket = "2",
                            wides = "1"
                        ),
                        BowlerStatsInAMatch(
                            playerID = "12",
                            runsConceded = "8",
                            name = "Jasprit Bumrah",
                            maidens = "1",
                            noBalls = "2",
                            shortName = "J B",
                            economy = "5.5",
                            overs = "6",
                            wicket = "2",
                            wides = "1"
                        ),
                    ),

                    didNotBatList = listOf(
                        DidNotBatBatsmenInAMatch(
                            playerID = "12",
                            name = "Jasprit Bumrah",
                            shortName = "J B"
                        ),

                        DidNotBatBatsmenInAMatch(
                            playerID = "22",
                            name = "Jasprit Bumrah",
                            shortName = "J B"
                        ),

                        DidNotBatBatsmenInAMatch(
                            playerID = "32",
                            name = "Jasprit Bumrah",
                            shortName = "J B"
                        ),

                        DidNotBatBatsmenInAMatch(
                            playerID = "42",
                            name = "Jasprit Bumrah",
                            shortName = "J B"
                        ),

                        ),

                    fallOfWicketsList = listOf(
                        FallOfWicketItem(
                            score = "12",
                            playerID = "12",
                            wicketNumber = 1,
                            batsmenName = "Virat Kohli",
                            shortName = "V K",
                            overs = "12.3"
                        ),
                        FallOfWicketItem(
                            score = "12",
                            playerID = "22",
                            wicketNumber = 1,
                            batsmenName = "Virat Kohli",
                            shortName = "V K",
                            overs = "12.3"
                        ),
                        FallOfWicketItem(
                            score = "12",
                            playerID = "22",
                            wicketNumber = 1,
                            batsmenName = "Virat Kohli",
                            shortName = "V K",
                            overs = "12.3"
                        ),
                        FallOfWicketItem(
                            score = "12",
                            playerID = "22",
                            wicketNumber = 1,
                            batsmenName = "Virat Kohli",
                            shortName = "V K",
                            overs = "12.3"
                        ),
                        FallOfWicketItem(
                            score = "12",
                            playerID = "22",
                            wicketNumber = 1,
                            batsmenName = "Virat Kohli",
                            shortName = "V K",
                            overs = "12.3"
                        ),
                    )
                )
            ),
            ScoreCardDetails(
                "217/7",
                "completed",
                inningsNumber = 1,
                teamId = "45a8a619-700b-4b7d-a0b5-1d92aaae6011",
                overs = "20",
//                teamName = "Rajasthan Royals",
//                "RR",

                scoreCard = ScoreCard(
                    batsmenList = listOf(
                        BatsmenStatsInAMatch(
                            strikeRate = "120",
                            "100",
                            "12",
                            "100",
                            true,
                            "Virat Kohli",
                            "c & b M Shami",
                            "V Kohli",
                            "6",
                            "80"
                        ),
                        BatsmenStatsInAMatch(
                            strikeRate = "120",
                            "100",
                            "12",
                            "100",
                            true,
                            "Virat Kohli",
                            "c & b M Shami",
                            "V Kohli",
                            "6",
                            "80"
                        ),
                        BatsmenStatsInAMatch(
                            strikeRate = "120",
                            "100",
                            "12",
                            "100",
                            true,
                            "Virat Kohli",
                            "c & b M Shami",
                            "V Kohli",
                            "6",
                            "80"
                        ),
                        BatsmenStatsInAMatch(
                            strikeRate = "120",
                            "100",
                            "12",
                            "100",
                            true,
                            "Virat Kohli",
                            "c & b M Shami",
                            "V Kohli",
                            "6",
                            "80"
                        ),
                        BatsmenStatsInAMatch(
                            strikeRate = "120",
                            "100",
                            "12",
                            "100",
                            true,
                            "Virat Kohli",
                            "c & b M Shami",
                            "V Kohli",
                            "6",
                            "80"
                        )
                    ),

                    bowlersList = listOf(),
                    didNotBatList = listOf(
                        DidNotBatBatsmenInAMatch(
                            playerID = "12",
                            name = "Jasprit Bumrah",
                            shortName = "J B"
                        ),

                        DidNotBatBatsmenInAMatch(
                            playerID = "22",
                            name = "Jasprit Bumrah",
                            shortName = "J B"
                        ),

                        DidNotBatBatsmenInAMatch(
                            playerID = "32",
                            name = "Jasprit Bumrah",
                            shortName = "J B"
                        ),

                        DidNotBatBatsmenInAMatch(
                            playerID = "42",
                            name = "Jasprit Bumrah",
                            shortName = "J B"
                        ),

                        ),

                    fallOfWicketsList = listOf(
                        FallOfWicketItem(
                            score = "12",
                            playerID = "12",
                            wicketNumber = 1,
                            batsmenName = "Virat Kohli",
                            shortName = "V K",
                            overs = "12.3"
                        ),
                        FallOfWicketItem(
                            score = "12",
                            playerID = "22",
                            wicketNumber = 1,
                            batsmenName = "Virat Kohli",
                            shortName = "V K",
                            overs = "12.3"
                        ),
                        FallOfWicketItem(
                            score = "12",
                            playerID = "22",
                            wicketNumber = 1,
                            batsmenName = "Virat Kohli",
                            shortName = "V K",
                            overs = "12.3"
                        ),
                        FallOfWicketItem(
                            score = "12",
                            playerID = "22",
                            wicketNumber = 1,
                            batsmenName = "Virat Kohli",
                            shortName = "V K",
                            overs = "12.3"
                        ),
                        FallOfWicketItem(
                            score = "12",
                            playerID = "22",
                            wicketNumber = 1,
                            batsmenName = "Virat Kohli",
                            shortName = "V K",
                            overs = "12.3"
                        ),
                    )
                )
            )
        )
    ),
    live = LiveScoreCard(
        BowlerStatsInAMatch(
            "12", "Mommad Sami", "40", "1", "1", "M Shami", "10", "4", "2", "2"
        ),
        listOf()
    ),
    matchInfo = MatchInfo(
        format = "Indian Premiere League 2022",
        matchId = "a",
        startTime = "2022-04-27 14:00:00.0",
        tossTime = "2022-04-27 13:35:00.0",
        autoTeamsBeforeToss = false,
        playing11Announced = false,
        venue = "",
        teamCreateRules = true,
        sportsId = 1,
        team1 = sampleTeamInfo[0],
        team2 = sampleTeamInfo[1],
        tournamentInfo = sampleTournamentInfo,
    ),
)

val miniScoreCardInfo = MiniScoreCardInfo(
    miniScoreCard = MiniScoreCard(
        listOf(
            MiniScoreCardDetails("12/2", "4", ""),
            MiniScoreCardDetails("12/2", "4", "")
        )
    ),
    live = LiveScoreCard(
        BowlerStatsInAMatch(
            "23",
            "40",
            "Mohammad Sami",
            "1", "1", "M Shami", "10", "4", "2", "2"
        ),
        listOf(
            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80",
                position = "striker"
            ),

            BatsmenStatsInAMatch(
                strikeRate = "120",
                "100",
                "12",
                "100",
                true,
                "Virat Kohli",
                "c & b M Shami",
                "V Kohli",
                "6",
                "80",
                position = "non-striker"
            )
        )
    ),
    matchInfo = MatchInfo(
        format = "Indian Premiere League 2022",
        matchId = "a",
        startTime = "2022-04-27 14:00:00.0",
        tossTime = "2022-04-27 13:35:00.0",
        autoTeamsBeforeToss = false,
        playing11Announced = false,
        venue = "",
        sportsId = 1,
        teamCreateRules = true,
        team1 = sampleTeamInfo[0],
        team2 = sampleTeamInfo[1],
        tournamentInfo = sampleTournamentInfo,
    )
)

val samplePlayersMap: Map<String, Player> = buildMap {
    samplePlayerList.forEach {
        put(it.id, it)
    }
}

val sampleUserInfo = listOf(
    UserInfo(
        id = "1234",
        name = "Johnatan Doe",
        imageUrl = "file:///android_asset/ic_user",
        mobileNo = "+918328224565",
        dob = "2020-01-23",
        address = null
    )
)

val matchStats = MatchStats(
    matchInfo = MatchInfo(
        format = "Indian Premiere League 2022",
        matchId = "a",
        startTime = "2022-04-27 14:00:00.0",
        tossTime = "2022-04-27 13:35:00.0",
        autoTeamsBeforeToss = false,
        playing11Announced = false,
        venue = "",
        sportsId = 1,
        teamCreateRules = true,
        team1 = sampleTeamInfo[0],
        team2 = sampleTeamInfo[1],
        tournamentInfo = sampleTournamentInfo,
    ),

    playerStats = listOf(
        PlayerStats(
            "0.0",
            "32222650-8092-4c9b-8c13-e1bfc4703157",
            "0.0",
            "0.0",
            "0.0"
        ),
        PlayerStats(
            "0.0",
            "32222650-8092-4c9b-8c13-e1bfc4703157",
            "0.0",
            "0.0",
            "0.0"
        ),
        PlayerStats(
            "0.0",
            "32222650-8092-4c9b-8c13-e1bfc4703157",
            "0.0",
            "0.0",
            "0.0"
        ),
        PlayerStats(
            "0.0",
            "32222650-8092-4c9b-8c13-e1bfc4703157",
            "0.0",
            "0.0",
            "0.0"
        ),
        PlayerStats(
            "0.0",
            "32222650-8092-4c9b-8c13-e1bfc4703157",
            "0.0",
            "0.0",
            "0.0"
        ),
        PlayerStats(
            "0.0",
            "32222650-8092-4c9b-8c13-e1bfc4703157",
            "0.0",
            "0.0",
            "0.0"
        ),
    )
)

val sampleTransactionList = listOf(
    Transaction(
        id = "#WTXNH202110367966415",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "success",
        createdAt = "2022-03-10 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "positive"
    ),
    Transaction(
        id = "#WTXNH202110367m966415",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "success",
        createdAt = "2022-03-09 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "positive"
    ),
    Transaction(
        id = "#WTXNH2021103679664e15",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "success",
        createdAt = "2022-03-08 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "negative"
    ),
    Transaction(
        id = "#WTXNH2021103679w66415",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "fail",
        createdAt = "2022-03-01 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "positive"
    ),
    Transaction(
        id = "#WTXNH20211036796v6415",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "create",
        createdAt = "2022-02-02 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "negative"
    ),
    Transaction(
        id = "#WTXNH202agf110367m966415",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "success",
        createdAt = "2022-03-09 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "positive"
    ),
    Transaction(
        id = "#WTXNH20age21103679664e15",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "success",
        createdAt = "2022-03-08 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "negative"
    ),
    Transaction(
        id = "#WTXNH202110367afe9w66415",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "fail",
        createdAt = "2022-03-01 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "positive"
    ),
    Transaction(
        id = "#WTXNH20211036796v64vsdv15",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "create",
        createdAt = "2022-02-02 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "negative"
    ),
    Transaction(
        id = "#WTXNsvdH202agf110367m966415",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "success",
        createdAt = "2022-03-09 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "positive"
    ),
    Transaction(
        id = "#WTXNH2svd0age21103679664e15",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "success",
        createdAt = "2022-03-08 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "negative"
    ),
    Transaction(
        id = "#WTXNH20211vd0367afe9w66415",
        txnNumber = 12341,
        txnGroup = "WithDraw",
        txnMessage = "Joined a Contest",
        txnStatus = "fail",
        createdAt = "2022-03-01 23:51:52.338Z",
        txnDeposit = CashInfo(100),
        txnWinnings = CashInfo(100),
        amount = CashInfo(100),
        symbol = "positive"
    ),
)

val sampleReferral = Referral(
    referralUrl = "",
    bannerUrl = "",
    referralKey = "12345",
    referrals = listOf(
        ReferralItem(
            status = "INSTALLED",
            name = "Tushar Garg",
            credits = "0"
        ),
        ReferralItem(
            status = "INSTALLED",
            name = "Rudra Prasad",
            credits = "23"
        ),
        ReferralItem(
            status = "DEPOSITED",
            name = "Gajendra S Rathore",
            credits = "25"
        )),
    shareMessage = ShareMessage(
        text = "Share app with everyone",
        imageUrl = ""
    ),
    constants = ReferralConstants(
       maxCreditsAllowed = "1000",
       referralBonus = "6",
       referredUserBonus = "50",
       minDepositForReferral = "99",
   )
)

val appUpdateResponse = AppUpdateResponse(
    appLink = "https://makemywin.s3.ap-south-1.amazonaws.com/appreleases/android/release-7.apk",
    latestVersion = 1,
    mandatoryUpdate = true,
    installedVersion = 1
)