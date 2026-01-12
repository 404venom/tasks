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

    // Sample data (can be updated dynamically)
    private int completedTasks = 30;
    private int inProgressTasks = 20;
    private int pendingTasks = 10;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_stats, container, false);
        anyChartView = view.findViewById(R.id.any_chart_view);
        setupPieChart();
        return view;
    }

    private void setupPieChart() {
        Pie pie = AnyChart.pie();

        // Data
        List<DataEntry> data = new ArrayList<>();
        data.add(new TaskDataEntry("Terminées", completedTasks, "#4CAF50"));
        data.add(new TaskDataEntry("En cours", inProgressTasks, "#2196F3"));
        data.add(new TaskDataEntry("En attente", pendingTasks, "#FF9800"));
        pie.data(data);

        // Apply colors
        pie.fill("function() { return this.getData('color'); }");

        // Labels
        pie.labels()
                .position("outside")
                .format("{%x}\n{%value} tâches\n({%percentOfTotal}%)")
                .fontSize(12);

        // Donut style
        pie.innerRadius("40%");

        // Tooltip
        pie.tooltip()
                .titleFormat("{%x}")
                .format("Nombre: {%value}\nPourcentage: {%percentOfTotal}%")
                .displayMode(TooltipDisplayMode.UNION)
                .fontSize(14);

        // Title (SAFE for AnyChart 1.1.5)
        pie.title().enabled(true);
        pie.title().text("Répartition des Tâches");
        pie.title().fontSize(20);

        // Legend
        pie.legend()
                .position("bottom")
                .itemsLayout(LegendLayout.HORIZONTAL_EXPANDABLE)
                .align(Align.CENTER)
                .iconSize(10)
                .fontSize(14);

        // Style
        pie.stroke("2 #FFFFFF");
        pie.background().fill("transparent");
        pie.animation(true);

        anyChartView.setChart(pie);
        anyChartView.setBackgroundColor(Color.TRANSPARENT);
    }

    // Custom DataEntry with color
    private static class TaskDataEntry extends ValueDataEntry {
        public TaskDataEntry(String x, Number value, String color) {
            super(x, value);
            setValue("color", color);
        }
    }

    // Optional: update chart dynamically
    public void updateChartData(int completed, int inProgress, int pending) {
        this.completedTasks = completed;
        this.inProgressTasks = inProgress;
        this.pendingTasks = pending;
        setupPieChart();
    }
}
