package com.example.task.superviseur;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.anychart.AnyChart;
import com.anychart.AnyChartView;
import com.anychart.chart.common.dataentry.DataEntry;
import com.anychart.chart.common.dataentry.ValueDataEntry;
import com.anychart.charts.Pie;
import com.anychart.enums.Align;
import com.anychart.enums.LegendLayout;
import com.anychart.enums.TooltipDisplayMode;
import com.example.task.R;

import java.util.ArrayList;
import java.util.List;

public class StatsFragment extends Fragment {

    private AnyChartView anyChartView;

    // You can receive data dynamically
    private int completedTasks = 30;
    private int inProgressTasks = 20;
    private int pendingTasks = 10;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_stats, container, false);

        anyChartView = view.findViewById(R.id.pie_chart);
        setupPieChart();

        return view;
    }

    private void setupPieChart() {
        Pie pie = AnyChart.pie();

        // Create data dynamically
        List<DataEntry> data = new ArrayList<>();
        data.add(new TaskDataEntry("Terminées", completedTasks, "#4CAF50"));  // Green
        data.add(new TaskDataEntry("En cours", inProgressTasks, "#2196F3"));   // Blue
        data.add(new TaskDataEntry("En attente", pendingTasks, "#FF9800"));    // Orange

        pie.data(data);

        // Set colors from data
        pie.fill("function() { return this.getData('color'); }");

        // Configure labels - show percentage
        pie.labels()
                .position("outside")
                .format("{%x}\n{%value} tâches\n({%percentOfTotal}%)")
                .fontColor(Color.BLACK)
                .fontSize(12)
                .fontWeight(500);

        // Inner labels
        pie.innerRadius("40%");

        // Configure tooltip
        pie.tooltip()
                .titleFormat("{%x}")
                .format("Nombre: {%value}\nPourcentage: {%percentOfTotal}%")
                .displayMode(TooltipDisplayMode.UNION)
                .background("#FFFFFF")
                .fontColor("#333333")
                .fontSize(14);

        // Configure title
        pie.title("Répartition des Tâches")
                .margin(10, 0, 20, 0)
                .fontColor(Color.parseColor("#333333"))
                .fontSize(20)
                .fontWeight(700);

        // Configure legend
        pie.legend()
                .position("bottom")
                .itemsLayout(LegendLayout.HORIZONTAL_EXPANDABLE)
                .align(Align.CENTER)
                .iconSize(10)
                .spacing(10)
                .fontSize(14)
                .fontColor(Color.parseColor("#666666"));

        // Configure pie chart appearance
        pie.stroke("2 #FFFFFF");

        // Disable background
        pie.background().fill("transparent");

        // Enable and configure animation
        pie.animation(true)
                .duration(1000);

        // Set chart to view
        anyChartView.setChart(pie);
        anyChartView.setBackgroundColor(Color.TRANSPARENT);
    }

    // Custom DataEntry class to store color
    private static class TaskDataEntry extends ValueDataEntry {
        public TaskDataEntry(String x, Number value, String color) {
            super(x, value);
            setValue("color", color);
        }
    }

    // Method to update data dynamically
    public void updateChartData(int completed, int inProgress, int pending) {
        this.completedTasks = completed;
        this.inProgressTasks = inProgress;
        this.pendingTasks = pending;
        setupPieChart(); // Recreate chart with new data
    }
}