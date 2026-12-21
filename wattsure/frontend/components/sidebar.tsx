import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { Progress } from "@/components/ui/progress"
import { Badge } from "@/components/ui/badge"
import { Info, Settings, BarChart3 } from "lucide-react"

export function Sidebar() {
  return (
    <div className="w-80 bg-white border-r border-gray-200 p-4 space-y-4">
      <div className="flex items-center gap-2 mb-6">
        <BarChart3 className="w-6 h-6 text-blue-600" />
        <h2 className="text-lg font-semibold">WattSci</h2>
      </div>

      <Card>
        <CardHeader className="pb-3">
          <CardTitle className="text-sm flex items-center gap-2">
            <Settings className="w-4 h-4" />
            Quick Actions
          </CardTitle>
        </CardHeader>
        <CardContent className="space-y-2">
          <button className="w-full text-left text-sm p-2 rounded hover:bg-gray-50 transition-colors">
            View Raw Data
          </button>
          <button className="w-full text-left text-sm p-2 rounded hover:bg-gray-50 transition-colors">
            Export Results
          </button>
          <button className="w-full text-left text-sm p-2 rounded hover:bg-gray-50 transition-colors">
            Compare Runs
          </button>
        </CardContent>
      </Card>
    </div>
  )
}
