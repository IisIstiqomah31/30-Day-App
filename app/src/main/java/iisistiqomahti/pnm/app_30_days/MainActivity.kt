package iisistiqomahti.pnm.app_30_days

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.clickable
import iisistiqomahti.pnm.app_30_days.ui.theme.App30DaysTheme

data class FoodDay(
    val day: String,
    val title: String,
    val description: String,
    val imageRes: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            App30DaysTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FoodChallengeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodChallengeScreen(modifier: Modifier = Modifier) {
    val items = listOf(
        FoodDay("Day 1", "Nasi Goreng", "Hidangan penyelamat kelaparan larut malam! Nasi yang 'dibangunkan' kembali dengan bumbu rahasia, kecap, dan diselimuti telur mata sapi.", R.drawable.day1),
        FoodDay("Day 2", "Nasi Bakar", "Sensasi makan nasi yang dibungkus daun pisang, diisi lauk gurih, dan dibakar hingga aroma berasnya *smoky* dan menggugah selera.", R.drawable.day2),
        FoodDay("Day 3", "Tempe Mendoan", "Tempe yang 'mager' (malas gerak)—digoreng cepat dalam balutan tepung bumbu kencur, disajikan setengah matang dan lembut.", R.drawable.day3),
        FoodDay("Day 4", "Gado-Gado", " 'Salad' Indonesia yang kaya warna dan tekstur, diselimuti saus kacang tebal yang manis, gurih, dan sedikit pedas.", R.drawable.day4),
        FoodDay("Day 5", "Opor Ayam", "Ayam lembut yang berenang dalam lautan kuah santan kuning kental, dimasak perlahan hingga meresap ke tulang.", R.drawable.day5),
        FoodDay("Day 6", "Soto Ayam", "Kehangatan kuah kaldu kuning yang kaya rempah, ditemani suwiran ayam, soun, dan taburan *koya* yang renyah.", R.drawable.day6),
        FoodDay("Day 7", "Sayur Menir", "Sayur berkuah bening dan ringan, dimasak dengan kencur yang memberikan aroma bumi yang segar dan menenangkan.", R.drawable.day7),
        FoodDay("Day 8", "Ayam Kemangi", "Ayam dengan aroma *herbal* yang menyegarkan! Dimasak pedas dengan cabai rawit dan daun kemangi segar yang memanjakan hidung.", R.drawable.day8),
        FoodDay("Day 9", "Tumis Kangkung", "Sayur favorit yang dimasak cepat (stir-fry) dengan bumbu bawang putih dan terasi, menghasilkan rasa asin-gurih yang adiktif.", R.drawable.day9),
        FoodDay("Day 10", "Sayur Bening", "Kesegaran murni dalam mangkuk: sup sayuran hijau yang ringan dengan sentuhan bumbu kunci yang manis dan wangi.", R.drawable.day10),
        FoodDay("Day 11", "Sayur Nangka", "Manisan nangka muda yang dimasak dalam kuah santan kental, hidangan klasik yang kaya, pedas, dan sedikit manis.", R.drawable.day11),
        FoodDay("Day 12", "Sambal Terong", "Terong ungu yang digoreng hingga lembut lalu dihancurkan dan dilumuri dengan sambal merah pedas yang bikin nagih.", R.drawable.day12),
        FoodDay("Day 13", "Ayam Goreng Lengkuas", "Ayam goreng dengan serundeng bumbu lengkuas yang renyah dan gurih, *crispy* di luar, *juicy* di dalam.", R.drawable.day13),
        FoodDay("Day 14", "Nasi Pecel", "Perpaduan sempurna antara nasi hangat dan tumpukan sayuran segar, disiram saus kacang yang pedas-manis dan beraroma daun jeruk.", R.drawable.day14),
        FoodDay("Day 15", "Mie Goreng", "Mi yang dimasak *al dente* dan diselimuti kecap manis pekat, perpaduan sempurna antara rasa gurih dan tekstur yang kenyal.", R.drawable.day15),
        FoodDay("Day 16", "Garang Asem Ayam", "Ayam yang dimasak asam, pedas, dan gurih tanpa santan, dikukus dalam daun pisang yang mengunci semua aroma rempah.", R.drawable.day16),
        FoodDay("Day 17", "Semur Jengkol", "Hidangan 'ekstrem' yang dicintai: jengkol yang dimasak lembut dengan kuah kecap manis kental, rempah kuat, dan sensasi tekstur legit.", R.drawable.day17),
        FoodDay("Day 18", "Mangut Lele", "Ikan lele yang diasap (atau digoreng) dan dimandikan dalam kuah santan pedas bercita rasa kencur dan sedikit kunyit.", R.drawable.day18),
        FoodDay("Day 19", "Nasi Liwet", "Nasi kampung yang istimewa, dimasak dengan santan, serai, daun salam, dan cabai utuh hingga pulen dan wangi.", R.drawable.day19),
        FoodDay("Day 20", "Rawon", "Sup daging dari Jawa Timur dengan kuah hitam pekat yang misterius, berkat rempah **kluwek** yang gurih dan *nutty*.", R.drawable.day20),
        FoodDay("Day 21", "Sayur Sop", "Kuah kaldu bening yang menenangkan, penuh potongan wortel, kentang, dan daging, *comfort food* yang selalu berhasil.", R.drawable.day21),
        FoodDay("Day 22", "Telur Balado", "Telur rebus yang digoreng dan diselimuti sambal balado merah yang *vibrant*, memberikan rasa pedas dan sedikit asam manis.", R.drawable.day22),
        FoodDay("Day 23", "Orek Tempe", "Potongan tempe kecil yang dikaramelisasi dengan kecap manis dan bumbu pedas, hidangan sampingan yang selalu jadi bintang utama.", R.drawable.day23),
        FoodDay("Day 24", "Ayam Kecap", "Ayam yang direbus dalam kuah kecap manis pekat hingga bumbunya mengental, menciptakan rasa manis gurih yang klasik.", R.drawable.day24),
        FoodDay("Day 25", "Bihun Goreng", "Mi dari tepung beras yang digoreng ringan, bertekstur lembut, dan dibumbui sederhana dengan warna kecokelatan yang menggoda.", R.drawable.day25),
        FoodDay("Day 26", "Rendang Daging", "Mahakarya kuliner Indonesia! Daging sapi yang dimasak berjam-jam dalam santan dan rempah hingga kering, menghasilkan rasa umami yang intens.", R.drawable.day26),
        FoodDay("Day 27", "Sambal Petai", "Sambal pedas dengan sentuhan *funky* dari petai yang digoreng. Sensasi rasa unik yang disukai para pemberani.", R.drawable.day27),
        FoodDay("Day 28", "Ikan Kembung Bakar", "Ikan laut yang dibumbui minimalis dan dibakar hingga kulitnya renyah, disajikan dengan kecap pedas dan irisan bawang.", R.drawable.day28),
        FoodDay("Day 29", "Tumis Genjer", "Sayuran unik bertekstur renyah, ditumis dengan bumbu sederhana, sering disandingkan dengan tauco untuk menambah kedalaman rasa.", R.drawable.day29),
        FoodDay("Day 30", "Ikan Bakar", "Pesta penutup tantangan: ikan utuh yang dibakar dengan bumbu merah atau kecap, *smoky*, gurih, dan nikmat.", R.drawable.day30)
    )

    Column(modifier = modifier.fillMaxSize()) {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    text = "30 Days of Indonesian Food Challenge",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = Color(0xFFFF9800)
            )
        )


        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp)
        ) {
            items(items) { item ->
                FoodCard(item)
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun FoodCard(data: FoodDay) {

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            
            Text(
                text = data.day,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = Color(0xFFF57C00)
            )

            Spacer(Modifier.height(4.dp))

            // Title
            Text(
                text = data.title,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.height(8.dp))

            Image(
                painter = painterResource(id = data.imageRes),
                contentDescription = "Gambar ${data.title}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { expanded = !expanded },
                contentScale = ContentScale.Crop
            )

            if (expanded) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = data.description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FoodChallengePreview() {
    App30DaysTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            FoodChallengeScreen()
        }
    }
}