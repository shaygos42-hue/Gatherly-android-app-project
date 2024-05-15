package com.example.gatherly.view

import android.graphics.Color
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.example.gatherly.entities.Event
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.ValueFormatter
import com.github.mikephil.charting.utils.ColorTemplate

@Composable
fun EventPieChart(events: List<Event>, modifier: Modifier = Modifier.fillMaxSize()) {

    // group by activity types
    val activityTypeCounts = events.groupBy { it.activityType }.mapValues { entry -> entry.value.size.toFloat() }
    val totalEvents = events.size.toFloat()

    val pieEntries = activityTypeCounts.map { (activityType, count) ->
        PieEntry((count / totalEvents) * 100f, activityType)
    }

    val pieDataSet = PieDataSet(pieEntries, "Activity Types")
    pieDataSet.colors = ColorTemplate.COLORFUL_COLORS.toList()
    val pieData = PieData(pieDataSet)
    pieDataSet.xValuePosition =
        PieDataSet.ValuePosition.INSIDE_SLICE
    pieDataSet.yValuePosition =
        PieDataSet.ValuePosition.INSIDE_SLICE
    pieDataSet.valueFormatter = PercentValueFormatter()

    // TODO fix alternating size issue
    pieDataSet.valueTextSize= 20f
    pieDataSet.valueTextColor= Color.WHITE
    AndroidView(
        modifier = modifier,
        factory = { context ->
            PieChart(context).apply {
                data = pieData
                description.isEnabled = false
                legend.isEnabled = false
                centerText = "Activity\nTypes"
                setDrawCenterText(true)
                setCenterTextSize(25f)
                setEntryLabelTextSize(20f)
                animateY(4000)
            }
        }
    )
}

class PercentValueFormatter : ValueFormatter() {
    override fun getFormattedValue(value: Float): String {
        return "${value.toInt()}%"
    }
}