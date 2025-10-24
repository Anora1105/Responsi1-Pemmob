import com.unsoed.responsi1mobileh1d023005.model.Area
import com.unsoed.responsi1mobileh1d023005.model.Coach
import com.unsoed.responsi1mobileh1d023005.model.RunningCompetition
import com.unsoed.responsi1mobileh1d023005.model.Squad

data class TeamResponse(
    val address: String,
    val area: Area,
    val clubColors: String,
    val coach: Coach,
    val crest: String,
    val founded: Int,
    val id: Int,
    val lastUpdated: String,
    val name: String,
    val runningCompetitions: List<RunningCompetition>,
    val shortName: String,
    val squad: List<Squad>,
    val staff: List<Any>,
    val tla: String,
    val venue: String,
    val website: String

)