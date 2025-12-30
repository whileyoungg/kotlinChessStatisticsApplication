enum class Opening(
    val moves: List<String>,
    val displayName: String,
    val isGambit: Boolean = false
) {

    // GAMBITS
    KINGS_GAMBIT(
        listOf("e4", "e5", "f4"),
        "King's Gambit",
        isGambit = true
    ),

    QUEENS_GAMBIT(
        listOf("d4", "d5", "c4"),
        "Queen's Gambit",
        isGambit = true
    ),

    EVANS_GAMBIT(
        listOf("e4", "e5", "Nf3", "Nc6", "Bc4", "Bc5", "b4"),
        "Evans Gambit",
        isGambit = true
    ),

    DANISH_GAMBIT(
        listOf("e4", "e5", "d4"),
        "Danish Gambit",
        isGambit = true
    ),

    VIENNA_GAMBIT(
        listOf("e4", "e5", "Nc3", "Nf6", "f4"),
        "Vienna Gambit",
        isGambit = true
    ),

    // CLASSICAL OPENINGS
    RUY_LOPEZ(
        listOf("e4", "e5", "Nf3", "Nc6", "Bb5"),
        "Ruy Lopez"
    ),

    ITALIAN_GAME(
        listOf("e4", "e5", "Nf3", "Nc6", "Bc4"),
        "Italian Game"
    ),

    SCOTCH_GAME(
        listOf("e4", "e5", "Nf3", "Nc6", "d4"),
        "Scotch Game"
    ),

    LONDON_SYSTEM(
        listOf("d4", "d5", "Bf4"),
        "London System"
    ),

    // BLACK DEFENSES
    SICILIAN_DEFENSE(
        listOf("e4", "c5"),
        "Sicilian Defense"
    ),

    FRENCH_DEFENSE(
        listOf("e4", "e6"),
        "French Defense"
    ),

    CARO_KANN(
        listOf("e4", "c6"),
        "Caro–Kann Defense"
    ),

    SCANDINAVIAN_DEFENSE(
        listOf("e4", "d5"),
        "Scandinavian Defense"
    ),

    ALEKHINE_DEFENSE(
        listOf("e4", "Nf6"),
        "Alekhine Defense"
    ),

    PIRC_DEFENSE(
        listOf("e4", "d6", "d4", "Nf6"),
        "Pirc Defense"
    ),
    BUDAPEST_GAMBIT(
    listOf("d4", "Nf6", "c4", "e5"),
    "Budapest Gambit",
    isGambit = true
    ),

    ALBIN_COUNTER_GAMBIT(
    listOf("d4", "d5", "c4", "e5"),
    "Albin Counter-Gambit",
    isGambit = true
    ),

    SMITH_MORRA_GAMBIT(
    listOf("e4", "c5", "d4", "cxd4", "c3"),
    "Smith-Morra Gambit",
    isGambit = true
    ),

    BLACKMAR_DIEMER_GAMBIT(
    listOf("d4", "d5", "e4"),
    "Blackmar-Diemer Gambit",
    isGambit = true
    ),

    HALF_OPEN_OPENING(
    listOf("e4", "e6", "d4", "d5", "Nc3"),
    "French Exchange Gambit",
    isGambit = true
    ),

    ENGLUND_GAMBIT(
    listOf("d4", "e5"),
    "Englund Gambit",
    isGambit = true
    ),

    LATVIAN_GAMBIT(
    listOf("e4", "e5", "Nf3", "f5"),
    "Latvian Gambit",
    isGambit = true
    ),

    HALF_DANISH_GAMBIT(
    listOf("e4", "e5", "d4", "exd4", "c3"),
    "Half-Danish Gambit",
    isGambit = true
    ),

    GOERING_GAMBIT(
    listOf("e4", "e5", "Nf3", "Nc6", "d4", "exd4", "c3"),
    "Goering Gambit",
    isGambit = true
    ),

    MORPHY_GAMBIT(
    listOf("e4", "e5", "Nf3", "Nc6", "Bc4", "Nf6", "Ng5", "d5", "exd5", "Na5"),
    "Morphy Gambit",
    isGambit = true
    ),

    FRANKENSTEIN_DRACULA_GAMBIT(
    listOf("e4", "e5", "Nf3", "Nc6", "Bc4", "Nf6", "Nc3", "Na5"),
    "Frankenstein-Dracula Gambit",
    isGambit = true
    ),

    HALKERT_GAMBIT(
    listOf("e4", "e5", "Nf3", "Nc6", "Bc4", "Nf6", "Ng5", "d5", "exd5", "b5"),
    "Halkert Gambit",
    isGambit = true
    ),

    PANOV_BOTVINNIK_GAMBIT(
    listOf("e4", "c6", "d4", "d5", "exd5", "cxd5", "c4"),
    "Panov-Botvinnik Gambit",
    isGambit = true
    ),

    TWO_KNIGHTS_GAMBIT(
    listOf("e4", "e5", "Nf3", "Nc6", "Bc4", "Nf6", "Ng5", "d5", "exd5", "Na5"),
    "Two Knights Gambit",
    isGambit = true
    ),

    MAX_LANGE_GAMBIT(
    listOf("e4", "e5", "Nf3", "Nc6", "Bc4", "Bc5", "O-O", "Nf6", "d4", "exd4", "e5"),
    "Max Lange Gambit",
    isGambit = true
    ),

    FRIED_LIVER_GAMBIT(
    listOf("e4", "e5", "Nf3", "Nc6", "Bc4", "Nf6", "Ng5", "d5", "exd5", "Na5", "Bb5", "c6", "dxc6", "bxc6"),
    "Fried Liver Gambit",
    isGambit = true
    ),

    LOLLI_GAMBIT(
    listOf("e4", "e5", "Nf3", "Nc6", "Bc4", "Nf6", "Ng5", "d5", "exd5", "Na5", "d3"),
    "Lolli Gambit",
    isGambit = true
    ),

    TRAXLER_GAMBIT(
    listOf("e4", "e5", "Nf3", "Nc6", "Bc4", "Nf6", "Ng5", "Bc5"),
    "Traxler Gambit",
    isGambit = true
    ),

    URVANEV_GAMBIT(
    listOf("e4", "e5", "Nf3", "Nc6", "Bc4", "Nf6", "Ng5", "d5", "exd5", "b5"),
    "Urvanev Gambit",
    isGambit = true
    ),

    SCHARA_GAMBIT(
    listOf("d4", "d5", "c4", "e5", "Nc3", "exd4", "Qxd4"),
    "Schara Gambit",
    isGambit = true
    ),

    TARRASCH_GAMBIT(
    listOf("d4", "d5", "c4", "e5", "Nc3", "exd4", "Qxd4", "Nc6", "Qd1", "Nf6", "Bg5", "Be7"),
    "Tarrasch Gambit",
    isGambit = true
    ),

    WING_GAMBIT(
    listOf("e4", "c5", "b4"),
    "Wing Gambit",
    isGambit = true
    ),

    PALATNIK_GAMBIT(
    listOf("e4", "c5", "Nf3", "d6", "b4"),
    "Palatnik Gambit",
    isGambit = true
    ),

    KERES_SPILKER_GAMBIT(
    listOf("e4", "e5", "Nf3", "Nc6", "Bc4", "Bc5", "O-O", "Nf6", "Ng5", "O-O", "Bxh7"),
    "Keres-Spilker Gambit",
    isGambit = true
    ),

    STAUNTON_GAMBIT(
    listOf("d4", "e5", "dxe5", "d6"),
    "Staunton Gambit",
    isGambit = true
    ),
    ENGLISH_GAMBIT(
        listOf("c4"),
        "English Opening",
        isGambit = true
    ),
    ENGLISH_BREMEN_GAMBIT(
        listOf("c4", "e5", "Nc3", "Bb4", "Nd5", "Bc5", "Nxe5"),
        "English Bremen Gambit",
        isGambit = true
    ),

    ENGLISH_DOUBLE_FIANCHETTO_GAMBIT(
        listOf("c4", "g6", "Nc3", "Bg7", "g3", "e5", "Bg2", "d6", "d3", "f5", "e4"),
        "English Double-Fianchetto Gambit",
        isGambit = true
    ),

    ENGLISH_FOUR_KNIGHTS_GAMBIT(
        listOf("c4", "e5", "Nc3", "Nf6", "Nf3", "Nc6", "e4"),
        "English Four-Knights Gambit",
        isGambit = true
    ),

    REVERSE_DRAGON_GAMBIT(
        listOf("c4", "e5", "g3", "d5", "cxd5", "Nf6", "Bg2", "Nxd5", "Nc3", "Nb4"),
        "Reverse Dragon Gambit",
        isGambit = true
    ),

    BIRD_GAMBIT(
        listOf("f4", "e5", "fxe5", "d6", "exd6", "Bxd6"),
        "Bird Gambit",
        isGambit = true
    ),

    BIRD_FROM_GAMBIT(
        listOf("f4", "e5", "fxe5", "d6", "exd6", "Bxd6", "Nf3", "g5"),
        "Bird From Gambit",
        isGambit = true
    ),

    BIRD_POLERIO_GAMBIT(
        listOf("f4", "e5", "fxe5", "d6", "exd6", "Bxd6", "Nf3", "Bg4"),
        "Bird Polerio Gambit",
        isGambit = true
    ),

    LARSEN_GAMBIT(
        listOf("b3", "e5", "Bb2", "d6", "e4", "Nf6", "Nc3", "c6", "f4"),
        "Larsen Gambit",
        isGambit = true
    ),

    NIMZO_LARSEN_GAMBIT(
        listOf("b3", "e5", "Bb2", "d6", "f4", "exf4", "e4"),
        "Nimzo-Larsen Gambit",
        isGambit = true
    ),

    RETI_GAMBIT(
        listOf("Nf3", "d5", "c4", "dxc4", "e3", "b5", "a4", "c6"),
        "Reti Gambit",
        isGambit = true
    ),

    CATALAN_GAMBIT(
        listOf("d4", "Nf6", "c4", "e6", "g3", "d5", "Bg2", "dxc4", "Nf3", "a6", "O-O", "b5", "Ne5"),
        "Catalan Gambit",
        isGambit = true
    ),

    CATALAN_OPEN_GAMBIT(
        listOf("d4", "Nf6", "c4", "e6", "g3", "d5", "Bg2", "dxc4", "Nf3", "c5"),
        "Catalan Open Gambit",
        isGambit = true
    ),

    KING_FIANCHETTO_GAMBIT(
        listOf("g3", "e5", "Bg2", "d5", "c4", "dxc4", "Nf3", "Nf6", "O-O"),
        "King-Fianchetto Gambit",
        isGambit = true
    ),

    SOKOLSKY_GAMBIT(
        listOf("b4", "e5", "Bb2", "f6", "e4", "Bb4", "c4", "Bxc4", "Bxc4", "Qh4"),
        "Sokolsky Gambit",
        isGambit = true
    ),

    POLISH_GAMBIT(
        listOf("b4", "e5", "Bb2", "d6", "e4", "Nf6", "b5"),
        "Polish Gambit",
        isGambit = true
    ),

    GROB_GAMBIT(
        listOf("g4", "d5", "Bg2", "Bxg4", "c4", "dxc4", "Nc3"),
        "Grob Gambit",
        isGambit = true
    ),

    DUNST_GAMBIT(
        listOf("Nc3", "d5", "e4", "dxc4", "Bxc4", "Nf6", "f3"),
        "Dunst Gambit",
        isGambit = true
    ),

    VAN_GEET_GAMBIT(
        listOf("Nc3", "d5", "e4", "dxe4", "Nxe4", "Nd7", "Bc4", "Ngf6", "Qe2"),
        "Van Geet Gambit",
        isGambit = true
    ),

    ENGLISH_ORANGUTAN_GAMBIT(
        listOf("c4", "Nf6", "Nf3", "e6", "b4", "d5", "e3", "Bb4", "Bd2", "Qe7"),
        "English Orangutan Gambit",
        isGambit = true
    ),

    ZUKERTORT_GAMBIT(
        listOf("Nf3", "d5", "e3", "Nf6", "c4", "dxc4", "b3", "e6", "Bb2"),
        "Zukertort Gambit",
        isGambit = true
    );

    companion object {
        fun detect(moves: List<String>): Opening? {
            return values()
                .sortedByDescending { it.moves.size } // longest first = more specific
                .firstOrNull { opening ->
                    moves.startsWith(opening.moves)
                }
        }
    }
}
private fun List<String>.startsWith(pattern: List<String>): Boolean {
    if (this.size < pattern.size) return false
    return pattern.indices.all { this[it] == pattern[it] }
}