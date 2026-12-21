import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { Badge } from "@/components/ui/badge"

interface EnergyData {
  unit: string
  samples: number
  min: number
  max: number
  mean: number
  std: number
  percentiles: {
    p25: number
    p50: number
    p75: number
    p90: number
    p95: number
    p99: number
  }
  consumption: number
}

interface ChartProps {
  data: any
  title: string
  metricKey: string
  tagName: string
}

export function EnergyChart({ data, title, metricKey, tagName }: ChartProps) {
  const getEnergyData = (): EnergyData | null => {
    // Get data based on the tag name
    if (data[tagName] && data[tagName][metricKey]) {
      return data[tagName][metricKey]
    }
    return null
  }

  const energyData = getEnergyData()

  if (!energyData) {
    return (
      <Card>
        <CardHeader>
          <CardTitle className="text-lg">{title}</CardTitle>
        </CardHeader>
        <CardContent>
          <div className="h-64 flex items-center justify-center text-gray-500">No data available</div>
        </CardContent>
      </Card>
    )
  }

  // Create a simple bar chart visualization
  const maxValue = Math.max(energyData.max, energyData.mean * 2)
  const meanPercentage = (energyData.mean / maxValue) * 100
  const maxPercentage = (energyData.max / maxValue) * 100
  const minPercentage = (energyData.min / maxValue) * 100

  // Determine badge color based on tag name
  const getBadgeVariant = () => {
    if (tagName === "Baseline") return "secondary"
    if (tagName === "Aggregate withBaseline") return "default"
    if (tagName === "Aggregate withoutBaseline") return "outline"
    return "outline"
  }

  const getBadgeColor = () => {
    if (tagName === "Baseline") return "bg-orange-100 text-orange-800"
    if (tagName === "Aggregate withBaseline") return "bg-blue-100 text-blue-800"
    if (tagName === "Aggregate withoutBaseline") return "bg-green-100 text-green-800"
    return ""
  }

  return (
    <Card>
      <CardHeader>
        <div className="flex items-center justify-between">
          <CardTitle className="text-lg">{title}</CardTitle>
          <div className="flex gap-2">
            <Badge variant="outline">{energyData.unit}</Badge>
            <Badge variant={getBadgeVariant()} className={getBadgeColor()}>
              {tagName}
            </Badge>
          </div>
        </div>
      </CardHeader>
      <CardContent>
        <div className="space-y-4">
          {/* Chart visualization */}
          <div className="h-48 bg-gradient-to-t from-blue-600 to-blue-400 rounded-lg relative overflow-hidden">
            <div className="absolute bottom-0 left-0 right-0 h-full bg-gradient-to-t from-blue-700 to-blue-500 opacity-80"></div>
            <div className="absolute bottom-4 left-4 text-white">
              <div className="text-lg font-bold">
                Power: {energyData.mean.toFixed(3)} {energyData.unit}
              </div>
              <div className="text-2xl font-bold">Consumption: {energyData.consumption.toFixed(2)} J</div>
            </div>
            <div className="absolute top-4 right-4 text-white text-right">
              <div className="text-lg font-semibold">{energyData.samples}</div>
              <div className="text-xs opacity-90">Samples</div>
            </div>
          </div>

          {/* Statistics bars */}
          <div className="space-y-3">
            <div className="flex items-center justify-between text-sm">
              <span className="text-gray-600">Mean Power</span>
              <span className="font-medium">
                {energyData.mean.toFixed(3)} {energyData.unit}
              </span>
            </div>
            <div className="w-full bg-gray-200 rounded-full h-2">
              <div className="bg-blue-600 h-2 rounded-full" style={{ width: `${meanPercentage}%` }}></div>
            </div>

            <div className="flex items-center justify-between text-sm">
              <span className="text-gray-600">Max Power</span>
              <span className="font-medium">
                {energyData.max.toFixed(3)} {energyData.unit}
              </span>
            </div>
            <div className="w-full bg-gray-200 rounded-full h-2">
              <div className="bg-red-500 h-2 rounded-full" style={{ width: `${maxPercentage}%` }}></div>
            </div>

            <div className="flex items-center justify-between text-sm">
              <span className="text-gray-600">Min Power</span>
              <span className="font-medium">
                {energyData.min.toFixed(3)} {energyData.unit}
              </span>
            </div>
            <div className="w-full bg-gray-200 rounded-full h-2">
              <div className="bg-green-500 h-2 rounded-full" style={{ width: `${minPercentage}%` }}></div>
            </div>

            <div className="flex items-center justify-between text-sm border-t pt-2">
              <span className="text-gray-600 font-medium">Total Consumption</span>
              <span className="font-bold text-lg">{energyData.consumption.toFixed(2)} J</span>
            </div>
          </div>
        </div>
      </CardContent>
    </Card>
  )
}