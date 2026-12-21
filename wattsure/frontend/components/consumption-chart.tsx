"use client"

import { useState, useEffect } from "react"
import { Line, LineChart, XAxis, YAxis, CartesianGrid, Legend, ResponsiveContainer, type TooltipProps } from "recharts"
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from "@/components/ui/card"
import { ChartContainer, ChartTooltip } from "@/components/ui/chart"
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from "@/components/ui/table"
import type { NameType, ValueType } from "recharts/types/component/DefaultTooltipContent"
import { cn } from "@/lib/utils" // Import cn utility for conditional class names

// Updated interface with simplified metric names
interface ConsumptionDataPoint {
  created_at: string
  workflow_id: string
  commit_hash: string
  coresWithBaseline?: number
  pkgWithBaseline?: number
  coresWithoutBaseline?: number
  pkgWithoutBaseline?: number
}

interface ConsumptionChartProps {
  data: ConsumptionDataPoint[]
  repo: string
  branch: string
}

// Custom Tooltip Content to display workflow_id and commit_hash
const CustomChartTooltipContent = ({ active, payload, label }: TooltipProps<ValueType, NameType>) => {
  if (active && payload && payload.length) {
    const dataPoint = payload[0]?.payload as ConsumptionDataPoint
    return (
      <div className="rounded-lg border bg-background p-2 shadow-sm">
        <div className="grid grid-cols-1 gap-2">
          <div className="flex flex-col">
            <span className="text-sm text-muted-foreground">Date: {new Date(label).toLocaleString()}</span>
            <span className="text-sm text-muted-foreground">Workflow ID: {dataPoint.workflow_id}</span>
            <span className="text-sm text-muted-foreground">Commit Hash: {dataPoint.commit_hash}</span>
          </div>
          {payload.map((entry, index) => (
            <div
              key={`item-${index}`}
              className="flex items-center justify-between gap-2"
              style={{ color: entry.color }}
            >
              <span className="text-sm">{entry.name}:</span>
              <span className="text-sm font-medium">{entry.value?.toFixed(2)} J</span>
            </div>
          ))}
        </div>
      </div>
    )
  }
  return null
}

// Define chartConfig outside to be accessible by CustomLegend
const chartConfig = {
  coresWithBaseline: {
    label: "power/energy-cores/ (With Baseline)",
    color: "#3b82f6", // Blue-500
  },
  pkgWithBaseline: {
    label: "power/energy-pkg/ (With Baseline)",
    color: "#22c55e", // Green-500
  },
  coresWithoutBaseline: {
    label: "power/energy-cores/ (Without Baseline)",
    color: "#f97316", // Orange-500
  },
  pkgWithoutBaseline: {
    label: "power/energy-pkg/ (Without Baseline)",
    color: "#8b5cf6", // Purple-500
  },
} as const

// Custom Legend Content
interface CustomLegendProps {
  payload?: Array<{
    value: string
    id: string
    color: string
    dataKey: keyof typeof chartConfig
  }>
  visibleLines: Record<keyof typeof chartConfig, boolean>
  onLegendClick: (dataKey: keyof typeof chartConfig) => void
  // Nuevas props para la visibilidad de las columnas de la tabla
  showCoresWithoutBaselineCol: boolean
  showPkgWithoutBaselineCol: boolean
}

const CustomLegend = ({
  payload,
  visibleLines,
  onLegendClick,
  showCoresWithoutBaselineCol,
  showPkgWithoutBaselineCol,
}: CustomLegendProps) => {
  // Filtra el payload para no mostrar las métricas 'withoutBaseline' si no hay datos para ellas
  const filteredPayload = payload?.filter((entry) => {
    if (entry.dataKey === "coresWithoutBaseline" && !showCoresWithoutBaselineCol) {
      return false
    }
    if (entry.dataKey === "pkgWithoutBaseline" && !showPkgWithoutBaselineCol) {
      return false
    }
    return true
  })

  return (
    <ul className="flex flex-wrap justify-center gap-x-6 gap-y-2 p-4">
      {filteredPayload?.map(
        (
          entry, // Usa filteredPayload aquí
        ) => (
          <li
            key={entry.value}
            className={cn(
              "flex items-center cursor-pointer select-none",
              !visibleLines[entry.dataKey] && "opacity-50", // Hace que el elemento de la leyenda sea semitransparente
            )}
            onClick={() => onLegendClick(entry.dataKey)}
          >
            <div className="w-3 h-3 rounded-full mr-2" style={{ backgroundColor: entry.color }} />
            <span
              className={cn(
                "text-sm text-gray-700",
                !visibleLines[entry.dataKey] && "line-through", // Tacha el texto de la leyenda
              )}
            >
              {entry.value}
            </span>
          </li>
        ),
      )}
    </ul>
  )
}

export function ConsumptionChart({ data, repo, branch }: ConsumptionChartProps) {
  // State to manage visibility of each line
  const [visibleLines, setVisibleLines] = useState<Record<keyof typeof chartConfig, boolean>>({
    coresWithBaseline: true,
    pkgWithBaseline: true,
    coresWithoutBaseline: true,
    pkgWithoutBaseline: true,
  })

  // State to manage table column visibility
  const [showCoresWithoutBaselineCol, setShowCoresWithoutBaselineCol] = useState(false)
  const [showPkgWithoutBaselineCol, setShowPkgWithoutBaselineCol] = useState(false)

  // Initialize visibleLines and table column visibility based on actual data availability
  useEffect(() => {
    const initialVisibility: Record<keyof typeof chartConfig, boolean> = {
      coresWithBaseline: false,
      pkgWithBaseline: false,
      coresWithoutBaseline: false,
      pkgWithoutBaseline: false,
    }

    let hasCoresWOB = false
    let hasPkgWOB = false

    if (data && data.length > 0) {
      data.forEach((point) => {
        if (point.coresWithBaseline !== undefined && point.coresWithBaseline !== null)
          initialVisibility.coresWithBaseline = true
        if (point.pkgWithBaseline !== undefined && point.pkgWithBaseline !== null)
          initialVisibility.pkgWithBaseline = true
        if (point.coresWithoutBaseline !== undefined && point.coresWithoutBaseline !== null) {
          initialVisibility.coresWithoutBaseline = true
          hasCoresWOB = true
        }
        if (point.pkgWithoutBaseline !== undefined && point.pkgWithoutBaseline !== null) {
          initialVisibility.pkgWithoutBaseline = true
          hasPkgWOB = true
        }
      })
    }
    setVisibleLines(initialVisibility)
    setShowCoresWithoutBaselineCol(hasCoresWOB)
    setShowPkgWithoutBaselineCol(hasPkgWOB)
  }, [data])

  // Handler for legend click
  const handleLegendClick = (dataKey: keyof typeof chartConfig) => {
    setVisibleLines((prev) => ({
      ...prev,
      [dataKey]: !prev[dataKey],
    }))
  }

  if (!data || data.length === 0) {
    return (
      <Card>
        <CardHeader>
          <CardTitle>Historical Consumption</CardTitle>
          <CardDescription>
            No data available for {repo}/{branch}
          </CardDescription>
        </CardHeader>
        <CardContent>
          <div className="h-64 flex items-center justify-center text-gray-500">
            No historical consumption data found.
          </div>
        </CardContent>
      </Card>
    )
  }

  return (
    <Card className="w-full">
      <CardHeader>
        <CardTitle>
          Historical Consumption for {repo}/{branch}
        </CardTitle>
        <CardDescription>Energy consumption (Joules) over time for different metrics.</CardDescription>
      </CardHeader>
      <CardContent>
        <ChartContainer config={chartConfig} className="min-h-[300px] h-[500px] w-full">
          <ResponsiveContainer width="100%" height="100%">
            <LineChart
              data={data}
              margin={{
                top: 20,
                right: 30,
                left: 20,
                bottom: 5,
              }}
            >
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis
                dataKey="created_at"
                tickFormatter={(value) => new Date(value).toLocaleDateString()}
                minTickGap={30}
                domain={["dataMin", "dataMax"]}
              />
              <YAxis label={{ value: "Consumption (J)", angle: -90, position: "insideLeft" }} />
              <ChartTooltip content={<CustomChartTooltipContent />} />
              {/* Aquí se usa el CustomLegend y se le pasan las props de visibilidad de columnas */}
              <Legend
                content={
                  <CustomLegend
                    visibleLines={visibleLines}
                    onLegendClick={handleLegendClick}
                    showCoresWithoutBaselineCol={showCoresWithoutBaselineCol}
                    showPkgWithoutBaselineCol={showPkgWithoutBaselineCol}
                  />
                }
              />
              {/* Usar la prop 'hide' en lugar de renderizado condicional */}
              <Line
                type="monotone"
                dataKey="coresWithBaseline"
                stroke={chartConfig.coresWithBaseline.color}
                name={chartConfig.coresWithBaseline.label}
                dot={{
                  r: 3,
                  strokeWidth: 1,
                  fill: chartConfig.coresWithBaseline.color,
                  stroke: chartConfig.coresWithBaseline.color,
                }}
                hide={!visibleLines.coresWithBaseline}
              />
              <Line
                type="monotone"
                dataKey="pkgWithBaseline"
                stroke={chartConfig.pkgWithBaseline.color}
                name={chartConfig.pkgWithBaseline.label}
                dot={{
                  r: 3,
                  strokeWidth: 1,
                  fill: chartConfig.pkgWithBaseline.color,
                  stroke: chartConfig.pkgWithBaseline.color,
                }}
                hide={!visibleLines.pkgWithBaseline}
              />
              <Line
                type="monotone"
                dataKey="coresWithoutBaseline"
                stroke={chartConfig.coresWithoutBaseline.color}
                name={chartConfig.coresWithoutBaseline.label}
                dot={{
                  r: 3,
                  strokeWidth: 1,
                  fill: chartConfig.coresWithoutBaseline.color,
                  stroke: chartConfig.coresWithoutBaseline.color,
                }}
                hide={!visibleLines.coresWithoutBaseline}
              />
              <Line
                type="monotone"
                dataKey="pkgWithoutBaseline"
                stroke={chartConfig.pkgWithoutBaseline.color}
                name={chartConfig.pkgWithoutBaseline.label}
                dot={{
                  r: 3,
                  strokeWidth: 1,
                  fill: chartConfig.pkgWithoutBaseline.color,
                  stroke: chartConfig.pkgWithoutBaseline.color,
                }}
                hide={!visibleLines.pkgWithoutBaseline}
              />
            </LineChart>
          </ResponsiveContainer>
        </ChartContainer>

        <div className="mt-8">
          <h3 className="text-lg font-semibold mb-4">Detailed Consumption Data</h3>
          <div className="overflow-x-auto">
            <Table>
              <TableHeader>
                <TableRow>
                  <TableHead>Date</TableHead>
                  <TableHead>Workflow ID</TableHead>
                  <TableHead>Commit Hash</TableHead>
                  <TableHead>power/energy-cores/ (With Baseline)</TableHead>
                  <TableHead>power/energy-pkg/ (With Baseline)</TableHead>
                  {showCoresWithoutBaselineCol && <TableHead>power/energy-cores/ (Without Baseline)</TableHead>}
                  {showPkgWithoutBaselineCol && <TableHead>power/energy-pkg/ (Without Baseline)</TableHead>}
                </TableRow>
              </TableHeader>
              <TableBody>
                {data.map((point, index) => (
                  <TableRow key={index}>
                    <TableCell>{new Date(point.created_at).toLocaleString()}</TableCell>
                    <TableCell>{point.workflow_id}</TableCell>
                    <TableCell>{point.commit_hash}</TableCell>
                    <TableCell>{point.coresWithBaseline?.toFixed(2) || "N/A"}</TableCell>
                    <TableCell>{point.pkgWithBaseline?.toFixed(2) || "N/A"}</TableCell>
                    {showCoresWithoutBaselineCol && (
                      <TableCell>{point.coresWithoutBaseline?.toFixed(2) || "N/A"}</TableCell>
                    )}
                    {showPkgWithoutBaselineCol && (
                      <TableCell>{point.pkgWithoutBaseline?.toFixed(2) || "N/A"}</TableCell>
                    )}
                  </TableRow>
                ))}
              </TableBody>
            </Table>
          </div>
        </div>
      </CardContent>
    </Card>
  )
}

