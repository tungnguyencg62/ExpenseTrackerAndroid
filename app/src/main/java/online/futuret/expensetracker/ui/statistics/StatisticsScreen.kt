package online.futuret.expensetracker.ui.statistics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Alignment


private val chartColors = listOf(
    Color(0xFF1565C0), Color(0xFFEF6C00), Color(0xFF2E7D32),
    Color(0xFF6A1B9A), Color(0xFFC62828), Color(0xFF00838F)
)

@Composable
fun StatisticsScreen(viewModel: StatisticsViewModel = hiltViewModel()) {
    val categorySpending by viewModel.categorySpending.collectAsStateWithLifecycle()
    val total = categorySpending.sumOf { it.totalAmount }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Chi tiêu theo danh mục (tháng này)", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(24.dp))

        if(categorySpending.isEmpty() || total == 0.0){
            Text(
                "Chưa có dữ liệu chi tiêu tháng này",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }else{
            Canvas(modifier = Modifier.size(200.dp).align(Alignment.CenterHorizontally)){
                var startAngle = -90f
                categorySpending.forEachIndexed { index, item ->
                    val sweep = (item.totalAmount / total * 360f).toFloat()
                    drawArc(color = chartColors[index % chartColors.size],
                        startAngle = startAngle,
                        sweepAngle = sweep,
                        useCenter = true,
                    )
                    startAngle += sweep
                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            Column { 
                categorySpending.forEachIndexed { index, item ->
                    val percent = (item.totalAmount / total * 100).toInt()
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(modifier = Modifier.size(12.dp)
                            .background(chartColors[index % chartColors.size], shape = CircleShape))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(item.categoryName, modifier = Modifier.weight(1f))
                        Text("\${item.totalAmount.toCurrencyString()} (\$percent%)")
                    }
                }
            }
        }

    }
}



















